# RoboLabyrinth: Fase 1

Base de dados em memória para robôs, artefactos, salas, estações de manutenção e registos de missão. Projeto de AED e POO, Universidade Fernando Pessoa, 2026/27.

**Autores:** Tiago e Rodrigo

## Como executar

1. Abrir esta pasta no IntelliJ IDEA como projeto Maven e escolher um JDK 21 ou superior (File > Project Structure > Project).
2. Só na primeira vez em cada computador: instalar a biblioteca `algs4` no Maven, com o comando que está em `todo_readme.txt`.
3. Executar `pt.ufp.robolabyrinth.testes.TestesFase1`.

A biblioteca `algs4` está em `libs/algs4-1.0.0.0.jar`.

## Organização

O código está em `src/main/java/pt/ufp/robolabyrinth`.

| Pacote | O que tem | Requisitos |
| --- | --- | --- |
| `modelo` | Entidades e hierarquias | R1 |
| `estruturas` | `TabelaHash`, `IndiceOrdenado` (Red-Black) e `ChaveComposta` | R2, R3 |
| `gestao` | `BaseDados`, um gestor por entidade e `Arquivo` | R2, R3, R4 |
| `testes` | Testes estáticos por requisito | R5 |

- `GUIA.md`: explicação do código, passo a passo
- `uml/`: diagramas de classes
- `javadoc/`: documentação (abrir `index.html`) (R6)
- `testes_output/`: resultado dos testes
- `dados/`: onde os testes escrevem o ficheiro de arquivo. Cada teste começa por apagá-lo, por isso a pasta pode ficar vazia no fim

## Como funciona

**Hash (R2).** Cada gestor tem uma tabela ID para entidade, a estrutura principal.

**Red-Black (R3).** Cada gestor tem também uma árvore por atributo mais pesquisado (bateria, peso, data, etc.). Como uma árvore só guarda um valor por chave, a chave é composta: atributo e ID. Assim, dois robôs com a mesma bateria cabem na mesma árvore. Nas pesquisas com vários critérios, a árvore dá o intervalo do atributo principal e os outros critérios são filtrados sobre esse resultado. Um critério a `null` é ignorado.

**Consistência (R4).** A tabela e as árvores guardam o mesmo objeto. As alterações fazem-se pela `BaseDados`, que atualiza todas as estruturas. Ao editar, a entidade sai da posição antiga da árvore e entra na nova. Ao remover, é arquivada em ficheiro e sai de todo o lado:

| Remover | Consequência |
| --- | --- |
| Robô | A carga fica na sala onde ele está; os seus registos são arquivados |
| Artefacto | Sai do robô que o leva; os seus registos são arquivados |
| Sala | Estações e registos da sala são arquivados; robôs e artefactos ficam sem sala |

`validarConsistencia()` devolve a lista de problemas (vazia se estiver tudo bem).

## Desempenho

n = número de entidades; k = número de resultados no intervalo.

| Operação | Hash | Red-Black |
| --- | --- | --- |
| Procurar por ID | O(1) em média | - |
| Inserir ou remover | O(1) em média | O(log n) |
| Listar | O(n), sem ordem | O(n log n), por ordem |
| Intervalo | O(n) | O((k + 1) log n) |
| Procurar parte de um texto | O(n) | O(n log n) |

Listar pela árvore custa O(n log n) porque primeiro se obtêm as chaves e depois se procura cada uma. Procurar parte de um texto obriga a ver todas as entidades. Remover um robô, artefacto ou sala percorre ainda as entidades relacionadas.

## Testes

104 verificações: modelo e validação (R1), operações da hash (R2), árvore e pesquisas a) a g) (R3), consistência e arquivo (R4). Inclui um teste com 2000 artefactos e 1000 edições, em que 200 pesquisas por intervalo são comparadas com uma procura elemento a elemento.
