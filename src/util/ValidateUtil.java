package util;

public class ValidateUtil {

	public static final String DNI = "\\d{8}";
	public static final String TEXTO_45 = "[A-Za-z áéíóúÁÉÍÓÚñÑüÜ]{1,45}";
	public static final String EMAIL = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
	public static final String FECHA = "((19|20)\\d\\d)-(0?[1-9]|1[012])-(0?[1-9]|[12][0-9]|3[01])";
	public static final String ESTADO = "[01]";
}
