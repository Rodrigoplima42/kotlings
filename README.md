<p align="center">
  <img src="logo.svg" alt="kotlings" width="440">
</p>

100 exercícios curtos para aprender o básico de Kotlin, do primeiro println às
corrotinas. Cada um é um programa quebrado ou incompleto: você conserta, salva e vê
o resultado na hora.

> [!IMPORTANT]
> - **Tudo aqui foi gerado por IA:** o código, os exercícios, as soluções, as
>   dicas, a teoria, a logo e este texto, com o Claude Code, da Anthropic. Pode
>   haver erros.
> - **Só funciona em Linux.**
> - **Inspirado no [rustlings](https://github.com/rust-lang/rustlings)**, os exercícios
>   de Rust que deram origem à ideia. Este projeto não é oficial nem tem ligação
>   com ele, nem com a JetBrains, que criou o Kotlin.

Precisa do Kotlin 2.4 ou mais novo, com o comando `kotlinc`, e do JDK 25 ou mais
novo, que o Kotlin usa para rodar. Não há mais nada para instalar: as corrotinas já
vêm com o `kotlinc`.

As distribuições costumam não ter o Kotlin, ou ter um antigo. O
[SDKMAN](https://sdkman.io) instala os dois:

```sh
sdk install java
sdk install kotlin
```

Também dá para usar o [mise](https://mise.jdx.dev):

```sh
mise use -g java@temurin-25 kotlin@latest
```

**Para ler ou imprimir:** a teoria deste curso também está em uma [apostila em PDF](https://github.com/Rodrigoplima42/buglings-curse/blob/main/pdf/apostila-kotlin.pdf), com desenhos. A numeração é a mesma dos exercícios.

## Como usar

```sh
git clone https://github.com/Rodrigoplima42/kotlings.git
cd kotlings
./kotlings
```

Deixe o programa aberto em um terminal e edite, no seu editor, o arquivo que
ele indicar dentro de `exercicios/`. A cada vez que você salva, ele compila e
roda de novo.

A abertura leva alguns segundos, porque o compilador do Kotlin é grande. Ele fica
carregado enquanto o programa está aberto, e as outras compilações são bem mais
rápidas.

A pasta `exercicios/` é criada na primeira vez que você roda. Ela e o seu
progresso ficam só no seu computador: o git ignora os dois.

| Tecla | O que faz |
|-------|-----------|
| `d` | **Dica.** Explica em português o erro atual e mostra uma dica. Aperte de novo para a próxima, cada vez mais direta |
| `e` | **Teoria.** Explica o que está por trás do exercício, com outro exemplo e os enganos mais comuns. Aperte de novo para voltar |
| `n` | Vai para o próximo, depois que o exercício passa |
| `p` | Pula o exercício e deixa para depois |
| `l` | Mostra o progresso e permite ir para qualquer exercício |
| `r` | Recomeça o exercício do zero (pede confirmação) |
| `t` | Reseta tudo: devolve todos os exercícios ao original e zera o progresso (pede para digitar `sim`) |
| `s` | Sai. O progresso fica salvo |

Também há comandos avulsos, como `./kotlings rodar 12`, `./kotlings dica 12` e
`./kotlings teoria 12`. Veja todos com `./kotlings ajuda`.

O editor pode sublinhar em vermelho as funções `igual` e `lanca`, que os exercícios
usam para conferir o resultado. Elas estão em `lib/Teste.kt`, e o kotlings as
encontra sozinho. O que vale é o que ele mostra no terminal.

## Temas

| Exercícios | Tema |
|-----------|------|
| 1 a 4 | Primeiros passos |
| 5 a 11 | Variáveis e tipos |
| 12 a 16 | Operadores |
| 17 a 22 | Textos |
| 23 a 29 | `if` e `when` |
| 30 a 35 | Laços e faixas |
| 36 a 43 | Funções |
| 44 a 50 | Valores que podem ser `null` |
| 51 a 58 | Listas, conjuntos e mapas |
| 59 a 66 | Lambdas e funções de coleções |
| 67 a 74 | Classes e objetos |
| 75 a 80 | Herança, interfaces e delegação |
| 81 a 86 | `data`, `enum`, `sealed` e `value` |
| 87 a 91 | Extensões e operadores próprios |
| 92 e 93 | Genéricos |
| 94 a 96 | Exceções |
| 97 a 99 | Corrotinas |
| 100 | Desafio final |

## Como mexer no conteúdo

- `conteudo/originais`: os exercícios como o aluno os recebe. São copiados para
  `exercicios/`, e só o que ainda não existe lá é copiado.
- `conteudo/solucoes`: uma solução para cada exercício.
- `conteudo/dicas`: as dicas, da mais leve à mais direta, separadas por `~`.
- `conteudo/teoria`: a teoria de cada exercício. A primeira linha é o título, e as
  linhas recuadas com 4 espaços são código.
- `lib/Teste.kt`: as verificações que os exercícios usam.
- `src/kotlings/Executor.java`: compila e roda o exercício, e lê os erros. O programa
  é escrito em Java para abrir sem precisar ser compilado pelo Kotlin.
- `src/kotlings/Explicador.java`: a explicação de cada erro do compilador.
- `src/kotlings/Realce.java`: as cores dos exemplos de código da teoria.
- `logo.svg` e `icone.svg`: a logo, com e sem o nome.

A ordem é a do nome dos arquivos. Se o cabeçalho de um exercício tiver o bloco
`// Saída esperada:`, ele é comparado com o que o programa imprime.

Depois de mudar algo, rode `./kotlings validar`, ou `./kotlings validar 12 13` para
conferir só alguns: ele confere se todo original falha, se toda solução passa, se
todo erro de compilação tem explicação e se nenhuma teoria está faltando.

## Licença

[MIT](LICENSE). Você pode usar, modificar e distribuir à vontade, mantendo o aviso
da licença. O projeto é entregue como está, sem nenhuma garantia, e o autor não
se responsabiliza por problemas causados pelo uso.
