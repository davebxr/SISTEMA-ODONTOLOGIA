//Clase ODONTOLOGOS
//Hereda PERSONAL
public class ODONTOLOGOS extends PERSONAL {
    private int idConsultorio; //Es para saber en que consultorio va atender

    //Nos ayudamos con el super para poder conectarla con la clase PERSONAL y asi no tener que escribir el codigo de nuevo
    public ODONTOLOGOS(String nombre, int documento, String telefono, int idConsultorio) {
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