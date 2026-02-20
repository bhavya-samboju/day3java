
// public class day3 {
//     public static void main(String[] args) {
//         int a = 10;
//         int b = -5;

//         if (a > b) {
//             System.out.println("a is greater than b");
//         } else if (a == b) {
//             System.out.println("a is equals to b");
//         } else {
// //             System.out.println("a is less than b");
// //         }
// //     }
// // }
import java.util.Scanner;

// public class day3 {
//     public static void main(String[] args) {

//         Scanner scanner = new Scanner(System.in);

//         char ch = scanner.next().charAt(0);

//         if (ch >= 'a' && ch <= 'z') {
//             System.out.println("lower case");
//         } else {
//             System.out.println("Not a Lower case");
//         }
//     }
// }
public class day3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int marks = sc.nextInt();

        if(marks>90)
        {
            System.out.println("gradeA");

        }
        else if(marks>=80)
        {
            System.out.println("gradeB");
        }
        else 
        {
            System.out.println("gradeC");
        }
    }
}



