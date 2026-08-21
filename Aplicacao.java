public class Aplicacao {
    public static void main(String[] args) {
    Telefone telefone = new Telefone("81", "98989898");
    Data data = new Data(20,12,1990);
    Endereco endereco = new Endereco("Rua francisco da costa lins", 15, "coelhos", "recife", "pernambuco");
    
    Cliente cliente = new Cliente("Willyanne", "9856", "017485324", telefone , data , endereco );
    System.out.println(cliente.nome);
    }
}
