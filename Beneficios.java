public class Beneficios{

    public double calAlimentacion(){

        return 1000000;

    }
    public double calAhorro(double salario, boolean  aceptaFondo){

        if (aceptaFondo){
        return salario* 0.02;
        }

        return 0;
    }
}
