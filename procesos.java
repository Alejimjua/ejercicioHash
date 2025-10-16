package ejercicioHash;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.FileReader;

public class procesos{

    public static String monstrarHash(String ruta){
        String resultadoHash = null;
        ProcessBuilder pb = new ProcessBuilder("CMD" ,"/C","certutil -hashfile \"" + ruta + "\" MD5");

        try{
            Process proceso = pb.start();
            try(BufferedReader reader = new BufferedReader(new InputStreamReader(proceso.getInputStream()))){
                String linea;
                while ((linea = reader.readLine()) != null) {
                    if(linea.length() == 32){
                        resultadoHash = linea;
                }
                }
            }
            int exitCode = proceso.waitFor();
            System.out.println("El proceso termino con código: " + exitCode);


        }catch(Exception e){
            e.printStackTrace();
        }
        System.out.println("El resultado del hash es :" + resultadoHash);
        return resultadoHash;
    }


    public static void guardarHash(String ruta){
        File archivo = new File(ruta);
        String nombreArchivo ="hash_guardado_" + archivo.getName();
        try (FileWriter writer = new FileWriter(nombreArchivo)) {
            writer.write(monstrarHash(ruta));
            System.out.println("Hash guardado con éxito en el fichero TXT: " + nombreArchivo);
    } catch (IOException e) {
            System.err.println("Error al escribir el hash en el fichero '" + nombreArchivo + "': " + e.getMessage());
        }
    }

    public static String lectorHash(String ruta){
        String hash = null;
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))){
            String linea;
            while((linea = br.readLine()) != null){
                System.out.println(linea);
                hash = linea;
            }

        }catch (IOException e){
            System.out.println("Error al leer el archivo" + e.getMessage());
        }

        return hash;
    }


    
    public static void compararHash(String ruta,String ruta2){
        String Hash1 = monstrarHash(ruta);
        String Hash2 = lectorHash(ruta2);

        if(Hash1.equals(Hash2)){
            System.out.println("Coinciden en el Hash");
        }else{
            System.out.println("Son diferentes");
        }

    }
}