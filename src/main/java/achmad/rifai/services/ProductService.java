package achmad.rifai.services;

import java.time.ZoneId;

import achmad.rifai.dto.DataRes;
import achmad.rifai.dto.ProductDto;
import achmad.rifai.dto.StatusDto;
import achmad.rifai.repositories.ProductRepository;
import achmad.rifai.repositories.StatusRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProductService {

	private final ProductRepository productRepository;
	private final StatusRepository statusRepository;

	public ProductService(ProductRepository productRepository, StatusRepository statusRepository) {
		super();
		this.productRepository = productRepository;
		this.statusRepository = statusRepository;
	}

	public DataRes getData() {
		final var res = new DataRes();
		res.setStatus(statusRepository.listAll().stream()
				.map(status -> new StatusDto(status.getId().intValue(), status.getName())).toList());
		res.setData(productRepository.listAll().stream()
				.map(product -> {
					final var dto = new ProductDto();
					if (product.getTransactionDate() != null) {
						dto.setTransactionDate(product.getTransactionDate().atZone(ZoneId.of("Asia/Jakarta")).toLocalDateTime());
					}
					dto.setAmount(product.getAmount().toString());
					dto.setCreateBy(product.getCreateBy());
					dto.setCreateOn(product.getCreateOn().atZone(ZoneId.of("Asia/Jakarta")).toLocalDateTime());
					dto.setCustomerName(product.getCustomerName());
					dto.setId(product.getId().intValue());
					dto.setProductId(product.getProductID());
					dto.setProductName(product.getProductName());
					dto.setStatus(product.getStatus().getId().intValue());
					return dto;
				})
				.toList());
		return res;
	}

}
