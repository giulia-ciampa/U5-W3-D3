package giuliaciampa.U5_W3_D3.esercizio2;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

@AllArgsConstructor
@Getter
@ToString
public class Libro {
    private List<String> autori;
    private double prezzo;
    private ComponenteLibro contenuto;

    public int getNumeroTotalePagine() {
        return contenuto.getNumeroPagine();
    }

    public void stampa() {
        System.out.println("Libro di: " + autori);
        System.out.println("Prezzo: " + prezzo);
        System.out.println("Contenuto:");
        contenuto.stampa();
    }

}
