import java.util.Arrays;
public class GenericArrayUtility {
    public static <T> T[] mergeArrays(T[] a, T[] b) {

        int newLength = a.length + b.length;

        T[] result = Arrays.copyOf(a, newLength);

        for (int i = 0; i < b.length; i++) {
            result[a.length + i] = b[i];
        }

        return result;
    }
}
