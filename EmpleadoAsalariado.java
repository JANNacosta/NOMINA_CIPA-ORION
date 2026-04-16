public class EmpleadoAsalariado extends Empleado{

    private double salarioF;

    public EmpleadoAsalariado(String nombre,String id, int anios, double salarioF){

        super(nombre,id,anios);
        this. salarioF=salarioF;
        

    }
@Override
    public double calcularSalario(){

        if (anios >5){
            return  salarioF+ (salarioF*0.10);
        }
        return salarioF;


    }

    


}