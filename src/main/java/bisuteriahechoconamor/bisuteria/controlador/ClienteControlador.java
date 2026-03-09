package bisuteriahechoconamor.bisuteria.controlador;

import bisuteriahechoconamor.bisuteria.modelo.Cliente;
import bisuteriahechoconamor.bisuteria.repositorio.ClienteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Controlador para gestionar las operaciones CRUD de clientes.
 * Maneja las rutas relacionadas con la entidad Cliente.
 */
@Controller
@RequestMapping("/clientes")
public class ClienteControlador {

    /**
     * Repositorio para acceder a los datos de clientes.
     */
    @Autowired
    private ClienteRepositorio clienteRepositorio;

    /**
     * Lista todos los clientes y los muestra en la vista.
     * 
     * @param modelo Modelo para pasar datos a la vista
     * @return Nombre de la vista templates/clientes/lista.html
     */
    @GetMapping
    public String listarClientes(Model modelo) {
        modelo.addAttribute("clientes", clienteRepositorio.findAll());
        return "clientes/lista";
    }

    /**
     * Muestra el formulario para crear un nuevo cliente.
     * 
     * @param modelo Modelo para pasar datos a la vista
     * @return Nombre de la vista templates/clientes/formulario.html
     */
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model modelo) {
        modelo.addAttribute("cliente", new Cliente());
        modelo.addAttribute("esNuevo", true);
        return "clientes/formulario";
    }

    /**
     * Muestra el formulario para editar un cliente existente.
     * 
     * @param id Identificador del cliente a editar
     * @param modelo Modelo para pasar datos a la vista
     * @return Nombre de la vista templates/clientes/formulario.html
     */
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Integer id, Model modelo) {
        Cliente cliente = clienteRepositorio.findById(id).orElse(null);
        if (cliente == null) {
            return "redirect:/clientes";
        }
        modelo.addAttribute("cliente", cliente);
        modelo.addAttribute("esNuevo", false);
        return "clientes/formulario";
    }

    /**
     * Guarda un nuevo cliente o actualiza uno existente.
     * 
     * @param cliente Objeto Cliente con los datos del formulario
     * @return Redirección a la lista de clientes
     */
    @PostMapping("/guardar")
    public String guardarCliente(@ModelAttribute Cliente cliente) {
        clienteRepositorio.save(cliente);
        return "redirect:/clientes";
    }

    /**
     * Elimina un cliente por su identificador.
     * 
     * @param id Identificador del cliente a eliminar
     * @return Redirección a la lista de clientes
     */
    @GetMapping("/eliminar/{id}")
    public String eliminarCliente(@PathVariable Integer id) {
        clienteRepositorio.deleteById(id);
        return "redirect:/clientes";
    }
}
