import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UdpClient {
    public static final int BUF_SIZE = 1024;

    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Usage: java UdpClient <server_ip> <port>");
            return;
        }

        String serverIp = args[0];
        int port = Integer.parseInt(args[1]);

        DatagramSocket socket = null;

        try {
            socket = new DatagramSocket();

            InetAddress serverAddress = InetAddress.getByName(serverIp);

            // Send message to server
            String message = "Hello from client";
            byte[] sendBuffer = message.getBytes();

            DatagramPacket sendPacket =
                    new DatagramPacket(sendBuffer, sendBuffer.length, serverAddress, port);

            socket.send(sendPacket);
            System.out.println("Message sent to server.");

            // Receive reply from server
            byte[] receiveBuffer = new byte[BUF_SIZE];
            DatagramPacket receivePacket =
                    new DatagramPacket(receiveBuffer, receiveBuffer.length);

            socket.receive(receivePacket);  // blocking

            String serverReply = new String(receivePacket.getData(), 0, receivePacket.getLength());
            System.out.println("Server: " + serverReply);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        }
    }
}
