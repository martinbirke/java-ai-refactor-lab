package dev.martin.agent;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class RefactorAgentTest {

	@Test
	void shouldRefactorCode() {
		final RefactorAgent agent = new RefactorAgent();
		final String result = agent.refactor("int i=1;i=i+1;");
		assertThat(result).isNotNull();
	}
}
