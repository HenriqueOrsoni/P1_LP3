package models;

public class Funcionario {
    private int id;
    private String nome;
    private String cpf;
    private String cep;
    private String logradouro;
    private String bairro;
    private String cidade;
    private String estado;
    private String avatarUrl;

    public Funcionario(int id, String nome, String cpf, String cep, String logradouro, String bairro, String cidade, String estado) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.cep = cep;
        this.logradouro = logradouro;
        this.bairro = bairro;
        this.cidade = cidade;
        this.estado = estado;
        this.avatarUrl = "https://robohash.org/" + cpf + "?set=set4";
    }

    // Getters e Setters simplificados para o Java Nativo
    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public String getCep() { return cep; }
    public String getLogradouro() { return logradouro; }
    public String getBairro() { return bairro; }
    public String getCidade() { return cidade; }
    public String getEstado() { return estado; }
    public String getAvatarUrl() { return avatarUrl; }

    public String toJson() {
        return String.format(
            "{\"id\":%d, \"nome\":\"%s\", \"cpf\":\"%s\", \"cep\":\"%s\", \"logradouro\":\"%s\", \"bairro\":\"%s\", \"cidade\":\"%s\", \"estado\":\"%s\", \"avatarUrl\":\"%s\"}",
            id, nome, cpf, cep, logradouro, bairro, cidade, estado, avatarUrl
        );
    }
}
