import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i = 1;
        while(n>=1){
            if(n/i<=1)break;
            n/=i;
            i++;
        }
        System.out.println(i);
    }
}