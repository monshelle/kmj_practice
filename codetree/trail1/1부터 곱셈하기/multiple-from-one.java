import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i = 1;
        int a = 1;
        while(i<=10){
            a*=i;
            if(a>=n) break;
            i++;
        }
        System.out.println(i);
    }
}