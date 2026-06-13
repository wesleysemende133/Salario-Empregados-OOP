package entidades;

public class EmpregadoComissionistaAssalariado extends EmpregadoComissionista{
    private double salarioBase;

    public EmpregadoComissionistaAssalariado(
        String primeiroNome,
        String ultimoNome,
        String numeroDeSegurancaSocial,
        double vendasBrutas,
        double porcenatgemCommissao,
        double salarioBase
    ) {
        
        super(primeiroNome, ultimoNome, numeroDeSegurancaSocial, vendasBrutas, porcenatgemCommissao);
        
        if(salarioBase < 0.0){
            throw new IllegalArgumentException("Salario base deve ser maior que 0");
        }

        this.salarioBase = salarioBase;
    }

    public void atribuirSalarioBase(double salarioBase){
        if(salarioBase < 0.0){
            throw new IllegalArgumentException("Salario base deve ser maior que 0");
        }
        this.salarioBase = salarioBase;
    }

    public double obterSalarioBase(){
        return salarioBase;
    }

    @Override
    public double ganhos(){
        return obterSalarioBase() + super.ganhos(); 
    }

    @Override
    public String toString(){
        return String.format("%s %s; %s: $%,.2f",
         "Comissionista com salario Base", super.toString(),
         "Salario Base", obterSalarioBase()
        );
    }
}
