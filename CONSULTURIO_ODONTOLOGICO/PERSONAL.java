//Clase PERSONAL el cual esta se podria decir que es de los empleados 
//Los ODONTOLOGOS y ASISTENTES heredan esat clase 
public class PERSONAL {
    private String nombre;
    private int documento;
    private String telefono;

    public PERSONAL(String nombre, int documento, String telefono) {
        this.nombre = nombre;
        this.documento = documento;
        this.telefono = telefono;
    }

    //Metodos get
    public String getNombre(){
        return nombre; }

    public int getDocumento(){
        return documento; }

    public String getTelefono(){
        return telefono; }

    //Metodos set
    public void setNombre(String nombre){
        this.nombre = nombre; }

    public void setDocumento(int documento){
        this.documento = documento; }
        
    public void setTelefono(String telefono){
        this.telefono = telefono; }
}