package bisuteriahechoconamor.bisuteria;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Clase principal de la aplicación Spring Boot.
 * Punto de entrada del sistema de bisutería.
 */
@SpringBootApplication
@Controller
public class BisuteriaApplication {

    /**
     * Método principal que inicia la aplicación Spring Boot.
     * 
     * @param args Argumentos de línea de comandos
     */
    public static void main(String[] args) {
        SpringApplication.run(BisuteriaApplication.class, args);
    }

    /**
     * Página de inicio de la aplicación.
     * Muestra los módulos disponibles del sistema.
     * 
     * @return Nombre de la vista templates/inicio.html
     */
    @GetMapping("/")
    public String paginadeinicio() {
        return "inicio";
    }

    /**
     * Endpoint de prueba que retorna un saludo.
     * 
     * @param name Nombre del usuario (parámetro opcional)
     * @return Saludo personalizado
     */
    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
        return "Hello " + name;
    }

}
