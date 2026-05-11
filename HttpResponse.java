import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.nio.file.Files;

public class HttpResponse {
    BufferedWriter output;

    public HttpResponse(Socket socket) {
        try {
            output = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void ok(String message) {
        try {
            output.write("HTTP/1.0 200 " + message + "\r\n");
            output.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void notFound(String message) {
        try {
            output.write("HTTP/1.0 404 Fail\n");
            output.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void sendContent(String contentType, String content) {
        try {
            output.write("Content-Type: " + contentType + "\r\n");
            output.write("Content-Length: " + content.length() + "\r\n");
            output.write("\r\n");
            output.write(content);
            output.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void sendFile(String contentType, String fileName) {
        try {
            File file = new File("public/" + fileName);
            byte[] fileBytes = Files.readAllBytes(file.toPath());

            output.write(("Content-Type: " + contentType + "\r\n"));
            output.write(("Content-Length: " + fileBytes.length + "\r\n"));
            output.write("\r\n");
            output.write(fileBytes);  // on envoie le fichier en binaire
            output.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
