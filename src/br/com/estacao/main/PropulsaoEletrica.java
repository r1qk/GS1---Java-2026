// Propulsão elétrica - classe filha de SistemaPropulsão
package br.com.estacao.main;

public class PropulsaoEletrica extends SistemaPropulsao {

    private double cargaBateria; // 0 a 100%
    private double empuxoMaximo; // em kN

    public PropulsaoEletrica(String id, String nome) {
        super(id, nome);
        this.cargaBateria = 100.0;
        this.empuxoMaximo = 800.0; // menor que a química
    }

    @Override
    public void acelerar(double potencia) {
        if (cargaBateria <= 0) {
            System.out.println("Bateria descarregada. Impossível acelerar.");
            return;
        }
        // reaproveitando a validação que já fiz na classe SistemaPropulsão
        super.acelerar(potencia);
        cargaBateria -= potencia * 0.1; // consome bateria proporcional à potência
        if (cargaBateria < 0) {
            cargaBateria = 0; // se perder toda carga, só zera
        }
        System.out.println("Carga da bateria: " + String.format("%.1f", cargaBateria) + "%");
    }

    @Override
    public double calcularEmpuxo() {
        return (potencia / 100) * empuxoMaximo;
    }

    @Override
    public void exibirDiagnostico() {
        System.out.println("=== Propulsão Elétrica ===");
        System.out.println("ID:       " + getId());
        System.out.println("Nome:     " + getNome());
        System.out.println("Status:   " + (isLigado() ? "LIGADO" : "DESLIGADO"));
        System.out.println("Potência: " + getPotencia() + "%");
        System.out.println("Bateria:  " + String.format("%.1f", cargaBateria) + "%");
        System.out.println("Empuxo:   " + calcularEmpuxo() + " kN");
    }
}
