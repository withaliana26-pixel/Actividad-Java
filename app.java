public class Main{
    public static void main (String[] args){
    Empleado katy = new Empleado ("Katy Cabeza", 250000);
    katy.InformacioenDeEmpleado();
    }
}




class Empleado{
    String nombre;
    private double salario;


    public Empleado(String nombre, double salario){
        this.nombre = nombre;
        this.salario = salario;
    }
    public double getSalario(){
        return salario;
    }
    public double calcularSalarioAnual(){
        return salario * 12;
    }
   public void InformacioenDeEmpleado(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Salario mensual: $ " + salario);
        System.out.println("Salario anual: $ " + calcularSalarioAnual());
    }
    
   
}