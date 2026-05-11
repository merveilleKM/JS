import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Socket;

public class HttpRequest {
    private String method;
    private String url;

    private void readClientRequest(Socket socket) {
        try {
            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            String response = input.readLine();

            //String firstline = input.readLine();
            String[] parts = response.split(" ");
            if (response.length() >= 2) {
                method = parts[0];
                url = parts[1];
            }

            while (response != null && response.isEmpty() == false) {
                System.out.println(response);
                response = input.readLine();
            }
        } catch (Exception e) {
            System.err.println(e);
        }
    }

    public HttpRequest(Socket socket)
    {   
        readClientRequest(socket);
    }

    public String getMethod()
    {
        return method;
    }

    public String geturl()
    {
        return url;
    }
}