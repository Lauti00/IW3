package ar.edu.iua.iw3.model.business;

import lombok.Builder;
import lombok.NoArgsConstructor;


@NoArgsConstructor

/*Para que una clase sea una extensiòn va a extenderse de la clase madre Exception*/
public class BusinessExpecption extends Exception{
	
	/*Creo constructor, Throwable la clase madre de los throw*/
	
	@Builder
	public  BusinessExpecption(String message , Throwable ex) {
		super(message,ex);
	}
	
	@Builder
	public  BusinessExpecption(String message) {
		super(message);
	} 
	@Builder
	public  BusinessExpecption(Throwable ex) {
		super(ex);
	}
	
	
	
}
