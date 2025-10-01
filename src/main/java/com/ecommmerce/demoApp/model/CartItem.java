package com.ecommmerce.demoApp.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Entity
@Data
public class CartItem {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;
@ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.LAZY)
@JoinColumn(name = "user_id", nullable = false,referencedColumnName= "id")
private User user;
@ManyToOne
@JoinColumn(name = "product_id",nullable= false ,referencedColumnName="id")
private Product product;
private Integer quantity;
private BigDecimal price;
@CreationTimestamp
private LocalDatetime createdAt;
@UpdateTimestamp
 private LocalDatetime updatedAt;





}
