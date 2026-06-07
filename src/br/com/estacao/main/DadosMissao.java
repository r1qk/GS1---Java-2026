// Classe que gerencia os dados da missão
package br.com.estacao.main;

public class DadosMissao {

    // Criando constantes
    private final String nomeMissao = "Missão Space Connect";
    private final String codigo_acesso = "xscapeMJ";
    // Criando variáveis
    private double combustivel;
    private double latitude;
    private double longitude;
    private int quantidadeTripulantes;
    private String trajetoria;

    public DadosMissao () {
        // Dados fictícios
        this.combustivel = 100; // Combustível será tratado como porcentagem
        this.latitude = -23.43556;
        this.longitude = -46.47306;
        this.quantidadeTripulantes = 7;
        this.trajetoria = "Terra -> Marte";
    }

    // -------- Exibir nome da missão --------
    public String getNomeMissao() {
        return nomeMissao;
    }

    // -------- Validar senha --------
    public boolean validarSenha(String senha) {
        return senha.equals(this.codigo_acesso);
    }

    // -------- Combustivel --------
    public double getCombustivel(String senha) {
        if (!senha.equals(codigo_acesso)) {
            System.out.println("Acesso negado. Senha incorreta.");
            return -1;
        }
        return this.combustivel;
    }

    private void setCombustivel (double combustivel) {
        if (combustivel < 0 || combustivel > 100) {
            System.out.println("Valor inválido. Informe entre 0 e 100.");
            return;
        }
        this.combustivel = combustivel;
        if (this.combustivel < 20) {
            System.out.println("[ALERTA] Combustível abaixo de 20%! Nível atual: " + this.combustivel + "%");
        }
    }

    public void abastecer (double quantidade) {
        if (quantidade <= 0) {
            System.out.println("Quantidade inválida.");
            return;
        }
        double novo_valor = this.combustivel + quantidade;
        if (novo_valor > 100) {
            System.out.println("Quantidade excedendo o limite. Abastecendo 100%.");
            novo_valor = 100;
        }
        setCombustivel(novo_valor);
    }

    public void consumir (double quantidade) {
        if (quantidade <= 0) {
            System.out.println("Quantidade inválida.");
            return;
        }
        double novo_valor = this.combustivel - quantidade;
        if (novo_valor < 0) {
            System.out.println("Combustível insuficiente. Definindo para 0%.");
            novo_valor = 0;
        }
        setCombustivel(novo_valor);
        
    }

    // -------- Latitude --------
    public double getLatitude(String senha) {
        if (!senha.equals(codigo_acesso)) {
            System.out.println("Acesso negado. Senha incorreta.");
            return -1;
        }
        return this.latitude;
    }

    public void setLatitude (double nova_latitude) {
        this.latitude = nova_latitude;
    }

    public void alterarLatitude (double nova_latitude) {
        if (nova_latitude < -90 || nova_latitude > 90) {
            System.out.println("Latitude inválida. Digite um número entre -90 e 90.");
            return;
        }
        setLatitude(nova_latitude);
        System.out.println("Latitude alterada!");
    }

    // //Isso vai no menu!
    // System.out.print("Digite a senha: ");
    // String senha = scanner.nextLine();

    // double lat = missao.getLatitude(senha);

    // if (lat != -1) {
    //     System.out.println("Latitude: " + lat);
    // }

    // -------- Longitude --------
    public double getLongitude(String senha) {
        if (!senha.equals(codigo_acesso)) {
            System.out.println("Acesso negado. Senha incorreta.");
            return -1;
        }
        return this.longitude;
    }

    public void setLongitude (double nova_longitude) {
        this.longitude = nova_longitude;
    }

    public void alterarLongitude (double nova_longitude) {
        if (nova_longitude < -180 || nova_longitude > 180) {
            System.out.println("Longitude inválida. Digite um número entre -180 e 180.");
            return;
        }
        setLongitude(nova_longitude);
        System.out.println("Longitude alterada!");
    }

    // -------- Quantidade de tripulantes --------
    public int getTripulantes(String senha) {
        if (!senha.equals(codigo_acesso)) {
            System.out.println("Acesso negado. Senha incorreta.");
            return -1;
        }
        return this.quantidadeTripulantes;
    }   
    
    public void setTripulantes (int nova_quantia) {
        this.quantidadeTripulantes = nova_quantia;
    }

    public void alterarTripulantes(int nova_quantia) {
        if (nova_quantia < 1 || nova_quantia > 12) {
            System.out.println("Quantidade inválida. Digite uma quantidade entre 1 e 12 pessoas.");
            return;
        }
        setTripulantes(nova_quantia);
        System.out.println("Quantidade de tripulantes alterada!");
    }

    // -------- Trajetória --------
    public String getTrajetoria(String senha) {
        if (!senha.equals(codigo_acesso)) {
            System.out.println("Acesso negado. Senha incorreta.");
            return null;
        }
        return this.trajetoria;
    }

    public void setTrajetoria(String novaTrajetoria) {
        this.trajetoria = novaTrajetoria;
    }
    public void definirTrajetoria(String nova_trajetoria) {
        if (nova_trajetoria == null || nova_trajetoria.trim().isEmpty()) {
            System.out.println("Digite uma trajetória válida!");
            return;
        }
        setTrajetoria(nova_trajetoria);
    }

    // Exibindo todas as informações de uma vez
    public void exibirInformacoes(String senha) {
        if (!senha.equals(codigo_acesso)) {
            System.out.println("Acesso negado. Senha incorreta.");
            return;
        }
        System.out.println("=== Dados da Missão ===");
        System.out.println("Missão:       " + nomeMissao);
        System.out.println("Trajetória:   " + this.trajetoria);
        System.out.println("Tripulantes:  " + this.quantidadeTripulantes);
        System.out.println("Combustível:  " + this.combustivel + "%");
        System.out.println("Latitude:     " + this.latitude);
        System.out.println("Longitude:    " + this.longitude);
    }

}
