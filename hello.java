import java.util.Scanner;
class hello {
    public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    int a[][] = new int[3][5];
    System.out.print("The Array Elements Are: ");
       for(int i=0; i<=2; i++)
       {
        for(int j=0; j<=4; j++)
        {
            a[i][j] = scan.nextInt();
        }
       }
    System.out.println();
    }
}
