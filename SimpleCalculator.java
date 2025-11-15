public class SimpleCalculator {
    private static int totalCalculations = 0;
    protected int lastResult = 0;
    public String calculatorName = "MyCalculator";


    public int add(int a, int b) {
        int sum = a + b;
        lastResult = sum;
        totalCalculations++;
        return sum;
    }

    protected int subtract(int a, int b) {
        int diff = a - b;
        lastResult = diff;
        totalCalculations++;
        return diff;
    }


    private void resetCalculator() {
        lastResult = 0;
    }

    public void monthlyReset() {
        resetCalculator(); // allowed
        System.out.println("Calculator reset for the month.");
    }

    public static void showTotalCalculations() {
        System.out.println("Total calculations done: " + totalCalculations);
    }

    public void showLastResult() {
        int lastResult = 999;
        System.out.println("Local lastResult (shadowing): " + lastResult);
        System.out.println("Instance lastResult: " + this.lastResult);
    }



    public static void main(String[] args) {
        SimpleCalculator calc = new SimpleCalculator();

        System.out.println("Calculator Name: " + calc.calculatorName);


        int a = calc.add(10, 5);
        System.out.println("Add: " + a);


        int s = calc.subtract(10, 3);
        System.out.println("Subtract: " + s);

        calc.showLastResult();
        calc.monthlyReset();
        SimpleCalculator.showTotalCalculations();
    }
}
