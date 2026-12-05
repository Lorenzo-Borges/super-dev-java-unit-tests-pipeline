# Sprint 1 — Operações básicas

## Contexto

A Loja Virtual precisa de uma base confiável para os cálculos mais simples de um pedido, antes de pensar em frete, cupons ou pagamentos. Um erro de centavos aqui se espalha para todo o sistema.

O time de negócio pediu que o sistema responda a quatro perguntas:

- Quanto custa um item quando o cliente leva várias unidades?
- Quanto vale um desconto percentual?
- Quanto o cliente paga no final?
- A quantidade e o valor informados fazem sentido?

**Como a sprint funciona:** primeiro você implementa as regras de negócio. Depois escreve testes automatizados que provam que cada regra funciona. Duração: 75 minutos, em duplas.

## Objetivos de aprendizagem

Ao final da sprint, você deverá ser capaz de:

- explicar onde ficam o código do sistema e o código de teste em um projeto Maven;
- transformar uma regra de negócio em cenários de teste com resultado esperado;
- escrever testes unitários com JUnit 5 organizados em três partes: preparar, executar e verificar;
- executar um teste isolado, um grupo de testes e todos os testes do projeto;
- ler a mensagem de um teste que falhou e entender o que deu errado.

## Requisitos e regras de negócio

O sistema deve atender a cinco requisitos funcionais, cada um governado por regras objetivas.

| Requisito | Descrição |
| --- | --- |
| RF01 | Calcular o subtotal de um item do pedido. |
| RF02 | Calcular o valor de um desconto percentual. |
| RF03 | Calcular o valor final da compra de um item com desconto. |
| RF04 | Validar a quantidade de produtos de um item. |
| RF05 | Validar um valor monetário. |

| Regra | Definição |
| --- | --- |
| RN01 | Subtotal = preço unitário × quantidade. |
| RN02 | Desconto = valor × percentual ÷ 100. Exemplo: 10% de R$ 200,00 = R$ 20,00. |
| RN03 | Valor final = subtotal − desconto calculado sobre o subtotal. |
| RN04 | Todo valor em reais devolvido pelo sistema tem 2 casas decimais (centavos). |
| RN05 | Quantidade válida: número inteiro de 1 a 99, incluindo 1 e 99. |
| RN06 | Valor válido: maior que R$ 0,00 e no máximo R$ 50.000,00. |
| RN07 | Nesta sprint, os cálculos (RN01 a RN03) recebem sempre dados válidos, com percentual entre 0 e 100. O que acontece com dados inválidos não está definido e não deve ser testado. |

A RN07 é proposital. Guarde esta pergunta para o debate: o que deveria acontecer com um pedido de quantidade −5?

## Operações do sistema

O sistema oferece cinco operações. Cada uma recebe informações do pedido e devolve um resultado. Como organizar isso em classes e métodos é decisão da sua dupla.

| Operação | Recebe | Devolve | Regras |
| --- | --- | --- | --- |
| Calcular subtotal | preço unitário (R$) e quantidade | subtotal (R$) | RN01, RN04 |
| Calcular desconto | valor (R$) e percentual | valor do desconto (R$) | RN02, RN04 |
| Calcular valor final | preço unitário (R$), quantidade e percentual de desconto | valor a pagar (R$) | RN01 a RN04 |
| Validar quantidade | quantidade | aceita ou recusada | RN05 |
| Validar valor | valor (R$) | aceito ou recusado | RN06 |

O percentual é informado como número cheio: 10% é informado como 10. A verificação de que tudo funciona é feita pelos testes automatizados, não por mensagens impressas na tela nem por leitura do teclado.

## Critérios de aceitação

O time de negócio aceita a entrega quando estes exemplos funcionam:

- **CA01** — Preço de R$ 10,00 e quantidade 3 resultam em subtotal de R$ 30,00.
- **CA02** — Preço de R$ 10,00, quantidade 3 e desconto de 10% resultam em valor final de R$ 27,00.
- **CA03** — Quantidades 1 e 99 são aceitas; quantidades 0 e 100 são recusadas.
- **CA04** — Valores de R$ 0,01 e R$ 50.000,00 são aceitos; R$ 0,00 é recusado.
- **CA05** — Todo valor em reais tem no máximo 2 casas decimais.

## Cenários de teste

Cada linha da tabela vira um teste. As células marcadas com **?** devem ser calculadas por você, à mão, antes de escrever o teste: o resultado esperado vem da regra de negócio, nunca da execução do sistema.

| ID | Operação | Entrada | Resultado esperado |
| --- | --- | --- | --- |
| ST01 | Calcular subtotal | R$ 10,00 × 3 | R$ 30,00 |
| ST02 | Calcular subtotal | R$ 19,90 × 2 | R$ 39,80 |
| ST03 | Calcular subtotal | R$ 12,50 × 3 | **?** |
| DS01 | Calcular desconto | R$ 100,00 com 10% | R$ 10,00 |
| DS02 | Calcular desconto | R$ 200,00 com 0% | R$ 0,00 |
| DS03 | Calcular desconto | R$ 45,00 com 50% | **?** |
| VF01 | Calcular valor final | R$ 10,00 × 3 com 10% | R$ 27,00 |
| VF02 | Calcular valor final | R$ 25,00 × 4 com 25% | R$ 75,00 |
| VF03 | Calcular valor final | R$ 12,50 × 8 com 15% | **?** |
| QT01 | Validar quantidade | 1 | aceita |
| QT02 | Validar quantidade | 99 | aceita |
| QT03 | Validar quantidade | 0 | recusada |
| QT04 | Validar quantidade | 100 | recusada |
| VV01 | Validar valor | R$ 0,01 | aceito |
| VV02 | Validar valor | R$ 50.000,00 | aceito |
| VV03 | Validar valor | R$ 0,00 | recusado |

**Casos de sucesso** são aqueles em que o sistema calcula ou aceita: todos os cenários ST, DS e VF, além de QT01, QT02, VV01 e VV02.

**Casos de falha** são aqueles em que o sistema recusa a entrada: QT03, QT04 e VV03. Nesses casos, o teste passa quando a recusa acontece.

**Valores-limite** são as fronteiras das regras, onde os erros costumam aparecer:

| Regra | Abaixo do limite (recusa) | Limite inferior (aceita) | Limite superior (aceita) | Acima do limite (recusa) |
| --- | --- | --- | --- | --- |
| RN05 — quantidade | 0 | 1 | 99 | 100 |
| RN06 — valor | R$ 0,00 | R$ 0,01 | R$ 50.000,00 | R$ 50.000,01 |

## Critérios de conclusão

- [ ] As cinco operações estão implementadas e seguem as regras RN01 a RN06.
- [ ] Existe um teste para cada linha da tabela de cenários: 16 testes, incluindo os três calculados à mão.
- [ ] Os testes ficam na pasta de testes da Sprint 1 do projeto.
- [ ] Cada teste verifica um único comportamento, e o nome do teste diz qual.
- [ ] A execução de todos os testes termina sem nenhuma falha.
- [ ] A dupla quebrou uma regra de propósito, viu o teste falhar, leu a mensagem e desfez a alteração.

## Perguntas para debate

1. Você calculou os valores marcados com **?** antes ou depois de rodar o sistema? Que diferença isso faz?
2. Dinheiro tem centavos exatos. O tipo numérico que você escolheu representa centavos com exatidão?
3. Se todos os testes passaram, isso prova que o sistema está correto?
4. O que deveria acontecer com um pedido de quantidade −5? Quem deveria decidir isso: o programador ou o negócio?
