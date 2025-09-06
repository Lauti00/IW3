package ar.edu.iua.iw3.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Setter;
import lombok.Getter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "products")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private long id;
	
	@Column(length = 100 , unique= true) /*Cada uno de los nombres de los productos sea unico , 
											esta convirtiendo en clave secuendaria */
	
	private String product;
	
	@Column(columnDefinition = "tinyint default 0")
	private boolean stock = false;
	
	private double precio;
	
}
