package Desafio3;

public class Pet {

    private final String nome;

    private boolean clean;

    public boolean isClean() {
        return clean;
    }

    public void setClean(boolean clean) {
        this.clean = clean;
    }

    public String getNome() {
        return nome;
    }

    public Pet(String nome) {
        this.nome = nome;
        this.clean = false;

    }

}
