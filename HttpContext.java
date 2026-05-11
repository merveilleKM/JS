import java.io.IOException;
import java.net.Socket;

public class HttpContext {
    private Socket socket;
    private HttpRequest request;
    private HttpResponse response;

    public HttpContext(Socket s)
    {
        this.socket = s;
        request = new HttpRequest(socket);
        response = new HttpResponse(socket);
    }

    public HttpRequest getRequest()
    {
        return request;
    }

    public HttpResponse getResponse()
    {
        return response;
    }
    
    public void close()
    {
        try {
            socket.close();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
}
