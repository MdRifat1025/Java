public class SimpleServer {
    public static void main(String[] args) {
        try {
            java.net.ServerSocket server = new java.net.ServerSocket(5000);
            System.out.println("Server started... waiting for client");

            java.net.Socket socket = server.accept();
            System.out.println("Client connected");

            java.io.BufferedReader input =
                new java.io.BufferedReader(new java.io.InputStreamReader(socket.getInputStream()));

            java.io.PrintWriter output =
                new java.io.PrintWriter(socket.getOutputStream(), true);

            String message = input.readLine();
            System.out.println("Client says: " + message);

            output.println("Hello  I'm the Server");

            socket.close();
            server.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
