import task1.DivideByZero;
import task2.ArrayIndexErrorDemo;
import task3.NumberFormatDemo;
import task4.SingleCatchDemo;
import task5.MultipleCatchDemo;
import task6.FinallyBlockDemo;
import task7.AgeValidationDemo;
import task8.AdultCheckDemo;
import task9.PropagationDemo;
import task10.ThrowVsThrowsDemo;
import task11.BankAccountDemo;
import task12.ATMDemo;
import task13.ExceptionLoggingDemo;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        DivideByZero.run(sc);
        ArrayIndexErrorDemo.run();
        NumberFormatDemo.run(sc);
        SingleCatchDemo.run();
        MultipleCatchDemo.run();
        FinallyBlockDemo.run();
        AgeValidationDemo.run(sc);
        AdultCheckDemo.run(sc);
        PropagationDemo.run();
        ThrowVsThrowsDemo.run();
        BankAccountDemo.run(sc);
        ATMDemo.run(sc);
        ExceptionLoggingDemo.run();
    }
}
