public class Departamento {
    private int codigo;
    private String nome;

    public Departamento(int codigo, String nome){
        this.codigo =  codigo;
        this.nome = nome;
    }
    public int getCodigo(){
        return this.codigo;
    }
    
    public int setCodigo(){
        return this.codigo;
    }

    public String getNome(){
        return this.nome;
    }
    
    public String setNome(){
        return this.nome;
    }

    @Override
    public String toString() {
        return "O departamento de codigo: " +  this.codigo + " " + "Corresponde ao departamento de: " + this.nome;
    }
}