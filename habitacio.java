import java.util.Scanner;
public class habitacio{
    Scanner sc = new Scanner(System.in);
    private int aN_habitacio;
    private int aN_planta;
    private double aPreuNit;
    private boolean aOcupada;
    private serveis aServeisDisponibles;

    public habitacio(int n, int planta, double preu, serveis serveisDisponibles){
        aN_habitacio = n;
        aN_planta = planta;
        aPreuNit = preu;
        aOcupada = false;
        aServeisDisponibles = new serveis(serveisDisponibles);
    }

    public habitacio(){ // Habitacio buida.
        aN_habitacio = 0;
        aN_planta = 0;
        aServeisDisponibles = new serveis();
    }

    public boolean mateixaHabitacio(int numero, int planta){
        return (numero == aN_habitacio && planta == aN_planta);
    }

    public void mostrarHabitacio(){
        System.out.println("Habitacio: " + aN_habitacio + " - " + aN_planta);
        System.out.print("Preu: " + aPreuNit + " | Ocupada: ");
        if(aOcupada) System.out.println("Si");
        else System.out.println("No");
        System.out.println("-------------------------------------------");
        System.out.println("Serveis disponibles:");
        aServeisDisponibles.llistarServeis();
    }

    public void mostrarServeisDisponibles(){
        aServeisDisponibles.llistarServeis();
    }

    public void modificarHabitacio(serveis serveis){
        System.out.println("Vols modificar el preu de l'habitacio o els serveis? (P/S)");
        char opcio = sc.next().charAt(0);
        while(opcio != 'P' && opcio != 'S'){
            System.out.println("Error! Has d'entrar una opcio valida");
            opcio = sc.next().charAt(0);
        }
        if(opcio == 'P'){
            System.out.println("Entra el nou preu:");
            aPreuNit = sc.nextDouble();
            sc.nextLine();
        }
        else{
            System.out.println("Serveis actuals:");
            aServeisDisponibles.llistarServeis();
            System.out.println("Modifica o afegeix mes serveis dels disponibles:");
            sc.nextLine();
            aServeisDisponibles.assignarServei(serveis);
        }
    }

    public boolean noEsMesCara(double preuMaxim){
        return aPreuNit <= preuMaxim;
    }

    public void ocuparHabitacio(){
        aOcupada = true;
    }

    public void buidar(){
        aOcupada = false;
    }

    public boolean habitacioOcupada(){
        return aOcupada;
    }
}