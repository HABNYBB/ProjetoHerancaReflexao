package br.com.aluno;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class Reflexao {

    public static void listarAtributos(Object obj) {
        Class<?> classe = obj.getClass();
        System.out.println("\n=== ATRIBUTOS de " + classe.getSimpleName() + " ===");

        while (classe != null) {
            for (Field campo : classe.getDeclaredFields()) {
                System.out.println("- " + campo.getName() + " (" + campo.getType().getSimpleName() + ")");
            }
            classe = classe.getSuperclass();
        }
    }

    public static void listarMetodos(Object obj) {
        Class<?> classe = obj.getClass();
        System.out.println("\n=== MÉTODOS de " + classe.getSimpleName() + " ===");

        while (classe != null) {
            for (Method metodo : classe.getDeclaredMethods()) {
                System.out.println("- " + metodo.getName());
            }
            classe = classe.getSuperclass();
        }
    }

    public static void listarConstrutores(Object obj) {
        Class<?> classe = obj.getClass();
        System.out.println("\n=== CONSTRUTORES de " + classe.getSimpleName() + " ===");
        for (Constructor<?> cons : classe.getDeclaredConstructors()) {
            System.out.println("- " + cons);
        }
    }
}
