public class Petshop {
    private int nivelAgua;
    private int nivelShampoo;
    private boolean hasPet;

    private static final int MAX_AGUA = 30;
    private static final int MAX_SHAMPOO = 10;

    // constructor
    Petshop() {
        this.nivelAgua = 0;
        this.nivelShampoo = 0;
        this.hasPet = false;
    };

    // methods
    void darBanho() {
        if (hasPet) System.out.println("outro pet está tomando banho..");
        else {
            System.out.println("dando banho..");

        }
    }

    void abastecerAgua() {
        if (this.nivelAgua >= MAX_AGUA) {
            System.out.println("A máquina já está cheia.");
        } else {
            System.out.println("Abastecendo..");
            this.nivelAgua += 2;
        }
    }
    void abastecerShampoo() {
        if (this.nivelShampoo >= MAX_SHAMPOO) {
            System.out.println("A máquina já está cheia.");
        } else {
            System.out.println("Abastecendo..");
            this.nivelShampoo += 2;
        }
    }
    boolean temPetBanho() {
        if (hasPet) {
            System.out.println("ERRO! Já existe outro pet no banho..");
            return true;
        }
        return false;
    }



}
