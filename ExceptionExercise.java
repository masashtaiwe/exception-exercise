import java.io.IOException;  // ضروري نضيفه فوق علشان IOException

public class ExceptionExercise {

    public static void main(String[] args) {

        SimpleConnection connection = new SimpleConnection();

        try {
            connection.connect("abc");   // جرّب القيم المختلفة: invalid / error / abc
        } catch (IllegalArgumentException e) {
            System.err.println("Caught IllegalArgumentException: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Caught general Exception: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed");
            try {
                connection.close();
            } catch (Exception e) {
                System.err.println("Exception while closing: " + e.getMessage());
            }
        }


        try {
            readConfig();
        } catch (IOException e) {
            System.err.println("IO problem: " + e.getMessage());
        }

        System.out.println("Program continues after exception handling.");
    }


    static class SimpleConnection implements AutoCloseable {

        public void connect(String url) throws Exception {
            System.out.println("Connecting to: " + url);

            if ("invalid".equals(url)) {
                throw new IllegalArgumentException("URL cannot be 'invalid'");
            }

            if ("error".equals(url)) {
                throw new Exception("General connection error");
            }

            System.out.println("Connection successful");
        }
        @Override
        public void close() throws Exception {
            System.out.println("Closing connection...");
        }
    } static void readConfig() throws IOException {
        throw new IOException("Config file missing");
    }
}




//throw new IOException("File not found");
//void readFile() throws IOException { ... }