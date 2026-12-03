# Respostas — Sistema de Emprestimo da Biblioteca

Nome completo: Cayo Vitor De Castro França  RA: ______________

> Preencha **todos** os campos. Campo vazio é campo não avaliado.
> Não apague os títulos nem os rótulos em negrito: a correção procura por eles.

---

# Etapa 1 — Diagnóstico

## Problema 1 — a conversão do acervo central

**Em que consiste o problema, e o que acontece quando o sistema cresce:**

O catálogo e o relatório convertem a mesma matriz separada, só o relatório aceita a letra d minúscula, por isso os dois discordam sobre o TOM-2003. Com mais lugares de consulta, cada mudança no formato pode exigir correções em vários partes.

**Princípio SOLID violado:**

Responsabilidade Única (SRP). As duas classes já têm suas tarefas e também precisam mudar quando o formato do serviço muda.

**Classes afetadas (pelo nome):**

as classes afetadas foram : CatalogoExemplares e RelatorioColecao.

**Que outra dependência indevida essas classes têm em relação ao
acervo central, e por que ela é um problema:**

As duas classes dependem da AcervoLegadoWS e conhecem a ordem das colunas e o significado dos códigos. Uma mudança no serviço ou a troca de fornecedor afeta as duas.

## Problema 2 — o ciclo de vida de Emprestimo

**Em que consiste o problema, e o que acontece quando o sistema cresce:**

O empréstimo guarda a situação em texto e espalha as regras por emprestar, restituir e anular. Com novas fases, fica mais difícil acompanhar as transições e é preciso revisar os condicionais dos vários métodos.

**Princípio SOLID violado:**

Aberto/Fechado, OCP. Para acrescentar uma fase, precisamos modificar o código dos métodos existentes que verificam a situação.

**Classes afetadas (pelo nome):**

A classe afetada foi Emprestimo.

---

# Etapa 4 — Justificativa

## Padrão aplicado ao Problema 1

**O problema que ele resolve (descreva antes de nomear o padrão):**

O catálogo e o relatório precisam receber exemplares prontos. A conversão da matriz e a interpretação de D ou d ficam num único lugar, atrás da interface FonteExemplares.

**Nome do padrão:**

É Adapter (Adaptador).

**Alternativa descartada e por que ela não resolveria por completo:**

Alterar o serviço legado foi descartado porque ele é mantido por outra equipe. Só padronizar a letra na origem também deixaria os consumidores acoplados com a matriz e com conversões repetidas.

## Padrão aplicado ao Problema 2

**O problema que ele resolve (descreva antes de nomear o padrão):**

Cada fase precisa definir quais operações aceita e qual é a próxima fase. O empréstimo passa a delegar as operações ao estado atual.

**Nome do padrão:**

State (Estado).

**Alternativa descartada e por que ela não resolveria por completo:**

Um enum usado apenas no lugar da String evitaria erros de digitação no nome das fases, mas os condicionais sobre o estado continuariam espalhados pelos métodos.
