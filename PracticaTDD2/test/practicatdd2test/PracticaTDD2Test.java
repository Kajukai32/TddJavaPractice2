package practicatdd2test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.stream.Stream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import data.Product;

class PracticaTDD2Test {

	@BeforeEach
	void setUp() throws Exception {


	}

	@Test
	void shouldCreateProductoTest() {
		// GIVEN
		String desc = "p1";
		Double basePrice = 2.3;
		int vat = 21;
		// WHEN

		Product prod = new Product(desc, basePrice, vat);
		// THEN
		assertNotNull(prod);
		assertEquals(desc, prod.getDescription());
		assertEquals(basePrice, prod.getBasePrice());
		assertEquals(vat, prod.getVat());

	}

	@ParameterizedTest
	@MethodSource("shouldntAllowToCreateProductWithBlankFieldsTestArguments")
	void shouldntAllowToCreateProductWithBlankFieldsTest(String desc, Double basePrice, Integer vat) {
		// GIVEN
		// WHEN
		Executable e = () -> {
			Product p1 = new Product(desc, basePrice, vat);
		};

		// THEN

		assertThrows(IllegalArgumentException.class, e);
	}

	private static Stream<Arguments> shouldntAllowToCreateProductWithBlankFieldsTestArguments() {

		return Stream.of(Arguments.of(null, 12.0, 2), Arguments.of("Paquita", null, 2),
				Arguments.of("Remolacha", 12.0, null), Arguments.of("Remolacha", -12.0, 2));
	}

}












