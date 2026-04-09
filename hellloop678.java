import java.util.Scanner;
import java.util.Random;


public class hellloop678 {
    
    public static int cardpick1, cardpick2, cardpick3, cardpick4;
    public static Card[] deck = new Card[52];

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] suits = { "Hearth", "Diamonds", "Clubs", "Spades" };
        int[] ranks = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13 };
        int i = 0;

        

        for (String suit : suits) {
            for (int rank : ranks) {
                deck[i++] = new Card(suit, rank);
            }
        }

        do {
            cardpick1 = random.nextInt(52);
            cardpick2 = random.nextInt(52);
            cardpick3 = random.nextInt(52);
            cardpick4 = random.nextInt(52);
        } while (cardpick1 == cardpick2 || cardpick1 == cardpick3 || cardpick1 == cardpick4 ||
                cardpick2 == cardpick3 || cardpick2 == cardpick4 ||
                cardpick3 == cardpick4);

        String cardPickSuit1 = deck[cardpick1].getSuits();

        System.out.println("Red or Black [R/B] : ");
        String red_black = scanner.nextLine();

        if (red_black.toLowerCase().equals("r")) {
            if (cardPickSuit1.equals("Hearth") || cardPickSuit1.equals("Diamonds")) {
                winText();
                show_card1();
                
            } else {
                lossText();
                return;

            }

        } else if (red_black.toLowerCase().equals("b")) {
            if (cardPickSuit1.equals("Clubs") || cardPickSuit1.equals("Spades")) {
                winText();
                show_card1();

                
            }
            else {
                lossText();
                return;
            }

        } else {

            System.out.println("Something went wrong??");

        }

        int card1_Ranks, card2_Ranks;

        card1_Ranks = deck[cardpick1].getRanks();
        card2_Ranks = deck[cardpick2].getRanks();

        System.out.println("Less or More [L/M]:");
        String more_less = scanner.nextLine();

        if (more_less.toLowerCase().equals("l")) {
            if (card2_Ranks <= card1_Ranks) {
                winText();
                show_card2();
            }else {
                lossText();
                return;

            }

        } else if (more_less.toLowerCase().equals("m")) {
            if (card2_Ranks >= card1_Ranks) {
                winText();
                show_card2();


            }else {
                lossText();
                return;

            }

        } else {

            System.out.println("Something went wrong??");

        }

        int max = Math.max(card1_Ranks, card2_Ranks);
        int min = Math.min(card1_Ranks, card2_Ranks);
        int card3_Ranks;

        card3_Ranks = deck[cardpick3].getRanks();


        System.out.println("Between or not [Y/N]");
        String between_or_not = scanner.nextLine();

        if (between_or_not.toLowerCase().equals("y")) {
            if (card3_Ranks >= min && card3_Ranks <= max) {
                winText();
                show_card3();

            }else {
                lossText();
                return;

            }

        } else if (between_or_not.toLowerCase().equals("n")) {
            if (card3_Ranks <= min || card3_Ranks >= max) {
                winText();
                show_card3();

            }else {
                lossText();
                return;

            }

        } else {
            System.out.println("Something went wrong??");
        }

        String card_4_suit;
        card_4_suit = deck[cardpick4].getSuits();

        String suit_Pick;
        System.out.println("Pick the suit [H/D/C/S] : ");
        suit_Pick = scanner.nextLine();

        if (suit_Pick.toLowerCase().equals("h")) {
            if (card_4_suit.equals("Hearth")) {
                mega_win_text();
                
            } else {
                lossText();
                return;

            }

        } else if (suit_Pick.toLowerCase().equals("d")) {
            if (card_4_suit.equals("Diamonds")) {
                mega_win_text();
            } else {
                lossText();
                return;

            }

        } else if (suit_Pick.toLowerCase().equals("c")) {
            if (card_4_suit.equals("Clubs")) {
                mega_win_text();
            } else {
                lossText();
                return;

            }

        } else if (suit_Pick.toLowerCase().equals("s")) {
            if (card_4_suit.equals("Spades")) {
                mega_win_text();
            } else {
                lossText();
                return;

            }

        } else {
            System.out.println("Something went wrong??");
        }

    }
    
    public static void lossText() {
        System.out.println("You Loss T-T");
        show_all_card();
    }

    public static void winText() {
        System.out.println("YEE");
        
    }

    public static void mega_win_text() {
        System.out.println("YOUUU WINNNNN!!!!!!");
        show_all_card();
    }

    public static void show_all_card() {
        System.out.println(deck[cardpick1]);
        System.out.println(deck[cardpick2]);
        System.out.println(deck[cardpick3]);
        System.out.println(deck[cardpick4]);
    }

    public static void show_card1() {
        System.out.println(deck[cardpick1]);
        
    }public static void show_card2() {
     
        System.out.println(deck[cardpick2]);
        
    }public static void show_card3() {
        
        System.out.println(deck[cardpick3]);
        
    }
}

class Card {

    private String suits;
    private int ranks;
    
    public Card(String suits, int ranks) {
        this.suits = suits;
        this.ranks = ranks;
    }

    public String getSuits() {
        return suits;
    }

    public int getRanks() {
        return ranks;
    }
    
    public String toString(){
        return ranks + " of " + suits;
    }
}

