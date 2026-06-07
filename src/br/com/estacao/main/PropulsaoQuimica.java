// Propulsão química, classe filha de SistemaPropulsão
package br.com.estacao.main;

public class PropulsaoQuimica extends SistemaPropulsao {

    private String tipoCombustivel;
    private double empuxoMaximo; // em kN

    public PropulsaoQuimica(String id, String nome) {
        super(id, nome);
        this.tipoCombustivel = "Oxigênio/Hidrogênio Líquido";
        this.empuxoMaximo = 5000.0; // 5000 kN
    }

    @Override
    public void acelerar(double potencia) {
        // reaproveitando a validação que já fiz na classe SistemaPropulsão
        super.acelerar(potencia);
        if (this.ligado && potencia > 0) {
            System.out.println("Queimando " + tipoCombustivel + "...");
        }
    }

    @Override
    public double calcularEmpuxo() {
        return (potencia / 100) * empuxoMaximo;
    }

    @Override
    public void exibirDiagnostico() {
        System.out.println("=== Propulsão Química ===");
        System.out.println("ID:          " + getId());
        System.out.println("Nome:        " + getNome());
        System.out.println("Status:      " + (isLigado() ? "LIGADO" : "DESLIGADO"));
        System.out.println("Potência:    " + getPotencia() + "%");
        System.out.println("Combustível: " + tipoCombustivel);
        System.out.println("Empuxo:      " + calcularEmpuxo() + " kN");
    }
}
