import java.util.Scanner;
public class habitacions{
    private static final int CAPACITAT = 4000;
    Scanner sc = new Scanner(System.in);
    private habitacio aHabitacions[] = new habitacio[CAPACITAT];
    private int aN;

    public habitacions(){
        aN = 0;
    }

    private boolean llistaBuida(){
        return aN == 0;
    }

    public char controlDeOpcions(){
        char opcio = sc.next().charAt(0);
        while(opcio != 'S' && opcio != 'N'){
            System.out.println("Error! has d'entrar una opcio valida (S/N)");
            opcio = sc.next().charAt(0);
        }
        return opcio;
    }

    public void llistarHabitacions(int formaLlistar){
        if(!this.llistaBuida()){
            for(int i = 0; i < aN; i++){
                if(formaLlistar == 0){ // Mostrarem totes les habitacions
                    aHabitacions[i].mostrarHabitacio();
                }
                else if(formaLlistar < 0){ // Mostrarem les habitacions ocupades
                    if(aHabitacions[i].habitacioOcupada()) aHabitacions[i].mostrarHabitacio();
                }
                else{ // Mostrarem les habitacions lliures
                    if(!aHabitacions[i].habitacioOcupada()) aHabitacions[i].mostrarHabitacio();
                }
            }
        }
        else System.out.println("No hi ha habitacions en la llista");
    }

    public int existeixHabitacio(int numero, int planta){
        boolean trobat = false;
        int contador = 0;
        int trobatPosicio = -1;
        while(!trobat && contador < aN){
            if(aHabitacions[contador].mateixaHabitacio(numero, planta)){
                trobat = true;
                trobatPosicio = contador;
            }
            else{
                contador++;
            }
        }
        return trobatPosicio;
    }

    public boolean habitacionsValides(){
        boolean valida = false;
        int contador = 0;
        if(aN > 0){
            while(!valida && contador < aN){
                if(!aHabitacions[contador].habitacioOcupada()){
                    valida = true;
                }
                else{
                    contador++;
                }
            } 
        }
        
        return valida;
    }
    
    public habitacio assignarHabitacio(){
        llistarHabitacions(1);
        System.out.println("Escull l'habitacio");
        System.out.println("Quin es el preu maxim per l'habitacio?");
        double preuMaxim = sc.nextDouble();
        for(int i = 0; i < aN; i++){
            if(aHabitacions[i].noEsMesCara(preuMaxim) && !aHabitacions[i].habitacioOcupada()) aHabitacions[i].mostrarHabitacio();
        }
        System.out.println("Entra el numero i la planta de l'habitacio desitjada:");
        int numero = sc.nextInt();
        int planta = sc.nextInt();
        boolean trobat = false;
        int posicio = 0;
        while(!trobat && posicio < aN){
            if(aHabitacions[posicio].mateixaHabitacio(numero, planta)) trobat = true;
            else posicio++;
        }
        if(trobat){
            aHabitacions[posicio].ocuparHabitacio();
        } 
        else{
            System.out.println("Hi ha hagut un error a l'hora d'assignar l'habitacio. Torna a intentar-ho");
            assignarHabitacio(); 
        }
        return aHabitacions[posicio];
    }
    
    public habitacio crearModificarHabitacio(int posicio, serveis serveis){
        System.out.println("Insereix el numero i planta de l'habitacio:");
        int numero = sc.nextInt();
        int planta = sc.nextInt();
        posicio = existeixHabitacio(numero, planta);
        boolean existeix = posicio >= 0;
        if(existeix){ // Si existeix, la modificarem
            System.out.println("Aquesta habitacio existeix: ");
            aHabitacions[posicio].mostrarHabitacio();
            System.out.println("Modificar habitacio? (S/N)");
            char opcio = controlDeOpcions();
            if(opcio == 'S') aHabitacions[posicio].modificarHabitacio(serveis);
        }
        else{
            double preu;
            posicio = aN;
            System.out.println("Insereix el preu per nit de l'habitacio:");
            preu = sc.nextDouble();
            System.out.println("Insereix els serveis disponibles per aquesta habitacio:");
            serveis serveisHabitacio = new serveis().assignarServei(serveis);
            aHabitacions[posicio] = new habitacio(numero, planta, preu, serveisHabitacio);
            aN++;
        }
        return aHabitacions[posicio];
    }
}