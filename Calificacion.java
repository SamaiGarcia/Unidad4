import java.util.Scanner;

class Calificacion {

    public String obtenerCalificacion(double valor) {
if (valor >=0  && valor <=4) {
    return "Insuficiente";
    
}
else if( valor == 5 ) {
    return "Aprobado";

}

else if ( valor == 6 ){
    return "Bien";
}
else if (valor >=7 && valor <=8) {
    return "Notable";
    
}
    else if (valor >=9 && valor <=10){
        return "Sobresaliente";
    }
else {
        return "Nota inválida";
    }
}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calificacion programa = new Calificacion();
           System.out.print("Introduce nota ");
            double nota = sc.nextDouble();
             String calificacion = programa.obtenerCalificacion(nota);
        // Mostrar calificacion
        System.out.println("calificacion: " + calificacion);
    }
        // Pedir nota por pantalla
    
       
   
    }

