package COM.Aditya.csejunit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CseaddTest {
	Cseadd c = new Cseadd();

	@Test
	void test() {
		int result = c.add(2, 3);
		assertEquals(5,result);
	}
}
