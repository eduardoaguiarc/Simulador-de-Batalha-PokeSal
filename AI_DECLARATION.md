# Declaração de Uso de Inteligência Artificial Generativa (`AI_DECLARATION`)

## 1. Identificação do Projeto

- **Projeto:** Pokésal — Simulador de Batalha (`Simulador-de-Batalha-PokeSal`)
- **Instituição:** Universidade Católica do Salvador (UCSal)
- **Equipe / Dupla:**
  - Eduardo Campos Aguiar
  - Adilson França Gomes Júnior
- **Fases Abrangidas:** Fase 01, Fase 02 e Fase 03 (Isolamento com Mockito, Cobertura JaCoCo, SonarQube e Integração Contínua)
- **Data da Última Atualização:** 26/11/2026
- **Arquivo de Registro Integral de Prompts:** [`PROMPTS_IA.txt`](PROMPTS_IA.txt)

---

## 2. Declaração de Conformidade com a Política de Uso de GenAI (Limite de até 10%)

A equipe declara, para fins de transparência acadêmica, que o uso de ferramentas de Inteligência Artificial Generativa (GenAI) ao longo das Fases 01, 02 e 03 **respeitou integralmente a política da disciplina**, mantendo-se **abaixo do limite máximo de 10% da carga total de trabalho** e **restrito exclusivamente à correção ortográfica e gramatical da documentação de texto** redigida originalmente pelos integrantes da dupla.

- **Ferramenta utilizada:** Google Antigravity (Google).
- **Finalidade única (permitida até 10%):** Revisão ortográfica, acentuação, pontuação e concordância verbal/nominal de textos de documentação em português já redigidos pela equipe, e alguns javadocs sem alteração de mérito técnico, regras de negócio, métricas ou estrutura autoral, Também foi usado AI para suporte de como configurar e usar o sonarQube e quais dependências configurar no maven.
- **Ferramentas de geração de código na IDE (GitHub Copilot, autocompletar por IA):** **Não utilizadas (0%)**.

---

## 3. Delimitação de Escopo: Uso Permitido vs. Autoria 100% Humana

### 3.1 Onde houve auxílio de GenAI (≤ 10% — apenas revisão ortográfica de texto)

1. **Fase 01 e Fase 02:**
   - Revisão ortográfica e de pontuação das versões iniciais e intermediárias do `README.md` (descrição das regras da partida, vantagens elementais, efeitos de terreno, efeitos de status, mochila e requisitos extras da equipe).
2. **Fase 03:**
   - Correção ortográfica e de concordância textual da atualização do [`README.md`](README.md);
   - Revisão ortográfica dos documentos técnicos redigidos pela equipe:
     - [`Simulador-de-Batalha-PokeSal-main/docs/sonarqube/FASE-03.md`](Simulador-de-Batalha-PokeSal-main/docs/sonarqube/FASE-03.md) (regras implementadas e validação da Fase 03);
     - [`Simulador-de-Batalha-PokeSal-main/docs/sonarqube/RELATORIO.md`](Simulador-de-Batalha-PokeSal-main/docs/sonarqube/RELATORIO.md) (relatório comparativo SonarQube Fase 02 vs. Fase 03);
     - [`Simulador-de-Batalha-PokeSal-main/docs/testes/RELATORIO-TESTES.md`](Simulador-de-Batalha-PokeSal-main/docs/testes/RELATORIO-TESTES.md) (documento de testes e registro de bugs);
     - [`Simulador-de-Batalha-PokeSal-main/docs/testes/MATRIZ-RASTREABILIDADE.md`](Simulador-de-Batalha-PokeSal-main/docs/testes/MATRIZ-RASTREABILIDADE.md) (textos justificativos da matriz e escolha de mocks);
     - [`Simulador-de-Batalha-PokeSal-main/docs/testes/FASE-03-MOCKITO-JACOCO.md`](Simulador-de-Batalha-PokeSal-main/docs/testes/FASE-03-MOCKITO-JACOCO.md) e [`Simulador-de-Batalha-PokeSal-main/docs/testes/SUITE-MINIMA.md`](Simulador-de-Batalha-PokeSal-main/docs/testes/SUITE-MINIMA.md);

### 3.2 Atividades realizadas 100% pela equipe (0% de GenAI)

- Concepção de domínio, regras de negócio obrigatórias e definição dos requisitos autorais das Fases 01, 02 e 03;
- Modelagem UML completa (Diagrama de Casos de Uso, Diagrama de Classes atualizado em `.drawio`/`.png` e Diagramas de Sequência);
- Implementação e refatoração integral de todo o código-fonte Java de produção em `Simulador-de-Batalha-PokeSal-main/src/br/edu/ucsal/pokesal/` (incluindo inversão de dependência via construtor, `GeradorAleatorio`, `ServicoTerrenoClimatico`, `Torneio`, `Batalha`, `ServicoPosBatalha` e adaptadores de infraestrutura);
- Implementação integral da suíte de testes automatizados com JUnit 5 e Mockito em `Simulador-de-Batalha-PokeSal-main/test/br/edu/ucsal/pokesal/`;
- Diagnóstico e correção dos defeitos registrados no histórico de testes;
- Configuração do `pom.xml`, Checkstyle (Google Checks), JaCoCo, execução e coleta de métricas no SonarQube e pipeline de Integração Contínua em `.github/workflows/ci.yml`.

## 4. Resumo dos Prompts Utilizados

Todos os prompts submetidos à ferramenta de GenAI estão registrados na íntegra no arquivo [`PROMPTS_IA.txt`](PROMPTS_IA.txt), na raiz deste repositório.

## 5. Revisão Humana e Responsabilidade Autoral

Todas as correções ortográficas sugeridas pela ferramenta passaram por **conferência manual obrigatória** pelos integrantes da equipe antes de serem incorporadas aos arquivos do repositório, garantindo:

1. Preservação exata da nomenclatura de domínio (`Pokésal`, `BulbaSal`, `CharSal`, `SquirtSal`, `ChikoSal`, `CyndaSal`, `TotoSal`, `Asfalto Quente`, `Poça de Chuva`, `Canteiro Central`);
2. Preservação exata de identificadores de classes, interfaces, métodos, pacotes, constantes, anotações Mockito/JUnit e métricas do JaCoCo/SonarQube;
3. Fidelidade integral ao comportamento real implementado e testado pela dupla no código-fonte.

**Assinatura de responsabilidade da equipe:**
- Eduardo Campos Aguiar
- Adilson França Gomes Júnior
