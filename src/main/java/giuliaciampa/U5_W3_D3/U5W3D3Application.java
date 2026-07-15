package giuliaciampa.U5_W3_D3;

import giuliaciampa.U5_W3_D3.esercizio1.DataSource;
import giuliaciampa.U5_W3_D3.esercizio1.Info;
import giuliaciampa.U5_W3_D3.esercizio1.InfoAdapter;
import giuliaciampa.U5_W3_D3.esercizio1.UserData;
import giuliaciampa.U5_W3_D3.esercizio2.ComponenteLibro;
import giuliaciampa.U5_W3_D3.esercizio2.Libro;
import giuliaciampa.U5_W3_D3.esercizio2.Pagina;
import giuliaciampa.U5_W3_D3.esercizio2.Sezione;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
public class U5W3D3Application {

    public static void main(String[] args) {
        SpringApplication.run(U5W3D3Application.class, args);
//ESERCIZIO1
        Info info = new Info();
        info.setNome("Giulia");
        info.setCognome("Ciampa");
        info.setDataDiNascita(LocalDate.of(1997, 11, 7));

        DataSource adapter = new InfoAdapter(info);


        UserData userData = new UserData();
        userData.getData(adapter);
        System.out.println(userData);

        //ESERCIZIO 2

        //pagine
        ComponenteLibro p1 = new Pagina(1);
        ComponenteLibro p2 = new Pagina(2);
        ComponenteLibro p3 = new Pagina(3);
        ComponenteLibro p4 = new Pagina(4);
        ComponenteLibro p5 = new Pagina(5);
        ComponenteLibro p6 = new Pagina(6);
        ComponenteLibro p7 = new Pagina(7);
        ComponenteLibro p8 = new Pagina(8);
        ComponenteLibro p9 = new Pagina(9);
        ComponenteLibro p10 = new Pagina(10);

        //sottosezioni

        Sezione sottosezione1 = new Sezione();
        sottosezione1.addComponente(p1);
        sottosezione1.addComponente(p2);
        sottosezione1.addComponente(p3);


        Sezione sottosezione2 = new Sezione();
        sottosezione2.addComponente(p4);
        sottosezione2.addComponente(p5);
        sottosezione2.addComponente(p6);

        Sezione sottosezione3 = new Sezione();
        sottosezione3.addComponente(p7);
        sottosezione3.addComponente(p8);
        sottosezione3.addComponente(p9);
        sottosezione3.addComponente(p10);

//        //sezioni
//        Sezione sezione1 = new Sezione();
//        sezione1.addComponente(sottosezione1);
//        sezione1.addComponente(sottosezione2);
//
//        Sezione sezione2 = new Sezione();
//        sezione2.addComponente(sottosezione3);

        //contenutolibro
        Sezione contenutoLibro = new Sezione();
        contenutoLibro.addComponente(sottosezione1);
        contenutoLibro.addComponente(sottosezione2);
        contenutoLibro.addComponente(sottosezione3);

        //libro
        Libro ilMioLibro = new Libro(List.of("Mario Rossi", "Marco Bianchi"), 14.50, contenutoLibro);

        //metodi
        System.out.println("Numero totale pagine: " + ilMioLibro.getNumeroTotalePagine());
        ilMioLibro.stampa();

    }

}
