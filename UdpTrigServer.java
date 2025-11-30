import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UdpTrigServer {
    public static final int PORT = 9001;
    public static final int BUF_SIZE = 1024;

    private static double toRadians(double value, boolean isDeg) {
        return isDeg ? Math.toRadians(value) : value;
    }

    public static void main(String[] args) {
        DatagramSocket socket = null;

        try {
            socket = new DatagramSocket(PORT);
            System.out.println("UDP Trigonometry Server running on port " + PORT + "...");

            byte[] buffer = new byte[BUF_SIZE];
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

            while (true) {
                socket.receive(packet);  // receive request
                String input = new String(packet.getData(), 0, packet.getLength());

                if (input.equalsIgnoreCase("quit")) break;

                String[] parts = input.split(" ");
                String func = parts[0];
                double value = Double.parseDouble(parts[1]);
                boolean isDeg = parts.length > 2 && parts[2].equalsIgnoreCase("deg");

                double result;

                switch (func) {
                    case "sin": result = Math.sin(toRadians(value, isDeg)); break;
                    case "cos": result = Math.cos(toRadians(value, isDeg)); break;
                    case "tan": result = Math.tan(toRadians(value, isDeg)); break;
                    default:
                        result = Double.NaN;
                }

                String reply = Double.isNaN(result)
                        ? "Invalid function"
                        : String.format("Result: %.6f", result);

                byte[] sendData = reply.getBytes();
                InetAddress clientAddress = packet.getAddress();
                int clientPort = packet.getPort();
                DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, clientAddress, clientPort);
                socket.send(sendPacket);
            }

            System.out.println("Server shutting down...");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (socket != null) socket.close();
        }
    }
}