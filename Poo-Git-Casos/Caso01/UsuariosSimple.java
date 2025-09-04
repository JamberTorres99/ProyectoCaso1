import java.util.Scanner;

public class UsuariosSimple{
	  public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        try {
	            // Leer nombre
	            System.out.print("Ingrese su nombre: ");
	            String nombre = sc.nextLine();

	            // Leer edad como String y convertir a int
	            System.out.print("Ingrese su edad: ");
	            String edadTexto = sc.nextLine();
	            int edad = Integer.parseInt(edadTexto);

	            // Leer género
	            System.out.print("Ingrese su género: ");
	            String genero = sc.nextLine();

	            // Mostrar los datos
	            System.out.println("\n✅ Datos ingresados:");
	            System.out.println("Nombre: " + nombre);
	            System.out.println("Edad: " + edad + " años");
	            System.out.println("Género: " + genero);

	        } catch (NumberFormatException e) {
	            System.out.println("Error: La edad debe ser un número entero válido.");
	        }

	        sc.close();
	    }
	}