import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int cnt = 0;
        int i = 1;
        while(i<=n){
            if(i%4==0&&i%100!=0 || i%400==0) cnt++;
            i++;
        }
        System.out.println(cnt);
    }
}