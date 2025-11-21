import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class client{
    private static final double PREU_NIT = 60;
    private static final int IVA = 16;
    private String aDNI;
    private String aNomCognom;
    private String aNaixament;
    private LocalDateTime aHoraEntrada;
    private String aLocalitat;
    private LocalDateTime aHoraSortida;
    private double aImport;
    private boolean aCobrat;
    private habitacio aHabitacio;
    Scanner sc = new Scanner(System.in);
    

    // Constructor:
    
    public client(String dni, String nomCognom, String naixament, String localitat, habitacio habitacio){
        aDNI = dni;
        aNomCognom = nomCognom;
        aNaixament = naixament;
        aHoraEntrada = LocalDateTime.now();
        aLocalitat = localitat;
        aHabitacio = habitacio;
        aImport = 0;
        aCobrat = false;
    }

    public void mostrarClient(){
        System.out.println("Reserva de: " + aNomCognom + " | " + aDNI + " | " + aNaixament + " | " + aLocalitat);
        System.out.print("Ha entrat el " + aHoraEntrada + " i ha sortit a el ");
        if(aHoraSortida == null){
            System.out.println("----/--/--");
            System.out.println("Esta a l'habitacio:");
            aHabitacio.mostrarHabitacio();
        } 
        else System.out.println(aHoraSortida);
        if(!aCobrat) this.mostrarImport();
        else System.out.println("Ja ha pagat");
        System.out.println("----------------------------------------");
    }

    public boolean esElMateixClient(String dni){
        return aDNI.equals(dni);
    }

    public void afegirImport(servei servei){
        servei.mostrarServei();
        System.out.println("Confirmar el contracte del servei? (S/N)");
        char opcio = sc.next().charAt(0);
        while(opcio != 'S' && opcio != 'N'){
            System.out.println("Error! Has d'entrar una opcio valida");
            opcio = sc.next().charAt(0);
        }
        if(opcio == 'S'){
            System.out.println("Afegit l'import a la reserva de " + aNomCognom);
            System.out.println("---------------------------------------");
            aImport = servei.afegirImport(aImport);
        }
        else{
            System.out.println("Operacio cancelada");
        }
    }

    public void mostrarImport(){
        System.out.println("L'import de " + aNomCognom + " es " + aImport + " euros");
    }

    public double preuFinal(){
        aHoraSortida = LocalDateTime.now();
        long dies = ChronoUnit.DAYS.between(aHoraSortida, aHoraEntrada);
        if(dies <= 0) dies = 1;
        aImport = (aImport + PREU_NIT*(dies)); // Preu sense IVA. Ja hem comptat la primera nit.
        aImport+= (aImport*IVA/100);
        return aImport;
    }

    public void ferPagament(clients factures, clients hotel){
        aCobrat = true;
        aHabitacio.buidar();
        factures.ferFactura(this, hotel, aDNI);
    }

    public void serveisaEscollir(){
        aHabitacio.mostrarServeisDisponibles();
    }

    public void buidarHabitacio(){
        aHabitacio.buidar();
    }
}