package ar.edu.iua.iw3.model.business;

import lombok.NoArgsConstructor;
import lombok.Builder;

@NoArgsConstructor

/*Para que una clase sea una extensiòn va a extenderse de la clase madre Exception*/
public class NotFoundException extends Exception{
	
	/*Creo constructor, Throwable la clase madre de los throw*/
	
	@Builder
	public  NotFoundException(String message , Throwable ex) {
		super(message,ex);
	}
	@Builder
	public  NotFoundException(String message) {
		super(message);
	} 
	@Builder
	public  NotFoundException(Throwable ex) {
		super(ex);
	}
	
}
