package ec.com.uce.tarea.application.audit;

import ec.com.uce.tarea.application.service.MedirTiempo;
import jakarta.annotation.Priority;
import jakarta.interceptor.Interceptor;
import jakarta.transaction.Transactional;

@MedirTiempo(metodo = "actualizar")
@Interceptor
@Priority(Interceptor.Priority.APPLICATION + 2)
@Transactional(Transactional.TxType.REQUIRES_NEW)
public class MedirTiempoActualizarInterceptor extends AbstractMedirTiempoInterceptor {
}
