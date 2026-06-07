// Classe Abstrata das propulsões
package br.com.estacao.main;

public abstract class SistemaPropulsao {

    // atributos comuns
    protected String id;
    protected String nome;
    protected boolean ligado;
    protected double potencia; // 0 a 100

    // construtor
    public SistemaPropulsao(String id, String nome) {
        this.id = id;
        this.nome = nome;
        this.ligado = false;
        this.potencia = 0.0;
    }

    // métodos concretos comuns
    public void ligar() {
        this.ligado = true;
        System.out.println(this.nome + " ligado.");
    }

    public void desligar() {
        this.ligado = false;
        this.potencia = 0.0;
        System.out.println(this.nome + " desligado.");
    }

    public void acelerar(double potencia) {
        if (potencia < 0 || potencia > 100) {
            System.out.println("Potência inválida. Informe entre 0 e 100.");
            return;
        }
        if (!this.ligado) {
            System.out.println("Sistema desligado. Ligue antes de acelerar.");
            return;
        }
        this.potencia = potencia;
        System.out.println(this.nome + " acelerando a " + potencia + "% de potência.");
    }

    // getters
    public String getId() { return id; }
    public String getNome() { return nome; }
    public boolean isLigado() { return ligado; }
    public double getPotencia() { return potencia; }

    // métodos abstratos — cada subclasse implementa do seu jeito
    public abstract double calcularEmpuxo();
    public abstract void exibirDiagnostico();
}
