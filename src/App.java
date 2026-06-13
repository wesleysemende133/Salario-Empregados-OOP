import entidades.Empregado;
import entidades.EmpregadoAssalariado;
import entidades.EmpregadoAssalariadoHora;
import entidades.EmpregadoComissionista;
import entidades.EmpregadoComissionistaAssalariado;

public class App {
    public static void main(String[] args) throws Exception {
        //Instaciamento das subclasses
        EmpregadoAssalariado empregadoAssalariado = 
         new EmpregadoAssalariado("Joao", "Matlhombe", "111-11-111", 800.00);

        EmpregadoAssalariadoHora empregadoAssalariadoHora =
         new EmpregadoAssalariadoHora("Karen", "Mathine", "222-22-222", 16.75, 40);
        
        EmpregadoComissionista empregadoComissionista =
         new EmpregadoComissionista("Alberto", "Guambe", "333-33-333", 10000, 6);

        EmpregadoComissionistaAssalariado empregadoComissionistaAssalariado =
         new EmpregadoComissionistaAssalariado("Cristino", "Nhambombe", "444-44-444", 5000, 4, 300);
        
        System.out.println("Empregados processados individualmente:");
        System.out.printf("%n%s%n%s: $%,.2f%n%n",empregadoAssalariado,"Ganhos", empregadoAssalariado.ganhos());
        System.out.printf("%n%s%n%s: $%,.2f%n%n",empregadoAssalariadoHora,"Ganhos",empregadoAssalariadoHora.ganhos());
        System.out.printf("%n%s%n%s: $%,.2f%n%n",empregadoComissionista,"Ganhos",empregadoComissionista.ganhos());
        System.out.printf("%n%s%n%s: $%,.2f%n%n",empregadoComissionistaAssalariado,"Ganhos",empregadoComissionistaAssalariado.ganhos());

        Empregado[] empregados = new Empregado[4];

        empregados[0] = empregadoAssalariado;
        empregados[1] = empregadoAssalariadoHora;
        empregados[2] = empregadoComissionista;
        empregados[3] = empregadoComissionistaAssalariado;

        System.out.printf("Processo generico de cada elemento nos empregados: %n%n");

        for(Empregado empregadoActual : empregados){
            System.out.println(empregadoActual); //invoca toString

            if (empregadoActual instanceof EmpregadoComissionistaAssalariado)//Verifica se empregado actual pretece a classe EmpregadoComissionistaAssalariado
            {
                /*
                Downcast da referencia de Empregado que e empregadoActual para referencia a EmpregadoComissionistaAssalariado e empregado
                */

            EmpregadoComissionistaAssalariado empregado = (EmpregadoComissionistaAssalariado) empregadoActual;
             //NB: Usamos o intanceof pois downcast e explicito e arriscado, por isso recomenda-se Upcast.
            
             empregado.atribuirSalarioBase(1.10*empregado.obterSalarioBase());             

            System.out.printf("Novo salario base com 10%% acrescentado e: $%,.2f%n", empregado.obterSalarioBase());
            
            }

            System.out.printf("ganhos $%,.2f%n%n", empregadoActual.ganhos());
        }
        //Obter o nome do tipo de cada objecto no array empregados
        for(int j =0; j<empregados.length;j++){
            System.out.printf("Empregado %d e %s%n", j, empregados[j].getClass().getName());
        }
    }
}
