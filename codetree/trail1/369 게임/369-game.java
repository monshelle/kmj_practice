import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i = 1;
        
        while(i<=n){
            String s = Integer.toString(i);
            String[]or = s.split("");
            if(i%3==0) System.out.print(0+" ");

            else {
                for(int j=0;j<or.length;j++){
                    if (or[j].equals("3") || or[j].equals("6") || or[j].equals("9")) {
                        System.out.print(0 + " ");
                        break;
                    }
                    else if (j == or.length - 1) {
                        System.out.print(i + " ");
                    }
                }
            }

            i++;
        }

    }
}