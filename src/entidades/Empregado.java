package entidades;
public abstract class Empregado{
    private String primeiroNome;
    private String ultimoNome;
    private String numeroDeSegurancaSocial;

    public Empregado(String primeiroNome, String ultimoNome, String numeroDeSegurancaSocial){
        this.primeiroNome = primeiroNome;
        this.ultimoNome= ultimoNome;
        this.numeroDeSegurancaSocial = numeroDeSegurancaSocial;
    }

    //obter o primeiro Nome

    public String obterPrimeiroNome(){
        return primeiroNome;
    }
    
    //obter o ultimo nome
    
    public String obterUltimoNome(){
    
        return ultimoNome;
    }

    public String getNumeroDeSegurancaSocial(){
        return numeroDeSegurancaSocial;
    }

    @Override
    public String toString(){
        return String.format("%s %s%nNumero de Seguranca Social: %s",
         obterPrimeiroNome(),
         obterUltimoNome(),
         getNumeroDeSegurancaSocial());
    }

    public abstract double ganhos();
}
