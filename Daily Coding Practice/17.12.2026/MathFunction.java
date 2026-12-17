import java.math.BigDecimal;
import java.math.RoundingMode;

public class MathFunction {
    public static void main(String[] args) {
        BigDecimal b = new BigDecimal("2.345");
        BigDecimal res = b.setScale(2, RoundingMode.HALF_UP);
        System.out.println(res);

        BigDecimal res1 = b.setScale(2, RoundingMode.HALF_EVEN);
        System.out.println(res1);
    }
}
