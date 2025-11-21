public class servei{
    private String aCodi;
    private String aNom;
    private String aDesc;
    private double aImport;

    public servei(String codi, String nom, String descripcio, double cost){
        aCodi = codi;
        aNom = nom;
        aDesc = descripcio;
        aImport = cost;
    }

    public servei(servei aux){
        aCodi = aux.aCodi;
        aNom = aux.aNom;
        aDesc = aux.aDesc;
        aImport = aux.aImport;
    }

    public servei(){ // Servei nul
        aCodi = "Codi Nul";
    }

    public void mostrarServei(){
        System.out.println("SERVEI: " + aNom + " | " + aCodi);
        System.out.println(aDesc);
        System.out.println("Preu: " + aImport);
        System.out.println("------------------------------------------");
    }

    public boolean esElMateixServei(String codi){
        return aCodi.equals(codi);
    }

    public double afegirImport(double acumulat){
        acumulat+= aImport;
        return acumulat;
    }
}