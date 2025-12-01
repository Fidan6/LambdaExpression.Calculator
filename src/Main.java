//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        MathOperation add = (int a, int b) -> (a + b);
        MathOperation sub = (int a, int b) -> (a - b);
        MathOperation mul = (int a, int b) -> (a * b);
        MathOperation div = (int a, int b) -> (a / b);

        int a=5;
        int b=10;

        System.out.println(add.operate(a,b));
        System.out.println(sub.operate(a,b));
        System.out.println(mul.operate(a,b));
        System.out.println(div.operate(a,b));
    }
}