import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

// I am adding a comment here to work on braching so i will addsome gargabe code to it

public class Client {
    public void run() throws UnknownHostException, IOException{
        int port = 8090;
        InetAddress address = InetAddress.getByName("localhost");
        Socket socket = new Socket(address, port);
        PrintWriter toSocket = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader fromSocket = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        toSocket.println("Hello World from socket "+socket.getLocalSocketAddress());
        String line = fromSocket.readLine();
        toSocket.close();
        fromSocket.close();
        socket.close();
    }
    
    public static void main(String[] args) {
        System.out.println("I am happy to work with webservers and socket programming, Java is fun and valueable to learn");
        Client client = new Client();
        try{
            client.run();
        } catch(Exception ex){
            ex.printStackTrace();
        }
    } 
}
