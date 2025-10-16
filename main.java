package ejercicioHash;


import java.util.Scanner;

public class main {
    
    public static void main(String[] args)
     {
        String ruta = "C:\\Users\\AlexisJimenez-Piedra\\Desktop\\odoocosas.txt";
        String ruta2 = "D:\\psp\\hash_guardado_odoocosas.txt";
        Scanner sc = new Scanner(System.in);
        System.out.println("Elige una opción:\n1. Mostrar Hash\n2. Guardar Hash\n3. Comparar Hash");
        int opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                procesos.monstrarHash(ruta);
                break;
            case 2:
                procesos.guardarHash(ruta);
                break;
            case 3:
                procesos.compararHash(ruta, ruta2);
                break;
            default:
                System.out.println("Opción inválida");
                break;
        }
        sc.close();
    }
}
