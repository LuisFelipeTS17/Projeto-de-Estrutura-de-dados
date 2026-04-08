package modelo;

public class Pet {
    private String nome;
    private int idade;
    private String especie;
    private int id;
    public static int conta = 1;

    public Pet(String nome, int idade, String especie) {
        this.nome = nome;
        this.idade = idade;
        this.especie = especie;
        this.id = conta++;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public int getIdade() { return idade; }
    public String getEspecie() { return especie; }

    @Override
    public String toString() {
        return "Pet{id=" + id + ", nome='" + nome + "', idade=" + idade + ", especie='" + especie + "'}";
    }
}