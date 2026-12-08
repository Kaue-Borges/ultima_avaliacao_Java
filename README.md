# Avaliação 3 - Continuação do campeonato de robos

Boa noite professor, nessa atividade dei continuidade ao sistema de robos da ultima avaliação, dessa vez fiz a parte de salvar os dados dos robos no banco de dados utilizando JDBC e MySQL.

Criei a classe Conexao e a classe RoboDAO, mantive as classes que ja tinha feito na atividade anterior e não adicionei nenhuma opção nova no menu.

Abaixo vou demonstrar os testes que fiz e depois explicar algumas partes do codigo.

## Como executar o projeto

Primeiro precisa executar o banco.sql no MySQL Workbench, depois colocar o usuario e a senha do banco no arquivo banco.properties, deixei um arquivo de exemplo junto com o projeto.

Os comandos que usei no terminal do VS Code foram esses:

```
mkdir -p out
javac -encoding UTF-8 -cp ".;lib/mysql-connector-j-26.10.0.jar" -d out atividadeavaliativa/*.java
java -cp "out;lib/mysql-connector-j-26.10.0.jar" atividadeavaliativa.Main
```

## Cadastro dos robos

Os robos que eu usei nessa atividade foram:

- 22 kaue - ofensivo - ataque 22 defesa 13
- 1 bolsonaro - defensivo - ataque 22 defesa 13
- 2 lula - equilibrado - ataque 22 defesa 12

Abaixo vou mostrar a forma de cadastro dos robos dentro do terminal no VS Code.

Aqui eu cadastrei o primeiro robo, o robo ofensivo:

```
cadastro de robos
1 Cadastrar robo
2 Lista dos robos
3 realizar combate
4 buscar robo
5 recuperar energia
6 rodada geral
7 classificação
8 estatísticas
9 excluir participante
0 Sair
digite a opção: 1
me passa o código do robo: 22
qual o nome do robo? kaue
me passa o ataque do robo: 22
me passa a defesa do robo: 13
qual o tipo do robo? 1 ofensivo, 2 defensivo, 3 equilibrado: 1
robo cadastrado e salvo no banco.
```

Aqui cadastrei o segundo robo, o defensivo:

```
digite a opção: 1
me passa o código do robo: 1
qual o nome do robo? bolsonaro
me passa o ataque do robo: 22
me passa a defesa do robo: 13
qual o tipo do robo? 1 ofensivo, 2 defensivo, 3 equilibrado: 2
robo cadastrado e salvo no banco.
```

E aqui cadastrei o terceiro robo, o equilibrado:

```
digite a opção: 1
me passa o código do robo: 2
qual o nome do robo? lula
me passa o ataque do robo: 22
me passa a defesa do robo: 12
qual o tipo do robo? 1 ofensivo, 2 defensivo, 3 equilibrado: 3
robo cadastrado e salvo no banco.
```

A parte do cadastro continua praticamente igual a da ultima atividade, a diferença é que agora depois de validar os dados do robo eu uso o RoboDAO pra salvar ele no banco.

## Lista dos robos

Depois de cadastrar os 3 robos fui na opção 2 pra ver se todos tinham sido cadastrados.

```
digite a opção: 2

Codigo: 22
Nome: kaue
Tipo: Ofensivo
Ataque: 22
Defesa: 13
Energia atual: 100
Vitórias: 0
Derrotas: 0
Empates: 0
Pontos: 0
Combates realizados: 0
Situação: disponível

Codigo: 1
Nome: bolsonaro
Tipo: Defensivo
Ataque: 22
Defesa: 13
Energia atual: 100
Vitórias: 0
Derrotas: 0
Empates: 0
Pontos: 0
Combates realizados: 0
Situação: disponível

Codigo: 2
Nome: lula
Tipo: Equilibrado
Ataque: 22
Defesa: 12
Energia atual: 100
Vitórias: 0
Derrotas: 0
Empates: 0
Pontos: 0
Combates realizados: 0
Situação: disponível
```

Agora quando seleciono a opção 2 os robos são buscados do banco, não ficam mais salvos só no ArrayList igual na ultima atividade.

## Combate entre os robos

Primeiro tentei fazer um combate com um codigo que não existia pra ver se a validação ainda estava funcionando.

```
digite a opção: 3
me passa o código do primeiro robo: 13
me passa o código do segundo robo: 2
não deu pra fazer: não consegui encontrar os robos.
```

Depois fiz o combate entre bolsonaro e lula, defensivo contra equilibrado.

```
digite a opção: 3
me passa o código do primeiro robo: 1
me passa o código do segundo robo: 2
a luta vai ser entre bolsonaro e lula
o robo bolsonaro vai começar atacando.
rodada 1
bolsonaro atacou lula
dano: 10
A energia do lula é: 90
lula atacou bolsonaro
dano: 6
A energia do bolsonaro é: 94
rodada 2
bolsonaro atacou lula
dano: 15
A energia do lula é: 75
lula atacou bolsonaro
dano: 11
A energia do bolsonaro é: 83
rodada 3
bolsonaro atacou lula
dano: 10
A energia do lula é: 65
lula atacou bolsonaro
dano: 6
A energia do bolsonaro é: 77
rodada 4
bolsonaro atacou lula
dano: 15
A energia do lula é: 50
lula atacou bolsonaro
dano: 11
A energia do bolsonaro é: 66
rodada 5
bolsonaro atacou lula
dano: 10
A energia do lula é: 40
lula atacou bolsonaro
dano: 6
A energia do bolsonaro é: 60
o vencedor é bolsonaro
Finish HIMMM
```

Não mudei a parte de calcular o dano dos robos, continua igual a ultima atividade, o que mudei foi que quando acaba a luta eu salvo a energia, pontos, vitorias, derrotas e empates dos dois robos no banco.

## Buscar robo

Depois da luta fui buscar o lula pra ver se os dados dele tinham sido atualizados no banco.

```
digite a opção: 4
me passa o código do robo: 2
Codigo: 2
Nome: lula
Tipo: Equilibrado
Ataque: 22
Defesa: 12
Energia atual: 40
Vitórias: 0
Derrotas: 1
Empates: 0
Pontos: 0
Combates realizados: 1
Situação: disponível
```

Como da pra ver ele ficou com 40 de energia e 1 derrota, certinho conforme o combate anterior.

## Recuperação de energia

Primeiro tentei recuperar 20 de energia do lula, mas ele não tinha pontos pra recuperar.

```
digite a opção: 5
me passa o código do robo: 2
quanto de energia você quer recuperar? 20
não deu pra fazer: esse robo não tem pontos suficientes pra recuperar essa energia.
```

Depois fiz a recuperação do bolsonaro.

```
digite a opção: 5
me passa o código do robo: 1
quanto de energia você quer recuperar? 20
energia recuperada, já salvei no banco.
```

O bolsonaro tinha 60 de energia, ai recuperou 20 e ficou com 80, como ele tinha 3 pontos gastou 2 pra recuperar e ficou com 1 ponto.

Só salvo os dados no banco se o robo conseguir recuperar a energia, se não tiver pontos suficientes não muda nada.

## Rodada geral

Depois fiz uma rodada geral com os 3 robos que estavam cadastrados.

```
digite a opção: 6
as lutas dessa rodada vão ser essas:
bolsonaro x kaue
a luta vai ser entre bolsonaro e kaue
o robo kaue vai começar atacando.
rodada 1
kaue atacou bolsonaro
dano: 11
A energia do bolsonaro é: 69
bolsonaro atacou kaue
dano: 9
A energia do kaue é: 91
rodada 2
kaue atacou bolsonaro
dano: 16
A energia do bolsonaro é: 53
bolsonaro atacou kaue
dano: 14
A energia do kaue é: 77
rodada 3
kaue atacou bolsonaro
dano: 11
A energia do bolsonaro é: 42
bolsonaro atacou kaue
dano: 9
A energia do kaue é: 68
rodada 4
kaue atacou bolsonaro
dano: 16
A energia do bolsonaro é: 26
bolsonaro atacou kaue
dano: 14
A energia do kaue é: 54
rodada 5
kaue atacou bolsonaro
dano: 11
A energia do bolsonaro é: 15
bolsonaro atacou kaue
dano: 9
A energia do kaue é: 45
o vencedor é kaue
Finish HIMMM

um ponto de folga salvo para lula
rodada geral finalizada e salva.
```

Como tinha 3 robos o lula ficou de folga e ganhou 1 ponto, o kaue ganhou a luta e o bolsonaro ficou com 15 de energia.

Na parte da rodada geral eu salvo cada combate separado, pq se der erro em uma luta não pode apagar os resultados das lutas que ja aconteceram, e o ponto de folga só é salvo depois que termina todos os combates.

## Classificação

Depois das lutas fui na opção 7 pra ver como ficou a classificação.

```
digite a opção: 7
1º | 22 | kaue | Ofensivo | pontos: 3 | vitórias: 1 | derrotas: 0 | empates: 0 | energia: 45
2º | 1 | bolsonaro | Defensivo | pontos: 1 | vitórias: 1 | derrotas: 1 | empates: 0 | energia: 15
3º | 2 | lula | Equilibrado | pontos: 1 | vitórias: 0 | derrotas: 1 | empates: 0 | energia: 40
```

O kaue ficou em primeiro pq tinha 3 pontos, o bolsonaro e o lula tinham 1 ponto cada mas o bolsonaro tinha 1 vitoria então ficou em segundo.

A parte de classificar os robos continua igual, só que agora eu busco os dados do banco pra fazer isso.

## Estatísticas

```
digite a opção: 8
Quantidade de robos: 3
Média de energia: 33,33
Robos em recuperação:
1 - bolsonaro
Maior aproveitamento:
kaue: 100,00%
```

O bolsonaro ficou em recuperação pq ficou com menos de 30 de energia e o kaue ficou com 100% de aproveitamento pq lutou uma vez e ganhou.

## Exclusão dos robos

Primeiro tentei excluir o bolsonaro pra ver se a regra de exclusão ainda estava funcionando.

```
digite a opção: 9
me passa o código do robo: 1
não deu pra fazer: esse robo já lutou, então não dá pra excluir ele.
```

Depois cadastrei outro robo só pra testar a exclusão de um robo que nunca lutou.

```
digite a opção: 1
me passa o código do robo: 99
qual o nome do robo? Neymar
me passa o ataque do robo: 22
me passa a defesa do robo: 13
qual o tipo do robo? 1 ofensivo, 2 defensivo, 3 equilibrado: 1
robo cadastrado e salvo no banco.
```

Fui na opção 2 e o Neymar apareceu na lista.

```
Codigo: 99
Nome: Neymar
Tipo: Ofensivo
Ataque: 22
Defesa: 13
Energia atual: 100
Vitórias: 0
Derrotas: 0
Empates: 0
Pontos: 0
Combates realizados: 0
Situação: disponível
```

Depois exclui ele.

```
digite a opção: 9
me passa o código do robo: 99
robo excluído do campeonato.
```

Listei os robos novamente e o Neymar não apareceu mais, ficaram só os 3 robos que tinha cadastrado antes.

## Teste de codigo duplicado

Tentei cadastrar outro robo usando o codigo 22 que ja era do kaue, o sistema não deixou e retornou isso:

```
não deu pra fazer: já tem um robo com esse código.
```

Fiz a validação no Java e também deixei o codigo como chave primaria na tabela, então o proprio banco não deixa ter 2 robos com o mesmo codigo.

## Teste de fechar e abrir o programa

Fechei o programa pra ver se os dados iam continuar salvos.

```
digite a opção: 0
saindo do programa.
```

Depois abri novamente usando esse comando no terminal:

```
java -cp "out;lib/mysql-connector-j-26.10.0.jar" atividadeavaliativa.Main
```

Fui na opção 2 e os dados que estavam salvos foram esses:

```
digite a opção: 2

Codigo: 22
Nome: kaue
Tipo: Ofensivo
Ataque: 22
Defesa: 13
Energia atual: 45
Vitórias: 1
Derrotas: 0
Empates: 0
Pontos: 3
Combates realizados: 1
Situação: disponível

Codigo: 1
Nome: bolsonaro
Tipo: Defensivo
Ataque: 22
Defesa: 13
Energia atual: 15
Vitórias: 1
Derrotas: 1
Empates: 0
Pontos: 1
Combates realizados: 2
Situação: em recuperação

Codigo: 2
Nome: lula
Tipo: Equilibrado
Ataque: 22
Defesa: 12
Energia atual: 40
Vitórias: 0
Derrotas: 1
Empates: 0
Pontos: 1
Combates realizados: 1
Situação: disponível
```

Como da pra ver os robos continuaram com os mesmos dados, não voltaram com 100 de energia e 0 pontos quando abri o programa.

Antes quando fechava o programa perdia os dados pq ficavam no ArrayList, agora ficam salvos no banco.

## Teste de falha durante o combate

Pra fazer o teste de falha que foi pedido no enunciado usei esse comando no terminal:

```
java -Dteste.falhaCombate=true -cp "out;lib/mysql-connector-j-26.10.0.jar" atividadeavaliativa.Main
```

Antes de fazer o combate listei os robos pra ver como estavam os dados deles.

kaue:
- energia 45
- pontos 3
- vitorias 1
- derrotas 0
- empates 0

lula:
- energia 40
- pontos 1
- vitorias 0
- derrotas 1
- empates 0

Depois tentei fazer um combate entre o kaue e o lula usando os codigos 22 e 2.

O sistema retornou isso:

```
deu erro no banco: falha controlada após a primeira atualização.
confere os dados pela listagem antes de tentar de novo.
```

Depois fui na opção 2 novamente pra ver se tinha mudado alguma coisa.

```
Codigo: 22
Nome: kaue
Tipo: Ofensivo
Ataque: 22
Defesa: 13
Energia atual: 45
Vitórias: 1
Derrotas: 0
Empates: 0
Pontos: 3
Combates realizados: 1
Situação: disponível

Codigo: 2
Nome: lula
Tipo: Equilibrado
Ataque: 22
Defesa: 12
Energia atual: 40
Vitórias: 0
Derrotas: 1
Empates: 0
Pontos: 1
Combates realizados: 1
Situação: disponível
```

Coloquei aqui só os 2 robos que iam lutar, mas o bolsonaro também continuou com os mesmos dados.

Mesmo dando erro depois de atualizar o primeiro robo nenhum dos dois ficou com os dados alterados.

Fechei e abri o programa mais uma vez pra ter certeza que não tinha mudado nada no banco, e todos continuaram com os mesmos dados.

## Agora vou explicar algumas partes do codigo

### Como fiz o banco de dados

Criei o banco campeonato_robos e dentro dele criei a tabela robo.

Não precisei criar uma tabela pra cada tipo de robo pq todos tem os mesmos atributos, o que muda é a forma que cada um se comporta na luta.

Na tabela coloquei o codigo, nome, tipo, ataque, defesa, energia, vitorias, derrotas, empates e pontos.

Usei o codigo como chave primaria e coloquei as restrições nos campos pra não deixar salvar dados invalidos.

Pra ver os dados que estão salvos no banco da pra usar esses comandos no MySQL Workbench:

```
USE campeonato_robos;

SELECT * FROM robo;
```

### Classe Conexao

Criei essa classe pra fazer a conexão do Java com o banco de dados usando JDBC.

Deixei os dados da conexão no banco.properties, assim não preciso ficar colocando o usuario e a senha dentro do codigo.

Deixei um arquivo de exemplo junto com o projeto pra configurar a conexão, sem a minha senha.

### Classe RoboDAO

Criei essa classe pra deixar todos os comandos SQL em um lugar só.

Usei o INSERT pra cadastrar os robos, o SELECT pra buscar e listar, o UPDATE pra atualizar os dados e o DELETE pra excluir.

Também usei o PreparedStatement pra passar os valores pros comandos SQL.

As regras de combate e as validações continuam nas classes que ja tinha feito, não coloquei essas regras dentro do RoboDAO, ele fica responsável pela parte do banco.

Também faço o fechamento das conexões, comandos e resultados das consultas depois de usar eles.

### Como fiz pra buscar os robos do banco

Quando busco um robo do banco preciso saber qual o tipo dele pq o Robo é abstract, não da pra dar new Robo.

Então vejo qual o tipo que ta salvo no banco, se é ofensivo crio um RoboOfensivo, se é defensivo crio um RoboDefensivo e se é equilibrado crio um RoboEquilibrado.

Depois recupero a energia, pontos, vitorias, derrotas e empates que estavam salvos.

Precisei fazer isso pq se só criasse um robo novo ele ia voltar com 100 de energia e 0 pontos mesmo ja tendo lutado.

Continuo usando o ArrayList<Robo> quando preciso trabalhar com varios robos.

### Onde mantive a herança

O Robo continua abstract, não da pra dar new Robo, só nos filhos.

O RoboOfensivo, RoboDefensivo e RoboEquilibrado continuam fazendo extends Robo e usando o super.

Não repeti os atributos nos filhos, tudo continua no Robo, por isso também não precisei criar uma tabela pra cada tipo.

### Onde mantive o polimorfismo

No Robo continua tendo o ataqueDoGolpe() e o reduzirDanoRecebido().

O ofensivo sobrescreve o ataqueDoGolpe() com @Override e soma 5.

O defensivo sobrescreve o reduzirDanoRecebido() com @Override e tira 3 (minimo 2).

O equilibrado usa o comportamento do Robo mesmo.

O calcularDano() continua chamando esses metodos e o Java escolhe o certo de cada robo.

Não usei if de tipo pra calcular o dano, só precisei verificar o tipo na hora de buscar o robo do banco pra saber qual classe criar.

### Onde mantive o encapsulamento

Todos os atributos do Robo continuam private, pra pegar os valores uso os get (getNome, getAtaque, getPontos...).

A energia continua mudando pelos metodos responsáveis por receber dano e recuperar energia.

Os pontos, vitorias, derrotas e empates continuam sendo alterados pelos metodos responsáveis por isso.

Na hora de buscar os dados do banco também preciso recuperar esses valores, mas não precisei deixar os atributos public pra fazer isso.

As validações de ataque, defesa e energia continuam nas classes dos robos.

### Como fiz a parte das transações

Quando acaba uma luta preciso atualizar os 2 robos no banco.

O problema é que se atualizar o primeiro robo e der erro antes de atualizar o segundo, um robo vai ficar com os dados novos e o outro com os dados antigos.

Pra resolver isso usei o setAutoCommit(false), assim o banco não salva cada alteração de forma definitiva automaticamente.

Depois de atualizar os 2 robos uso o commit() pra confirmar as alterações.

Se der algum erro uso o rollback() pra desfazer as alterações que fiz naquela transação.

Depois que da erro não continuo usando os objetos que foram alterados na luta, busco os dados do banco novamente.

Na rodada geral fiz a mesma coisa, só que cada luta tem sua propria transação, então se der erro em uma luta não perco as outras que ja foram salvas.

O ponto de folga só salvo depois que termina todas as lutas.

Foi dessa forma que fiz a parte de persistência do campeonato, mantendo o que ja tinha feito nas atividades anteriores e sem precisar adicionar novas opções no menu.
