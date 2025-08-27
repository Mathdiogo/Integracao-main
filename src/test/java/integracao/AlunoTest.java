package integracao;

import static org.junit.Assert.assertEquals; // Necessário para testes de unidade

import org.junit.Test;

public class AlunoTest {
	
	Aluno aluno;


	@Test // Indicação sobre um método exclusivo para testes
	public void testCalcularAprovacao_ReprovacaoFrequencia(){

		aluno = new Aluno(); // Cenário, preparando para executar o método
		aluno.setFrequencia(74); // Action, ação em si, onde vamos executar o método
		assertEquals(false, aluno.calcularAprovacao()); // Asserts, aqui vamos verificar se a saida do metodo setFrequencia 
		// é exatamente a que esperávamos
	}

	@Test
	public void testCalcularAprovacao_ReprovacaoNota() {
		aluno = new Aluno();// Cenário, aqui preparamos as variaveis necessárias para executar os métodos
		aluno.setFrequencia(75); // Action
		aluno.setNota1 (29); // Action
		aluno.setNota2 (30); // Action
		assertEquals(false, aluno.calcularAprovacao()); // Asserts
	}

	@Test
	public void testAprovacao_AprovacaoNota(){
		aluno = new Aluno(); // Cenário, aqui preparamos as variaveis necessárias para executar os métodos
		aluno.setFrequencia(75); // Action
		aluno.setNota1 (70); // Action
		aluno.setNota2 (70); // Action
		assertEquals(true, aluno.calcularAprovacao()); // Asserts
	}

	@Test
	public void testAprovacao_AprovacaoFinal(){
		aluno = new Aluno();
		aluno.setFrequencia(75); // Action
		aluno.setNota1 (30); // Action
		aluno.setNota2 (30);  // Action
		aluno.setNotaFinal (70); // Action
		assertEquals(true, aluno.calcularAprovacao()); // Asserts
	}

	@Test
	public void testCalcularAprovacao_ReprovacaoFinal(){
		aluno = new Aluno(); // Cenário, aqui preparamos as variaveis necessárias para executar os métodos
		aluno.setFrequencia(75); // Action
		aluno.setNota1 (30); // Action
		aluno.setNota2 (30); // Action
		aluno.setNotaFinal (69); // Action
		assertEquals(false, aluno.calcularAprovacao()); // Asserts


	}

}
