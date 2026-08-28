public class Pessoa{
    private int idade;
    private String nome;
    private String cpf;
    private int distancia;
    private String senha;
    private static int cont = 0;
    private String info;

    Pessoa(int idade, String nome, String cpf, int distancia){
        this.idade = idade;
        this.nome = nome;
        this.cpf = cpf;
        this.distancia = distancia;
        this.senha = senha;
        cont ++;

    }

     Pessoa(int idade, String nome, String cpf){
        this.idade = idade;
        this.nome = nome;
        this.cpf = cpf;
        this.distancia = 0;
    }

    Pessoa(String nome, int idade, String info){
        this.nome = nome;
        this.idade = idade;
        this.info = info;
        
    }
    PessoaFisica(String nome, int idade, String info){
        this.nome = nome;
        this.idade = idade;
        this.info = info;

    }
    PessoaJuridica(String nome, int idade, String info){
        this.nome = nome;
        this.idade = idade;
        this.info = info;

    }
    

    public Pessoa(String nome, String senha){
        this.senha = senha;
        this.nome =  nome;
    }

    void andar(int distancia){
        distancia = distancia + distancia;
        System.out.println("Andou" + " " + distancia +"Km");
            
    }

    void dormir(){
        System.out.println("Dormiu");
    }
    
    void aniversario(){
        idade = idade + 1;
    }    
}

