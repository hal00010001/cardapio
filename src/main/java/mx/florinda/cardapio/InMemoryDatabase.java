package mx.florinda.cardapio;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;

import static mx.florinda.cardapio.ItemCardapio.CategoriaCardapio.*;

public class InMemoryDatabase implements Database {

//    private final Map<Long, ItemCardapio> itensPorId = new HashMap<>();
//    O ConcurrentHashMap deve ser usado quando tem múltiplas threads, pois o HashMap não trata bem as threads
//    private final Map<Long, ItemCardapio> itensPorId = new ConcurrentHashMap<>();
//    private final Map<ItemCardapio, BigDecimal> auditoriaPrecos = new HashMap<>();

    private final Map<Long, ItemCardapio> itensPorId = new ConcurrentSkipListMap<>();
    private final Map<ItemCardapio, BigDecimal> auditoriaPrecos = new IdentityHashMap<>();

    public InMemoryDatabase(){
        var refrescoDoChaves = new ItemCardapio(1L, "Refresco do Chaves", """
                Suco de limão, que parece tamarindo, mas tem gosto de groselha
                """, BEBIDAS, new BigDecimal("2.99"), null);
        itensPorId.put(1L, refrescoDoChaves);

        var sanduicheDoChaves = new ItemCardapio(2L, "Sanduíche de Presunto do Chaves", "Sanduíche de presunto aimples, mas feito com muito amor.",
                PRATOS_PRINCIPAIS, new BigDecimal("3.50"), new BigDecimal("2.99"));

        itensPorId.put(2L, sanduicheDoChaves);

        var tortaDaDonaFlorinda = new ItemCardapio(5L, "Torta de Frango da Dona Florinda", "Tora de frango com recheio crocante e massa crocante",
                PRATOS_PRINCIPAIS, new BigDecimal("12.99"), new BigDecimal("10.99"));

        itensPorId.put(5L, tortaDaDonaFlorinda);

        var pipocaDoQuico = new ItemCardapio(6L, "Pipoca do Quico", "Balde de pipoca preparado com carinho pelo Quico",
                PRATOS_PRINCIPAIS, new BigDecimal("4.99"), new BigDecimal("3.99"));

        itensPorId.put(6L, pipocaDoQuico);

        var aguaDeJamaica = new ItemCardapio(7L, "Água de Jamaica",
                "Água aromatizada com hibisco e toque de açúcar.",
                BEBIDAS, new BigDecimal("2.50"), new BigDecimal("2.00"));

        itensPorId.put(7L, aguaDeJamaica);

        var churrosDoChaves = new ItemCardapio(9L, "Churros do Chaves",
                "Churros rechaeados com doce de leite, clássicos e irresistíveis.",
                SOBREMESA, new BigDecimal("4.99"), new BigDecimal("3.99"));

        itensPorId.put(9L, churrosDoChaves);

        var gelatinaDoNhonho = new ItemCardapio(10L, "Gelatina Colorida do Nhonho",
                "Gelatina de várias cores, a sobremesa favorita do Nhonho.",
                SOBREMESA, new BigDecimal("3.50"), new BigDecimal("2.99"));

        itensPorId.put(10L, gelatinaDoNhonho);

    }


    @Override
    public List<ItemCardapio> listaDeItensCardapio() {
//      List<ItemCardapio> lista = new LinkedList<>();
        return new ArrayList<>(itensPorId.values());
    }

    @Override
    public Optional<ItemCardapio> itemCardapioPorId(Long id){
        ItemCardapio itemCardapio = itensPorId.get(id);
        return Optional.ofNullable(itemCardapio);
    }

    @Override
    public boolean removerItemCardapio(Long id){
        ItemCardapio removido = itensPorId.remove(id);
        return removido != null;
    }

    @Override
    public boolean alterarPrecoItemCardapio(Long id, BigDecimal novoPreco){
        ItemCardapio itemCardapio = itensPorId.get(id);
        if(id == null){
            return false;
        }
        ItemCardapio itemCardapioPrecoAlterado = itemCardapio.alterarPreco(novoPreco);
        itensPorId.put(id, itemCardapioPrecoAlterado);
        auditoriaPrecos.put(itemCardapio, novoPreco);
        return true;
    }

    @Override
    public void imprimirRastroAuditoriaPrecos(){
        System.out.println("\nAuditoria de precos: ");
        auditoriaPrecos.forEach(((itemCardapio, novoPreco) ->
                System.out.printf("- %s; %s => %s\n", itemCardapio.nome(), itemCardapio.preco(), novoPreco)));
        System.out.println();
    }

    @Override
    public void adicionaItemCardapio(ItemCardapio itemCardapio){
        itensPorId.put(itemCardapio.id(), itemCardapio);
    }

}
