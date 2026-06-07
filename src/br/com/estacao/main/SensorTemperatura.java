// Sensor temperatura
package br.com.estacao.main;

public class SensorTemperatura extends ComponenteEspacial implements Sensor {
    private double valorAtual;
    private double limiteAlerta;

    public SensorTemperatura(String id, String nome) {
        super(id, nome);
        this.limiteAlerta = 80.0; // acima de 80°C dispara alerta
    }

    // Método da interface Sensor
    @Override
    public double lerValor() {
        // Utilizado math.random para simula uma leitura aleatória entre 15°C e 120°C
        this.valorAtual = 15 + Math.random() * 105; // o que o sensor mede (temperatura)
        setTemperatura(20 + Math.random() * 60); // temperatura do próprio sensor
        return this.valorAtual;
    }

    // Método da interface Sensor
    @Override
    public boolean verificarFuncionamento() {
        return this.status.equals("LIGADO");
    }
    
    // Método da interface Sensor
    @Override
    public String retornarTipo() {
        return "Sensor de Temperatura";
    }

    // // Método da classe abstrata ComponenteEspacial
    @Override
    public void exibirDiagnostico() {
        System.out.println("=== " + retornarTipo() + " ===");
        System.out.println("ID:      " + getId());
        System.out.println("Status:  " + getStatus());
        System.out.println("Temp:    " + String.format("%.1f", valorAtual) + "°C"); 
        System.out.println("Limite:  " + limiteAlerta + "°C");
        verificarAlerta();
    }

    public void verificarAlerta() {
        if (valorAtual >= limiteAlerta * 1.5) {
            System.out.println("[CRÍTICO] Temperatura: " + String.format("%.1f", valorAtual) + "°C");
        } else if (valorAtual >= limiteAlerta * 1.25) {
            System.out.println("[ALERTA] Temperatura: " + String.format("%.1f", valorAtual) + "°C");
        } else if (valorAtual >= limiteAlerta) {
            System.out.println("[ATENÇÃO] Temperatura: " + String.format("%.1f", valorAtual) + "°C");
        } else {
            System.out.println("[OK] Temperatura: " + String.format("%.1f", valorAtual) + "°C");
        }
    }
}
