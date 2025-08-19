package achmad.rifai;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.RestAssured;

import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.stream.IntStream;

import org.junit.jupiter.api.Test;

import achmad.rifai.models.Product;
import achmad.rifai.models.Status;
import achmad.rifai.repositories.ProductRepository;
import achmad.rifai.repositories.StatusRepository;

@QuarkusTest
class ProductResourceTest {

	@InjectMock
	private ProductRepository productRepository;
	@InjectMock
	private StatusRepository statusRepository;

	@Test
	void testGetData_Success() {
		when(statusRepository.listAll()).thenReturn(List.of(new Status(1L, "SUCCESS"), new Status(2L, "FAILED")));
		when(productRepository.listAll()).thenReturn(IntStream.range(0, 5).boxed()
				.map(i -> {
					final var product = new Product();
					product.setStatus(new Status(1L, "SUCCESS"));
					product.setAmount(new BigDecimal("1000"));
					product.setCreateBy("abc");
					product.setCustomerName(product.getCreateBy());
					product.setId(i.longValue());
					product.setProductID("10001");
					product.setProductName("Test 1");
					product.setTransactionDate(Instant.now());
					return product;
				}).toList());
		RestAssured.given().when().log().all(true).get("/product").then().log().all(true).statusCode(200);
	}

}
