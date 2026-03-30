import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       Calculator calculator = new Calculator();
       boolean running = true;

       System.out.println("======= Simple Calculator =======");

       while (running) {
            
            double num1 = getNumber(scanner, "輸入第一個數字 : ");
            String operator = getOperator(scanner);
            double num2 = getNumber(scanner, "輸入第二個數字 : ");
            
            Result result = calculator.calculate(num1, num2, operator);

            if (result.isValid) {
                System.out.println("結果 : " + result.value);
            } else {
                System.out.println(result.message);
                continue; // 跳過繼續下一輪
            }

            running = askContinue(scanner);
            System.out.println("--------------------------------");
       }

         System.out.println("感謝使用計算器，再見！");
         scanner.close();
   }

   //方法拆分
   //確保輸入為有效數字
   public static double getNumber(Scanner scanner, String message) {
        while (true) { 
            System.out.println(message);
               try {
                   return scanner.nextDouble();
               } catch (InputMismatchException e) {
                   System.out.println("請輸入\"數字\"!");
                    System.out.println("--------------------------------");
                   scanner.next(); // 清除無效輸入
               }
        }
   }
   //確保輸入正確運算符號
   public static String getOperator(Scanner scanner) {
          while (true){
               System.out.println("輸入運算符 (+, -, *, /) : ");
               String op = scanner.next();

               if (op.equals("+") || op.equals("-") || op.equals("*") || op.equals("/")) {
                   return op;
               } else {
                   System.out.println("無效的運算符，請重新輸入!");
                   System.out.println("--------------------------------");
               }
          }
   }
   //詢問是否繼續
   public static boolean askContinue(Scanner scanner) {
          while (true) {
               System.out.println("是否繼續計算? (y/n) : ");
               String input = scanner.next();

               if (input.equalsIgnoreCase("y")){
                    return true;
               } else if (input.equalsIgnoreCase("n")){
                    return false;
               } else {
                    System.out.println("請輸入\"y\"或\"n\"!");
                    System.out.println("--------------------------------");
               }
          }
   }
}
