package com.jeet.ValidationExample.model;

import java.time.LocalDateTime;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@EntityListeners(AuditingEntityListener.class)
public class Product 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int pid;
	
	@NotNull(message = "Product name cannot be null")
	@Size(min = 3, max = 30, message = "Product name must be between 3 to 30 Characters")
	private String productTitle;
	
	@NotNull(message = "Product description cannot be null")
	@Size(min = 3, max = 50, message = "Product description must be between 3 to 50 Characters")
	private String productDesc;
	
	@NotNull(message = "Product category cannot be null")
	@Size(min = 3, max = 50, message = "Product category must be between 3 to 30 Characters")
	private String productCategory;
	
	
	@NotNull(message = "Product category cannot be null")
	@Min(value = 100, message = "Price cannot be less than 100")
	@Max(value = 100000, message = "Price cannot be greater than 100000")
	private double price;
	
	private LocalDateTime createdAt;
	private LocalDateTime modifiedAt;
	
	@PrePersist
	protected void atCreation() {
		LocalDateTime now = LocalDateTime.now();
		this.createdAt = now;
		this.modifiedAt = now;
	}
	
	@PreUpdate
	protected void atUpdatation() {
		this.modifiedAt = LocalDateTime.now();
	}
}