package org.example;

import org.example.controller.AlumnoController;
import org.example.model.Alumno;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AlumnoController controller = new AlumnoController();
        Alumno alumno = new Alumno("Juan Perez","Acceso a Datos",7.9);
        Alumno alumno2 = new Alumno("Juan Perez","Multimedia",8.9);
        //controller.crearAlumno(alumno);
        //controller.crearAlumno(alumno2);

        String nombreABorrar = "Juan Perez";
        List<Alumno> posiblesAlumnos = controller.buscarPorNombre(nombreABorrar);
        int cantidad=0;
        Scanner scanner = new Scanner(System.in);
        if (posiblesAlumnos.isEmpty()){
            System.out.println("No hay nadie con ese nombre");
        }else if(posiblesAlumnos.size() == 1){
            controller.eliminarAlumnoPorId(posiblesAlumnos.getFirst().getId());
        }else {
            System.out.println("Se han encontrado alumnos con ese nombre: ");
            for(Alumno a: posiblesAlumnos){
                System.out.println("Id: "+a.getId()+"| Asignatura: "+a.getAsignatura()+ "| Nota: "+ a.getNota());
                cantidad++;
            }
            System.out.println("La cantidad de "+nombreABorrar+" es: "+cantidad);
            System.out.println("Si deseas eliminar algun "+nombreABorrar+" de la lista, pon su id, en caso contrario pon 0");
            int opcionElegida = scanner.nextInt();
            if (opcionElegida == 0){
                return;
            }else {
                controller.eliminarAlumnoPorId(opcionElegida);
            }
        }
    }
}