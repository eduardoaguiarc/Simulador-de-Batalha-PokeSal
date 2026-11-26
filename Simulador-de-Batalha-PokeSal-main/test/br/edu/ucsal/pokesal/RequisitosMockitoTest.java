package br.edu.ucsal.pokesal;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.verifyNoMoreInteractions;

import br.edu.ucsal.pokesal.batalha.EventoBatalha;
import br.edu.ucsal.pokesal.batalha.RegistroBatalha;
import br.edu.ucsal.pokesal.batalha.TipoEvento;
import br.edu.ucsal.pokesal.resultado.CarteiraPontos;
import br.edu.ucsal.pokesal.resultado.ConsoleResultadoTorneio;
import br.edu.ucsal.pokesal.resultado.ParticipanteResultado;
import br.edu.ucsal.pokesal.resultado.ResultadoBatalha;
import br.edu.ucsal.pokesal.resultado.ServicoPosBatalha;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/** Testes com Mockito para os dois requisitos autorais do {@link ServicoPosBatalha}. */
@ExtendWith(MockitoExtension.class)
class RequisitosMockitoTest {
  @Mock private CarteiraPontos carteira;
  @Mock private ConsoleResultadoTorneio resultado;
  @Mock private RegistroBatalha registro;
  @InjectMocks private ServicoPosBatalha servico;

  private ResultadoBatalha resultado(int turnos) {
    return new ResultadoBatalha(
        9,
        new ParticipanteResultado(1, "Ana", 1, "CharSal"),
        new ParticipanteResultado(2, "Bia", 2, "BulbaSal"),
        turnos);
  }

  // Requisito 1

  @Test
  void testPremioComBonusAteTresTurnos() {
    servico.processar(resultado(3));

    verify(carteira, times(1)).creditar(1, 150);
    verify(carteira, never()).creditar(eq(2), anyInt());
    verifyNoMoreInteractions(carteira);
  }

  @Test
  void testPremioSemBonusDepoisDeTresTurnos() {
    servico.processar(resultado(4));

    verify(carteira).creditar(1, 100);
    verifyNoMoreInteractions(carteira);
  }

  // Requisito 2

  @Test
  void testResultadoCompleto() {
    ResultadoBatalha resultado = resultado(2);
    servico.processar(resultado);

    ArgumentCaptor<ResultadoBatalha> captor = ArgumentCaptor.forClass(ResultadoBatalha.class);
    InOrder ordem = inOrder(this.resultado);

    // Garante que a 1ª notificação foi enviada para o treinador de id 1
    ordem.verify(this.resultado).notificar(eq(1), captor.capture());
    ordem.verify(this.resultado).notificar(eq(2), captor.capture());

    // Garante que nenhuma outra chamada foi feita.
    ordem.verifyNoMoreInteractions();

    // Devolve a lista com 2 objetos.
    assertEquals(2, captor.getAllValues().size());

    for (ResultadoBatalha enviado : captor.getAllValues()) {
      assertEquals(resultado, enviado);
      assertEquals("Ana", enviado.vencedor().nomeTreinador());
      assertEquals("CharSal", enviado.vencedor().nomePokesal());
      assertEquals("Bia", enviado.perdedor().nomeTreinador());
      assertEquals(2, enviado.numeroTurnos());
    }
    verifyNoInteractions(registro);
  }

  @Test
  void testFalhaNoPrimeiroAvisoNaoImpedeAvisoAoPerdedor() {
    doThrow(new IllegalStateException("Canal indisponível"))
        .when(this.resultado)
        .notificar(eq(1), any(ResultadoBatalha.class));

    ResultadoBatalha resultado = resultado(2);

    assertDoesNotThrow(() -> servico.processar(resultado));

    verify(this.resultado).notificar(2, resultado);
    verify(carteira).creditar(1, 150);

    ArgumentCaptor<EventoBatalha> erro = ArgumentCaptor.forClass(EventoBatalha.class);

    verify(registro).registrar(erro.capture());

    assertEquals(TipoEvento.ERRO_NOTIFICACAO, erro.getValue().tipo());
    assertTrue(erro.getValue().descricao().contains("Canal indisponível"));
    assertEquals(9, erro.getValue().idBatalha());
    assertEquals(1, resultado.vencedor().idTreinador());
  }
}
