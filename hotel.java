import java.util.Scanner;
public class hotel{
    static Scanner sc = new Scanner(System.in);

    public static void mostrarMenu(){
        System.out.println("MENU:");
        System.out.println("------------------------");
        System.out.println("1. Menu de client");
        System.out.println("2. Llistar clients");
        System.out.println("3. Modificar les dades d'un client");
        System.out.println("4. Llistar habitacions");
        System.out.println("5. Nova / Modificar habitacio");
        System.out.println("6. Llistar serveis");
        System.out.println("7. Nou / Modificar servei");
        System.out.println("8. Llistar factures");
        System.out.println("9. Sortir del sistema");
    }

    public static void subMenu(clients hotel, clients factures, serveis serveis, habitacions habitacions){
        System.out.println("SUBMENU DE CLIENTS:");
        System.out.println("------------------------");
        System.out.println("1. Checkin");
        System.out.println("2. Afegir servei");
        System.out.println("3. Consultar import");
        System.out.println("4. Checkout");
        System.out.println("5. Enrere");
        int opcio;
        opcio = sc.nextInt();
        while(opcio > 5 && opcio <= 0){
            System.out.println("Error! Has de entrar una opcio valida");
            opcio = sc.nextInt();
        }
        if(opcio == 1) hotel.afegirClient(habitacions, serveis);
        else if(opcio == 2) hotel.serveiPerAlClient(serveis);
        else if(opcio == 3) hotel.consultarImport();
        else if(opcio == 4) hotel.checkout(factures);
        else{
            System.out.println("Tornant al menu principal");
        }
    }
    
    public static boolean menu(clients hotel, clients factures, serveis serveis, habitacions habitacions){
        boolean sortir = false;
        mostrarMenu();
        int opcio = sc.nextInt();
        while(opcio > 9 && opcio <= 0){
            System.out.println("Error! Has de entrar una opcio valida");
            opcio = sc.nextInt();
        }
        if(opcio == 1) subMenu(hotel, factures, serveis, habitacions);
        else if(opcio == 2) hotel.mostrarClients();
        else if(opcio == 3) hotel.modificarElClient(habitacions, serveis);
        else if(opcio == 4) habitacions.llistarHabitacions(0);
        else if(opcio == 5) habitacions.crearModificarHabitacio(0, serveis);
        else if(opcio == 6) serveis.llistarServeis();
        else if(opcio == 7) serveis.crearModificarServei();
        else if(opcio == 8) factures.mostrarClients();
        else{
            sortir = true;
            System.out.println("Sortint del programa. Un plaer!");
        } 
        return sortir;
    }
    public static void main(String[] args) {
        boolean acabat = false;
        clients hotel = new clients();
        clients factures = new clients("factura");
        serveis serveis = new serveis();
        habitacions habitacions = new habitacions();
        while(!acabat){
            acabat = menu(hotel, factures, serveis, habitacions);
        }
    }
}