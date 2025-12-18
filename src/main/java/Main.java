import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print("$ "); // starting prompt

        Scanner input = new Scanner(System.in);
        String command = input.nextLine();

        throw new Exception(command + ": command not found");
    }
}
