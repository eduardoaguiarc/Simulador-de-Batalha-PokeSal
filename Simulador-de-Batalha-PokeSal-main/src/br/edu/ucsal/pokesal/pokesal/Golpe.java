package br.edu.ucsal.pokesal.pokesal;

import br.edu.ucsal.pokesal.enums.Status;
import br.edu.ucsal.pokesal.enums.TipoElemental;

/** Representa um golpe com poder, precisão, usos e aplicação de status. */
public class Golpe {
  private static final int PRECISAO_MAXIMA = 100;
  private final String nome;
  private final int poder;
  private final double precisao;
  private final TipoElemental tipoElemental;
  private final int maximosUsos;
  private int usosRestantes;
  private final Status statusAplicado;
  private final double chanceStatus;

  /**
   * Cria um golpe e valida seus atributos.
   *
   * @param nome nome do golpe
   * @param poder poder de ataque, maior ou igual a zero
   * @param precisao porcentagem de acerto, entre zero e cem
   * @param tipoElemental tipo elemental do golpe
   * @param maximosUsos quantidade máxima de usos, maior que zero
   * @param statusAplicado status que o golpe pode aplicar
   * @param chanceStatus probabilidade de aplicar o status, entre zero e um
   * @throws IllegalArgumentException se algum atributo obrigatório for inválido
   */
  public Golpe(
      String nome,
      int poder,
      double precisao,
      TipoElemental tipoElemental,
      int maximosUsos,
      Status statusAplicado,
      double chanceStatus) {
    if (nome == null
        || nome.isBlank()
        || poder < 0
        || maximosUsos <= 0
        || tipoElemental == null
        || statusAplicado == null
        || !Double.isFinite(precisao)
        || precisao < 0
        || precisao > PRECISAO_MAXIMA
        || !Double.isFinite(chanceStatus)
        || chanceStatus < 0
        || chanceStatus > 1) {
      throw new IllegalArgumentException("Atributos inválidos para o golpe.");
    }
    this.nome = nome;
    this.poder = poder;
    this.precisao = precisao;
    this.tipoElemental = tipoElemental;
    this.maximosUsos = maximosUsos;
    this.usosRestantes = maximosUsos;
    this.statusAplicado = statusAplicado;

    if (statusAplicado == Status.NENHUM) {
      this.chanceStatus = 0.0;
    } else {
      this.chanceStatus = chanceStatus;
    }
  }

  /**
   * Verifica se o golpe ainda possui usos disponíveis.
   *
   * @return verdadeiro quando há pelo menos um uso restante
   */
  public boolean podeUsar() {
    return usosRestantes > 0;
  }

  /**
   * Consome um dos usos disponíveis do golpe.
   *
   * @throws IllegalStateException se o golpe não possuir usos restantes
   */
  public void consumirUso() {
    if (!podeUsar()) {
      throw new IllegalStateException("O golpe " + nome + " não possui mais usos restantes!");
    }

    usosRestantes--;
  }

  /** Retorna a probabilidade de status para o sorteio feito pela batalha. */
  public double getChanceStatus() {
    return chanceStatus;
  }

  /** Restaura a quantidade de usos restantes do golpe para o valor máximo permitido. */
  public void resetarUsos() {
    usosRestantes = maximosUsos;
  }

  /**
   * Retorna o nome usado para identificar o golpe nas opções de ataque.
   *
   * @return nome de exibição do golpe
   */
  public String getNome() {
    return nome;
  }

  /**
   * Retorna o poder base usado no cálculo de dano do golpe.
   *
   * @return poder de ataque do golpe
   */
  public int getPoder() {
    return poder;
  }

  /**
   * Retorna a porcentagem usada para sortear o acerto do golpe (0 a 100).
   *
   * @return precisão configurada para o golpe
   */
  public double getPrecisao() {
    return precisao;
  }

  /**
   * Retorna o tipo usado para calcular a efetividade e os bônus de terreno do golpe.
   *
   * @return tipo elemental do golpe
   */
  public TipoElemental getTipoElemental() {
    return tipoElemental;
  }

  /**
   * Retorna a quantidade máxima de usos permitida para o golpe.
   *
   * @return quantidade máxima de usos do golpe
   */
  public int getMaximosUsos() {
    return maximosUsos;
  }

  /**
   * Retorna quantas vezes o golpe ainda pode ser utilizado.
   *
   * @return quantidade de usos disponíveis
   */
  public int getUsosRestantes() {
    return usosRestantes;
  }

  /**
   * Retorna o status que o golpe pode aplicar ao defensor.
   *
   * @return status associado ao golpe
   */
  public Status getStatusAplicado() {
    return statusAplicado;
  }
}
