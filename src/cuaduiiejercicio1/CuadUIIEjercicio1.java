package cuaduiiejercicio1;

/**
 *
 * Emmanuel Ponce Humildad
 */
public class CuadUIIEjercicio1 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        int salarioNeto;
        int pagoXHoras = 20, horasTrabajadas = 35;
        salarioNeto = (horasTrabajadas >= 40)? (pagoXHoras * horasTrabajadas) + 500: pagoXHoras * horasTrabajadas;
        
        System.out.println("El salario del empleado es: " + salarioNeto);
    }
    
}
