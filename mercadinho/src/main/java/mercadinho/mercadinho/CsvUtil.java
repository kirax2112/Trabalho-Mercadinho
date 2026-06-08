package mercadinho.mercadinho;

import java.io.*;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class CsvUtil {

    // ==========================================
    // SALVAR ARRAY DE OBJETOS (Clientes/Produtos)
    // ==========================================
    public static void salvar(Object[] objetos, String nomeArquivo) {
        if (objetos == null) return;

        try (FileWriter writer = new FileWriter(nomeArquivo)) {

            // Si la lista está vacía, vaciamos el archivo para que no quede basura
            if (objetos.length == 0) {
                writer.write(""); 
                return;
            }

            Class<?> clazz = objetos[0].getClass();
            Field[] fields = clazz.getDeclaredFields();

            // 1. Escribir el Encabezado (Nombres de las variables)
            for (int i = 0; i < fields.length; i++) {
                writer.append(fields[i].getName());
                if (i < fields.length - 1)
                    writer.append(";");
            }
            writer.append("\n");

            // 2. Escribir los Datos de cada objeto
            for (Object obj : objetos) {
                for (int i = 0; i < fields.length; i++) {
                    fields[i].setAccessible(true);
                    Object valor = fields[i].get(obj);
                    
                    // Si el valor es null, guardamos un texto vacío para no romper el CSV
                    writer.append(valor != null ? String.valueOf(valor) : "");
                    
                    if (i < fields.length - 1)
                        writer.append(";");
                }
                writer.append("\n");
            }

        } catch (Exception e) {
            System.out.println("Error al guardar el archivo: " + nomeArquivo);
            e.printStackTrace();
        }
    }

    // ==========================================
    // LER CSV E RETORNAR ARRAY (Universal)
    // ==========================================
    @SuppressWarnings("unchecked")
    public static <T> T[] ler(String nomeArquivo, Class<T> entity) {
        List<T> lista = new ArrayList<>();

        // Verificación de seguridad: si el archivo no existe, retorna array vacío
        File archivo = new File(nomeArquivo);
        if (!archivo.exists() || archivo.length() == 0) {
            return (T[]) Array.newInstance(entity, 0);
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(nomeArquivo))) {

            String header = reader.readLine();
            // Si el encabezado está vacío, cancelamos limpiamente
            if (header == null || header.trim().isEmpty()) {
                return (T[]) Array.newInstance(entity, 0);
            }

            String[] nomesCampos = header.split(";");

            String linha;
            while ((linha = reader.readLine()) != null) {
                // Saltamos líneas en blanco accidentales
                if (linha.trim().isEmpty()) continue;

                // El "-1" mantiene las columnas vacías al final si falta algún dato
                String[] valores = linha.split(";", -1); 
                T obj = entity.getDeclaredConstructor().newInstance();

                for (int i = 0; i < nomesCampos.length; i++) {
                    // Protección por si la línea del CSV viene mocha (incompleta)
                    if (i >= valores.length) break; 

                    try {
                        Field field = entity.getDeclaredField(nomesCampos[i].trim());
                        field.setAccessible(true);

                        Class<?> tipo = field.getType();
                        String valor = valores[i] != null ? valores[i].trim() : "";

                        // Si el valor está vacío en el CSV, dejamos el valor por defecto de Java
                        if (valor.isEmpty()) {
                            continue; 
                        }

                        // Conversión automática de tipos de datos comunes
                        if (tipo == int.class || tipo == Integer.class) {
                            field.set(obj, Integer.parseInt(valor));
                        } else if (tipo == double.class || tipo == Double.class) {
                            field.set(obj, Double.parseDouble(valor));
                        } else if (tipo == boolean.class || tipo == Boolean.class) {
                            field.set(obj, Boolean.parseBoolean(valor));
                        } else if (tipo == long.class || tipo == Long.class) {
                            field.set(obj, Long.parseLong(valor));
                        } else {
                            field.set(obj, valor); // Para hilos de texto (Strings)
                        }
                    } catch (NoSuchFieldException e) {
                        // Si el CSV tiene una columna que ya no existe en la clase, la ignora y no rompe el programa
                        System.out.println("Aviso: El campo '" + nomesCampos[i] + "' no existe en la clase " + entity.getSimpleName());
                    }
                }

                lista.add(obj);
            }

        } catch (Exception e) {
            System.out.println("Error al leer el archivo: " + nomeArquivo);
            e.printStackTrace();
        }

        // Convertir la lista dinámica de Java a un Array clásico del tipo correcto
        T[] array = (T[]) Array.newInstance(entity, lista.size());
        return lista.toArray(array);
    }
}