import java.util.Scanner;
public class serveis{
    Scanner sc = new Scanner(System.in);
    private static final int MAX_SERVEIS = 100;
    private servei[] aLlistaServeis = new servei[MAX_SERVEIS];
    private int aN;

    public serveis(){
        aN = 0;
    }

    public serveis(serveis serveis){
        aN = serveis.aN;
        for(int i = 0; i < aN; i++){
            aLlistaServeis[i] = serveis.aLlistaServeis[i];
        }
    }

    public char controlDeOpcions(){
        char opcio = sc.next().charAt(0);
        while(opcio != 'S' && opcio != 'N'){
            System.out.println("Error! has d'entrar una opcio valida (S/N)");
            opcio = sc.next().charAt(0);
        }
        return opcio;
    }

    public int existeixServei(String codi){
        boolean trobat = false;
        int posicio = 0;
        int posicioTrobada = -1;
        while(!trobat && posicio < aN){
            if(aLlistaServeis[posicio].esElMateixServei(codi)){
                trobat = true;
                posicioTrobada = posicio;
            } 
            else posicio++;
        }
        return posicioTrobada;
    }
    
    private void eliminarServei(int posicio){
        for(int i = posicio; i < aN; i++){
            aLlistaServeis[i] = aLlistaServeis[i+1];
        }
        aN--;
    }
    
    public void crearModificarServei(){
        System.out.println("Entra el codi del servei:");
        String codi = sc.nextLine();
        int posicio = existeixServei(codi);
        boolean existeix = (posicio >= 0);
        if(existeix){
            System.out.println("El serveix existeix. El vols modificar? (S/N)");
            char opcio = controlDeOpcions();
            if(opcio == 'S'){
                eliminarServei(posicio);
                crearModificarServei();
            }
        }
        else{
            System.out.println("Entra el nom del servei:");
            String nom = sc.nextLine();
            System.out.println("Entra una descripcio:");
            String descripcio = sc.nextLine();
            System.out.println("Entra el preu del servei:");
            double preu = sc.nextDouble();
            sc.nextLine();
            aLlistaServeis[aN] = new servei(codi, nom, descripcio, preu);
            aN++;
        }
    }
    
    public void llistarServeis(){
        for(int i = 0; i < aN; i++){
            aLlistaServeis[i].mostrarServei();
        }
    }

    public servei serveiDeLaPosicio(int posicio){
        return aLlistaServeis[posicio];
    }
    
    public serveis assignarServei(serveis serveisExistents){
        serveisExistents.llistarServeis();
        System.out.println("Quin d'aquests serveis vols afegir? Introdueix el codi:");
        String codi = sc.nextLine();
        int posicio = existeixServei(codi);
        boolean existeix = (posicio >= 0);
        if(existeix){
            System.out.println("Aquest servei ja existeix a l'habitacio.");
        }
        else{
            posicio = serveisExistents.existeixServei(codi);
            existeix = (posicio >= 0);
            if(existeix){
                serveisExistents.aLlistaServeis[posicio].mostrarServei();
                System.out.println("Vols afegir aquest servei? (S/N)");
                char opcio = controlDeOpcions();
                if(opcio == 'S'){
                    aLlistaServeis[aN] = new servei(serveisExistents.aLlistaServeis[posicio]);
                    aN++;
                    System.out.println("Servei afegit correctament");
                    llistarServeis();
                }
            else{
                System.out.println("Cancel·lant operacio");
            }
            }
            else{
                System.out.println("Aquest servei no existeix.");
                serveisExistents.crearModificarServei();
                assignarServei(serveisExistents);
            }  
        } 
        return this;
    }
}