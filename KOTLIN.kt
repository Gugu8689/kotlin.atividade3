enum class StatusPedido {
    NOVO,
    PROCESSADO,
    CANCELADO,
    DESCONHECIDO
}

data class Pedido(
    val id: Int,
    val status: StatusPedido
)

// Interface Strategy
interface PedidoStrategy {
    fun processar(pedido: Pedido)
}

// Estratégia para pedido novo
class NovoPedidoStrategy : PedidoStrategy {

    override fun processar(pedido: Pedido) {
        println("Pedido em processamento: ${pedido.id}")

        // Simulação de processamento
        Thread.sleep(2000)

        println("Pedido processado com sucesso!")
    }
}

// Estratégia para pedido processado
class PedidoProcessadoStrategy : PedidoStrategy {

    override fun processar(pedido: Pedido) {
        println("Pedido já processado: ${pedido.id}")
    }
}

// Estratégia para pedido cancelado
class PedidoCanceladoStrategy : PedidoStrategy {

    override fun processar(pedido: Pedido) {
        println("Pedido cancelado: ${pedido.id}")
    }
}

// Estratégia para status desconhecido
class PedidoDesconhecidoStrategy : PedidoStrategy {

    override fun processar(pedido: Pedido) {
        println("Status desconhecido do pedido: ${pedido.id}")
    }
}

// Classe responsável pelo processamento
class PedidoProcessor {

    private val strategies = mapOf(
        StatusPedido.NOVO to NovoPedidoStrategy(),
        StatusPedido.PROCESSADO to PedidoProcessadoStrategy(),
        StatusPedido.CANCELADO to PedidoCanceladoStrategy(),
        StatusPedido.DESCONHECIDO to PedidoDesconhecidoStrategy()
    )

    fun processarPedido(pedido: Pedido) {

        val strategy = strategies[pedido.status]
            ?: PedidoDesconhecidoStrategy()

        strategy.processar(pedido)
    }
}

// Função principal
fun main() {

    val pedidoNovo = Pedido(1, StatusPedido.NOVO)
    val pedidoProcessado = Pedido(2, StatusPedido.PROCESSADO)
    val pedidoCancelado = Pedido(3, StatusPedido.CANCELADO)
    val pedidoDesconhecido = Pedido(4, StatusPedido.DESCONHECIDO)

    val processor = PedidoProcessor()

    processor.processarPedido(pedidoNovo)
    println()

    processor.processarPedido(pedidoProcessado)
    println()

    processor.processarPedido(pedidoCancelado)
    println()

    processor.processarPedido(pedidoDesconhecido)
}
