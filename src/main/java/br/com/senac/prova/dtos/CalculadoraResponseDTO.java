package br.com.senac.prova.dtos;

public class CalculadoraResponseDTO {
    private String imparPar;
    private double restoDivisao = 0;

    public String getImparPar() {
        return imparPar;
    }

    public void setImparPar(String imparPar) {
        this.imparPar = imparPar;
    }

    public Double getRestoDivisao() {
        return restoDivisao;
    }

    public void setRestoDivisao(Double restoDivisao) {
        this.restoDivisao = restoDivisao;
    }
}
