// Sensor sessão
package br.com.estacao.main;

public class SensorPressao extends ComponenteEspacial implements Sensor {

    private double valorAtual;
    private double limiteAlerta;

    public SensorPressao(String id, String nome) {
        super(id, nome);
        this.limiteAlerta = 80.0; // acima de 80 bar dispara alerta
    }

    @Override
    public double lerValor() {
        this.valorAtual = 10 + Math.random() * 140; // entre 10 e 150 bar
        setTemperatura(this.valorAtual);
        return this.valorAtual;
    }

    @Override
    public boolean verificarFuncionamento() {
        return this.status.equals("LIGADO");
    }

    @Override
    public String retornarTipo() {
        return "Sensor de Pressão";
    }

    @Override
    public void exibirDiagnostico() {
        System.out.println("=== " + retornarTipo() + " ===");
        System.out.println("ID:      " + getId());
        System.out.println("Nome:    " + getNome());
        System.out.println("Status:  " + getStatus());
        System.out.println("Pressão: " + String.format("%.1f", valorAtual) + " bar");
        System.out.println("Limite:  " + limiteAlerta + " bar");
        verificarAlerta();
    }

    public void verificarAlerta() {
        if (valorAtual >= limiteAlerta * 1.5) {
            System.out.println("[CRÍTICO] Pressão: " + String.format("%.1f", valorAtual) + " bar");
        } else if (valorAtual >= limiteAlerta * 1.25) {
            System.out.println("[ALERTA] Pressão: " + String.format("%.1f", valorAtual) + " bar");
        } else if (valorAtual >= limiteAlerta) {
            System.out.println("[ATENÇÃO] Pressão: " + String.format("%.1f", valorAtual) + " bar");
        } else {
            System.out.println("[OK] Temperatura: " + String.format("%.1f", valorAtual) + "bar");
        }
    }
}
