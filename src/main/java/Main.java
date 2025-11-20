import mx.florinda.cardapio.InMemoryDatabase;
import mx.florinda.cardapio.HistoricoVisualizacao;
import mx.florinda.cardapio.ItemCardapio;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

import static mx.florinda.cardapio.ItemCardapio.CategoriaCardapio.*;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        InMemoryDatabase database = new InMemoryDatabase();
        List<ItemCardapio> itens = database.listaDeItensCardapio();

        for (ItemCardapio item : itens) {
            System.out.println(item);
        }

        ItemCardapio itemCardapio = itens.get(4);

        System.out.println(itemCardapio.nome());

        System.out.println(itens.size());
//        itens.remove(1);
        System.out.println(itens.size());

        itens.forEach(System.out::println);

//        saber quais as categorias realmento tenho no cardapio

        itens.stream()
                .map(ItemCardapio::categoria)
                .forEach(System.out::println);

//        Outra maneira de fazer

        Set<ItemCardapio.CategoriaCardapio> categorias = new HashSet<>();

        for (ItemCardapio item : itens) {
            ItemCardapio.CategoriaCardapio categoria = item.categoria();
            categorias.add(categoria);
        }
        for (ItemCardapio.CategoriaCardapio categoria : categorias) {
            System.out.println(categoria);
        }

        System.out.println("---------------------------------");

        itens.stream()
                .map(ItemCardapio::categoria)
                .collect(Collectors.toSet())
                .forEach(System.out::println);

//        saber quantos itens de cada categoria realmente tem no cardapio

//        Map<ItemCardapio.CategoriaCardapio, Integer> itensPorCategoria = new HashMap<>();
//        Com o LinkedHashMap aparecerá na ordem que foram adicionados os itens
//        Map<ItemCardapio.CategoriaCardapio, Integer> itensPorCategoria = new LinkedHashMap<>();
//        Com o TreeMap ordena conforme estão as categorias dispostas no enum
        Map<ItemCardapio.CategoriaCardapio, Integer> itensPorCategoria = new TreeMap<>();
        for (ItemCardapio item : itens) {
            ItemCardapio.CategoriaCardapio categoria = item.categoria();
            if (!itensPorCategoria.containsKey(categoria)) {
                itensPorCategoria.put(categoria, 1);
            } else {
                Integer quantidadeAnterior = itensPorCategoria.get(categoria);
                itensPorCategoria.put(categoria, quantidadeAnterior + 1);
            }
        }
        System.out.println(itensPorCategoria);

        System.out.println("-----------------------------------------");

        itens.stream()
                .collect(Collectors.groupingBy(
                        ItemCardapio::categoria,
                        // Dá para adicionar o LinkedHashMap colocando apenas essa linha abaixo
                        LinkedHashMap::new,
                        Collectors.counting()
                ))
                .forEach((chave, valor) -> System.out.println(chave + " -> " + valor));

        System.out.println("--------------------------");
        System.out.println("--------------------------");

        itens.forEach(System.out::println);

        System.out.println("--------------------------");
        System.out.println("--------------------------");

        Optional<ItemCardapio> itemCardapioOptional = database.itemCardapioPorId(6L);
        if (itemCardapioOptional.isPresent()) {
            ItemCardapio itemCardapioPresent = itemCardapioOptional.get();
            System.out.println(itemCardapioPresent);
        } else {
            System.out.println("Não encontrado");
        }

        System.out.println("--------------------------");
        System.out.println("--------------------------");

        Optional<ItemCardapio> optionalItem = database.itemCardapioPorId(1L);
        String mensagem = optionalItem
                .map(ItemCardapio::toString)
                .orElse("Não encontrado");
        System.out.println(mensagem);

        System.out.println("--------------------------");
        System.out.println("--------------------------");

        // Precisa manter as categorias que estão em promoção
        Set<ItemCardapio.CategoriaCardapio> categoriasPromocao = new TreeSet<>();
        categoriasPromocao.add(SOBREMESA);
        categoriasPromocao.add(ENTRADAS);
        categoriasPromocao.forEach(System.out::println);

        System.out.println("--------------------------");
        System.out.println("--------------------------");

        Set<ItemCardapio.CategoriaCardapio> categoriaCardapios = Set.of(SOBREMESA, ENTRADAS);
        categoriaCardapios.forEach(System.out::println);

        System.out.println("--------------------------");
        System.out.println("--------------------------");

        Set<ItemCardapio.CategoriaCardapio> categoriaCardapios1 = EnumSet.of(SOBREMESA, ENTRADAS);
        categoriaCardapios1.add(PRATOS_PRINCIPAIS);
        categoriaCardapios1.forEach(System.out::println);

        System.out.println("--------------------------");
        System.out.println("--------------------------");

        // Preciso das descrições associadas às categorias em promoção
        Map<ItemCardapio.CategoriaCardapio, String> promocoes = new EnumMap<>(ItemCardapio.CategoriaCardapio.class);
        promocoes.put(SOBREMESA, "O doce perfeito para você!");
        promocoes.put(ENTRADAS, "Comece sua refeição com um toque de sabor!");
        System.out.println(promocoes);

        System.out.println("--------------------------");
        System.out.println("--------------------------");

        // Preciso de um histórico de visualização do cardápio
        HistoricoVisualizacao historico = new HistoricoVisualizacao(database);
        historico.registrarVisualizacao(1L);
        historico.registrarVisualizacao(2L);
        historico.registrarVisualizacao(4L);
        historico.registrarVisualizacao(6L);

        System.out.println("--------------------------");
        System.out.println("--------------------------");

        historico.mostrarTotalItensVisualizados();
        historico.listarVisualizacoes();

        System.out.println("--------------------------");
        System.out.println("--------------------------");
        System.out.println("--------------------------");
        System.out.println("--------------------------");

        // Preciso remover um itemde cardapio
        Long idParaRemover = 1L;
        boolean removido = database.removerItemCardapio(idParaRemover);
        if (removido) {
            System.out.println("Item removido: " + idParaRemover);
        } else {
            System.out.println("Item não enontrado; " + idParaRemover);
        }

        System.out.println("--------------------------");
        System.out.println("--------------------------");

        database.listaDeItensCardapio().forEach(System.out::println);

        System.out.println("--------------------------");
        System.out.println("--------------------------");

        System.out.println("Solicitando o Garbage Collector");
        System.gc();
        Thread.sleep(500);

        historico.mostrarTotalItensVisualizados();
        historico.listarVisualizacoes();

        System.out.println("--------------------------");
        System.out.println("--------------------------");
        System.out.println("--------------------------");
        System.out.println("--------------------------");

        // Preciso alterar o preco de um item do cardapio

        ItemCardapio itemCardapioParaAlterar = database.itemCardapioPorId(2L).orElseThrow();
        System.out.printf("\n%s (%d) R$ %s", itemCardapioParaAlterar.nome(), itemCardapioParaAlterar.id(), itemCardapioParaAlterar.preco());

        database.alterarPrecoItemCardapio(2L, new BigDecimal("3.99"));

        ItemCardapio itemCardapioParaAlterar1 = database.itemCardapioPorId(2L).orElseThrow();
        System.out.printf("\n%s (%d) R$ %s", itemCardapioParaAlterar1.nome(), itemCardapioParaAlterar1.id(), itemCardapioParaAlterar1.preco());

        System.out.println("--------------------------");
        System.out.println("--------------------------");
        System.out.println("--------------------------");
        System.out.println("--------------------------");

        // Preciso auditar as mudanças de preço dos itens do cardápio
        database.imprimirRastroAuditoriaPrecos();

        /*ItemCardapio refrescoDoChaves = new ItemCardapio(1L, "Refresco do Chaves", """
                Suco de limão, que parece tamarindo, mas tem gosto de groselha
                """, BEBIDAS, new BigDecimal("2.99"), null);*/

        /*Gson gson = new Gson();
        String json = gson.toJson(refrescoDoChaves);

        System.out.println(json);*/

    }

}
