package task;
// Public es de acceso global de la aplicacion
// Class es la palabra reservada para indicar que es el contenedor de codigo
// Tasks es el nombre de la clase.

import java.util.Scanner;

public class Task {

        // private es que solo es posible dentro del contenedor o
        // la clase


        // La palabra reservada "String" establece el tipo de dato
        // name seria el nbombre del dato.
        // Para finalizar el codigo de una linea, debe ir ";"

        private String name;
        private String description;
        private Boolean status;

    // Esto es el constructor, esto siempre se llama igual que la clase.
    // Sirve para hacer uso de la clase.
    public Task (){}

    public void AgeValidate(){
         Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa tu nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Ingresa tu edad: ");
        int age = sc.nextInt();
        
        if (age >=18 && age <=110) {
            System.out.println("Bienvenido " + nombre + ", Puedes ingresar. :)");
        } else {
            System.out.println("Hola " + nombre + ", Acceso denegado, eres menor de edad. :o");
        }
    }

    public void init(){
         Scanner sc = new Scanner(System.in);

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Edad:" );
        int edad = sc.nextInt();

        System.out.println("Hola " + nombre + ", tienes " + edad + " años." );
    }

    public void TruFal(){
         int x = 8, y = 4, z = 2;
        boolean r = (x / z) + y > z * y && x != y;
        
        System.out.println(r);      //1. x / z = 8 / 2 = 4
                                            //2. 4 + y = 4 + 4 = 8
                                            //3. z * y = 2 * 4 = 8
                                            //4. 8 > 8 = false
                                            //5. x != y = 8 != 4 = true
                                            //6. false && true = false
   
   
        int a = 5, b = 10, c = 2; // int es un tipo de dato primitivo
        boolean resultado = ( a + c * b) > (b % a) && (b / c) == 5;

        System.out.println(resultado); // esto es para ejecutar lo anterior
    }

    public void Ifelse(){
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese su edad: ");
        int edad = sc.nextInt();
        sc.nextLine();

        System.out.print("Ingrese su nacionalidad: ");
        String nacionalidad = sc.nextLine();

        if (edad >= 18 && nacionalidad.equalsIgnoreCase("colombiana")) {
            System.out.println("Puede votar en Colombia");
        }

        else if (edad >= 18 && !nacionalidad.equalsIgnoreCase("colombiana")) {
            System.out.println("Puede votar en su país");
        }

        else if (edad < 18) {
            System.out.println("No puede votar aún");
        }
        sc.close();
        
    }

}
