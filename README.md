# kotlin.atividade3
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

    RESPOSTAS DAS PESSOAS

    1. Quais problemas você identificou no código original?
O código original apresentava vários problemas relacionados à organização e manutenção. Os status dos pedidos eram representados por strings, aumentando o risco de erros de digitação e dificultando o controle dos estados possíveis. Além disso, toda a lógica estava concentrada em uma única classe, violando o princípio SRP (Single Responsibility Principle), já que a mesma classe verificava status, processava pedidos e exibía mensagens. O uso de vários blocos condicionais também dificultava a escalabilidade do sistema, tornando o código mais complexo conforme novos status fossem adicionados.

2. Como a refatoração melhorou a organização e legibilidade do código?
A refatoração melhorou a organização ao separar as responsabilidades em diferentes classes, deixando o código mais modular e fácil de entender. Cada tipo de processamento passou a possuir sua própria estratégia, tornando a lógica mais clara e reduzindo a complexidade do método principal. Além disso, o uso de enum class para representar os status dos pedidos tornou o sistema mais seguro e padronizado, melhorando significativamente a legibilidade e facilitando futuras manutenções.

3. Quais padrões de design foram aplicados e por quê?
O principal padrão de design aplicado foi o Strategy, utilizado para separar os diferentes comportamentos de processamento de pedidos em classes independentes. Esse padrão foi escolhido porque permite substituir grandes blocos condicionais por estratégias específicas para cada tipo de pedido, tornando o código mais organizado, reutilizável e fácil de expandir. Também foi aplicado o princípio SRP, garantindo que cada classe tenha apenas uma responsabilidade específica dentro do sistema.

4. Como essas mudanças impactam a manutenção e escalabilidade do código no longo prazo?
Essas mudanças tornam o sistema muito mais fácil de manter e expandir ao longo do tempo. Com a lógica dividida em componentes menores e independentes, novas funcionalidades podem ser adicionadas sem alterar o funcionamento das partes já existentes. Isso reduz o risco de erros, facilita testes unitários e melhora o trabalho em equipe, já que cada parte do sistema possui uma responsabilidade bem definida. Dessa forma, o software se torna mais escalável e preparado para futuras evoluções.

5. Quais boas práticas foram aplicadas durante a refatoração?
Durante a refatoração foram aplicadas diversas boas práticas de desenvolvimento, como a utilização de enum class para representar estados, separação de responsabilidades, redução de duplicação de código e modularização da aplicação. Também foram utilizados conceitos de programação orientada a objetos e o padrão Strategy para melhorar a organização do sistema. Essas práticas aumentam a legibilidade, facilitam a manutenção e tornam o código mais preparado para crescimento futuro.

    processor.processarPedido(pedidoCancelado)
    println()

    processor.processarPedido(pedidoDesconhecido)
}
