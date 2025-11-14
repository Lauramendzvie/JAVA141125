package CasaA;

public class Jose {
    Maria esposa = new Maria();

    void teste()
    {
       //private
        System.out.println(esposa.facoDentroDeCasa); // package
        System.out.println(esposa.familiaSabe); // protected
        System.out.println(esposa.todoMundoSabe); // public
    }
}
