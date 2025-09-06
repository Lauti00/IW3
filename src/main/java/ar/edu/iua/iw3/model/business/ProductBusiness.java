package ar.edu.iua.iw3.model.business;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ar.edu.iua.iw3.model.Product;
import ar.edu.iua.iw3.model.persistence.ProductRepository;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j

public class ProductBusiness implements IProductBusiness {

	@Autowired
	private ProductRepository productDAO;

	@Override
	public List<Product> list() throws BusinessExpecption {
		
		try {
			return productDAO.findAll();
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			throw BusinessExpecption.builder().ex(e).message(e.getMessage()).build();
		}
		
	}

	@Override
	public Product load(long id) throws NotFoundException, BusinessExpecption {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Product load(String product) throws NotFoundException, BusinessExpecption {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Product add(Product product) throws FoundException, BusinessExpecption {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Product update(Product product) throws NotFoundException, BusinessExpecption {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void delete(long id) throws NotFoundException, BusinessExpecption {
		// TODO Auto-generated method stub

	}

}