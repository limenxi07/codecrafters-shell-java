import java.util.Scanner;
import java.util.Arrays;
import java.io.File;

public class Main {
    // Search for an executable file in the system PATH
    public static String search(String name) {
        String PATH = System.getenv("PATH"); // retrieve PATH environment variable
        String[] paths = PATH.split(File.pathSeparator);
        for (String path : paths) {
            File file = new File(path, name);
            if (file.exists() && file.canExecute()) {
                return file.getAbsolutePath();
            }
        }
        return null; // name not found
    }

    // Convert relative path to absolute path (recursively)
    public static String relativePath(String path) {
        if (path.startsWith("..")) {
            // update working directory to parent, then return updated relative path
            File currDir = new File(System.getProperty("user.dir"));
            System.setProperty("user.dir", currDir.getParent());
            if (path.length() > 3) { // if not just ".." or "../"
                return relativePath(path.substring(3));
            } else {
                return System.getProperty("user.dir");
            }
        } else { // else, relative path beginning with ./ or DNI
            String absPath = System.getProperty("user.dir") + path.substring(1);
            if (new File(absPath).exists()) {
                return absPath;
            } else { 
                return null; // path not found
            }
        }
    }

    public static void main(String[] args) throws Exception {
        try (Scanner scanner = new Scanner(System.in)) {
            String[] commands = {"echo", "type", "exit", "pwd", "cd"}; // declare shell built-in commands

            // REPL loop
            while (true) {
                System.out.print("$ ");
                if (scanner.hasNextLine()) {
                    String input = scanner.nextLine();
                    String[] inputs = input.split(" ");
                    String[] splitArgs = Arrays.copyOfRange(inputs, 1, inputs.length);

                    // input handling - quoting
                    // do some stuff here
                    String arg = String.join(" ", splitArgs); // end up with arg
                    
                    // command handling
                    switch (input) {
                        case "exit" -> {
                            break;
                        }

                        case "echo" -> {
                            System.out.println(arg);
                        }

                        case "type" -> {
                            if (Arrays.asList(commands).contains(arg)) {
                                // case 1: command is a shell builtin
                                System.out.println(arg + " is a shell builtin");
                            } else {
                                String path = search(arg);
                                if (path != null) {
                                    // case 2: command is an external command
                                    System.out.println(arg + " is " + path);
                                } else {
                                    // case 3: command not found
                                    System.out.println(arg + ": not found");
                                }
                            }
                        }

                        case "pwd" -> {
                            System.out.println(System.getProperty("user.dir"));
                        }

                        case "cd" -> {
                            File newDir = new File(arg);
                            if (arg.startsWith("~")) { // case 3: home directory
                                System.setProperty("user.dir", System.getenv("HOME"));
                            } else if (!arg.startsWith(".") && newDir.exists()) { // case 1: absolute path
                                System.setProperty("user.dir", newDir.getAbsolutePath());
                            } else { // case 2: relative path
                                // for shorthand relative paths, add ./ here manually
                                if (!(arg.startsWith("."))) {
                                    arg = "./" + arg;
                                }
                                String finalPath = relativePath(arg);
                                if (finalPath != null) {
                                    System.setProperty("user.dir", finalPath);
                                } else {
                                    System.out.println("cd: " + newDir + ": No such file or directory");
                                }
                            }
                        } 
                        
                        default -> { // not a builtin command
                            String path = search(inputs[0]);
                            if (path != null) { // execute external command
                                ProcessBuilder pb = new ProcessBuilder(inputs);
                                pb.inheritIO();
                                Process process = pb.start();
                                process.waitFor();
                                continue;
                            } else {
                                System.out.println(input + ": command not found");
                            }
                        }
                    }
                }
            }
        }
    }
}