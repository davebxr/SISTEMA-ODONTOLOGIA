//Clase ASISTENTES
//Hereda PERSONAL
public class ASISTENTES extends PERSONAL {
    private int idConsultorio; //Es para saber en que consultorio va atender

    //Nos ayudamos con el super para poder conectarla con la clase PERSONAL y asi no tener que escribir el codigo de nuevo
    public ASISTENTES(String nombre, int documento, String telefono, int idConsultorio) {
        super(nombre, documento, telefono);
        this.idConsultorio = idConsultorio;
    }

    //Metodos get
    public int getIdConsultorio() {
        return idConsultorio; }

    //Metodos set
    public void setIdConsultorio(int idConsultorio) {
        this.idConsultorio = idConsultorio; }
}