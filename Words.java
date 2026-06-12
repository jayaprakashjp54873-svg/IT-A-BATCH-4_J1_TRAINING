import java.util.Scanner;
public class Words {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        
        for (int i = n; i >= 1; i--) {
            for (int j = n; j >= n - i + 1; j--) {
                
                    System.out.print((char)('A' + i - 1)+ " " );
                }
            
            System.out.println();
        }
        }

         
    }
