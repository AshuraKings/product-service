package achmad.rifai.dto;

import java.io.Serializable;

public class StatusDto implements Serializable {

	private static final long serialVersionUID = 265322186018640601L;

	private Integer id;
	private String name;

	public StatusDto() {
		super();
	}

	public StatusDto(Integer id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

}
