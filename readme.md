## Inserindo novos testes
1 - Crie um novo arquivo .txt na pasta tests

2 - Insira os comandos

3 - Crie um novo objeto da classe Tests na Main.java e chame o método run
    Tests testX = new Tests(bucketCapacity, "tests//test_example.txt");
    testX.runTest();

### Comandos
insert - insert KEY VALUE
search - search KEY
remove - remove KEY

## Criando novas visualizações com Graphviz
1 - Rode o comando "cd "c:\Users\USUARIO\Implementacao-Hash-Extensivel\" ; if ($?) { javac Main.java } ; if ($?) { java Main }" no terminal. Verifique se o PATH até o projeto está correto.

2 - Rode o comando alterando os dados "dot -Tpng tests//NOME_DO_TESTE_output.dot -o graphs//NOME_DO_TESTE_output.png "

3 - Vizualize a imagem na pasta graphs/
