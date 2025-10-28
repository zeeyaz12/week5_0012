import java. util.Scanner;
 
public class LuasKeliling{ 
 public static void main ( String args []){

  Scanner sc = new Scanner (System.in );

  System.out.print("masukkan alas:");
  int alas = sc.nextInt();

  System.out.print("masukkan tinggi:");
  int tinggi = sc.nextInt(); 



  double luas = 0.5 * alas * tinggi;
  
  double keliling = alas + tinggi + luas;

  System.out.println("Luas: " + luas + "\n" + "keliling: " + keliling);

  sc.close();`
 }

}

  

  