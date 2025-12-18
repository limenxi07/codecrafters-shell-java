import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        try (Scanner scanner = new Scanner(System.in)) {

            // REPL loop
            while (true) {
                System.out.print("$ ");
                if (scanner.hasNextLine()) {
                    String input = scanner.nextLine();

                    if (input.equals("exit")) {
                        break;
                    } else { // placeholder; put condition later
                        System.out.println(input + ": command not found"); // don't throw an actual exception???
                    }
                }
            }

        }
    }

}