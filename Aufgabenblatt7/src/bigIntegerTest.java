import java.math.BigInteger;

public class bigIntegerTest {

    public static BigInteger fakultaet(int z) {
        BigInteger result = BigInteger.ONE;

        for (int i = 2; i <= z; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(fakultaet(100));
    }
}
