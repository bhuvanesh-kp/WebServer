package MultiThread;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.function.Consumer;

public class server {
    public Consumer<Socket> getConsumer() {
        return (clientSocket) -> {
            try(
                PrintWriter toSocket = new PrintWriter(clientSocket.getOutputStream(), true);
            ){
                toSocket.println("Hello from server " + clientSocket.getInetAddress()); 
            }
            catch(IOException ex){
                ex.printStackTrace();
            }
        };
    }

    public static void main(String[] args) {
        int port = 9090;
        server sr = new server();

        try{
            ServerSocket ss  = new ServerSocket(port);
            ss.setSoTimeout(70000);
            System.out.println("server in port number " + port);
            while(true){
                Socket clientSocket = ss.accept();
                Thread thread = new Thread(() -> sr.getConsumer().accept(clientSocket));
                thread.start();
            }
        }
        catch(Exception ex){
            ex.printStackTrace();
        }
    }
}
