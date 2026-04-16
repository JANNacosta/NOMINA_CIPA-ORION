public class Validaciones{

    public boolean  validacionSalario(double salario){
        return salario>=0;
    }
    public boolean validacionH(int horas){

        return horas>=0;

    }

    public boolean validacionVentas(double ventas){
        return ventas >=0;
    }
}