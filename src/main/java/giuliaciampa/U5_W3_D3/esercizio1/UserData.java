package giuliaciampa.U5_W3_D3.esercizio1;

import lombok.ToString;

@ToString
public class UserData {
    private String nomeCompleto;
    private int eta;

    //METODI
    public void getData(DataSource ds) {
        nomeCompleto = ds.getNomeCompleto();
        eta = ds.getEta();
    }

}
