package com.aula;

import com.aula.classe.CriaHash;
import com.aula.hash.IntKeyExtractor;
import com.aula.model.Pessoa;

public class Main {
    public static void main(String[] args) {
        IntKeyExtractor<Pessoa> extractor = Pessoa::getId;
        CriaHash<Pessoa> funcoesHash = new CriaHash<>(extractor);

        funcoesHash.inserirSemColisao(new Pessoa(1, "João","Rua Jacarandá, 231"));
        funcoesHash.inserirSemColisao(new Pessoa(7, "Maria","Rua das Delicias, 29"));
        funcoesHash.printPessoa(funcoesHash.buscarSemColisao(1));
        System.out.println();
        funcoesHash.printPessoa(funcoesHash.buscarSemColisao(7));
        System.out.println();
        funcoesHash.printPessoa(funcoesHash.buscarSemColisao(10));

        System.out.println();
        System.out.println("\n --- Estado do "+funcoesHash.stats());
        funcoesHash.inserirEnderecoAberto(new Pessoa(50,"Ana","Av. Central, 1000"));
        funcoesHash.inserirEnderecoAberto(new Pessoa(200,"Amanda","Rua W4, 47"));
        System.out.println("\n Buscando o 50:");
        funcoesHash.printPessoa(funcoesHash.buscarEnderecoAberto(50));
        funcoesHash.inserirEnderecoAberto(new Pessoa(45,"Pascoal","Av. Rui Barbosa, 1000"));
        System.out.println("\n --- Estado do "+funcoesHash.stats());
        funcoesHash.inserirEnderecoAberto(new Pessoa(201,"Pikachu","Rua Pallet, 47"));
        System.out.print("\nApós inserir valor repetido:");
        System.out.println("\n --- Estado do "+funcoesHash.stats());
        funcoesHash.printPessoa(funcoesHash.buscarEnderecoAberto(200));

        funcoesHash.removeEnderecoAberto(201);
        System.out.println("\nApós Remover o 201: ");
        funcoesHash.printPessoa(funcoesHash.buscarEnderecoAberto(201));
        System.out.println("\n --- Estado do "+funcoesHash.stats());

    }
}