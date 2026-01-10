import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        System.out.println("===============Calculator===============");

        Main obj = new Main();

        do{
            char op = obj.getOperator();
            if(op == '?'){
                System.out.println("Please enter a valid operator");
                return;
            }

            int a = obj.getOperand(1);
            int b = obj.getOperand(2);

            if(op == '/' && b == 0){
                System.out.println("the denominator can't be zero");
                return;
            }

            obj.process(op,  a, b);
        }while (obj.shouldContinue());
    }

    public boolean shouldContinue(){
        System.out.println("Do you want to continue? (Y/N)");
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
        return ch == 'Y' || ch == 'y';
    }

    public void process(char operator, int num1, int num2){
         switch (operator) {
            case '+' -> System.out.println("The answer will be " + (num1 + num2));
            case '-' -> System.out.println("The answer will be " + (num1 - num2));
            case '*' -> System.out.println("The answer will be " + (num1 * num2));
            case '/' -> System.out.println("The answer will be " + (num1 / num2));
            case '%' -> System.out.println("The answer will be " + (num1 % num2));
        };
    }

    public int getOperand(int num){
        System.out.println("Please enter the " + num + " operand");
        Scanner sc = new Scanner(System.in);
        return sc.nextInt();
    }

    public char getOperator(){
        System.out.println("Enter your Operator: +, -, *, /, %");
        Scanner sc = new Scanner(System.in);
        char operator = sc.next().charAt(0);
        if(operator == '+' || operator == '-' || operator == '*' || operator == '/' ||  operator == '%'){
            return operator;
        }else{
            return '?';
        }
    }
}