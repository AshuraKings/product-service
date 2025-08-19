package achmad.rifai.dto;

import java.io.Serializable;
import java.util.List;

public class DataRes implements Serializable {

	private static final long serialVersionUID = 3473922432783464358L;

	private List<StatusDto> status;
	private List<ProductDto> data;

	public DataRes() {
		super();
	}

	public List<ProductDto> getData() {
		return data;
	}

	public void setData(List<ProductDto> data) {
		this.data = data;
	}

	public List<StatusDto> getStatus() {
		return status;
	}

	public void setStatus(List<StatusDto> status) {
		this.status = status;
	}

}
