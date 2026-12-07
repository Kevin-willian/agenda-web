# Agenda Telefônica

App Android que faz o CRUD de contatos consumindo um web service REST, sem banco local.
Trabalho final de CMP1552. A aula cobriu listar, buscar e inserir; as operações de
remover e atualizar são o que foi pedido no exercício.

## Como funciona

    App Android -> Retrofit -> API REST do Supabase -> PostgreSQL

O Supabase hospeda o Postgres e gera a API REST automaticamente em cima da tabela, então
não existe código de backend neste repositório. O app fala direto com essa API.

A autenticação é por dois headers (`apikey` e `Authorization`) que um interceptor do
OkHttp adiciona em toda requisição, configurado em `RetrofitClient`.

## Estrutura

    model/        Contato, convertido de/para JSON pelo Gson
    service/      interface da API (Retrofit) e configuração do cliente HTTP
    repository/   monta as chamadas e devolve o resultado por callback
    viewmodel/    expõe os dados em LiveData para as telas observarem
    adapter/      liga a lista de contatos à RecyclerView

Telas e a operação de cada uma:

    MainActivity     buscar por ID   GET
    TelaListar       listar todos    GET
    TelaInserir      inserir         POST
    TelaRemover      remover         DELETE
    TelaAtualizar    atualizar       PATCH

## Banco

Tabela `agenda`: `id` (int8, identity, PK), `created_at` (timestamptz), `nome` (text),
`telefone` (text).

RLS está ligado, então a tabela precisa de quatro policies: SELECT, INSERT, UPDATE e
DELETE. Sem a de DELETE ou UPDATE a requisição volta como sucesso e nenhuma linha muda.

## Dois detalhes da API

O Supabase filtra pela query string, não pelo caminho:

    DELETE /rest/v1/agenda?id=eq.5
    PATCH  /rest/v1/agenda?id=eq.5

Por isso o repository monta o filtro como `"eq." + id`. No PATCH o corpo leva só nome e
telefone, com o id nulo, já que o id serve apenas para identificar a linha.

O header `Prefer: return=representation` faz a API devolver as linhas afetadas. É assim
que o app distingue "removeu" de "não achou nada para remover".

## Configuração

A URL e a chave pública ficam em `service/RetrofitClient.java`.

Projeto no plano gratuito do Supabase pausa depois de uma semana sem uso. Se as
requisições pararem de responder, é só despausar no painel.
