public class pessoa{
    int idade;
    String nome;
    String cpf;
    int distancia;

    pessoa(int idade, String nome, String cpf, int distancia){
        this.idade = idade;
        this.nome = nome;
        this.cpf = cpf;
        this.distancia = distancia;
    }

     pessoa(int idade, String nome, String cpf){
        this.idade = idade;
        this.nome = nome;
        this.cpf = cpf;
        this.distancia = 0;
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

