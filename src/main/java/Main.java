import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws Exception {
        try (Scanner scanner = new Scanner(System.in)) {

            // REPL loop
            String[] commands = {"echo", "type", "exit"}; // declare shell built-in commands
            while (true) {
                System.out.print("$ ");
                if (scanner.hasNextLine()) {
                    String input = scanner.nextLine();
                    
                    // command handling
                    if (input.equals("exit")) {
                        break;
                    } else if (input.matches("echo [A-Z0-9a-z_\\s]*$")) {
                        System.out.println(input.substring(5));
                    } else if (input.matches("type [A-Z0-9a-z_\\s]*$")) {
                        String command = input.substring(5);
                        System.out.println(Arrays.asList(commands).contains(command) 
                            ? command + " is a shell builtin" 
                            : command + ": not found");
                    } else { // placeholder; put condition later
                        System.out.println(input + ": command not found"); // don't throw an actual exception???
                    }
                }
            }

        }
    }

}