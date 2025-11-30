import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UdpServer {
    public static final int PORT = 9000;
    public static final int BUF_SIZE = 1024;

    public static void main(String[] args) {
        DatagramSocket socket = null;

        try {
            // Create socket and bind to port
            socket = new DatagramSocket(PORT);
            System.out.println("UDP Server is running on port " + PORT + "...");

            byte[] receiveBuffer = new byte[BUF_SIZE];

            // Receive packet from client
            DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
            socket.receive(receivePacket);  // blocking

            String clientMessage = new String(receivePacket.getData(), 0, receivePacket.getLength());
            System.out.println("Client: " + clientMessage);

            // Prepare reply
            String reply = "Hello from server";
            byte[] sendBuffer = reply.getBytes();

            InetAddress clientAddress = receivePacket.getAddress();
            int clientPort = receivePacket.getPort();

            DatagramPacket sendPacket =
                    new DatagramPacket(sendBuffer, sendBuffer.length, clientAddress, clientPort);

            // Send reply to client
            socket.send(sendPacket);

            System.out.println("Reply sent to client. Closing server.");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        }
    }
}