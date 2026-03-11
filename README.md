# 📌 Annotation @Tabela — Java

Projeto independente demonstrando a criação e uso de uma **custom annotation** `@Tabela` em Java, com leitura em runtime via **Reflection**.

---

## 🏗️ Estrutura do Projeto

```
annotation-tabela/
│
├── src/
│   └── main/
│       └── java/
│           └── com/annotation/
│               │
│               ├── Tabela.java           ← A annotation customizada
│               │
│               ├── model/
│               │   ├── Usuario.java      ← Classe anotada com @Tabela("tb_usuario")
│               │   └── Produto.java      ← Classe anotada com @Tabela("tb_produto")
│               │
│               ├── util/
│               │   └── TabelaUtil.java   ← Lê a annotation via Reflection
│               │
│               └── Main.java             ← Demonstração
│
└── pom.xml
```

---

## 🧩 A Annotation

```java
@Target(ElementType.TYPE)           // aplicável apenas em classes
@Retention(RetentionPolicy.RUNTIME) // visível em tempo de execução
public @interface Tabela {
    String value();                 // nome da tabela
}
```

### Meta-annotations explicadas

| Meta-annotation | Valor usado | Significado |
|---|---|---|
| `@Target` | `ElementType.TYPE` | Só pode ser usada em classes, interfaces e enums |
| `@Retention` | `RetentionPolicy.RUNTIME` | Disponível em runtime via Reflection |

### Outras opções de `@Retention`

| Valor | Quando usar |
|---|---|
| `SOURCE` | Só existe no código-fonte, descartada pelo compilador (ex: `@Override`) |
| `CLASS` | Gravada no `.class` mas não acessível em runtime |
| `RUNTIME` | Acessível em runtime via Reflection — necessário para leitura dinâmica |

---

## ✅ Como usar

### 1. Anotar a classe com o nome da tabela

```java
@Tabela("tb_usuario")
public class Usuario { ... }
```

### 2. Ler o valor em runtime

```java
// Via instância
String tabela = TabelaUtil.getNomeTabela(objeto);

// Via classe
String tabela = TabelaUtil.getNomeTabela(Usuario.class);

// Verificar presença
boolean tem = TabelaUtil.possuiTabela(Usuario.class);
```

---

## ▶️ Como Executar

### Pré-requisitos

- Java 17+
- Maven 3.8+

### Comandos

```bash
# Compilar
mvn compile

# Executar
mvn exec:java -Dexec.mainClass="com.annotation.Main"
```

### Output esperado

```
=== Lendo via instância ===
Tabela de Usuario : tb_usuario
Tabela de Produto : tb_produto

=== Lendo via Class<?> ===
Tabela de Usuario : tb_usuario
Tabela de Produto : tb_produto

=== Verificando presença ===
Usuario tem @Tabela? true
Produto tem @Tabela? true
String  tem @Tabela? false

```

---

## 💡 Por que `value()` e não `nome()`?

Quando o único atributo da annotation se chama `value`, o Java permite a sintaxe curta:

```java
@Tabela("tb_usuario")         // ✅ sintaxe curta — só funciona com "value"
@Tabela(value = "tb_usuario") // ✅ sintaxe explícita — sempre funciona

// Se o atributo fosse "nome()":
@Tabela(nome = "tb_usuario")  // ✅ obrigatório escrever o nome do atributo
@Tabela("tb_usuario")         // ❌ não compila
```


## 📚 Referências

- [Oracle Docs — Annotations](https://docs.oracle.com/javase/tutorial/java/annotations/index.html)
- [Baeldung — Custom Annotations in Java](https://www.baeldung.com/java-custom-annotation)
