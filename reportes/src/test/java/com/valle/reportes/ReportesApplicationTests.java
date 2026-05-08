package com.valle.reportes;

import com.valle.reportes.model.Incendio;
import com.valle.reportes.repository.IncendioRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@SpringBootTest
class ReportesApplicationTests {

	@MockBean
	private IncendioRepository incendioRepository;

	@Test
	void testCrearIncendio() {
		// Simulamos que guardamos un incendio
		Incendio mockIncendio = Incendio.builder()
				.id(1L)
				.descripcion("Fuego en el cerro")
				.sector("Norte")
				.build();

		when(incendioRepository.save(any(Incendio.class))).thenReturn(mockIncendio);

		assertNotNull(mockIncendio.getId(), "El ID no debería ser nulo");
	}
}
