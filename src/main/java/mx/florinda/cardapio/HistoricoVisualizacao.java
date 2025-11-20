package mx.florinda.cardapio;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;
import java.util.WeakHashMap;

public class HistoricoVisualizacao {

    private final InMemoryDatabase database;
    //  private final Map<ItemCardapio, LocalDateTime> visualizacoes = new HashMap<>();
//  Se manter o HashMap, vai mostrar no histórico mesmo se um item tiver sido removido, mesmo com o Garbage Collector. Se usar o WeakHashMap,
//  ele torna as referências fracas aos objetos fracas, então o Garbage Collector consegue limpar
    private final Map<ItemCardapio, LocalDateTime> visualizacoes = new WeakHashMap<>();

    public HistoricoVisualizacao(InMemoryDatabase database) {
        this.database = database;
    }

    public void registrarVisualizacao(Long id) {
        Optional<ItemCardapio> optionalItemCardapio = database.itemCardapioPorId(id);
        if (optionalItemCardapio.isEmpty()) {
            System.out.println("Item não encontrado: " + id);
            return;
        }
        ItemCardapio itemCardapio = optionalItemCardapio.get();
        LocalDateTime agora = LocalDateTime.now();
        visualizacoes.put(itemCardapio, agora);
        System.out.printf("'%s' visualizado em '%s'\n", itemCardapio.nome(), agora);
    }

    public void mostrarTotalItensVisualizados() {
        System.out.println("Total de itens visualizados: " + visualizacoes.size());
    }

    public void listarVisualizacoes() {
        if (visualizacoes.isEmpty()) {
            System.out.println("Nenhum item foi visualizado ainda.");
            return;
        }
        System.out.println("\nHistorico de Visualizações");
        visualizacoes.forEach((item, hora) -> System.out.printf("- %s em %s\n", item.nome(), hora));
    }
}
