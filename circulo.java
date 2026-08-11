public class circulo {
    double raio;

    circulo(double r){
        raio = r;

    }
       


    void area(){
        double pi = 3.14;
        double ar = pi*(raio*raio);
        System.out.println("A área é igual a: " + ar );
    }

    void comprimento(){
        double pi = 3.14;
        double comp = 2*(pi*raio);
        System.out.println("O comprimento é igual a: " + comp );
    }
}
