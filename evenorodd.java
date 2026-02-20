import java.util.Scanner;
public class evenorodd {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        switch (num > 0 ? 1 : 0) {

            case 1:
                System.out.println("Number is Positive");

                switch (num % 2) {
                    case 0:
                        System.out.println("It is Even");
                        break;

                    default:
                        System.out.println("It is Odd");
                }
                break;

            default:
                System.out.println("Number is Not Positive");
        }
    }
}