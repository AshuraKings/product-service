package achmad.rifai.models;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "products")
public class Product implements Serializable {

	private static final long serialVersionUID = 6333771314465079094L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "product_id", nullable = false)
	private String productID;
	@Column(name = "product_name", nullable = false)
	private String productName;
	@Column(nullable = false)
	private BigDecimal amount;
	@Column(name = "customer_name")
	private String customerName;
	@JoinColumn(nullable = false, name = "status")
	@ManyToOne
	private Status status;
	@Column(name = "transaction_date")
	private Instant transactionDate;
	@Column(name = "create_by", nullable = false, updatable = false)
	private String createBy;
	@Column(name = "create_on", nullable = false, updatable = false)
	private Instant createOn;

	public Product() {
		super();
		createOn = Instant.now();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getProductID() {
		return productID;
	}

	public void setProductID(String productID) {
		this.productID = productID;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public Instant getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(Instant transactionDate) {
		this.transactionDate = transactionDate;
	}

	public String getCreateBy() {
		return createBy;
	}

	public void setCreateBy(String createBy) {
		this.createBy = createBy;
	}

	public Instant getCreateOn() {
		return createOn;
	}

	public void setCreateOn(Instant createOn) {
		this.createOn = createOn;
	}

}
