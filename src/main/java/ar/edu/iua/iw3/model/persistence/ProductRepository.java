package ar.edu.iua.iw3.model.persistence;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ar.edu.iua.iw3.model.Product; /*Importo la clase product*/

@Repository  /*LE INDICO QUE ES UN REPOSITORIO*/

public interface ProductRepository extends JpaRepository <Product, Long> {
	
	Optional<Product>findByProduct(String product);	/*Me busca un producto por su nombre*/
	/*LE AGREGO CON EL OPTIONAL UN SERVICIO DE PERSISTENCIA DE MUY ALTO NIVEL*/
}




