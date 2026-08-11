import java.util.Scanner; // importa la clase Scanner para leer datos del teclado

public class PromedioEstudiante{
    
    public static void main(string[] args) { // Metodo principal donde incia el programa.

// crea el scanner y lo cierra automaticamente al finalizar.
try (scanner teclado= new scanner(System.in)) {

    Declaracion de variables.
    double nota1, nota2, nota3, promedio;

    //Titulo del programa.
    System.out.println(x: "================================");
    System.out.println(x: " PROMEDIO DE UN ESTUDIANTE");
    System.out.println(x: "================================");

    // Entrada de datos 
    System.out.print(s: "ingrese la nota 1: ");
    nota1 = teclado.nextDouble();

    System.out.print(s: "ingrese la nota 2: ");
   nota2 = teclado.nextDouble();
System.out.print(s: "ingrese la nota 3: ");
nota3 = teclado.nextDouble();

// calcula el promedio de las tres notas.
promedio = (nota1 + nota2 + nota3) / 3;

muestra los resultados.
System.out.println(x: "\n======= RESULTADO ========");
System.out.println("nota1: " + nota1);
System.out.println("nota2: " + nota2);
System.out.println("nota3: " + nota3);
System.out.println(x:"---------------------------");
System.out.printf(format: "El promedio del estudiante es: %.2f%n", promedio);
}
}
}