package br.com.patrimonio.model;

/**
 * Classe que representa a entidade Setor.
 * Corresponde à tabela 'setor' no banco de dados.
 */
public class Setor {
    private int id;
    private String nome;

    public Setor() {
        // Construtor padrão
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Setor{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                '}';
    }
}
