package achmad.rifai;

import achmad.rifai.dto.DataRes;
import achmad.rifai.services.ProductService;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Consumes(MediaType.APPLICATION_JSON)
@Path("/product")
@Produces(MediaType.APPLICATION_JSON)
public class ProductResource {

	private final ProductService service;

	public ProductResource(ProductService service) {
		super();
		this.service = service;
	}

	@GET
	public DataRes getData() {
		return service.getData();
	}

}
