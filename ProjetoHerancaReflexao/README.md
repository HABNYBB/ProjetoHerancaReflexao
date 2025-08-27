# Atividade de Herança e Reflexão em Java

## 👨‍🎓 Aluno
**Habny Gabriel**

---

## 📌 Descrição da Atividade
Implementar as classes `Pessoa`, `Avo`, `Pai` e `Filho` em **Java**, aplicando conceitos de **herança** e **polimorfismo**, além de criar uma classe de **reflexão** para listar atributos, métodos e construtores de uma instância recebida, incluindo os herdados.

**Regras:**
- `Pessoa` deve ser uma classe abstrata, possuir um atributo com getter/setter e o método abstrato `getTipoVoz()`.
- `Avo`, `Pai` e `Filho` devem herdar de `Pessoa`, cada um com um atributo adicional (com getter/setter) e a sobrescrita do método `getTipoVoz()`.
- Criar a classe `Reflexao` para listar:
  - Atributos
  - Métodos
  - Construtores  
  (sem utilizar diretamente `getMethods()` ou `getFields()`).
- Cada método deve ter **uma única responsabilidade**.

---

## 📂 Estrutura de Pastas
```
ProjetoHerancaReflexao/
 └── src/
      └── br/com/aluno/
           ├── Pessoa.java
           ├── Avo.java
           ├── Pai.java
           ├── Filho.java
           ├── Reflexao.java
           └── Main.java
```

---

## ▶️ Como Executar no IntelliJ IDEA
1. Abra o IntelliJ IDEA.
2. Vá em **File > New > Project > Java**.
3. Crie a pasta `src` e dentro crie o pacote `br.com.aluno`.
4. Adicione os arquivos fornecidos (`Pessoa.java`, `Avo.java`, etc.).
5. Clique com o botão direito em `Main.java` → **Run 'Main.main()'**.
6. O console exibirá a listagem de atributos, métodos e construtores, além do tipo de voz de cada classe.

---

## 📊 Exemplo de Saída
```
=== ATRIBUTOS de Filho ===
- idade (int)
- nome (String)

=== MÉTODOS de Filho ===
- getIdade
- setIdade
- getTipoVoz
- getNome
- setNome

=== CONSTRUTORES de Filho ===
- public br.com.aluno.Filho(java.lang.String,int)

Tipo de voz do avô: Voz grave e calma
Tipo de voz do pai: Voz firme
Tipo de voz do filho: Voz jovem
```

---

## 🔗 Repositório no GitHub
👉 [Link do repositório aqui](https://github.com/SEU-USUARIO/ProjetoHerancaReflexao)
