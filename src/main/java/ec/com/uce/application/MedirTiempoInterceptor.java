package ec.com.uce.application;

import ec.com.uce.application.service.MedirTiempo;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@MedirTiempo
@Interceptor  
public class MedirTiempoInterceptor {
    // Implementación del interceptor para medir el tiempo de ejecución

    @AroundInvoke
    public Object medir(InvocationContext context) throws Exception {
        long startTime = System.currentTimeMillis();
        try {
            return context.proceed();
        } finally {
            long endTime = System.currentTimeMillis();
            long executionTime = endTime - startTime;
            System.out.println("Tiempo de ejecución del método " + context.getMethod().getName()
                    + ": " + executionTime + " ms");

        
        }
    }
}
