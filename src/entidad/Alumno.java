package entidad;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Alumno {

    private int idAlumno;
    private String nombres;
    private String apellidos;
    private String fechaNacimiento;
    private String dni;
    private String email;
    private String colegio;
    private int estado;
}