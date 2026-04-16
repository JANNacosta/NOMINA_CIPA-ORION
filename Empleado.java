public abstract class Empleado {


protected String nombre;
protected  String id;
protected int anios;



public Empleado(String nombre,String id, int anios){
 this.nombre= nombre;
 this.id=id;
 this.anios=anios;
}

public abstract double calcularSalario();

public String getNombre() {
    return nombre;
}

public String getId() {
    return id;
}
}

