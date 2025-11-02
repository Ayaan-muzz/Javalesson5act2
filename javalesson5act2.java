import java.util.Scanner;
public class javalesson5act2 {
    public static void main(String[] args) {
        Scanner maxmin = new Scanner(System.in);
        int number;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        char choice;
        do {
            System.out.println("Enter the Number: ");
            number = maxmin.nextInt();
            if (number > max) {
                max = number;
            }
            if (number > min){
                min = number;
            }
            System.out.print("do you want to continue y/n? ");
            choice = maxmin.next().charAt(0):
        } while (choice == 'y' || choice == 'Y');
        System.out.println("Largest Number:" + max);
        System.out.println("Smallest Number:" + min);
        
    }
    
}
