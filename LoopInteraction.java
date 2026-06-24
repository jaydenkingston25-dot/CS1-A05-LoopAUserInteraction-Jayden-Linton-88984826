import java.util.Scanner;

public class LoopInteraction {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
     System.out.print("n: ");
        int n = input.nextInt();
        System.out.print("Name: ");
        String name = input.next();
        
        // --- FOR LOOP ---
        System.out.print("\nfor: ");
        for (int i = 0; i < n; i++) {
            if (i == n - 1) {
                System.out.print(name);
            } else {
                System.out.print(name + ", ");
            }
        }
        
        
        // --- WHILE LOOP ---
        System.out.println();
        System.out.print("while: ");
        int i = 0;
        while (i < n) {
            if (i == n - 1) {
                System.out.print(name);
            } else {
                System.out.print(name + ", ");
            }
            i++;
        }
        
        
        
        // --- DO-WHILE LOOP ---
        System.out.println();
        System.out.print("do while: ");
        i = 0;
        do {
            if (i == n - 1) {
                System.out.print(name);
            } else {
                System.out.print(name + ", ");
            }
            i++;
        } while (i < n);
        
        
        
        System.out.println();
        input.close();
    }
}
