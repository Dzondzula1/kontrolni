package biblioteca;

import java.util.Date;

/**
 * La clase préstamo representa lo que se utiliza para la biblioteca.
 * Contiene información sobre Libro, usuario y fechaPrestamo.
 * @author Nikola Baletinovic
 * @version 1.0
 * @since 2026-02-13
 */
public class Prestamo {

    private Libro libro;
    private Usuario usuario;
    private Date fechaPrestamo;

    /**
     * Constructor que inicializa la cuenta con un Libro y un usuario.
     * @param libro Un libro
     * @param usuario Un usuario de libro
     */
    public Prestamo(Libro libro, Usuario usuario) {
        this.libro = libro;
        this.usuario = usuario;
        this.fechaPrestamo = new Date();
    }

    /**
     * Obtiene un libro con sus características.
     * @return un libro con sus características
     */
    public Libro getLibro() {
        return libro;
    }

    /**
     *Introducir información del libro
     * @param libro información del libro
     */
    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    /**
     * Obtiene un usuario con sus características.
     * @return un usuario con sus características
     */
    public Usuario getUsuario() {
        return usuario;
    }

    /**
     * Introduce características de usario
     * @param usuario características de usario
     */
    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    /**
     * Obtiene un fecha de prestamo con sus características.
     * @return un fecha de prestamo con sus características
     */
    public Date getFechaPrestamo() {
        return fechaPrestamo;
    }

    /**
     * Introduce características de fecha de prestamo
     * @param fechaPrestamo características de fecha de prestamo
     */
    public void setFechaPrestamo(Date fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }
}
