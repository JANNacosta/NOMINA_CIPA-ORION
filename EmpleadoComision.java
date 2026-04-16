public class EmpleadoComision extends Empleado{
 private double salarioB;
 private double comision;
 private double ventas;
 

 public EmpleadoComision(String nombre, String id, int anios, int salarioB, int comision){

    super(nombre,id,anios);
    this.salarioB=salarioB;
    this.comision=comision;
    this.ventas=ventas;

 }
    @Override

    public double calcularSalario(){
        if (ventas>20000000){

        double salarioT=salarioB+ (ventas*comision)+(ventas*0.03);

        return salarioT;

        }
        return salarioB+(ventas*comision);
    }



    }
 






