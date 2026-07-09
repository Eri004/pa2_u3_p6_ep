package ec.com.uce.tarea.application.audit;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import ec.com.uce.tarea.application.service.CrearArchivo;
import ec.com.uce.tarea.domain.model.Estudiante;
import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@CrearArchivo
@Interceptor
@Priority(Interceptor.Priority.APPLICATION + 10)
public class CrearArchivoInterceptor {

    private static final String DIRECTORIO = "estudiantes";

    @AroundInvoke
    public Object crearArchivo(InvocationContext context) throws Exception {
        Object resultado = context.proceed();

        Estudiante estudiante = buscarEstudiante(context.getParameters());
        if (estudiante != null) {
            escribirArchivo(estudiante);
        }

        return resultado;
    }

    private Estudiante buscarEstudiante(Object[] parametros) {
        if (parametros == null) {
            return null;
        }
        for (Object parametro : parametros) {
            if (parametro instanceof Estudiante) {
                return (Estudiante) parametro;
            }
        }
        return null;
    }

    private void escribirArchivo(Estudiante estudiante) throws IOException {
        Path directorio = Paths.get(DIRECTORIO);
        if (!Files.exists(directorio)) {
            Files.createDirectories(directorio);
        }

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS"));
        String nombreArchivo = "estudiante_" + (estudiante.getId() != null ? estudiante.getId() : timestamp) + ".txt";
        Path archivo = directorio.resolve(nombreArchivo);

        String contenido = "Estudiante creado\n"
                + "ID: " + estudiante.getId() + "\n"
                + "Nombre: " + estudiante.getNombre() + "\n"
                + "Apellido: " + estudiante.getApellido() + "\n"
                + "Cedula: " + estudiante.getCedula() + "\n"
                + "Fecha de nacimiento: " + estudiante.getFechaNacimiento() + "\n"
                + "Fecha de registro: " + LocalDateTime.now() + "\n";

        Files.writeString(archivo, contenido);
        System.out.println("[CrearArchivo] Archivo generado: " + archivo.toAbsolutePath());
    }
}
