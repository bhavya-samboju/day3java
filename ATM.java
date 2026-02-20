import java.util.Scanner;

class ATM {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int balance = sc.nextInt();
        int amount = sc.nextInt();

        if(amount % 100 == 0) {
            if(amount <= balance) {
                System.out.println(balance - amount);
            } else {
                System.out.println("Not enough balance");
            }
        } else {
            System.out.println("Invalid amount");
        }
    }
} 