//Clase PACIENTES
//Almacena sus datos personales y su historial clinico
public class PACIENTES {
    private String nombre;
    private int documento;  
    private String telefono;    
    private int edad;       
    private char sexo;        
    private String tipoSangre;   
    private String enfermedades;
    private String alergias;

    public PACIENTES(String nombre, int documento, String telefono, int edad, char sexo, String tipoSangre, String enfermedades, String alergias) {
        this.nombre = nombre;
        this.documento = documento;
        this.telefono = telefono;
        this.edad = edad;
        this.sexo = sexo;
        this.tipoSangre = tipoSangre;
        this.enfermedades = enfermedades;
        this.alergias = alergias;
    }

    //Metodos get
    public String getNombre(){
        return nombre; }

    public int getDocumento() {
        return documento; }

    public String getTelefono(){
        return telefono; }

    public int getEdad() {
        return edad; }

    public char getSexo(){
        return sexo; }

    public String getTipoSangre(){
        return tipoSangre; }

    public String getEnfermedades() {
        return enfermedades; }

    public String getAlergias() {
        return alergias; }

    //Metodos set
    public void setNombre (String nombre){
        this.nombre = nombre; }

    public void setDocumento(int documento){
        this.documento = documento; }
        
    public void setTelefono(String telefono) {
        this.telefono = telefono; }

    public void setEdad (int edad){
        this.edad = edad; }

    public void setSexo (char sexo) {
        this.sexo = sexo; }

    public void setTipoSangre(String tipoSangre){
        this.tipoSangre = tipoSangre; }
        
    public void setEnfermedades(String enfermedades){
        this.enfermedades = enfermedades; }

    public void setAlergias (String alergias) {
        this.alergias = alergias; }
}