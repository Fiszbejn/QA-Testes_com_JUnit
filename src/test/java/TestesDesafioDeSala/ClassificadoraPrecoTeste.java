package TestesDesafioDeSala;

import FontesDesafioDeSala.ClassificadoraPreco;
import FontesDesafioDeSala.Produto;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class ClassificadoraPrecoTeste {

    @Test
    public void testeClassificacaoDeProdutos1() {
        List<Produto> listaEsperada = List.of(new Produto("Batata", 10.50), new Produto("Chocolate", 5.70), new Produto("Leite", 1.50), new Produto("Leite", 3.00));

        List<Produto> listaDesordenada = new ArrayList<>();
        listaDesordenada.add(new Produto("Leite", 3.00));
        listaDesordenada.add(new Produto("Chocolate", 5.70));
        listaDesordenada.add(new Produto("Batata", 10.50));
        listaDesordenada.add(new Produto("Leite", 1.50));

        ClassificadoraPreco classificadoraPreco = new ClassificadoraPreco();
        List<Produto> listaOrdenada = classificadoraPreco.ordenar(listaDesordenada);

        assertEquals(listaOrdenada, listaEsperada);
    }

}
