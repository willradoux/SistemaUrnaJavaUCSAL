# Sistema de Urna Eletrônica

Projeto em Java para uma eleição de conselho estudantil. O programa cadastra cinco chapas e quatro candidatos por chapa, recebe votos autorizados pelos mesários e mostra a apuração depois do encerramento.

## Integrantes do grupo

- Benedito Bispo
- Romilton Carvalho Mota Neto
- Willian Nascimento Figueiredo

## Como executar

Instale um JDK e, no terminal aberto na raiz do projeto, rode:

```bash
javac -encoding UTF-8 src/Main.java
java src.Main
```

Também é possível abrir a pasta no IntelliJ IDEA e executar a classe `Main`.

## O que o programa faz

1. Cadastra cinco chapas e seus vinte candidatos. Nomes vazios e repetidos são rejeitados conforme as regras da eleição.
2. Oferece iniciar ou encerrar a votação. A sessão só pode ser aberta uma vez.
3. Recebe votos em candidato, legenda, branco ou nulo. Antes de contar, mostra a escolha e pede confirmação. Corrigir volta ao início do voto sem alterar os totais.
4. Após cada voto confirmado, o mesário escolhe entre atender o próximo eleitor ou encerrar.
5. Depois do encerramento, mostra a chapa vencedora, o candidato mais votado, o desempenho das chapas, o resultado geral e o ranking extra.

O sistema não cadastra eleitores nem verifica quem já votou: essa parte é responsabilidade dos mesários. Os dados existem apenas durante a execução do programa.

## Regras da apuração

- **Voto em candidato:** soma um voto ao candidato. O total da chapa inclui esse voto.
- **Voto de legenda:** soma um voto à chapa, sem escolher candidato.
- **Branco e nulo:** ficam em contadores separados e não pertencem a nenhuma chapa.
- **Votos válidos:** soma dos votos em candidatos e de legenda de todas as chapas.
- **Desempate entre chapas:** maior total; depois, maior votação individual de um candidato da chapa; por fim, menor número de chapa.
- **Empate entre candidatos:** todos os candidatos com a maior votação são exibidos.
- **Percentual de chapa ou candidato:** calculado sobre os votos válidos. No resultado geral, o percentual é calculado sobre todos os votos registrados.

Internamente, os arrays começam no índice `0`. Os números apresentados ao eleitor começam em `1`; por isso o código subtrai `1` ao acessar um array pelo número da chapa ou do candidato.

## Teste rápido

Depois de cadastrar os nomes, inicie a sessão com `1` e registre:

1. Um voto no candidato `1` da chapa `1`.
2. Um voto de legenda na chapa `1`.
3. Um voto em branco.
4. Um voto nulo, escolhendo `9` no menu de votação.

Confirme cada voto com `1`. Entre os votos, escolha `1` para o próximo eleitor. Depois do quarto, escolha `2` para encerrar. Nas consultas, o esperado é: **chapa 1 com 2 votos, 2 válidos, 1 branco, 1 nulo e 4 votos no total**. Para testar a correção, escolha `2` na confirmação de um voto e verifique que ele não entrou na contagem.

## Arquivos

```text
src/Main.java                         Código-fonte da urna
output/pdf/guia-urna-eletronica.pdf   Explicação e fluxogramas das funções
LPA - Atividade Pontuada 2 (1).pdf    Enunciado da atividade
```

Os nomes dos integrantes também estão no início de `src/Main.java`. O PDF explicativo referencia as linhas desta versão do código; se as funções forem reorganizadas, as referências de linha precisarão ser atualizadas.
