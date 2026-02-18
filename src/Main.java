import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Integer[] a = {1, 2, 3};
        Integer[] b = {4, 5, 6};

        Integer[] mergedInt = GenericArrayUtility.mergeArrays(a, b);

        System.out.print("Merged Integer Array: "+ Arrays.toString(mergedInt));
        System.out.println();


        String[] s1 = {"apple", "banana"};
        String[] s2 = {"cherry", "date"};

        String[] mergedStr = GenericArrayUtility.mergeArrays(s1, s2);

        System.out.print("Merged String Array: "+Arrays.toString(mergedStr));


    }
}