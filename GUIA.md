# Guia do RoboLabyrinth (Fase 1)

Este guia explica o código em linguagem simples, para o perceberes e o conseguires defender.

**A ideia em três frases:** temos robôs, artefactos, salas, estações e registos de missão. Cada tipo é guardado numa tabela de hash (para encontrar depressa pelo ID) e em árvores Red-Black (para pesquisar por ordem e por intervalos). A classe `BaseDados` garante que as duas coisas estão sempre de acordo.

## 1. Pastas

O código está em `src/main/java/pt/ufp/robolabyrinth`.

| Pasta | O que tem |
| --- | --- |
| `.../modelo` | As entidades: robôs, artefactos, salas, estações e registos |
| `.../estruturas` | A tabela de hash, a árvore Red-Black e a chave da árvore |
| `.../gestao` | A base de dados, um gestor por entidade e o arquivo |
| `.../testes` | Os testes de cada requisito |
| `uml` | Diagramas de classes em PNG |
| `javadoc` | Documentação em HTML: abre `index.html` |
| `testes_output` | O resultado dos testes |
| `dados` | Onde os testes escrevem o arquivo das entidades removidas |
| `libs` | A biblioteca `algs4` |

O `pom.xml` é a receita do Maven: diz que bibliotecas o projeto usa.

## 2. Classes

### `modelo` (R1)

| Classe | O que faz |
| --- | --- |
| `Entidade` | Classe abstrata, mãe de todas. Guarda o ID, que nunca muda. |
| `Robo` | Classe abstrata com o que todos os robôs têm: nome, modelo, bateria, versão, estado e sala. Obriga as filhas a dizer como calculam o consumo. |
| `RoboExplorador` | Robô com sensor. Gasta 0,05 por metro. |
| `RoboTransporte` | Robô que leva artefactos, até um limite de peso. Gasta mais quanto mais carga leva. |
| `Artefacto` | Classe abstrata com descrição, peso, valor científico, perigo e sala. Obriga as filhas a calcular o impacto operacional. |
| `ReliquiaTecnologica` | Artefacto com ano de origem. O impacto é o peso. |
| `CristalEnergetico` | Artefacto com energia. O impacto é o peso mais metade da energia. |
| `MaterialRadioativo` | Artefacto com radiação. O impacto junta peso, o dobro da radiação e o perigo. |
| `Sala` | Sala do labirinto: código, zona, segurança, perigo e data de deteção. |
| `EstacaoManutencao` | Estação instalada numa sala, com potência e data da última revisão. |
| `RegistoMissao` | Regista uma recolha: que robô, que artefacto, em que sala, quando e com que energia. |
| `EstadoRobo`, `TipoZona` | Listas fechadas de valores possíveis (enumerados). |
| `Validacao` | Recusa dados inválidos, como uma bateria de 120%. |

### `estruturas`

| Classe | Req. | O que faz |
| --- | --- | --- |
| `TabelaHash` | R2 | Guarda entidades pelo ID. Usa a `SeparateChainingHashST` da `algs4`. |
| `IndiceOrdenado` | R3 | Guarda entidades ordenadas por um atributo, como a bateria. Usa a `RedBlackBST` da `algs4`. |
| `ChaveComposta` | R3 | A chave da árvore: valor e ID. Permite valores repetidos. |

### `gestao`

| Classe | Req. | O que faz |
| --- | --- | --- |
| `GestorEntidades` | R2, R3, R4 | Parte comum dos gestores: uma tabela de hash e várias árvores, atualizadas em conjunto. |
| `GestorRobos` | R3 a), b), g) | Pesquisas de robôs. Árvores por bateria e por data de versão. |
| `GestorArtefactos` | R3 c), d) | Pesquisas de artefactos. Árvores por valor, peso e perigo. |
| `GestorSalas` | R3 e), f) | Pesquisas de salas. Árvores por data de deteção e perigo. |
| `GestorEstacoes` | R3 | Pesquisas de estações. Árvore por data de revisão. |
| `GestorRegistos` | R3 g) | Pesquisas de registos. Árvores por data e hora e por energia. |
| `Criterios` | R3 | Pequenas comparações usadas nas pesquisas. Um critério a `null` é ignorado. |
| `BaseDados` | R2, R4 | A porta de entrada: é por aqui que se insere, edita e remove. Trata das regras entre entidades. |
| `Arquivo` | R4 | Guarda em memória e num ficheiro de texto o que foi removido. |

### `testes` (R5)

| Classe | O que faz |
| --- | --- |
| `TestesFase1` | A classe que se corre. Chama todas as outras. |
| `TestesR1` a `TestesR4` | Os testes de cada requisito, em funções estáticas. |
| `DadosTeste` | Cria sempre os mesmos dados: 4 salas, 4 robôs, 5 artefactos, 2 estações e 3 registos. |
| `Verificador` | Compara o esperado com o obtido, escreve `[OK]` ou `[FALHOU]` e conta. |

Cada pacote tem ainda um `package-info.java`, que só serve para o descrever no Javadoc.

## 3. Um exemplo do princípio ao fim

Vamos seguir o robô `R2`, a "Mula", dos dados de teste. É um robô de transporte, está na sala `S2`, tem 50% de bateria e leva os artefactos `A1` e `A2`.

### Inserir: `bd.inserirRobo(robo)`

1. A `BaseDados` confirma que a sala do robô está registada, tal como os artefactos que ele já leve. Se não estiverem, lança uma exceção.
2. O gestor tenta pô-lo na **tabela de hash**, com a chave `"R2"`. Se o ID já existir, devolve `false` e não muda nada.
3. O mesmo objeto entra nas duas **árvores** dos robôs: a da bateria, com a chave (50, "R2"), e a da data de versão.

Não há cópias: a tabela e as árvores apontam para o mesmo objeto. (`A1` e `A2` são recolhidos depois, com `registarRecolha`.)

### Mudar a bateria: `bd.editarRobo("R2", r -> r.setBateria(80))`

A parte `r -> r.setBateria(80)` é uma função curta (lambda) que diz o que mudar.

1. O gestor encontra o robô na tabela e aplica a alteração. O `setBateria` recusa valores fora de 0 a 100.
2. A árvore da bateria ainda o tem na posição antiga. Cada `IndiceOrdenado` lembra-se da chave com que guardou cada ID, por isso tira a chave antiga (50, "R2") e põe a nova (80, "R2").
3. Antes, a ordem por bateria era `R3, R1, R2, R4`. Agora é `R3, R1, R4, R2`.

Se a alteração for inválida, o passo 2 corre na mesma (está num `finally`) e o robô não se perde.

### Remover: `bd.removerRobo("R2")`

1. O robô é escrito no **arquivo**.
2. Os registos de missão dele (`M1` e `M2`) são arquivados e removidos.
3. Os artefactos que levava (`A1` e `A2`) ficam na sala onde ele está, a `S2`.
4. O robô sai da tabela de hash e das duas árvores.

No fim, `bd.validarConsistencia()` devolve uma lista vazia: não há problemas.

## 4. Como explicar aos professores

Os caminhos começam em `src/main/java/pt/ufp/robolabyrinth/`, exceto o UML e o Javadoc.

**R1: modelo.** Mostra `uml/diagrama_modelo.png` e `modelo/Robo.java`.
> "Todas as entidades herdam de `Entidade`, que tem o ID. `Robo` e `Artefacto` são abstratas, porque não existe um robô genérico, só exploradores e de transporte. Há polimorfismo: `calcularConsumo` dá resultados diferentes conforme o tipo de robô."

**R2: tabela de hash.** Mostra `estruturas/TabelaHash.java`.
> "Usamos a `SeparateChainingHashST` da `algs4`, com o ID como chave. Como só procuramos por ID exato, não precisamos de ordem. Tem inserir, remover, editar e listar, e há uma tabela por tipo de entidade."

**R3: Red-Black.** Mostra `estruturas/IndiceOrdenado.java` e `gestao/GestorRobos.java`.
> "Cada gestor tem árvores ordenadas pelos atributos mais pesquisados, como a bateria ou o peso. A árvore dá logo o intervalo pedido e os outros critérios filtram esse resultado. Um critério a `null` é ignorado, e assim a mesma função serve para várias combinações."

**R4: consistência.** Mostra `gestao/GestorEntidades.java` e `gestao/BaseDados.java`.
> "A tabela e as árvores guardam o mesmo objeto, e todas as alterações passam pela `BaseDados`. Ao remover, a entidade é arquivada e sai de todas as estruturas. O método `validarConsistencia` confirma que está tudo certo."

**R5: testes.** Mostra `testes/TestesFase1.java` e corre-o.
> "Cada requisito tem uma classe com funções estáticas, que criam os seus dados e mostram o resultado na consola. São 104 verificações. Uma delas usa 2000 artefactos e compara 200 pesquisas da árvore com uma procura um a um."

**R6: Javadoc.** Mostra `javadoc/index.html`.
> "Todas as classes, atributos e métodos estão comentados, incluindo os privados. As páginas HTML foram geradas a partir desses comentários."

## 5. Perguntas prováveis

**1. Porquê hash e Red-Black, e não só uma?**
Cada uma é boa numa coisa. A hash encontra um ID em tempo médio constante, mas não tem ordem. A Red-Black mantém a ordem, por isso responde bem a "robôs com bateria entre 20 e 60".

**2. O que é a `ChaveComposta`?**
É um par (valor, ID). A árvore só guarda um objeto por chave: se a chave fosse só a bateria, dois robôs com 50% chocavam e um substituía o outro. Compara-se primeiro o valor e, se for igual, o ID desempata.

**3. Como se garante a consistência?**
De três formas: as estruturas partilham o mesmo objeto, as alterações passam todas pela `BaseDados`, e o `validarConsistencia` procura erros.

**4. Qual é o custo de cada operação?**
Sendo n o número de entidades e k o número de resultados:

| Operação | Hash | Red-Black |
| --- | --- | --- |
| Procurar por ID | O(1) em média | não se usa |
| Inserir ou remover | O(1) em média | O(log n) |
| Pesquisar um intervalo | O(n) | O((k + 1) log n) |
| Listar | O(n), sem ordem | O(n log n), por ordem |

Na `BaseDados`, remover um robô, artefacto ou sala custa mais, porque também percorre os registos e outras entidades relacionadas.

**5. E se alguém mudar a bateria sem usar a `BaseDados`?**
Os `set` são públicos, por isso é possível, e a árvore fica desatualizada. O `validarConsistencia` deteta-o e uma nova edição pela `BaseDados` corrige. Há um teste para isto, o `testeDetetaErro`.

**6. Porquê uma árvore Red-Black e não uma árvore de pesquisa simples?**
Uma árvore simples pode ficar desequilibrada, por exemplo se os dados entrarem já por ordem, e passar a custar O(n). A Red-Black equilibra-se sozinha e garante O(log n).

**7. Procurar parte de um nome também é rápido?**
Não. A ordem da árvore não ajuda a encontrar texto no meio de um nome, por isso é preciso ver todas as entidades.

**8. O que acontece ao remover uma sala?**
A sala é arquivada, e o mesmo acontece às estações e aos registos dessa sala. Os robôs e artefactos que lá estavam continuam a existir, mas ficam sem sala.

## 6. Como correr os testes

1. Abre a pasta do projeto no IntelliJ e confirma o JDK (21 ou superior) em File > Project Structure > Project.
2. Abre `TestesFase1` e carrega no botão ▶.
3. A última linha tem de ser `TOTAL: 104 passaram, 0 falharam`.

Se o IntelliJ não encontrar a `algs4`, corre uma vez o comando que está em `todo_readme.txt`.
