package br.com.aluno;

public class Avo extends Pessoa {
    private String sabedoria;

    public Avo(String nome, String sabedoria) {
        super(nome);
        this.sabedoria = sabedoria;
    }

    public String getSabedoria() {
        return sabedoria;
    }

    public void setSabedoria(String sabedoria) {
        this.sabedoria = sabedoria;
    }

    @Override
    public String getTipoVoz() {
        return "Voz grave e calma";
    }
}
