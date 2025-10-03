public class Main {
    public static void main(String[] args){
        Deck deck = new Deck();

        System.out.println("--- PRUEBA DE SHUFFLE ---");
        //Llamamos al metodo shuffle para mezclar las cartas
        deck.shuffle();

        System.out.println("\n--- PRUEBA DE HEAD ---");
        //Llamamos al metodo head para sacar la primera carta
        deck.head();

        System.out.println("\n--- PRUEBA DE PICK ---");
        //Llamamos al metodo pick para sacar una carta al azar
        deck.pick();

        System.out.println("\n--- PRUEBA DE HAND ---");
        //Llalamos al metodo hand para repartir la mano
        deck.hand();
    }
}
