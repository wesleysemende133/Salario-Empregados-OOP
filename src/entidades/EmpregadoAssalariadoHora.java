package entidades;

public class EmpregadoAssalariadoHora extends Empregado{
    private double salarioHora;
    private double horasTrabalhadas;

    public EmpregadoAssalariadoHora(String primeiroNome, String ultimoNome, String numeroDeSegurancaSocial, double salarioHora,double horasTrabalhadas) {

        super(primeiroNome, ultimoNome, numeroDeSegurancaSocial);

        if(salarioHora< 0.0){
            throw new IllegalArgumentException("O salario deve ser maior que 0");
        }
        if(horasTrabalhadas< 0.0 || horasTrabalhadas> 168.0){
            throw new IllegalArgumentException("As horas trabalhadas devem ser maiores que 0.0 e menores que 168.0");
        }
        this.salarioHora = salarioHora;
        this.horasTrabalhadas= horasTrabalhadas;

    }

    public void atribuirSalario(double salarioHora){
        
        if(salarioHora< 0.0){
            throw new IllegalArgumentException("O salario deve ser maior que 0");
        }else{
            this.salarioHora = salarioHora;
        }
    }

    public double obterSalarioHora(){
        return salarioHora;
    }

    public void atribuirHorasTrabalhadas(double horasTrabalhadas){
         if(horasTrabalhadas< 0.0 || horasTrabalhadas> 168.0){
            throw new IllegalArgumentException("As horas trabalhadas devem ser maiores que 0.0 e menores que 168.0");
        }else{
        this.horasTrabalhadas = horasTrabalhadas;
        }
    }

    public double obterHorasTrabalhadas(){
        return horasTrabalhadas;
    }

    @Override
    public double ganhos() {
        if(obterHorasTrabalhadas() <= 40){
            return obterSalarioHora()*obterHorasTrabalhadas();
        }else{
            return 40*obterSalarioHora() +(obterHorasTrabalhadas()-40)*obterSalarioHora()*1.5;
        }
    }
    
    @Override
    public String toString(){
        return String.format("Empregado Assalariado por Hora: %s%n%s: $%,.2f",
         super.toString(),
          "Salario por hora", obterSalarioHora(),
           "horas Trabalhadas", obterHorasTrabalhadas());
    }
   
}