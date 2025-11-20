package mx.florinda.cardapio;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface Database {
    List<ItemCardapio> listaDeItensCardapio();

    Optional<ItemCardapio> itemCardapioPorId(Long id);

    boolean removerItemCardapio(Long id);

    boolean alterarPrecoItemCardapio(Long id, BigDecimal novoPreco);

    void imprimirRastroAuditoriaPrecos();

    void adicionaItemCardapio(ItemCardapio itemCardapio);
}
