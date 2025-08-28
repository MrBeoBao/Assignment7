import java.util.ArrayList;
import java.util.Scanner;

public class ArrayRotation {
    public static void main(String[] arg) {
        ArrayList<Integer> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of elements for array: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.println("Enter number: ");
            list.add(sc.nextInt());
        }
        ArrayList<Integer> list2 = new ArrayList<>();
        System.out.println("Enter k: ");
        int k = sc.nextInt();
        for(int i = 0; i <= k - 1; i++){
            list2.add(list.get(0));
            list.remove(0);
        }

        System.out.println(list2);
        for(int i = 0; i <= k -1; i++){
            list.add(list2.get(i));
        }
        System.out.println(list);
    }
}
