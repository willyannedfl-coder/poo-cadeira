package encapsulamento;

public class Pessoap {
    private String nome;
    private int idade;

    public Pessoa(String nome, int idade){
        this.nome =  nome;
        this.idade = idade;

    }
    public Pessoa(String nome){
        this.nome = nome;
    }
    public void setNome(String nome){
        return this.nome;

    }
    public String getNome(){
        return this.nome;
    }
    public int getIdade(){
        return idade;
    }
    public void setIdade(int idade){

    }
}
