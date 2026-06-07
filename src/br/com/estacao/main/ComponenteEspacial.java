// Informações de um componente específico (nesse caso, serão os sensores)
package br.com.estacao.main;

public abstract class ComponenteEspacial {
    // atributos genéricos
    protected String id;
    protected String nome;
    protected String status;
    protected double temperatura;

    // Construtor 
    public ComponenteEspacial(String id, String nome) {
        this.id = id;
        this.nome = nome;
        this.status = "DESLIGADO";
        this.temperatura = 0.0;
    }

    // Métodos concretos
    public void ligar() {
        this.status = "LIGADO";
        System.out.println(this.nome + " ligado.");
    }

    public void desligar() {
        this.status = "DESLIGADO";
        System.out.println(this.nome + " desligado.");
    }

    // Getters
    public String getId() { return this.id; }
    public String getNome() { return this.nome; }
    public String getStatus() { return this.status; }
    public double getTemperatura() { return this.temperatura; }

    // Setter de temperatura — a temperatura é de cada sensor
    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

    // Método abstrato — cada subclasse implementa do seu jeito
    public abstract void exibirDiagnostico();
}