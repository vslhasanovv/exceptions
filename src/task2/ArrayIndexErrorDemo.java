package task2;

public class ArrayIndexErrorDemo {

    public static void run(){

        System.out.println("\n2) Array Index Error");

        int[] arr = {1,2,3,4,5};

        try {
            System.out.println("Access invalid index" + arr[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: " + e.getMessage());
        }

    }
}
