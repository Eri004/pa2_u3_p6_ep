package ec.com.uce.tarea.application.audit;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.stream.Collectors;

import ec.com.uce.tarea.application.service.MedirTiempo;
import ec.com.uce.tarea.domain.model.Auditoria;
import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@MedirTiempo
@Interceptor
@Priority(Interceptor.Priority.APPLICATION)
public class MedirTiempoInterceptor {

    @AroundInvoke
    public Object medir(InvocationContext context) throws Exception {
        long inicio = System.currentTimeMillis();
        try {
            return context.proceed();
        } finally {
            long fin = System.currentTimeMillis();
            long tiempoEjecucion = fin - inicio;

            String nombreMetodo = context.getMethod().getName();
            System.out.println("[MedirTiempo] Metodo: " + nombreMetodo
                    + " | Tiempo de ejecucion: " + tiempoEjecucion + " ms");

            Auditoria auditoria = new Auditoria();
            auditoria.setNombreMetodo(nombreMetodo);
            auditoria.setArgumentos(obtenerArgumentos(context));
            auditoria.setFechaHoraEjecucion(LocalDateTime.now());
            auditoria.setTiempoEjecucionMs(tiempoEjecucion);
            auditoria.persist();
        }
    }

    private String obtenerArgumentos(InvocationContext context) {
        Object[] parametros = context.getParameters();
        if (parametros == null || parametros.length == 0) {
            return "Sin argumentos";
        }
        return Arrays.stream(parametros)
                .map(p -> p == null ? "null" : p.toString())
                .collect(Collectors.joining(", "));
    }
}
