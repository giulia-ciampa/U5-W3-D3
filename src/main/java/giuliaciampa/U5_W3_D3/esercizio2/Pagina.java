package giuliaciampa.U5_W3_D3.esercizio2;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@ToString
@AllArgsConstructor
@Getter
public class Pagina implements ComponenteLibro {
    //ATTRIBUTI
    private int numeroPagina;


    //METODI
    @Override
    public int getNumeroPagine() {
        return 1;
    }

    @Override
    public void stampa() {
        System.out.println("Pagina numero: " + numeroPagina);
    }
}
