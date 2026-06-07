// Sensor radiação
package br.com.estacao.main;

public class SensorRadiacao extends ComponenteEspacial implements Sensor {

    private double valorAtual;
    private double limiteAlerta;

    public SensorRadiacao(String id, String nome) {
        super(id, nome);
        this.limiteAlerta = 100.0; // acima de 100 mSv dispara alerta
    }

    @Override
    public double lerValor() {
        this.valorAtual = 0 + Math.random() * 200; // entre 0 e 200 mSv
        setTemperatura(20 + Math.random() * 60);   // temperatura do próprio sensor
        return this.valorAtual;
    }

    @Override
    public boolean verificarFuncionamento() {
        return this.status.equals("LIGADO");
    }

    @Override
    public String retornarTipo() {
        return "Sensor de Radiação";
    }

    @Override
    public void exibirDiagnostico() {
        System.out.println("=== " + retornarTipo() + " ===");
        System.out.println("ID:      " + getId());
        System.out.println("Nome:    " + getNome());
        System.out.println("Status:  " + getStatus());
        System.out.println("Radiação: " + String.format("%.1f", valorAtual) + " mSv");
        System.out.println("Limite:   " + limiteAlerta + " mSv");
        verificarAlerta();
    }

    public void verificarAlerta() {
        if (valorAtual >= limiteAlerta * 1.5) {
            System.out.println("[CRÍTICO] Radiação: " + String.format("%.1f", valorAtual) + " mSv");
        } else if (valorAtual >= limiteAlerta * 1.25) {
            System.out.println("[ALERTA] Radiação: " + String.format("%.1f", valorAtual) + " mSv");
        } else if (valorAtual >= limiteAlerta) {
            System.out.println("[ATENÇÃO] Radiação: " + String.format("%.1f", valorAtual) + " mSv");
        } else {
            System.out.println("[OK] Temperatura: " + String.format("%.1f", valorAtual) + "mSv");
        }
    }
}
