import java.util.Scanner;

public class AppEncapsulamento{
    public static void main(String[] args) {
        /*TesteEscapsulamento t = new TesteEscapsulamento()
        t.atrib1 = 2;
        //t.atrib2 = 2
        t.setAtrib2(2);
        t.atrib3 = 2;
        t.atrib4 = 2;*/

        Scanner s = new Scanner(System.in);
        
        Pessoa p1 = new Pessoa("Fulano");
        System.out.println(p1.getNOme() + " " + p1.getIdade());

        Pessoa p2 =  new Pessoa("cicrano");
        System.out.println(p2.getNome() + " " + p2.getIdade());
        p2.setIdade((30));
        System.out.println(p2.getNome() + " " + p2.getIdade());


    }
}