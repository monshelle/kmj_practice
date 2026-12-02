import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        char a = sc.next().charAt(0);
        int aTemp = sc.nextInt();
        char b = sc.next().charAt(0);
        int bTemp = sc.nextInt();
        char c = sc.next().charAt(0);
        int cTemp = sc.nextInt();
        if(a=='Y'&&aTemp>=37){
            if(b=='Y'&&bTemp>=37) System.out.println("E");
            else if(c=='Y'&&cTemp>=37) System.out.println("E");
            else System.out.println("N");
        }
        else if(b=='Y' && bTemp>=37 && c=='Y' && cTemp >=37){
            System.out.println("E");
        }
        else System.out.println("N");
    }
}