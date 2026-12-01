# Trabalho Final

## DCC078 - Aspectos Avançados em Engenharia de Software

**Integrantes:**  \
Gustavo Ribeiro Martins- 202065039C  \
Lucas Gonçalves Rocha - 202265187C  \
Taynara Carlos Ferraz - 202365571C


**Objetivo:**   \
Implementar o máximo possível de padrões de projeto GoF em uma aplicação para uma hospedaria, aplicando cada padrão a um problema real do ciclo de uma hospedagem: da escolha do quarto ao check-out.

**Padrões usados:**
- **Singleton:** `ConfiguracaoHotel` (também nos estados do State e nos setores `Financeiro`, `Restaurante` e `Lavanderia`)
- **Factory Method:** `QuartoFactory` → `QuartoStandard`, `QuartoLuxo`, `QuartoFamilia`, `QuartoChale`
- **Builder:** `ReservaBuilder` → `Reserva`
- **State:** `Reserva`, `ReservaEstado` → `ReservaEstadoPendente`, `ReservaEstadoConfirmada`, `ReservaEstadoCheckInRealizado`, `ReservaEstadoCheckOutRealizado`, `ReservaEstadoCancelada`
- **Decorator:** `IHospedagem`, `HospedagemBasica`, `HospedagemDecorator` → `CafeDaManha`, `Spa`, `LateCheckout`
- **Strategy:** `EstrategiaPreco` → `AltaTemporada`, `BaixaTemporada`, `DescontoFidelidade`
- **Observer:** `Reserva` (observável), `Recepcao` (observador)
- **Facade:** `HotelFacade`, `Setor` → `Financeiro`, `Restaurante`, `Lavanderia`
- **Adapter:** `GatewayPagamento` → `PixAdapter` (`ApiPix`), `CartaoAdapter` (`OperadoraCartao`)
- **Command:** `Tarefa`, `SolicitarServicoTarefa`, `CancelarServicoTarefa`, `ServicoQuarto`, `CentralServicos`
- **Chain of Responsibility:** `AprovadorDesconto` → `Atendente`, `Gerente`, `Diretor`

**Fluxo:**

1. **Quarto:** o quarto é criado pela `QuartoFactory` (**Factory Method**), que decide o tipo: Standard, Luxo, Família ou Chalé.
2. **Hospedagem:** o quarto vira uma `HospedagemBasica`, que pode receber serviços extras empilhados, como `CafeDaManha`, `Spa` e `LateCheckout` (**Decorator**). Cada extra soma seu valor ao custo.
3. **Criação da reserva:** o `ReservaBuilder` monta a `Reserva` passo a passo e valida os dados obrigatórios (**Builder**). O usuário que fez a reserva vem da `ConfiguracaoHotel` (**Singleton**).
4. **Preço:** o valor total aplica uma estratégia de preço sobre o custo da hospedagem: `AltaTemporada`, `BaixaTemporada` ou `DescontoFidelidade` (**Strategy**).
5. **Desconto extra:** um desconto pedido pelo hóspede sobe pela cadeia `Atendente` → `Gerente` → `Diretor` até alguém com alçada aprovar (**Chain of Responsibility**).
6. **Ciclo de vida:** a reserva nasce `Pendente` e passa por `Confirmada`, `Check-in realizado` e `Check-out realizado`, ou vai para `Cancelada`. Cada estado define quais ações aceita (**State**).
7. **Notificação:** cada mudança de estado avisa automaticamente a `Recepcao` (**Observer**).
8. **Durante a estadia:** os pedidos de serviço de quarto viram tarefas executadas pela `CentralServicos`, que guarda o histórico e permite desfazer a última (**Command**).
9. **Pagamento:** o valor é pago por Pix ou cartão através de `GatewayPagamento`, que adapta as APIs externas `ApiPix` e `OperadoraCartao` (**Adapter**).
10. **Check-out:** antes de liberar a saída, a `HotelFacade` consulta `Financeiro`, `Restaurante` e `Lavanderia` (**Facade**). Havendo pendência, o check-out é recusado e a reserva continua em `Check-in realizado`.
**Diagrama de classes da aplicação** //TODO: adicionar diagrama de classes da aplicacao inteira quando finalizada

**Diagrama de classes da aplicação:**  \
<img width="3900" height="2430" alt="image" src="https://github.com/user-attachments/assets/3861d341-7c85-4993-a32c-2d7ab1a6eda3" />


## Padrão Singleton

Diagrama de Classes:  \
<img width="600" alt="Padrão Singleton" src="src/main/java/org/trabalhoFinal/docs/diagramaPadroes/diagrama_classes_singleton.png">

## Padrão Factory Method

Diagrama de Classes:  \
<img width="830" alt="Padrão Factory Method" src="src/main/java/org/trabalhoFinal/docs/diagramaPadroes/diagrama_classes_factory.png">

## Padrão Builder

Diagrama de Classes:  \
<img width="830" alt="Padrão Builder" src="src/main/java/org/trabalhoFinal/docs/diagramaPadroes/diagrama_classes_builder.png">

## Padrão State

Diagrama de Classes:  \
<img width="3750" height="1175" alt="image" src="https://github.com/user-attachments/assets/f3dbbbf1-461e-4014-a2b7-f5dbf89d5f7b" />

Diagrama de Estados:  \
<img width="837" height="254" alt="image" src="https://github.com/user-attachments/assets/51c15265-9798-43c7-9d68-0c7df6e7d990" />

## Padrão Decorator

Diagrama de Classes:  \
<img width="830" alt="Padrão Decorator" src="src/main/java/org/trabalhoFinal/docs/diagramaPadroes/diagrama_classes_decorator.png">

## Padrão Strategy

Diagrama de Classes:  \
<img alt="Padrão Strategy" src="src/main/java/org/trabalhoFinal/docs/diagramaPadroes/diagrama_classes_strategy.png">

## Padrão Observer

Diagrama de Classes:  \
<img width="2250" height="1000" alt="image" src="https://github.com/user-attachments/assets/50fd1a29-9820-4f7b-baf9-11b7ed4a568a" />

## Padrão Facade

Diagrama de Classes:  \
<img width="828" height="324" alt="image" src="https://github.com/user-attachments/assets/ac01f40e-4fd4-4de3-9938-5bd9f45a3dfd" />

## Padrão Adapter

Diagrama de Classes:  \
<img alt="Padrão Adapter" src="src/main/java/org/trabalhoFinal/docs/diagramaPadroes/diagrama_classes_adapter.png">

## Padrão Command

Diagrama de Classes:  \
<img width="1051" height="468" alt="image" src="https://github.com/user-attachments/assets/d559ec9a-11dc-4c34-8184-33dd1e7b20e7" />

## Padrão Chain of Responsibility

Diagrama de Classes:  \
<img alt="Padrão Chain of Responsibility" src="src/main/java/org/trabalhoFinal/docs/diagramaPadroes/diagrama_classes_chain.png">
