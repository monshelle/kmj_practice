import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int cnt = 0;
        while(true){
            int n = sc.nextInt();
            
            if(n/10==2) {
                sum+=n;
                cnt++;
            }
            else {
                System.out.printf("%.2f", (double)sum/cnt);
                break;
            }
        }
    }
}