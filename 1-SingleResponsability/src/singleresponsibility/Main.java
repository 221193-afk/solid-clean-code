package singleresponsibility;

import java.util.List; // <--- No olvides importar esto

public class Main {

    public static void main(String[] args) {
        StudentRepository studentRepository = new StudentRepository();
        
        // 1. Guardamos los estudiantes en una variable primero
        List<Student> students = studentRepository.getAll();

        // 2. IMPRIMIMOS EN PANTALLA (Esto es lo que te falta para verlos)
        System.out.println("--- MOSTRANDO ESTUDIANTES ---");
        for (Student s : students) {
            // Asumo que tu clase Student tiene estos métodos (o similares)
            System.out.println(s.getFullname() + " : " + s.getGrades());
        }
        System.out.println("-----------------------------");

        // 3. Ahora sí, los mandamos a guardar al archivo
        new StudentExport().export(students);
        
        System.out.println("Proceso Completado");
    }
}