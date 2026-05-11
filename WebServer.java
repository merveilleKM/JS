import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class WebServer {
    @SuppressWarnings("resource")
    public void run(int portNumber)
    {
        try {
            ServerSocket  serverSocket = new ServerSocket(portNumber);
            System.out.println("Serveur lance");

            while (true) {
                Socket clienSocket = serverSocket.accept();
                new Requestprocessor(clienSocket);

                clienSocket.close();
            }
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }
}
