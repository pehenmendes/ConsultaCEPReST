package br.com.fiap3espg;

import br.com.fiap3espg.model.Endereco;
import br.com.fiap3espg.service.ViaCEPService;

import java.util.Scanner;

public class ConsultaCEPReSTApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o CEP: ");
        String cep = sc.next();

        Endereco endereco = ViaCEPService.consultaCEP(cep);

        System.out.println("Rua: " + endereco.getLogradouro());
        System.out.println(endereco);
    }
}
