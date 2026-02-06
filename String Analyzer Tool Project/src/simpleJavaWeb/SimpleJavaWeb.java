package simpleJavaWeb;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

/**
 * Simple Java Web Server with Easy Button Operations
 */
public class SimpleJavaWeb {
    
    private HttpServer server;
    private StringAnalyzer analyzer;
    private final int PORT = 8080;
    
    public SimpleJavaWeb() throws IOException {
        server = HttpServer.create(new InetSocketAddress(PORT), 0);
        analyzer = new StringAnalyzer();
        server.createContext("/", new MainHandler());
        server.setExecutor(Executors.newFixedThreadPool(5));
    }
    
    public void start() {
        server.start();
        System.out.println("Simple Java Web Server Started!");
        System.out.println("Open: http://localhost:" + PORT);
    }
    
    class MainHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String method = exchange.getRequestMethod();
            String response = "";
            
            if ("GET".equals(method)) {
                response = generateSimpleInterface("", "");
            } else if ("POST".equals(method)) {
                InputStreamReader isr = new InputStreamReader(exchange.getRequestBody(), "utf-8");
                BufferedReader br = new BufferedReader(isr);
                String formData = br.readLine();
                
                Map<String, String> params = parseFormData(formData);
                String inputString = params.get("inputString");
                String action = params.get("action");
                String results = "";
                
                if (inputString != null && !inputString.trim().isEmpty()) {
                    analyzer.setOriginalString(inputString);
                    results = processAction(action);
                }
                
                response = generateSimpleInterface(inputString, results);
            }
            
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
            exchange.sendResponseHeaders(200, response.getBytes("UTF-8").length);
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes("UTF-8"));
            os.close();
        }
        
        private Map<String, String> parseFormData(String formData) {
            Map<String, String> params = new HashMap<>();
            if (formData != null) {
                String[] pairs = formData.split("&");
                for (String pair : pairs) {
                    String[] keyValue = pair.split("=", 2);
                    if (keyValue.length == 2) {
                        try {
                            String key = URLDecoder.decode(keyValue[0], "UTF-8");
                            String value = URLDecoder.decode(keyValue[1], "UTF-8");
                            params.put(key, value);
                        } catch (UnsupportedEncodingException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
            return params;
        }
    }
    
    private String generateSimpleInterface(String inputString, String results) {
        StringBuilder html = new StringBuilder();
        
        html.append("<!DOCTYPE html>");
        html.append("<html>");
        html.append("<head>");
        html.append("    <title>Simple Java String Analyzer</title>");
        html.append("    <style>");
        html.append("        body { font-family: Arial, sans-serif; margin: 20px; background: #f0f8ff; }");
        html.append("        .container { max-width: 800px; margin: 0 auto; background: white; padding: 30px; border-radius: 10px; box-shadow: 0 4px 8px rgba(0,0,0,0.1); }");
        html.append("        h1 { color: #2c3e50; text-align: center; margin-bottom: 30px; }");
        html.append("        .input-section { margin-bottom: 30px; }");
        html.append("        textarea { width: 100%; padding: 15px; border: 2px solid #ddd; border-radius: 5px; font-size: 16px; }");
        html.append("        .buttons { display: grid; grid-template-columns: repeat(auto-fit, minmax(200px, 1fr)); gap: 15px; margin: 20px 0; }");
        html.append("        .btn { padding: 15px 20px; border: none; border-radius: 5px; cursor: pointer; font-size: 16px; font-weight: bold; transition: all 0.3s; }");
        html.append("        .btn-blue { background: #3498db; color: white; }");
        html.append("        .btn-blue:hover { background: #2980b9; }");
        html.append("        .btn-green { background: #27ae60; color: white; }");
        html.append("        .btn-green:hover { background: #229954; }");
        html.append("        .btn-orange { background: #f39c12; color: white; }");
        html.append("        .btn-orange:hover { background: #e67e22; }");
        html.append("        .btn-red { background: #e74c3c; color: white; }");
        html.append("        .btn-red:hover { background: #c0392b; }");
        html.append("        .btn-purple { background: #9b59b6; color: white; }");
        html.append("        .btn-purple:hover { background: #8e44ad; }");
        html.append("        .btn-teal { background: #1abc9c; color: white; }");
        html.append("        .btn-teal:hover { background: #16a085; }");
        html.append("        .results { background: #2c3e50; color: white; padding: 20px; border-radius: 5px; margin-top: 20px; font-family: monospace; white-space: pre-wrap; }");
        html.append("        .status { background: #d4edda; border: 1px solid #c3e6cb; color: #155724; padding: 10px; border-radius: 5px; margin-bottom: 20px; }");
        html.append("    </style>");
        html.append("</head>");
        html.append("<body>");
        
        html.append("<div class='container'>");
        html.append("    <h1>Simple Java String Analyzer</h1>");
        
        html.append("    <div class='status'>");
        html.append("        <strong>Server Status:</strong> Running on Java ").append(System.getProperty("java.version"));
        html.append(" | <strong>Time:</strong> ").append(new Date());
        html.append("    </div>");
        
        html.append("    <div class='input-section'>");
        html.append("        <form method='post' action='/'>");
        html.append("            <textarea name='inputString' rows='4' placeholder='Enter your string here...'>");
        html.append(inputString != null ? inputString : "Hello Java World!");
        html.append("</textarea>");
        
        html.append("            <div class='buttons'>");
        html.append("                <button type='submit' name='action' value='length' class='btn btn-blue'>Get Length</button>");
        html.append("                <button type='submit' name='action' value='uppercase' class='btn btn-green'>To UPPERCASE</button>");
        html.append("                <button type='submit' name='action' value='lowercase' class='btn btn-orange'>to lowercase</button>");
        html.append("                <button type='submit' name='action' value='reverse' class='btn btn-red'>Reverse String</button>");
        html.append("                <button type='submit' name='action' value='palindrome' class='btn btn-purple'>Check Palindrome</button>");
        html.append("                <button type='submit' name='action' value='words' class='btn btn-teal'>Count Words</button>");
        html.append("                <button type='submit' name='action' value='vowels' class='btn btn-blue'>Count Vowels</button>");
        html.append("                <button type='submit' name='action' value='consonants' class='btn btn-green'>Count Consonants</button>");
        html.append("                <button type='submit' name='action' value='first-char' class='btn btn-orange'>First Character</button>");
        html.append("                <button type='submit' name='action' value='last-char' class='btn btn-red'>Last Character</button>");
        html.append("                <button type='submit' name='action' value='trim' class='btn btn-purple'>Trim Spaces</button>");
        html.append("                <button type='submit' name='action' value='analyze' class='btn btn-teal'>Full Analysis</button>");
        html.append("            </div>");
        html.append("        </form>");
        html.append("    </div>");
        
        if (results != null && !results.isEmpty()) {
            html.append("    <div class='results'>");
            html.append(results);
            html.append("    </div>");
        }
        
        html.append("</div>");
        html.append("</body>");
        html.append("</html>");
        
        return html.toString();
    }
    
    private String processAction(String action) {
        String str = analyzer.getOriginalString();
        StringBuilder result = new StringBuilder();
        
        switch (action != null ? action : "analyze") {
            case "length":
                result.append("STRING LENGTH RESULT:\n");
                result.append("===================\n");
                result.append("String: \"").append(str).append("\"\n");
                result.append("Length: ").append(analyzer.calculateLength()).append(" characters\n");
                break;
                
            case "uppercase":
                result.append("UPPERCASE CONVERSION:\n");
                result.append("====================\n");
                result.append("Original: \"").append(str).append("\"\n");
                result.append("Uppercase: \"").append(analyzer.convertToUpperCase()).append("\"\n");
                break;
                
            case "lowercase":
                result.append("LOWERCASE CONVERSION:\n");
                result.append("====================\n");
                result.append("Original: \"").append(str).append("\"\n");
                result.append("Lowercase: \"").append(analyzer.convertToLowerCase()).append("\"\n");
                break;
                
            case "reverse":
                result.append("STRING REVERSAL:\n");
                result.append("===============\n");
                result.append("Original: \"").append(str).append("\"\n");
                result.append("Reversed: \"").append(StringUtilities.reverseString(str)).append("\"\n");
                break;
                
            case "palindrome":
                result.append("PALINDROME CHECK:\n");
                result.append("================\n");
                result.append("String: \"").append(str).append("\"\n");
                result.append("Is Palindrome: ").append(analyzer.isPalindrome() ? "YES" : "NO").append("\n");
                if (analyzer.isPalindrome()) {
                    result.append("This string reads the same forwards and backwards!\n");
                }
                break;
                
            case "words":
                result.append("WORD COUNT:\n");
                result.append("===========\n");
                result.append("String: \"").append(str).append("\"\n");
                result.append("Word Count: ").append(analyzer.countWords()).append(" words\n");
                break;
                
            case "vowels":
                result.append("VOWEL COUNT:\n");
                result.append("============\n");
                result.append("String: \"").append(str).append("\"\n");
                result.append("Vowels (a,e,i,o,u): ").append(StringUtilities.countVowels(str)).append("\n");
                break;
                
            case "consonants":
                result.append("CONSONANT COUNT:\n");
                result.append("===============\n");
                result.append("String: \"").append(str).append("\"\n");
                result.append("Consonants: ").append(StringUtilities.countConsonants(str)).append("\n");
                break;
                
            case "first-char":
                result.append("FIRST CHARACTER:\n");
                result.append("===============\n");
                result.append("String: \"").append(str).append("\"\n");
                if (str.length() > 0) {
                    result.append("First Character: '").append(analyzer.extractCharacter(0)).append("'\n");
                } else {
                    result.append("String is empty!\n");
                }
                break;
                
            case "last-char":
                result.append("LAST CHARACTER:\n");
                result.append("==============\n");
                result.append("String: \"").append(str).append("\"\n");
                if (str.length() > 0) {
                    result.append("Last Character: '").append(analyzer.extractCharacter(str.length() - 1)).append("'\n");
                } else {
                    result.append("String is empty!\n");
                }
                break;
                
            case "trim":
                result.append("TRIM SPACES:\n");
                result.append("============\n");
                result.append("Original: \"").append(str).append("\"\n");
                result.append("Trimmed: \"").append(analyzer.trimString()).append("\"\n");
                result.append("Length before: ").append(str.length()).append("\n");
                result.append("Length after: ").append(analyzer.trimString().length()).append("\n");
                break;
                
            case "analyze":
            default:
                result.append("COMPLETE STRING ANALYSIS:\n");
                result.append("========================\n");
                result.append("String: \"").append(str).append("\"\n");
                result.append("Length: ").append(analyzer.calculateLength()).append(" characters\n");
                result.append("Words: ").append(analyzer.countWords()).append("\n");
                result.append("Vowels: ").append(StringUtilities.countVowels(str)).append("\n");
                result.append("Consonants: ").append(StringUtilities.countConsonants(str)).append("\n");
                result.append("Is Palindrome: ").append(analyzer.isPalindrome() ? "YES" : "NO").append("\n");
                result.append("Uppercase: \"").append(analyzer.convertToUpperCase()).append("\"\n");
                result.append("Lowercase: \"").append(analyzer.convertToLowerCase()).append("\"\n");
                result.append("Reversed: \"").append(StringUtilities.reverseString(str)).append("\"\n");
                result.append("Trimmed: \"").append(analyzer.trimString()).append("\"\n");
                break;
        }
        
        result.append("\n*** Processed by Real Java Code ***\n");
        result.append("Server Time: ").append(new Date()).append("\n");
        
        return result.toString();
    }
    
    public static void main(String[] args) {
        try {
            SimpleJavaWeb server = new SimpleJavaWeb();
            server.start();
            Thread.currentThread().join();
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}