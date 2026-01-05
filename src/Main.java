import java.util.Scanner;
// Nana Kofi Owusu-Ampadu, 10/06/2025, this code prints the multiplication table
public class Main{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // TODO add your code here
        System.out.print("Enter th size of the multiplication table: ");
        int size = input.nextInt();

        for (int i = 1; i <= size; i++){
            for  (int j = 1; j <= size; j++){
                int product = i * j;
                System.out.print( i + " * " + j + " = " + product + "  ");
            }
            System.out.println();
        }
    }
}
