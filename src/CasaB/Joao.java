package CasaB;

import CasaA.Maria;

public class Joao extends Maria {
    void teste(){
        System.out.println(super.familiaSabe); // protected - pode ver em pacotes diferentes desde que exista a relação de herança
        System.out.println(super.todoMundoSabe); // public - todas as classes podem visualizar
    }

}
