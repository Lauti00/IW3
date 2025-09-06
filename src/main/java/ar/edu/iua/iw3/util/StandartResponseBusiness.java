package ar.edu.iua.iw3.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class StandartResponseBusiness implements IStandartResponseBusiness {

	@Value("${dev.info.enabled:false}")
	private boolean devInfoEnabled; 
	
	@Override
	
	/*ACA CREO INSTANCIAS VACIAS, BUSCA EL VALOR DE LA VARIABLE QUE LE PONEMOS EN @VALUE
	 * CUANDO YO LLAMO AL BUILD EN DEVINFOENABLED SE VA A CARGAR EL VALOR*/
	
	public StandartResponse build(HttpStatus httpStatus, Throwable ex, String message) {
		StandartResponse sr=new StandartResponse();
		sr.setDevInfoEnabled(devInfoEnabled);
		sr.setMessage(message);
		sr.setHttpStatus(httpStatus);
		sr.setEx(ex);
		return sr;
	}


}