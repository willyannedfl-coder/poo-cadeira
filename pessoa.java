public class pessoa{
    int idade;
    private String nome;
    private String cpf;
    private int distancia;
    private String senha;
    private static int cont = 0;

    pessoa(int idade, String nome, String cpf, int distancia){
        this.idade = idade;
        this.nome = nome;
        this.cpf = cpf;
        this.distancia = distancia;
        this.senha = senha;
        cont ++;

    }

     pessoa(int idade, String nome, String cpf){
        this.idade = idade;
        this.nome = nome;
        this.cpf = cpf;
        this.distancia = 0;
    }

    public pessoa(String nome, String senha){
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

