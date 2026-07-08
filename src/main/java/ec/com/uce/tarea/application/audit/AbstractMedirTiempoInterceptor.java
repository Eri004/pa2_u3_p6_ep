package ec.com.uce.tarea.application.audit;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.stream.Collectors;

import ec.com.uce.tarea.domain.model.Auditoria;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.InvocationContext;

public abstract class AbstractMedirTiempoInterceptor {

    @AroundInvoke
    public Object medir(InvocationContext context) throws Exception {
        long inicio = System.currentTimeMillis();
        try {
            return context.proceed();
        } finally {
            long fin = System.currentTimeMillis();
            long tiempoEjecucion = fin - inicio;

            Auditoria auditoria = new Auditoria();
            auditoria.setNombreMetodo(context.getMethod().getName());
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
