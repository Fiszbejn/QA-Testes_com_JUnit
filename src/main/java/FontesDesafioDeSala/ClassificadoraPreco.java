package FontesDesafioDeSala;
import java.util.*;

public class ClassificadoraPreco {

    public List<Produto> ordenar(List<Produto> produtos) {
        // Ordena por nome e depois por preço
        produtos.sort(Comparator
                .comparing(Produto::getNome)
                .thenComparing(Produto::getPreco));
        return produtos;
    }
}
