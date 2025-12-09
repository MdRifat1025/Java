public class SimpleClient {
    public static void main(String[] args) {
        try {
            java.net.Socket socket = new java.net.Socket("localhost", 5000);

            java.io.BufferedReader input =
                new java.io.BufferedReader(new java.io.InputStreamReader(socket.getInputStream()));

            java.io.PrintWriter output =
                new java.io.PrintWriter(socket.getOutputStream(), true);

            output.println("Hi Server, this is the client!");

            String reply = input.readLine();
            System.out.println("Server replied: " + reply);

            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
