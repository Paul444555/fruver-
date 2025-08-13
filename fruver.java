// ANALISIS
/* Descripcion: tienda de frutas donde las manzanas cuestan $1000 y los bananos cuestan $800
Calcular subtotal de producto, total de la compra con los subtotales, descuento del 10% y el total final.
 Entradas: 2, numero de bananos y manzanas que el usuario ingrese
* Salidas: 4, total de subproducto, total de la compra con los subtotales, descuento del 10% y el total final.
* Ejemplo: 
*/
import java.util.Scanner;

public class fruver {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in); 

        final double precio_manzana = 1000;
        final double precio_banano= 800; 

        double cantmanzanas, cantbananos; 

        System.out.println("ingrese numero de manzanas: ");
         cantmanzanas = entrada.nextDouble(); 
        entrada.nextLine();

        System.out.println("ingrese numero de bananos: ");
         cantbananos = entrada.nextDouble(); 
        entrada.nextLine();
        double subtotal_manzanas, subtotal_bananos;

         subtotal_manzanas = cantmanzanas * precio_manzana;
         subtotal_bananos = cantbananos * precio_banano;

         double total_compra;
         total_compra = subtotal_manzanas + subtotal_bananos;
         double descuento;

         descuento = total_compra * 0.10;

         double total_final;
         total_final = total_compra - descuento;

         System.out.println("El total de manzanas es:" + cantmanzanas);
         System.out.println("El total de bananos es:" + cantbananos );
         System.out.println("El precio de total de bananos y manzanas es:" + total_compra );
         System.out.println("El precio con descuento aplicado es:" + total_final );

         

        
   
    

    
         }
         
        

      





        


    }




    

