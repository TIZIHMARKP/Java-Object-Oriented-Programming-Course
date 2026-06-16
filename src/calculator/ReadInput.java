package calculator;

import java.util.Scanner;

public class ReadInput {

    public static String read(){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Input expression (for eg: 4*3/2");

        // nextLine() waits for user to press Enter and returns the typed line
        String inputLine = scanner.nextLine();

        scanner.close();    // Closing scanner to free system resources
        return inputLine;
    }
}
