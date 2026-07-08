package ec.com.uce.tarea.application.audit;

import ec.com.uce.tarea.application.service.MedirTiempo;
import jakarta.annotation.Priority;
import jakarta.interceptor.Interceptor;
import jakarta.transaction.Transactional;

@MedirTiempo(metodo = "crear")
@Interceptor
@Priority(Interceptor.Priority.APPLICATION)
@Transactional(Transactional.TxType.REQUIRES_NEW)
public class MedirTiempoCrearInterceptor extends AbstractMedirTiempoInterceptor {
}
