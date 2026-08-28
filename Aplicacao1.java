public class Aplicacao1 {
    public static void main(String[] args){
        ClientePF pf = new ClientePF("fulano", "rua 1", "014564555");
        ClientePJ pj = new ClientePJ("pedro", "Rua nova", "9879797979");
        ClienteHeranca c = new ClienteHeranca("pedro","rua velha");
        
        System.out.println(c);
        System.out.println();
        System.out.println(pf);
        System.out.println();
        System.out.println(pj);


    }
}
