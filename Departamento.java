public class Departamento {
    private int codigo;
    private String nome;

    public Departamento(int codigo, String nome){
        this.codigo =  codigo;
        this.nome = nome;
    }
    public int getCodigo(){
        return codigo;
    }
    
    public int setCodigo(){
        return codigo;
    }

    public void setCodigo(int codigo){
    if(codigo < 0){
        throw new illegalArgumentException(
            "o codigo não pode ser menor que zero"
        );
    }
    this.codigo = codigo;
    }

    public String getNome(){
        return this.nome;
    }
    
    public String setNome(){
        return this.nome;
    }

    @Override
    public String toString() {
        return "O departamento de codigo: " +  setCodigo + " " + "Corresponde ao departamento de: " + this.nome;
    }
}