<h1 align="center">Algorithm Challenges</h1>

<h4 align="center">
Soluções para problemas de juízes online, organizadas por plataforma e nível de dificuldade.
</h4>

<p align="center">
<img alt="C" src="https://img.shields.io/badge/Language-C-00599C?style=for-the-badge&logo=c&logoColor=white">
<img alt="BeeCrowd" src="https://img.shields.io/badge/Judge-BeeCrowd-DC3545?style=for-the-badge">
<img alt="License" src="https://img.shields.io/badge/License-MIT-blue?style=for-the-badge">
</p>

<p align="center">
<a href="#-a-ideia">A Ideia</a> •
<a href="#-problemas-resolvidos">Problemas Resolvidos</a> •
<a href="#-como-compilar-e-rodar">Como Rodar</a> •
<a href="#-estrutura-do-projeto">Estrutura</a> •
<a href="#-roadmap">Roadmap</a>
</p>

---

## 🧩 A Ideia

Repositório de soluções para exercícios de programação de juízes online, usado como espaço de prática contínua de lógica, estruturas de dados e algoritmos. Cada solução vem com um comentário indicando o número do exercício, a plataforma, a descrição do problema e a fórmula/abordagem usada.

Atualmente o foco é a trilha **iniciante do BeeCrowd** em **C**, cobrindo fundamentos de entrada/saída, operadores aritméticos e manipulação de tipos numéricos — a base antes de avançar para estruturas de dados e problemas de maior complexidade.

## ✅ Problemas Resolvidos

| # | Problema | Tópico | Solução |
|---|---|---|---|
| [1003](https://judge.beecrowd.com/en/problems/view/1003) | Simple Sum | Entrada/saída, aritmética | [`SimpleSum.c`](./BeeCrowd/beginner/c/SimpleSum.c) |
| [1004](https://judge.beecrowd.com/en/problems/view/1004) | Simple Product | Aritmética | [`SimpleProduct.c`](./BeeCrowd/beginner/c/SimpleProduct.c) |
| [1006](https://judge.beecrowd.com/en/problems/view/1006) | Average 2 | Média ponderada, `float` | [`MediaPonderada.c`](./BeeCrowd/beginner/c/MediaPonderada.c) |
| [1007](https://judge.beecrowd.com/en/problems/view/1007) | Difference | Aritmética com múltiplas variáveis | [`Diferenca.c`](./BeeCrowd/beginner/c/Diferenca.c) |
| [1014](https://judge.beecrowd.com/en/problems/view/1014) | Consumption | Divisão, `float`, formatação de saída | [`ConsumoGasolina.c`](./BeeCrowd/beginner/c/ConsumoGasolina.c) |
| [1016](https://judge.beecrowd.com/en/problems/view/1016) | Distance | Regra de três / conversão de unidades | [`DistanciaEntreDoisCarros.c`](./BeeCrowd/beginner/c/DistanciaEntreDoisCarros.c) |
| — | Distância entre dois pontos | Geometria, `double`, `math.h` | [`DistanciaEntreDoisPontos.c`](./BeeCrowd/beginner/c/DistanciaEntreDoisPontos.c) |

## 🚀 Como Compilar e Rodar

```bash
git clone https://github.com/LuisaCampanhaH/Algorithm-Challenges.git
cd Algorithm-Challenges/BeeCrowd/beginner/c

gcc SimpleSum.c -o simple_sum -lm
./simple_sum
```

> A flag `-lm` é necessária apenas para soluções que usam `math.h` (ex: `DistanciaEntreDoisPontos.c`).

## 📁 Estrutura do Projeto

```
Algorithm-Challenges/
└── BeeCrowd/
    └── beginner/
        └── c/
            ├── SimpleSum.c
            ├── SimpleProduct.c
            ├── MediaPonderada.c
            ├── Diferenca.c
            ├── ConsumoGasolina.c
            ├── DistanciaEntreDoisCarros.c
            └── DistanciaEntreDoisPontos.c
```

A estrutura `<judge>/<nível>/<linguagem>/` foi pensada para escalar — novas pastas de nível (`intermediate`, `advanced`) e novas linguagens entram sem quebrar a organização existente.

## 🗺️ Roadmap

- [ ] Trilha intermediária do BeeCrowd (estruturas de dados: vetores, listas, pilhas)
- [ ] Problemas de grafos e programação dinâmica
- [ ] Soluções em uma segunda linguagem (Python ou C++) para comparar abordagens e complexidade
- [ ] Anotação de complexidade de tempo/espaço em cada solução

## 📄 License

MIT License — use, modifique e distribua livremente.

<br>

<p align="center">
Built by <a href="https://github.com/LuisaCampanhaH">Luisa Campanha</a>
</p>
