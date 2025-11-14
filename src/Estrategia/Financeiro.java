package Estrategia;

public class Financeiro {
    Diretoria diretoria = new Diretoria();

    void teste(){
       // doesnt work cause its private
        System.out.println(diretoria.memorandoInterno); // it works cause its in the same package
        System.out.println(diretoria.orcamentoAnual); // its protected but i can see cause again is in the same package
        System.out.println(diretoria.missaoDaEmpresa); // its public so everyone can see it clearly;
    }
}
