import java.util.Scanner;
import java.util.Stack;

public class Index {
    public static void main(String[] args) {

        Stack<String> stack = new Stack<>();
        

        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== Undo System ===");
        System.out.println("Commands: 'undo' to remove last text, 'exit' to quit.");
        System.out.println("--------------------------------------------------");
        
        while (true) {
            System.out.print("Type: ");
            String input = sc.nextLine();

            //ออกจากโปรแกรม
            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Exiting program...");
                break;
            }

            //คำสั่งundo
            if (input.equalsIgnoreCase("undo")) {
                if (!stack.isEmpty()) {
                    String removed = stack.pop(); // ป้อปข้อมูล
                    System.out.println("System: Removed '" + removed + "'");
                } else {
                    System.out.println("System: Nothing to undo!");
                }
            } 
            // หากไม่มีการใช้คำสั่ง
            else {
                stack.push(input);
            }

            //แสดงข้อความปัจจุบัน
            System.out.print("Current text: ");
            if (stack.isEmpty()) {
                System.out.print("(empty)");
            } else {
                for (String s : stack) {
                    System.out.print(s + " ");
                }
            }
            System.out.println("\n--------------------------------------------------");
        }
        
        sc.close();
    }
}