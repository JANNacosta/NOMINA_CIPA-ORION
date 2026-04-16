public class EmpleadoT extends  Empleado{

private  double salarioFijo;
private int tiempoContrato;



    public EmpleadoT(double salarioFijo, int tiempoContrato, String nombre, String id, int anios) {
        super(nombre, id, anios);
        this.salarioFijo = salarioFijo;
        this.tiempoContrato = tiempoContrato;
    }

    @Override

    public double  calcularSalario(){

        return salarioFijo;
    }


}