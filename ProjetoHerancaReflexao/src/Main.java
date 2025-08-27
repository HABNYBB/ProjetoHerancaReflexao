package br.com.aluno;

public class Main {
    public static void main(String[] args) {
        Avo avo = new Avo("João", "Muita experiência");
        Pai pai = new Pai("Carlos", "Engenheiro");
        Filho filho = new Filho("Pedro", 15);

        Reflexao.listarAtributos(filho);
        Reflexao.listarMetodos(filho);
        Reflexao.listarConstrutores(filho);

        System.out.println("\nTipo de voz do avô: " + avo.getTipoVoz());
        System.out.println("Tipo de voz do pai: " + pai.getTipoVoz());
        System.out.println("Tipo de voz do filho: " + filho.getTipoVoz());
    }
}
