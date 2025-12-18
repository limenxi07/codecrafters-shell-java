import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        try (Scanner scanner = new Scanner(System.in)) {

            // REPL loop
            while (true) {
                System.out.print("$ ");
                if (scanner.hasNextLine()) {
                    String input = scanner.nextLine();
                    
                    // command handling
                    if (input.equals("exit")) {
                        break;
                    } else if (input.matches("echo [A-Z0-9a-z\\s]*$")) {
                        System.out.println(input.substring(5));
                    } else { // placeholder; put condition later
                        System.out.println(input + ": command not found"); // don't throw an actual exception???
                    }
                }
            }

        }
    }

}