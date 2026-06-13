package entidades;

public class EmpregadoComissionista extends Empregado{
    private double vendasBrutas;
    private double porcentagemComissao;

    public EmpregadoComissionista(String primeiroNome, String ultimoNome, String numeroDeSegurancaSocial, double vendasBrutas, double porcenatgemCommissao) {
        super(primeiroNome, ultimoNome, numeroDeSegurancaSocial);
        if(porcenatgemCommissao< 0.0 || porcenatgemCommissao >= 100){
            throw new IllegalArgumentException("A porcentagem da comissao deve ser maior que 0 e menor que 100");
        }
        if(vendasBrutas<0){
            throw new IllegalArgumentException("As vendas brutas devem ser maiores que 0");
        }

        this.vendasBrutas = vendasBrutas;
        this.porcentagemComissao = porcenatgemCommissao/100;
        
    }

    public void atribuirVendasBrutas(double vendasBrutas){
        if(vendasBrutas<0){
            throw new IllegalArgumentException("As vendas brutas devem ser maiores que 0");
        }
        this.vendasBrutas =vendasBrutas;
    }
    public double obterVendasBrutas(){
        return vendasBrutas;
    }

    public void atribuirPorcentagemVendas(double porcentagemComissao){
        if(porcentagemComissao < 0.0 || porcentagemComissao >=100){
            throw new IllegalArgumentException("A porcentagem da comissao deve ser maior que 0.0 e menor que 100");
        }
        this.porcentagemComissao = porcentagemComissao/100;
    }

    public double obterporcentagemComissao(){
        return porcentagemComissao;
    }

    @Override
    public double ganhos() {
       return obterporcentagemComissao() * obterVendasBrutas();
    }

    @Override
    public String toString(){
        return String.format("Empregado Comissionista: %s%n%s: $%,.2f",
         super.toString(),
         "Vendas Brutas", obterVendasBrutas(),
         "Taxa/porccentagem de commisao", obterporcentagemComissao()
        );
    }

}
