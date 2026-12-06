import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int cls=0;
        int hall=0;
        int toilet=0;
        int i = 1;
        while(i<=n){
            if(i%12==0) toilet++;
            else if(i%3==0) hall++;
            else if(i%2==0) cls++;
            i++;
        }
        System.out.println(cls+" "+hall+" "+toilet);
    }
}