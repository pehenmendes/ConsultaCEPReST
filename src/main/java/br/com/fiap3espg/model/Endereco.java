package br.com.fiap3espg.model;

public class Endereco {
    private String cep;
    private String logradouro;
    private String complemento;
    private String unidade;
    private String bairro;
    private String localidade;
    private String uf;
    private String estado;
    private String regiao;
    private String ibge;
    private String gia;
    private String ddd;
    private String siafi;

    public String getCep() {
        return cep;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public String getComplemento() {
        return complemento;
    }

    public String getUnidade() {
        return unidade;
    }

    public String getBairro() {
        return bairro;
    }

    public String getLocalidade() {
        return localidade;
    }

    public String getUf() {
        return uf;
    }

    public String getEstado() {
        return estado;
    }

    public String getRegiao() {
        return regiao;
    }

    public String getIbge() {
        return ibge;
    }

    public String getGia() {
        return gia;
    }

    public String getDdd() {
        return ddd;
    }

    public String getSiafi() {
        return siafi;
    }

    @Override
    public String toString() {
        return "Endereco {" +
                "\n cep='" + cep + '\'' +
                "\n logradouro='" + logradouro + '\'' +
                "\n complemento='" + complemento + '\'' +
                "\n unidade='" + unidade + '\'' +
                "\n bairro='" + bairro + '\'' +
                "\n localidade='" + localidade + '\'' +
                "\n uf='" + uf + '\'' +
                "\n estado='" + estado + '\'' +
                "\n regiao='" + regiao + '\'' +
                "\n ibge='" + ibge + '\'' +
                "\n gia='" + gia + '\'' +
                "\n ddd='" + ddd + '\'' +
                "\n siafi='" + siafi + '\'' +
                "\n}";
    }
}
