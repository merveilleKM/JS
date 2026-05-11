import java.net.Socket;

public class Requestprocessor {
    private HttpContext context;

    private void process()
    {
        String url = context.getRequest().geturl();

        if (url.equals("/")) {
            context.getResponse().ok("OK");
            context.getResponse().sendContent("text/html", "<h1>Hello World !</h1>");
        }
        else{
            context.getResponse().notFound("Page non trouve");
        }
    }

    public Requestprocessor(Socket socket)
    {
        this.context = new HttpContext(socket);
        process();
    }

}
