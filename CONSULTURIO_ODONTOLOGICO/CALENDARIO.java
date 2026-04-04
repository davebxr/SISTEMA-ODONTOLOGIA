//Clase CALENDARIO
//Nos ayuda a reunir info como la de un paciente, un odontologo, un asistente y un consultorio y en una fecha y horario escogido
public class CALENDARIO {

    private int idCita;
    private int date;
    private int month;
    private int year;
    private int horarioCita;
    private int idPaciente;
    private int idOdontologo;
    private int idAsistente;
    private int idConsultorio;

    public CALENDARIO(int idCita, int date, int month, int year, int horarioCita, int idPaciente, int idOdontologo, int idAsistente, int idConsultorio) {
        this.idCita= idCita;
        this.date = date;
        this.month = month;
        this.year = year;
        this.horarioCita= horarioCita;
        this.idPaciente = idPaciente;
        this.idOdontologo = idOdontologo;
        this.idAsistente = idAsistente;
        this.idConsultorio = idConsultorio;
    }

    //Metodos get
    public int getIdCita(){ 
        return idCita; }

    public int getDate(){
        return date; }

    public int getMonth()
    { return month; }

    public int getYear() 
    { return year; }

    public int getHorarioCita() 
    { return horarioCita; }

    public int getIdPaciente() 
    { return idPaciente; }

    public int getIdOdontologo()
    { return idOdontologo; }

    public int getIdAsistente()   
    { return idAsistente; }

    public int getIdConsultorio()
    { return idConsultorio; }

    //Metodos set
    public void setIdCita (int idCita) {
        this.idCita = idCita; }

    public void setDate (int date) {
        this.date = date; }

    public void setMonth (int month) { 
        this.month = month; }

    public void setYear (int year){
        this.year = year; }

    public void setHorarioCita (int horarioCita) {
        this.horarioCita = horarioCita; }

    public void setIdPaciente (int idPaciente) {
        this.idPaciente = idPaciente; }

    public void setIdOdontologo(int idOdontologo){
        this.idOdontologo = idOdontologo; }

    public void setIdAsistente (int idAsistente) {
        this.idAsistente = idAsistente; }

    public void setIdConsultorio(int idConsultorio) {
        this.idConsultorio = idConsultorio; }
}