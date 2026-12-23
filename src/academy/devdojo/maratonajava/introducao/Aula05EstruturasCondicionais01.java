package academy.devdojo.maratonajava.introducao;

public class Aula05EstruturasCondicionais01 {
    public static void main(String[] args) {
        int age = 18;
        boolean isAutorizadoComprarBebida = age >= 18;
//FORMAS SOMENTE COM IF
        if(age >= 18){                                                  //uma forma de ser feito caso positivo
            System.out.println("Autorizado a comprar bebida alcólica");
        }

        if(isAutorizadoComprarBebida){                                  //outra forma caso positivo
            System.out.println("Autorizado a comprar bebida alcólica");
        }

        if(!isAutorizadoComprarBebida){                                 //forma caso negativo
            System.out.println("Não autorizado a comprar bebida alcólica");
        }

//FORMA COM IF ELSE
        if (isAutorizadoComprarBebida){
            System.out.println("Autorizado a comprar bebida alcólica");
        }else{
            System.out.println("Não autorizado a comprar bebida alcólica");
        }



        System.out.println("Fora do if");
    }
}
