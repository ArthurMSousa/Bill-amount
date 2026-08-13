import java.util.Scanner;
public class billAmount {
  
    public static void main(String[] args) {
      
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a quantidade de minutos utilizada:");
      
        int m;
        m = sc.nextInt();
      
        double c = 50.0;
        if (m > 100) {
            c = c + (m - 100) * 2.0;
        }
  
        System.out.printf("Valor da conta = R$ %.2f%n", c);
        
        sc.close();
  }
}