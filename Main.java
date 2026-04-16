public class Main{
    public static void main(String[] args) {
        
        EmpleadoAsalariado emp1=new EmpleadoAsalariado("carlos","002",6,300000);
        System.out.println("Nombre: " + emp1.getNombre());
System.out.println("ID: " + emp1.getId());
System.out.println("Salario: " + emp1.calcularSalario());

        
    System.out.println("////EMPLEADO POR HORAS\\\\");

    EmpleadoHoras emp2=new EmpleadoHoras("andrea","009",7,55,5000);

    System.out.println("Nombre: " + emp2.getNombre());
    System.out.println("ID: " + emp2.getId());
    System.out.println("Salario: " + emp2.calcularSalario());

    System.out.println("////EMPLEADOS POR COMISION\\\\");
     EmpleadoComision emp3=new EmpleadoComision("victor","005",5,30000,500033);

    System.out.println("Nombre: " + emp3.getNombre());
    System.out.println("ID: " + emp3.getId());
    System.out.println("Salario: " + emp3.calcularSalario());

    System.out.println("////EMPLEADO TEMPOORAL\\\\");
EmpleadoT emp4=new EmpleadoT(3000000,6 ,"MARIA","065",3);

    System.out.println("Nombre: " + emp4.getNombre());
    System.out.println("ID: " + emp4.getId());
    System.out.println("Salario: " + emp4.calcularSalario());
    }

}