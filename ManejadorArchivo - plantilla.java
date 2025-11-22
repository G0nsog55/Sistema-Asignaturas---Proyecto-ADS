package com.example.utils;

import com.example.model.Ingrediente;
import com.example.model.Plato;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import java.io.*;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ManejadorArchivo {

    public static ArrayList<Ingrediente> leerArchivoIngredientesCSV(String archivo) throws IOException {
        ArrayList<Ingrediente> ingredientes = new ArrayList<Ingrediente>();
        InputStreamReader input = new InputStreamReader(new FileInputStream(archivo));

        BufferedReader fa = new BufferedReader(input);

        String cad = fa.readLine();
        cad = fa.readLine();

        while(!cad.equalsIgnoreCase("FIN")){

            Scanner s = new Scanner(cad).useDelimiter(",");

            String nombre = (String) s.next();
            int precio = (int) s.nextInt();
            String medidaPorUnidad = (String) s.next();

            Ingrediente i = new Ingrediente(nombre, precio, medidaPorUnidad);

            ingredientes.add(i);
            cad = fa.readLine();
        }
        input.close();

        return ingredientes;
    }

    public static ArrayList<Plato> leerArchivoPlatosCSV(String archivo, ArrayList<Ingrediente> ingredientes) throws IOException {
        ArrayList<Plato> platos = new ArrayList<>();

        InputStreamReader input = new InputStreamReader(new FileInputStream(archivo));

        BufferedReader fa = new BufferedReader(input);

        String cad = fa.readLine();
        cad = fa.readLine();

        //en cada ciclo se crea un plato
        while(!cad.equalsIgnoreCase("FIN")){
            Scanner s = new Scanner(cad).useDelimiter(",");

            //cada plato tiene varios ingredientes, cada uno con distintas cantidades
            ArrayList<Ingrediente> ingAAnadir = new ArrayList<Ingrediente>();
            ArrayList<Integer> cantidades = new ArrayList();

            //lee del archivo el nombre del plato y la cantidad de ingredientes que este tiene
            String nombre = (String) s.next();
            int cantidadIngredientes = (int) s.nextInt();

            //lee cada ingrediente y lo guarda en la lista temporal "ingAAnadir"
            for(int i=0;i<cantidadIngredientes;i++){

                String ingrediente = (String) s.next();
                int cantidadIngrediente = (int) s.nextInt();

                cantidades.add(cantidadIngrediente);

                for(Ingrediente ing: ingredientes){
                    if(ing.getNombre().equals(ingrediente)){
                        ingAAnadir.add(ing);
                    }
                }
            }

            //crea el plato con sus respectivos ingredientes y cantidades
            platos.add(new Plato(nombre, ingAAnadir, cantidades));

            cad = fa.readLine();
        }
        input.close();

        return platos;
    }

    public static void escribirVentasCSV(ArrayList<Plato> platos, String archivo) throws IOException {
        OutputStreamWriter out = new  OutputStreamWriter(new FileOutputStream(archivo));
        out.write("NOMBRE DEL PLATO, CANTIDAD DE UNIDADES VENDIDAS, GANANCIA DEL PLATO\n");

        for(Plato p: platos) {
            out.write(p.getNombre() + ", ");
            out.write(p.getVentas() + ", ");
            out.write(p.calcularGanancia() + "\n");
        }
        out.close();
    }

    public static ArrayList<Ingrediente> leerArchivoIngredientesJSON(String archivo) throws IOException, ParseException {
        ArrayList<Ingrediente> ingredientes = new ArrayList<Ingrediente>();

        //Stream para leer un archivo JSON
        FileReader file = new FileReader(archivo);

        //Parser para los objetos
        JSONParser parser = new JSONParser();

        //Leer el objeto que es un arreglo de objetos
        JSONArray array = (JSONArray) parser.parse(file);

        for(int i=0;i<array.size();i++){
            JSONObject obj = (JSONObject) array.get(i);

            String nombre = (String) obj.get("nombre");
            long precio = (long) obj.get("precio");
            String medidaPorUnidad = (String) obj.get("medidaPorUnidad");

            Ingrediente ingrediente = new Ingrediente(nombre, (int)precio, medidaPorUnidad);

            ingredientes.add(ingrediente);
        }

        return ingredientes;
    }

    public static ArrayList<Plato> leerArchivoPlatosJSON(String archivo, ArrayList<Ingrediente> ingredientes) throws IOException, ParseException{
        ArrayList<Plato> platos = new ArrayList<Plato>();

        //Stream para leer un archivo JSON
        FileReader file = new FileReader(archivo);

        //Parser para los objetos
        JSONParser parser = new JSONParser();

        //Leer el objeto que es un arreglo de objetos
        JSONArray array = (JSONArray) parser.parse(file);

        for(int i=0;i<array.size();i++){
            JSONObject obj = (JSONObject) array.get(i);

            //cada plato tiene varios ingredientes, cada uno con distintas cantidades
            ArrayList<Ingrediente> ingAAnadir = new ArrayList<>();
            ArrayList<Integer> canAAnadir = new ArrayList();

            String nombrePlato = (String) obj.get("nombre");
            JSONArray ingredientes1 = (JSONArray) obj.get("ingredientes");

            for(int j=0;j<ingredientes1.size();j++){
                String nombreIng = (String) ingredientes1.get(j);

                for(Ingrediente ig : ingredientes){
                    if(ig.getNombre().equals(nombreIng)){
                        ingAAnadir.add(ig);
                    }
                }
            }

            JSONArray cantidades = (JSONArray) obj.get("cantidades");

            for(int j=0;j<cantidades.size();j++){
                long cantidadIngrediente = (long) cantidades.get(j);
                canAAnadir.add((int) cantidadIngrediente);
            }

            Plato plato = new Plato(nombrePlato, ingAAnadir, canAAnadir);
            platos.add(plato);
        }

        return platos;
    }

    public static void escribirVentasJSON(ArrayList<Plato> platos, String archivo) throws IOException{
        OutputStreamWriter out = new  OutputStreamWriter(new FileOutputStream(archivo));
        int ventasTotales = 0;
        int gananciasTotales = 0;
        int contador = 0;

        out.write("{\n");
        out.write("\t\"informacion financiera por plato\": [\n");
        for(Plato p: platos) {
            contador++;
            if(contador == (platos.size()-1)) {
                out.write("\t\t{\n\t\t\t");
                out.write("\"nombre\": \"" + p.getNombre() + "\",\n\t\t\t");
                out.write("\"ventas\": " + p.getVentas() + ",\n\t\t\t");
                out.write("\"ganancia\": " + p.calcularGanancia());
                out.write("\n\t\t}\n");
                break;
            }
            out.write("\t\t{\n\t\t\t");
            out.write("\"nombre\": \"" + p.getNombre() + "\",\n\t\t\t");
            out.write("\"ventas\": " + p.getVentas() + ",\n\t\t\t");
            out.write("\"ganancia\": " + p.calcularGanancia());
            out.write("\n\t\t},\n");
            ventasTotales += p.getVentas();
            gananciasTotales += p.calcularGanancia();
        }
        out.write("\t],\n\t");
        out.write("\"ventas totales\": " + ventasTotales + ",");
        out.write("\n\t\"ganancias totales\": " + gananciasTotales);
        out.write("\n}");

        out.close();
    }
}