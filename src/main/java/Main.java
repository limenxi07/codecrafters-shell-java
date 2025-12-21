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

            // REPL loop
            String[] commands = {"echo", "type", "exit", "pwd", "cd"}; // declare shell built-in commands
            while (true) {
                System.out.print("$ ");
                if (scanner.hasNextLine()) {
                    String input = scanner.nextLine();
                    
                    // command handling
                    if (input.equals("exit")) {
                        // EXIT command
                        break;
                    } else if (input.startsWith("echo ")) {
                        // ECHO command
                        System.out.println(input.substring(5));
                    } else if (input.startsWith("type ")) {
                        // TYPE command
                        String command = input.substring(5);
                        if (Arrays.asList(commands).contains(command)) {
                            // case 1: command is a shell builtin
                            System.out.println(command + " is a shell builtin");
                        } else {
                            String path = search(command);
                            if (path != null) {
                                // case 2: command is an external command
                                System.out.println(command + " is " + path);
                            } else {
                                // case 3: command not found
                                System.out.println(command + ": not found");
                            }
                        }
                    } else if (input.equals("pwd")) {
                        System.out.println(System.getProperty("user.dir"));
                    } else if (input.startsWith("cd ")) {
                        String filePath = input.substring(3);
                        File newDir = new File(filePath);
                        if (filePath.startsWith("~")) { // case 3: home directory
                            System.setProperty("user.dir", System.getenv("HOME"));
                        } else if (!filePath.startsWith(".") && newDir.exists()) { // case 1: absolute path
                            System.setProperty("user.dir", newDir.getAbsolutePath());
                        } else { // case 2: relative path
                            // for shorthand relative paths, add ./ here manually
                            if (!(filePath.startsWith("."))) {
                                filePath = "./" + filePath;
                            }
                            String finalPath = relativePath(filePath);
                            if (finalPath != null) {
                                System.setProperty("user.dir", finalPath);
                            } else {
                                System.out.println("cd: " + newDir + ": No such file or directory");
                            }
                        }
                    } else { // not a builtin command
                        String[] inputs = input.split(" ");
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

/*
// count number of chained "../"
            int count = path.length() - path.replace("../", "").length();
            File currDir = new File(System.getProperty("user.dir"));
            for (int i = 0; i < count; i++) {
                // move up one directory for each "../"
                currDir = new File(currDir.getParent());
            }
            return currDir.getAbsolutePath();
*/