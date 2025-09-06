package ar.edu.iua.iw3.model.business;

import lombok.NoArgsConstructor;
import lombok.Builder;

@NoArgsConstructor

/*Para que una clase sea una extensiòn va a extenderse de la clase madre Exception*/
public class FoundException extends Exception{
	
	/*Creo constructor, Throwable la clase madre de los throw*/
	
	@Builder
	public  FoundException(String message , Throwable ex) {
		super(message,ex);
	}
	@Builder
	public  FoundException(String message) {
		super(message);
	} 
	@Builder
	public  FoundException(Throwable ex) {
		super(ex);
	}
	
}
