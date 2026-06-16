package calculator;

import java.util.Arrays;      // Converts arrays to lists
import java.util.LinkedList;  // LinkedList implementation of Queue
import java.util.Queue;       // Queue interface (FIFO = First-In-First-Out)

public class MainApp {
    public static void main(String[] args){
        final String inputExp = ReadInput.read(); // 'final' means this variable cannot be changed after assignment

        // Holding numbers & operations separately
        Queue<String> operations;    // store: +, -, *, /
        Queue<String> numbers;       // store: 4, 5, 3, 2

        // 4+5*3/2
        String numbersArr[] = inputExp.split("[-+*/]");  // spliting by math operator
        String operArr[] = inputExp.split("[0-9]+");     // spliting by any number (one or more digits)

        // converting arrays to Queues (FIFO structures)
        // Arrays.asList() converts array to List, then LinkedList creates Queue
        numbers = new LinkedList<String>(Arrays.asList(numbersArr));
        operations = new LinkedList<String>(Arrays.asList(operArr));

        // poll() removes n returns the first element from Queue
        // Double.parseDouble() converts String to Double (decimal No)
        Double res = Double.parseDouble(numbers.poll());    // res = 4 (1st No)

        // keep calculatx while there are still numbers in the Queue
        // isEmpty() returns true if Queue has no elements
        while(!numbers.isEmpty()){
            // gettx the next operation
            String opr = operations.poll();

            Operate operate;
            // Switch statement to create approproate operation object
            // This is POLYMORPHISM = same interface, different implementations
            switch (opr){
                case "+":
                    operate = new Add();   // creating Add object
                    break;

                case "-":
                    operate = new Subtract();
                    break;

                case "*":
                    operate = new Multiply();
                    break;

                case "/":
                    operate = new Divide();
                    break;

                default:
                    continue;
            }

            // Getting the next number from numbers Queue
            Double num = Double.parseDouble(numbers.poll());

            // callx getResult() on the operation object
            res = operate.getResult(res, num);
        }

        // Printx final result
        System.out.println(res);

    }
}
