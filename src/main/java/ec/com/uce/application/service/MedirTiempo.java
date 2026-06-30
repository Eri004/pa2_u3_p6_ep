package ec.com.uce.application.service;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;


import jakarta.interceptor.InterceptorBinding;

@InterceptorBinding
@Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
@Target({java.lang.annotation.ElementType.TYPE, java.lang.annotation.ElementType.METHOD})
public @interface MedirTiempo {

}
