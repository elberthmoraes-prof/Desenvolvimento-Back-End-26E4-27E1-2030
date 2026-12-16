# ☕ CafeteriaApp — Projeto de apoio ao Assessment

Este projeto foi desenvolvido ao longo da disciplina **Fundamentos de Desenvolvimento com Java** como base prática para os principais conceitos trabalhados em aula.

A proposta do projeto não é representar uma solução pronta para o Assessment, mas servir como **referência de estudo**, mostrando como diferentes recursos da linguagem Java podem ser aplicados e integrados progressivamente.

---

## 🎯 Objetivo

Ao longo das aulas, o projeto evoluiu de exemplos simples de lógica e estruturas básicas para uma aplicação com:

- orientação a objetos;
- herança;
- polimorfismo;
- interfaces;
- tratamento de exceções;
- arquivos;
- arrays;
- busca binária;
- Collections;
- expressões lambda;
- filtros;
- persistência em JSON.

A ideia é que cada aluno utilize os conceitos estudados para construir sua própria solução, adaptada ao domínio escolhido no Assessment.

---

# 🧭 Evolução do projeto

O projeto foi construído seguindo uma evolução semelhante a esta:

```text
fundamentos Java
        ↓
métodos
        ↓
classes e objetos
        ↓
encapsulamento
        ↓
enum e record
        ↓
herança
        ↓
classe abstrata
        ↓
polimorfismo
        ↓
interfaces
        ↓
exceptions
        ↓
arquivos
        ↓
arrays e matriz
        ↓
busca binária
        ↓
Collections
        ↓
interface funcional
        ↓
lambda
        ↓
filtros
        ↓
JSON
        ↓
integração
```

---

# ✅ Conteúdos estudados

## 1. Ambiente Java

- JDK 21
- JVM
- bytecode
- compilação e execução
- método `main`
- `System.getProperty()`
- execução pela IDE e terminal

---

## 2. Fundamentos da linguagem

- tipos primitivos
- operadores
- `Scanner`
- `if / else`
- `switch`
- `for`
- `while`
- `do-while`
- sentinela
- contadores
- acumuladores

---

## 3. Strings e métodos

- `String`
- `split()`
- `trim()`
- normalização de dados
- `Character`
- `printf`
- métodos
- parâmetros
- retorno
- sobrecarga

---

## 4. Orientação a Objetos

- classes
- objetos
- construtores
- `this`
- encapsulamento
- atributos `private`
- getters
- setters
- `enum`
- `record`
- `static`
- composição

---

## 5. Herança e polimorfismo

- `extends`
- `super`
- classe abstrata
- método abstrato
- `@Override`
- subclasses concretas
- polimorfismo

Exemplos utilizados no projeto:

```text
Pedido
├── PedidoPadrao
└── PedidoExpresso
```

---

## 6. Interfaces

- criação de interfaces
- `implements`
- contratos comuns
- polimorfismo por interface
- interface funcional

---

## 7. Exceptions

- `Exception`
- exception personalizada
- `throw`
- `throws`
- `try`
- `catch`
- `finally`

Também foram estudados:

- fluxo de sucesso;
- fluxo de erro;
- tratamento de regras de negócio inválidas.

---

## 8. Arquivos

- `FileWriter`
- gravação em arquivo texto
- `try-with-resources`
- fechamento automático de recursos

---

## 9. Arrays e busca

- arrays unidimensionais
- arrays bidimensionais
- linha e coluna
- percorrer matrizes
- dados ordenados
- busca binária iterativa
- `while`
- início
- fim
- posição central
- `compareTo()`

---

## 10. Java Collections Framework

Foram estudadas estruturas como:

```java
List<Pedido>
```

```java
ArrayList<Pedido>
```

```java
Map<String, String>
```

```java
HashMap<String, String>
```

Principais operações:

- `add()`
- `get()`
- `remove()`
- `size()`
- `put()`
- `get()`
- `getOrDefault()`
- `keySet()`
- `values()`
- `Collections.sort()`

---

# 🔎 Interface funcional, lambda e filtros

Uma interface funcional possui apenas um método abstrato.

Exemplo:

```java
@FunctionalInterface
public interface CriterioPedido {

	boolean testar(Pedido pedido);
}
```

Uma expressão lambda pode implementar esse contrato:

```java
CriterioPedido urgente =
		pedido ->
			pedido.getPrioridade()
				== Prioridade.URGENTE;
```

Outro critério:

```java
CriterioPedido valorAlto =
		pedido ->
			pedido.getValor() > 20;
```

Esses critérios podem ser utilizados por um método reutilizável de filtro.

A ideia central é:

```text
coleção
+
critério
↓
coleção filtrada
```

---

# 🌊 Stream API

Como evolução opcional dos filtros desenvolvidos manualmente, também pode ser utilizada a Stream API.

Exemplo:

```java
List<Pedido> urgentes =
		listaPedidos
			.stream()
			.filter(
				pedido ->
					pedido.getPrioridade()
						== Prioridade.URGENTE
			)
			.toList();
```

O uso de `stream().filter()` é apresentado como aprofundamento e não substitui a importância de compreender a lógica do filtro.

---

# 💾 Persistência em JSON

Para persistência estruturada dos dados, utilizamos a biblioteca **Jackson**.

O fluxo principal é:

```text
objetos Java
↓
Jackson
↓
JSON
```

e:

```text
JSON
↓
Jackson
↓
dados Java
```

Classe principal:

```java
ObjectMapper
```

Gravação:

```java
mapper.writeValue(
		new File("pedidos.json"),
		dados
);
```

Leitura:

```java
PedidoDados[] dados =
		mapper.readValue(
				new File("pedidos.json"),
				PedidoDados[].class
		);
```

---

# 📦 Record para persistência e resumo

Um `record` pode representar dados de forma simples.

Exemplo de persistência:

```java
public record PedidoDados(
		String codigo,
		String cliente,
		int quantidade,
		double valor,
		Prioridade prioridade) {
}
```

Exemplo de resumo:

```java
public record ResumoPedidos(
		int totalPedidos,
		int urgentes,
		double valorTotal) {
}
```

---

# 🧩 Relação com o Assessment

## Questões 1 a 10

Os conteúdos necessários foram estudados e praticados ao longo das aulas.

Entre eles:

- fundamentos da linguagem;
- métodos;
- Strings;
- arrays;
- orientação a objetos;
- herança;
- polimorfismo;
- interfaces;
- exceptions;
- arquivos;
- array bidimensional;
- busca binária.

---

## Questão 11

Conteúdos trabalhados:

- Collections Framework;
- `List`;
- `ArrayList`;
- `Map`;
- consultas e contagens;
- ordenação;
- lambda;
- JSON;
- Jackson;
- gravação;
- leitura;
- reconstrução de dados;
- `record` de resumo.

---

## Questão 12

Conteúdos trabalhados:

- interface funcional;
- expressões lambda;
- diferentes critérios;
- método reutilizável de filtro;
- coleção filtrada.

Como aprofundamento, podem ser utilizados:

- `record` de destaque;
- pattern matching;
- `stream().filter()`.

---

## Questão 13

A questão final não introduz um novo recurso da linguagem.

O objetivo é integrar funcionalidades já construídas.

Exemplo de fluxo:

```text
Cadastrar
↓
Listar
↓
Executar regra
↓
Filtrar
↓
Resumo
↓
Salvar JSON
↓
Carregar JSON
```

O menu final deverá reutilizar as classes e métodos criados nas etapas anteriores.

---

# ⚠️ Importante sobre o Assessment

Este repositório é um **material de apoio**.

O aluno deve:

- escolher ou adaptar seu próprio domínio;
- compreender todo o código entregue;
- implementar as regras específicas do seu sistema;
- testar sua solução;
- justificar suas decisões;
- produzir seu próprio relatório;
- demonstrar o projeto no vídeo obrigatório.

O código apresentado em aula não deve ser tratado como uma solução integral do Assessment.

---

# 🤖 Uso de Inteligência Artificial

O Assessment permite IA como apoio para:

- compreensão de conceitos;
- interpretação de erros;
- revisão de código;
- geração de casos de teste;
- comparação de alternativas;
- apoio à depuração.

O aluno continua responsável por:

- compreender;
- explicar;
- modificar;
- testar;
- defender tecnicamente todo o código entregue.

Consulte sempre as regras completas do Assessment sobre o uso de IA.

---

# 🚀 Reta final

Ao final das aulas, todos os conceitos obrigatórios necessários para o desenvolvimento do Assessment foram apresentados.

A etapa final é:

```text
adaptar ao domínio
↓
implementar
↓
integrar
↓
testar
↓
revisar
↓
documentar
↓
entregar
```

Mais importante do que apenas fazer o sistema funcionar é compreender **como e por que cada recurso foi utilizado**.