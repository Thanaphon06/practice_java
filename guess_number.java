import java.util.Random;
import java.util.Scanner;
public class guess_number {

    public static void main(String[] args) {
        
        int[] number = { 21, 22, 23, 24, 25 };
        int[] guess = new int[number.length];

        String[] textAns = new String[number.length];
        boolean[] ans_bool = new boolean[number.length];

        boolean is_corrected = false;

        int couter = 0;

        System.out.print("we have number : ");
        for (int show_number : number) {
            System.out.print(show_number + " ");
        }
        
        System.out.println();

        Random random = new Random();
        for (int i = number.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int temp = number[i];
            number[i] = number[j];
            number[j] = temp;
        }

        Scanner scanner = new Scanner(System.in);

        while (!is_corrected) {
            for (int s = 0; s < number.length; s++) {
                System.out.print("Guess number of " + (s + 1) + " position :");
                guess[s] = scanner.nextInt();
            }

            for (int a = 0; a < number.length; a++) {

                if (number[a] == guess[a]) {
                    textAns[a] = "Toutommm";
                    ans_bool[a] = true;
                } else {
                    textAns[a] = "Pid najaaa";
                }

                System.out.println("Position " + (a + 1) + " is " + textAns[a] +"  " +guess[a]);

            }
            
            boolean all_corect = true;
            for (boolean allAns : ans_bool) {
                if (!allAns) {
                    all_corect = false;
                    break;
                }
            }
            
            if (all_corect) {
                System.out.println("You win");
                System.out.println("You have guessed " + couter + " tries.");
                System.out.print("Answer is : ");
                for (int num_asw : number) {
                    System.out.print(num_asw +" ");
                }
                is_corrected = true;
            } else {
                System.out.println("try again!");
                couter++;
            }

        }
        

        

    }
}