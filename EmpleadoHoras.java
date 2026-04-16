public class EmpleadoHoras extends  Empleado{

private int horasT;
private double tarifaB;
public EmpleadoHoras(String nombre, String id, int anios, int horasT,double tarifaB){

    super(nombre,id,anios);

    this.horasT=horasT;
    this.tarifaB=tarifaB;


}

@Override
public  double calcularSalario(){
  if(horasT>40){
    double horasE= horasT-40;

    double pago=(40*tarifaB)+(horasE*tarifaB*1.5);
    return pago;
  }
  return horasT*tarifaB;
}


}

