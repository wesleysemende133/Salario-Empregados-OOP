package entidades;

public class EmpregadoAssalariado extends Empregado{

    private double salarioSemanal;

    public EmpregadoAssalariado(String primeiroNome, String ultimoNome, String numeroDeSegurancaSocial, double salarioSemanal){
        super(primeiroNome,ultimoNome,numeroDeSegurancaSocial);
        if(salarioSemanal< 0.0){
            throw new IllegalArgumentException("O salario deve ser maio que 0.0");
        }else{
            this.salarioSemanal = salarioSemanal;
        }
    }

    public void atribuirSalarioSemanal(double salarioSemanal){
         if(salarioSemanal < 0.0){
            throw new IllegalArgumentException("O salario deve ser maio que 0.0");
        }else{
            this.salarioSemanal = salarioSemanal;
        }
    }

    public double obterSalarioSemanal(){
        return salarioSemanal;
    }

    @Override
    public double ganhos() {
        return salarioSemanal;
    }
    
    @Override
    public String toString(){
        return String.format("Empregado Assalariado: %s%n%s: $%,.2f",
         super.toString(),
        "Salario semanal ", obterSalarioSemanal());
    }
}
