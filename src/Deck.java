import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Deck {
    private ArrayList<Card> cards;

    // Inicializamos el mazo de 52 cartas
    public Deck(){
        this.cards = new ArrayList<Card>();

        String[] palos = {"Treboles", "Corazones", "Picas", "Diamantes"};
        String[] values = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};

        for (String palo : palos){
            String color;

            //Asignamos los colores
            if (palo.equals("Corazones") || palo.equals("Diamantes") ){
                color = "Rojo";
            }
            else{
                color = "Negro";
            }

            for (String valor : values){
                this.cards.add(new Card(palo, color, valor));
            }
        }


    }

    // metodo para mezclar el mazo
    public void shuffle(){
        Collections.shuffle(this.cards);
        System.out.println("Se mezclo el Deck");
    }

    // metodo para sacar la primera carta
    public void head(){
        if (cards.isEmpty()){
            System.out.println("El deck esta vacio.");
            return;
        }

        Card firstCard = cards.remove(0);
        System.out.println(firstCard);
        System.out.println("Quedan " + cards.size() + "cartas en el deck");

    }

    // metodo para sacar una carta aleatoria
    public void pick(){
        if (cards.isEmpty()){
            System.out.println("El deck esta vacio.");
            return;
        }

        Random random = new Random(); // para generar numeros aleatrios
        int randomIndex = random.nextInt(cards.size());

        Card randomCard = cards.remove(randomIndex);
        System.out.println(randomCard);
        System.out.println("Quedan " + cards.size() + "cartas en el deck");

    }

    // metodo para sacar una mano de 5 cartas
    public void hand(){
        if (cards.size() < 5){
            System.out.println("No hay suficientes cartas en el deck para completar una mano");
        }

        System.out.println("Mano: ");
        for (int i = 0; i < 5; i++){
            System.out.println(cards.remove(0));
        }

        System.out.println("Quedan " + cards.size() + "cartas en el deck");
    }

}
