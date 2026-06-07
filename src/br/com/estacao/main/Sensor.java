// Interface para os outros sensores
package br.com.estacao.main;

public interface Sensor {
    
    // Ler grandeza do sensor
    double lerValor();

    // Ler grandeza do sensor
    boolean verificarFuncionamento();

    // Ler grandeza do sensor
    String retornarTipo();

}
