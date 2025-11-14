package Operacao;

import Estrategia.Diretoria;

public class PlanejamentoEstrategico extends Diretoria {

    void teste(){
        // i cannot access even if i have the relationship with the class, cause its private
      // cannot acces either cause im not in the package
        System.out.println(super.orcamentoAnual); // i can see it, its protected but i have a relationship, so even if im not in the right package i can see it
        System.out.println(super.missaoDaEmpresa); // public, everyone can see it
    }
}
