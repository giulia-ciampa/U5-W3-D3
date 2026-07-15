package giuliaciampa.U5_W3_D3.esercizio1;

import java.time.LocalDate;
import java.time.Period;

public class InfoAdapter implements DataSource {
    //ATTRIBUTI
    private Info info;

    //COSTRUTTORE
    public InfoAdapter(Info info) {
        this.info = info;
    }

    @Override
    public String getNomeCompleto() {
        return info.getNome() + " " + info.getCognome();
    }

    private int calcolaEta(LocalDate dataDiNascita) {
        return Period.between(dataDiNascita, LocalDate.now()).getYears();
    }

    @Override
    public int getEta() {
        return calcolaEta(info.getDataDiNascita());
    }
}
