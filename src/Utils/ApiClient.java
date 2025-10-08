
package Utils;

import java.io.*;
import java.net.*;
import java.util.Map;

public class ApiClient {
    private final String baseUrl;

    public ApiClient(String baseUrl) {
        this.baseUrl = baseUrl.endsWith("/") ? baseUrl.substring(0, baseUrl.length()-1) : baseUrl;
    }

    // GET -> devuelve String (JSON)
    public String get(String path) throws IOException {
        URL url = new URL(baseUrl + path);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("Accept","application/json");
        return readResponse(conn);
    }

    // POST -> body JSON
    public String post(String path, String jsonBody) throws IOException {
        return sendWithBody("POST", path, jsonBody);
    }

    // PUT
    public String put(String path, String jsonBody) throws IOException {
        return sendWithBody("PUT", path, jsonBody);
    }

    // DELETE
    public int delete(String path) throws IOException {
        URL url = new URL(baseUrl + path);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("DELETE");
        conn.setRequestProperty("Accept","application/json");
        int code = conn.getResponseCode();
        conn.disconnect();
        return code;
    }

    private String sendWithBody(String method, String path, String jsonBody) throws IOException {
        URL url = new URL(baseUrl + path);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod(method);
        conn.setRequestProperty("Content-Type","application/json; utf-8");
        conn.setRequestProperty("Accept","application/json");
        conn.setDoOutput(true);
        try(OutputStream os = conn.getOutputStream()){
            byte[] input = jsonBody.getBytes("utf-8");
            os.write(input, 0, input.length);
            os.flush();
        }
        return readResponse(conn);
    }

    private String readResponse(HttpURLConnection conn) throws IOException {
        int status = conn.getResponseCode();
        InputStream is = (status >= 200 && status < 400) ? conn.getInputStream() : conn.getErrorStream();
        if(is == null) return "";
        try(BufferedReader br = new BufferedReader(new InputStreamReader(is, "utf-8"))){
            StringBuilder resp = new StringBuilder();
            String line;
            while((line = br.readLine()) != null){
                resp.append(line.trim());
            }
            return resp.toString();
        } finally {
            conn.disconnect();
        }
    }
}