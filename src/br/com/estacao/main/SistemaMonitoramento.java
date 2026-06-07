// Sistema de monitoramento - criamos menu e submenus
package br.com.estacao.main;

import java.util.Scanner; // Importando scanner pra fazer inputs

public class SistemaMonitoramento {
    static Scanner scanner = new Scanner(System.in); // para usar inputs
    // Criando objetos static para outros métodos poderem acessar
    static String senhaDigitada;
    static DadosMissao missao = new DadosMissao();
    static SensorTemperatura sensorTemp = new SensorTemperatura("S01", "Sensor Temperatura");
    static SensorPressao sensorPressao = new SensorPressao("S02", "Sensor Pressão");
    static SensorRadiacao sensorRadiacao = new SensorRadiacao("S03", "Sensor Radiação");
    static PropulsaoQuimica propQuimica = new PropulsaoQuimica("P01", "Propulsão Química");
    static PropulsaoEletrica propEletrica = new PropulsaoEletrica("P02", "Propulsão Elétrica");

    // Função main que roda o projeto principal.
    public static void main (String[] args) {
        System.out.println("=== Sistema de Monitoramento Espacial ===");
        System.out.println("Missão: " + missao.getNomeMissao()); 
        // Criando uma quantidade limitada de tentativas 
        int tentativas = 3;
        while (tentativas > 0) {
            System.out.print("Digite a senha: ");
            senhaDigitada = scanner.nextLine();

            if (missao.validarSenha(senhaDigitada)) {
                System.out.println("Acesso autorizado! Bem vindo(a)!\n");
                break;
            }

            tentativas--;
            System.out.println("Senha incorreta. Tentativas restantes: " + tentativas);
        }

        if (tentativas == 0) {
            System.out.println("Acesso bloqueado. Encerrando...");
            return;
        }

        // Criando o menu principal
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== Menu Principal ===");
            System.out.println("1 - Sensores");
            System.out.println("2 - Propulsão");
            System.out.println("3 - Dados da Missão");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            // Vamos usar switch case pra deixar mais organizado
            switch (opcao) {
                case 1: 
                    menuSensores(); 
                    break;
                case 2: 
                    menuPropulsao(); 
                    break;
                case 3: 
                    menuDadosMissao(); 
                    break;
                case 0: 
                    System.out.println("Encerrando sistema. Boa viagem!");
                    break;
                default: 
                    System.out.println("Opção inválida.");
            }
        }
    }
    // --- Sub-menu: sensores ---
    static void menuSensores() {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== Sensores ===");
            System.out.println("1 - Ligar/Desligar sensores");
            System.out.println("2 - Ler valores");
            System.out.println("3 - Verificar alertas");
            System.out.println("4 - Exibir diagnóstico");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1: 
                    ligarDesligarSensores(); 
                    break;
                case 2: 
                    lerValoresSensores(); 
                    break;
                case 3: 
                    verificarAlertas(); 
                    break;
                case 4:
                    sensorTemp.exibirDiagnostico();
                    sensorPressao.exibirDiagnostico();
                    sensorRadiacao.exibirDiagnostico();
                    break;
                case 0: break;
                default: System.out.println("Opção inválida.");
            }
        }
    }
    // Função que liga ou desliga um sensor
    static void ligarDesligarSensores() {
        System.out.println("\n=== Ligar/Desligar Sensores ===");
        System.out.println("1 - Sensor Temperatura (" + sensorTemp.getStatus() + ")");
        System.out.println("2 - Sensor Pressão (" + sensorPressao.getStatus() + ")");
        System.out.println("3 - Sensor Radiação (" + sensorRadiacao.getStatus() + ")");
        System.out.print("Escolha: ");
        int opcao = scanner.nextInt();
        scanner.nextLine();

        switch (opcao) {
            case 1: 
                alternarSensor(sensorTemp); 
                break;
            case 2: 
                alternarSensor(sensorPressao); 
                break;
            case 3: 
                alternarSensor(sensorRadiacao); 
                break;
            default: 
                System.out.println("Opção inválida.");
        }
    }
    // Função que chama ligar ou desligar
    static void alternarSensor(ComponenteEspacial sensor) {
        if (sensor.getStatus().equals("LIGADO")) {
            sensor.desligar();
        } else {
            sensor.ligar();
        }
    }
    // Função pra ler todos os valores de uma vez só
    static void lerValoresSensores() {
        System.out.println("\n=== Leitura dos Sensores ===");
        System.out.println("Temperatura: " + String.format("%.1f", sensorTemp.lerValor()) + "°C");
        System.out.println("Pressão:     " + String.format("%.1f", sensorPressao.lerValor()) + " bar");
        System.out.println("Radiação:    " + String.format("%.1f", sensorRadiacao.lerValor()) + " mSv");
    }
    // Chamando todos os valores dos sensores e verifica o alerta deles
    static void verificarAlertas() {
        System.out.println("\n=== Verificando Alertas ===");
        sensorTemp.lerValor();
        sensorTemp.verificarAlerta();
        sensorPressao.lerValor();
        sensorPressao.verificarAlerta();
        sensorRadiacao.lerValor();
        sensorRadiacao.verificarAlerta();
        System.out.println("Verificação concluída.");
    }

    // -------- Sub-menu: propulsão --------
    static void menuPropulsao() {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== Propulsão ===");
            System.out.println("1 - Ligar/Desligar motores");
            System.out.println("2 - Acelerar");
            System.out.println("3 - Exibir diagnóstico");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1: 
                    ligarDesligarPropulsao(); 
                    break;
                case 2: 
                    acelerarPropulsao(); 
                    break;
                case 3:
                    propQuimica.exibirDiagnostico();
                    propEletrica.exibirDiagnostico();
                    break;
                case 0: 
                    break;
                default: 
                    System.out.println("Opção inválida.");
            }
        }
    }
    // Exibindo o status de propulsão com um operador ternário
    static void ligarDesligarPropulsao() {
        System.out.println("\n=== Ligar/Desligar Motores ===");
        System.out.println("1 - Propulsão Química (" + (propQuimica.isLigado() ? "LIGADO" : "DESLIGADO") + ")");
        System.out.println("2 - Propulsão Elétrica (" + (propEletrica.isLigado() ? "LIGADO" : "DESLIGADO") + ")");
        System.out.print("Escolha: ");
        int opcao = scanner.nextInt();
        scanner.nextLine();

        switch (opcao) {
            case 1:
                if (propQuimica.isLigado())  {
                    propQuimica.desligar();
                } else {
                    propQuimica.ligar();
                };
                break;
            case 2:
                if (propEletrica.isLigado()) {
                    propEletrica.desligar();
                } else { 
                    propEletrica.ligar();
                    break;
                }
                default: 
                    System.out.println("Opção inválida.");
                
        }
    }
    // Caso 2 seja selecionado, altera o valor da aceleração
    static void acelerarPropulsao() {
        System.out.println("\n=== Acelerar ===");
        System.out.println("1 - Propulsão Química");
        System.out.println("2 - Propulsão Elétrica");
        System.out.print("Escolha: ");
        int opcao = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Potência (0-100): ");
        double potencia = scanner.nextDouble();
        scanner.nextLine();

        switch (opcao) {
            case 1: 
                propQuimica.acelerar(potencia); 
                break;
            case 2: 
                propEletrica.acelerar(potencia); 
                break;
            default: 
                System.out.println("Opção inválida.");
        }
    }

    // --- Sub menu: dados da missão ---
    static void menuDadosMissao() {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== Dados da Missão ===");
            System.out.println("1 - Exibir dados");
            System.out.println("2 - Abastecer combustível");
            System.out.println("3 - Consumir combustível");
            System.out.println("4 - Atualizar coordenadas");
            System.out.println("5 - Atualizar tripulantes");
            System.out.println("6 - Definir trajetória");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    missao.exibirInformacoes(senhaDigitada);
                    break;
                case 2:
                    System.out.print("Quantidade para abastecer: ");
                    double qtdAbastecer = scanner.nextDouble();
                    scanner.nextLine();
                    missao.abastecer(qtdAbastecer);
                    break;
                case 3:
                    System.out.print("Quantidade para consumir: ");
                    double qtdConsumir = scanner.nextDouble();
                    scanner.nextLine();
                    missao.consumir(qtdConsumir);
                    break;
                case 4:
                    System.out.print("Nova latitude (-90 a 90): ");
                    double lat = scanner.nextDouble();
                    System.out.print("Nova longitude (-180 a 180): ");
                    double lon = scanner.nextDouble();
                    scanner.nextLine();
                    if (missao.validarSenha(senhaDigitada)) {
                        missao.alterarLatitude(lat);
                        missao.alterarLongitude(lon);
                    } else {
                        System.out.println("Acesso negado. Senha incorreta.");
                    }
                    break;
                case 5:
                    System.out.print("Número de tripulantes (1-12): ");
                    int tripulantes = scanner.nextInt();
                    scanner.nextLine();
                    missao.alterarTripulantes(tripulantes);
                    break;
                case 6:
                    System.out.print("Nova trajetória: ");
                    String trajetoria = scanner.nextLine();
                    missao.definirTrajetoria(trajetoria);
                    break;
                case 0: break;
                default: System.out.println("Opção inválida.");
            }
        }
    }

}


