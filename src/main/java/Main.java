import java.util.Scanner;
import java.util.Arrays;
import java.io.File;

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
                        // EXIT command
                        break;
                    } else if (input.matches("echo [A-Z0-9a-z_\\s]*$")) {
                        // ECHO command
                        System.out.println(input.substring(5));
                    } else if (input.matches("type [A-Z0-9a-z_/\\s]*$")) {
                        // TYPE command
                        String command = input.substring(5);
                        if (Arrays.asList(commands).contains(command)) {
                            // case 1: command is a shell builtin
                            System.out.println(command + " is a shell builtin");
                        } else {
                            // case 2: command is an external command
                            String PATH = System.getenv("PATH"); // retrieve PATH environment variable
                            String[] paths = PATH.split(File.pathSeparator);
                            boolean found = false;
                            for (String path : paths) {
                                File file = new File(path, command);
                                if (file.exists() && file.canExecute()) {
                                    System.out.println(command + " is " + file.getAbsolutePath());
                                    found = true;
                                    break;
                                }
                            }
                            // case 3: command not found
                            if (!found) {
                                System.out.println(command + ": not found");
                            }
                        }
                    } else { // placeholder; put condition later
                        System.out.println(input + ": command not found"); // don't throw an actual exception???
                    }
                }
            }
        }
    }
}