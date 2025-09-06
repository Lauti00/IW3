package ar.edu.iua.iw3.model.business;
import java.util.List;
import ar.edu.iua.iw3.model.Product;

/* ACA DEFINO MI MODELO DE NEGOCIO , DEFINO LOS SERVICIOS*/
public interface IProductBusiness {

	public List<Product> list() throws BusinessExpecption;
	
	public Product load(long id) throws NotFoundException, BusinessExpecption; /*Cargo producto por ID*/

	public Product load(String product) throws NotFoundException, BusinessExpecption; /*Cargo producto por Nombre*/
	
	public Product add(Product product) throws FoundException, BusinessExpecption; /*Agrego producto por BD*/

	public Product update(Product product) throws NotFoundException, BusinessExpecption; /*Actualizo producto*/

	public void delete(long id) throws NotFoundException, BusinessExpecption; /*ELimino producto por ID*/
}
