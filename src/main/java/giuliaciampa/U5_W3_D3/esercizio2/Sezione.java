package giuliaciampa.U5_W3_D3.esercizio2;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@Getter
@ToString
public class Sezione implements ComponenteLibro {
    //ATTRIBUTO
    private List<ComponenteLibro> listaDiComponenti = new ArrayList<>();


    //METODI

    public void addComponente(ComponenteLibro componente) {
        listaDiComponenti.add(componente);
    }

    @Override
    public int getNumeroPagine() {
        return listaDiComponenti.stream().mapToInt(ComponenteLibro::getNumeroPagine).sum();
    }

    @Override
    public void stampa() {
        for (ComponenteLibro componenteLibro : listaDiComponenti) {
            componenteLibro.stampa();
        }
        System.out.println();

    }
}
