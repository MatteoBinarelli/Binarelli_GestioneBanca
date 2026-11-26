package gestionebanca;

public class GestioneBanca{
    public static void main(String args[]){
        System.out.println(" [0] Apertura banca");
        Conto contoComune = new Conto(50);
        Cliente c1 = new Cliente(contoComune);
        Cliente c2 = new Cliente(contoComune);
        c1.start();
        c2.start();
        try{
            Thread.sleep(1500);
        }
        catch(InterruptedException e){
            System.err.println("[0] Errore nello sleep!");
        }
         System.out.println(" [0] Chiusura banca");
    }
}

