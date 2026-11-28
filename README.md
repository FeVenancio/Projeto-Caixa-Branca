
# Projeto de Caixa Branca — Autenticação JDBC

## 1. Sobre o projeto

Este projeto foi desenvolvido com o objetivo de aplicar técnicas de teste de caixa branca em um sistema de autenticação utilizando Java e JDBC.

O trabalho utiliza como ponto de partida um código disponibilizado pelo professor, realizando uma análise de sua estrutura, identificando problemas e desenvolvendo uma versão revisada.

## 2. Objetivos

- Analisar o funcionamento interno do código.
- Identificar falhas e possíveis vulnerabilidades.
- Elaborar diagramas de fluxo.
- Calcular a complexidade ciclomática.
- Identificar caminhos independentes.
- Implementar melhorias no código.
- Executar testes para verificar os resultados.

## 3. Organização dos arquivos

| Pasta/Arquivo | Descrição |
|---|---|
| `original` | Código original do professor. |
| `revisado` | Código com as melhorias implementadas. |
| `testes` | Arquivos utilizados na execução dos testes. |
| `diagramas` | Diagramas de fluxo dos métodos analisados. |
| `evidencias` | Capturas de tela dos testes e conexões. |
| `PLANO_DE_TESTE.xlsx` | Planilha de análise estática. |

## 4. Análise do código original

A análise estática identificou problemas que poderiam afetar a segurança, a manutenção e o funcionamento da aplicação.

Os principais pontos encontrados foram:

- Possibilidade de injeção de SQL.
- Ausência de validação adequada dos campos.
- Tratamento incorreto de exceções.
- Falta de fechamento dos recursos de banco de dados.
- Credenciais de acesso expostas no código.
- Falhas no controle do estado da autenticação.
- Ausência de documentação suficiente.

## 5. Diagramas e complexidade ciclomática

Foram analisados os métodos `abrirConexao()` e `autenticar()` por meio de diagramas de fluxo.

A complexidade ciclomática foi calculada utilizando a fórmula:

`V(G) = E - N + 2P`

| Método | Complexidade |
|---|---:|
| `abrirConexao()` | 2 |
| `autenticar()` | 3 |

Também foram identificados os caminhos independentes utilizados como referência para os testes.

## 6. Melhorias realizadas

Na implementação revisada, foram aplicadas melhorias para tornar o sistema mais seguro e organizado:

- Uso de `PreparedStatement` para proteger as consultas SQL.
- Validação dos dados informados pelo usuário.
- Melhor tratamento de exceções.
- Uso de `try-with-resources` para fechar automaticamente os recursos JDBC.
- Limpeza do estado da autenticação a cada tentativa.
- Adequação da conexão ao SQL Server.

## 7. Testes executados

Foram realizados cinco testes para verificar diferentes situações da autenticação.

| Teste | Cenário | Resultado esperado |
|---|---|---|
| CT01 | Login com dados corretos | Autenticação aprovada |
| CT02 | Senha incorreta | Autenticação negada |
| CT03 | Usuário inexistente | Autenticação negada |
| CT04 | Campos vazios | Entrada rejeitada |
| CT05 | Nova tentativa após login | Estado anterior limpo |

Os testes foram executados utilizando o banco de dados SQL Server e dados cadastrados para validação.

**Resultado:** os cinco testes foram executados com sucesso.

## 8. Comparação entre as versões

O código original apresentava problemas de segurança, validação e gerenciamento de recursos.

A versão revisada implementou soluções para esses problemas, melhorando a organização e a confiabilidade do processo de autenticação.

## 9. Evidências

Os registros da execução dos testes e da conexão com o banco de dados estão disponíveis na pasta `evidencias`.

Os diagramas elaborados estão disponíveis na pasta `diagramas`.

## 10. Conclusão

O desenvolvimento deste trabalho permitiu aplicar conceitos de teste de caixa branca e compreender a importância da análise da estrutura interna do código.

A revisão da implementação e a execução dos testes contribuíram para identificar falhas, corrigir problemas e melhorar a segurança e o funcionamento do sistema.
