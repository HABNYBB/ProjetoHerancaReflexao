package br.com.aluno;

public class Filho extends Pessoa {
    private int idade;

    public Filho(String nome, int idade) {
        super(nome);
        this.idade = idade;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    @Override
    public String getTipoVoz() {
        return "Voz jovem";
    }
}
