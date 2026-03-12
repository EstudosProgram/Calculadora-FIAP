import br.com.fiap3esph.service.Sum;

public class Tester {
    public static void main(String[] args) {
        Sum sum = new Sum();
        double num1 = 45;
        double num2 = 52;
        double result = sum.calculate(num1, num2);
        System.out.println(sum.showResult(num1, num2, result));
    }
}
