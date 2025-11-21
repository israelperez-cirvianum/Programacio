import java.util.Scanner;
public class clients{
    Scanner sc = new Scanner(System.in);
    private static final int CAPACITAT = 4000;
    private static final int MAX_FACTURES = 10000;
    client[] clients;
    int aN;

    // Constructors:

    public clients(){
        clients = new client[CAPACITAT];
        aN = 0;
    }

    public clients(String factura){
        clients = new client[MAX_FACTURES];
        aN = 0;
    }

    // Consultors:

    public boolean existeixClient(String dni, int posicio){
        boolean trobat = false;
        posicio = 0;
        while(!trobat && posicio < aN){
            if(clients[posicio].esElMateixClient(dni)) trobat = true;
            posicio++;
        } 
        return trobat;
    }

    public void consultarImport(){
        System.out.println("Entra el DNI");
        int posicio = 0;
        String dni = sc.nextLine();
        if(this.existeixClient(dni, posicio)){
            clients[posicio].mostrarImport();
        }
    }

    private char controlDeOpcions(){
        char opcio = sc.next().charAt(0);
        while(opcio != 'S' && opcio != 'N'){
            System.out.println("Error! has d'entrar una opcio valida (S/N)");
            opcio = sc.next().charAt(0);
        }
        return opcio;
    }

    public void mostrarClients(){
        if(aN > 0){
            for(int i = 0; i < aN; i++){
                System.out.println("i: " + i);
                clients[i].mostrarClient();
            }
        }
        else{
            System.out.println("Error! No hi ha clients actualment dins l'hotel");
        }
    }

    // Modificadors: 
    
    public void modificarElClient(habitacions habitacions, serveis serveis){
        System.out.println("Entra el DNI del client que vols modificar:");
        String dni = sc.nextLine();
        int posicio = 0;
        if(this.existeixClient(dni, posicio)){
            clients[posicio].mostrarClient();
            System.out.println("Segur que vols modificar les dades del client? (S/N)");
            char opcio = controlDeOpcions();
            if(opcio == 'S'){
                esborrarClient(posicio);
                sc.nextLine();
                afegirClient(habitacions, serveis);
            }
        }
        else{
            System.out.println("Client no trobat.");
        }
    }
    
    public void afegirClient(habitacions habitacions, serveis serveis){
        if(habitacions.habitacionsValides()){
            System.out.println("Entra el DNI");
            String dni;
            dni = sc.nextLine();
            if(!this.existeixClient(dni, 0)){
                System.out.println("Entra el nom i cognom");
                String nomCognom;
                nomCognom = sc.nextLine();
                System.out.println("Entra la data de naixement");
                String data;
                data = sc.nextLine();
                System.out.println("Entra la localitat");
                String localitat;
                localitat = sc.nextLine();
                client nouClient = new client(dni, nomCognom, data, localitat, habitacions.assignarHabitacio());
                this.clients[aN] = nouClient;
                aN++;
            }
            else System.out.println("Aquest client ja existeix!");
        }
        else{
            System.out.println("Ara mateix no hi ha habitacions lliures, intenta-ho mes tard");
        }
        
    }

    private void esborrarClient(int posicio){
        clients[posicio].buidarHabitacio();
        for(int i = posicio; i < aN; i++){ // Esborrem el client de l'hotel.
            clients[i] = clients[i+1];
        }
        aN--;
    }

    public void ferFactura(client client, clients hotel, String dni){
        if(aN < MAX_FACTURES){
            clients[aN] = client;
            aN++;
        }
        int posicio = 0;
        existeixClient(dni, posicio);
        hotel.esborrarClient(posicio);
    }

    public void serveiPerAlClient(serveis serveis){
        System.out.println("Entra el DNI del client:");
        String dni = sc.nextLine();
        int posicio = 0;
        if(existeixClient(dni, posicio)){
            System.out.println("Quin servei vols afegir?");
            clients[posicio].serveisaEscollir();
            String codi = sc.nextLine();
            int posicioServei = serveis.existeixServei(codi);
            boolean valid = posicio >= 0;
            while(!valid){
                System.out.println("No s'ha trobat el servei. Torna a intentar-ho.");
                codi = sc.nextLine();
                posicioServei = serveis.existeixServei(codi);
                valid = posicioServei >= 0;
            }
            clients[posicio].afegirImport(serveis.serveiDeLaPosicio(posicioServei));
        }
    }
    
    public void checkout(clients factures){
        System.out.println("Entra el DNI");
        int posicio = 0;
        String dni = sc.nextLine();
        if(this.existeixClient(dni, posicio)){
            System.out.println("El preu a pagar es de: " + clients[posicio].preuFinal() + " euros");
            System.out.println("Pagar i fer el checkout? (S/N)");
            char opcio = controlDeOpcions();
            if(opcio == 'S'){
                clients[posicio].ferPagament(factures, this);
            }
            sc.nextLine();
        }
        else System.out.println("Error! Aquest client no existeix!");
    }
}