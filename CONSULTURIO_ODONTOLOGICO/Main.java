// ACTIVIDAD: SISTEMA DE GESTION DE CITAS ODONTOLOGICAS EN JAVA Y UTILIZANDO POO
// Nombres: Edgar David Acosta Bernal y Cristian Felipe Ortiz Cucunuba
import java.util.Scanner;

public class Main {

    //Los arreglos son como tablas donde guardamos todos los datos del sistema
    static PACIENTES[] listaPacientes = new PACIENTES[1000000];
    static ODONTOLOGOS[] listaOdontologos = new ODONTOLOGOS[10];
    static ASISTENTES[] listaAsistentes = new ASISTENTES[10];
    static CONSULTORIOS[] listaConsultorios = new CONSULTORIOS[10];
    static CALENDARIO[] listaCitas = new CALENDARIO[1000000];

    //Estos int nos dicen cuantos objetos hay actualmente en cada arreglo
    static int numeroDePacientes = 0;
    static int numeroDeOdontologos = 0;
    static int numeroDeAsistentes = 0;
    static int numeroDeConsultorios = 6; //Por ejemplo aca debido a que ya hay 6 consultorios
    static int numeroDeCitas = 0;

    //Lo que hicimos es que creamos un arreglos con los horarios ya definidos para que el usuario solo tenga que escoger
    static String[] horarios = {
        "07:00 - 07:30", "07:30 - 08:00", "08:00 - 08:30", "08:30 - 09:00", "09:00 - 09:30", "09:30 - 10:00", "10:00 - 10:30", "10:30 - 11:00", "11:00 - 11:30", "11:30 - 12:00", "12:00 - 12:30", "13:30 - 14:00", "14:00 - 14:30", "14:30 - 15:00", "15:00 - 15:30", "15:30 - 16:00", "16:00 - 16:30", "16:30 - 17:00", "17:00 - 17:30", "17:30 - 18:00", "18:00 - 18:30", "18:30 - 19:00", "19:00 - 19:30", "19:30 - 20:00"
    };

    static Scanner scanner = new Scanner(System.in); //Se activa para poder escribir en la consola

    public static void main(String[] args) {

        //Dejamos los consultorios ya definidos
        listaConsultorios[0] = new CONSULTORIOS(101);
        listaConsultorios[1] = new CONSULTORIOS(102);
        listaConsultorios[2] = new CONSULTORIOS(201);
        listaConsultorios[3] = new CONSULTORIOS(202);
        listaConsultorios[4] = new CONSULTORIOS(203);
        listaConsultorios[5] = new CONSULTORIOS(204);

        int opcion = 1; //Empieza en 1 para que el while entre la primera vez y muestre el menu
        while (opcion < 8) {
            opcion = menu(); //Muestra el menu y guarda lo que el usuario escogio
            switch (opcion) {
                case 1: registrarPaciente(); break;
                case 2: registrarOdontologo(); break;
                case 3: registrarAsistente(); break;
                case 4: crearCita(); break;
                case 5: cancelarCita(); break;
                case 6: verTodasLasCitas(); break;
                case 7: verHistorialClinico(); break;
                case 8:
                    System.out.println(" ");
                    System.out.println("Hasta luego; gracias por usar este sistema");
                break;
                default:
                    System.out.println(" ");
                    System.out.println("Por favor escoga una de las opciones que estan en el menu.");
            }
        }
    }

    public static int menu() {
        System.out.println("/////////////////////////////////////////////////////////////");
        System.out.println("BIENVENIDOS AL SISTEMA DE GESTION DE CITAS ODONTOLOGICAS    /");
        System.out.println("POR FAVOR SELECCIONE UNA DE LAS OPCIONES                    /");
        System.out.println("----------------------------------------------------------- /");
        System.out.println("REGISTRAR                                                   /");
        System.out.println("1. Registrar paciente                                       /");
        System.out.println("2. Registrar odontologo                                     /");
        System.out.println("3. Registrar asistente                                      /");
        System.out.println("----------------------------------------------------------- /");
        System.out.println("CITAS                                                       /");
        System.out.println("4. Crear cita                                               /");
        System.out.println("5. Cancelar cita                                            /");
        System.out.println("----------------------------------------------------------- /");
        System.out.println("CONSULTAR                                                   /");
        System.out.println("6. Ver todas las citas                                      /");
        System.out.println("7. Historial clinico                                        /");
        System.out.println("----------------------------------------------------------- /");
        System.out.println("8. Salir                                                    /");
        System.out.println("/////////////////////////////////////////////////////////////");
        System.out.print("Digite su opcion:");
        int opcion = scanner.nextInt();
        return opcion;
    }
    
    public static String fechaATexto(int date, int month, int year) { //Nos ayuda a convertir la fecha de numeros a texto
        return date + "/" + month + "/" + year;
    }
    
    public static int fechaEsValida(int date, int month, int year) { //Cree este metodo para verificar que la fecha tenga sentido
        //Devueleve 1 si la fecha es valida, o 0 si no lo es
        //Las variables estan en ingles debido a que en español no hay ñ y se podria entender como otra cosa

        if (date < 1) {
            return 0; } //El dia no puede ser menor que 1 

        if (month < 1 || month > 12) {
            return 0; }// por el mes 1 y 12

        if (year < 2026) {
            return 0; } 

        int[] diasPorMes = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31}; //Dias maximos de cada mes

        if (date > diasPorMes[month - 1]) {
            return 0; } //Se mira que el dia no sea mayor al maximo permitido para ese mes

        return 1; //Devuelve 1 para indicar que la fecha es valida
    }

    public static void registrarPaciente() { //Empezamos con registar los pacientes
        System.out.println(" ");

        if (numeroDePacientes >= 1000000) { System.out.println("Límite de pacientes alcanzado.");
        return; }

        scanner.nextLine(); //Limipia buffer
        System.out.println("REGISTRAR PACIENTE");

        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();

        System.out.print("Documento:");
        int documento = scanner.nextInt();

        scanner.nextLine(); //Se limpia el buffer para que no se salte el telefono
        System.out.print("Telefono: ");
        String telefono = scanner.nextLine();

        System.out.print("Edad: ");
        int edad = scanner.nextInt();
        
        int opcion; //Guarda la opcion
        char sexo;

        do { //se repite hasta que elijan una de las 2 opciones
            System.out.println(" ");
            System.out.println("Sexo: ");
            System.out.println("1. Masculino");
            System.out.println("2. Femenino");
            System.out.print("Digite su opcion: ");
            opcion = scanner.nextInt(); //Lee opcion

            if (opcion < 1 || opcion > 2) { //Sino se eligen ninguno de los 2
            System.out.println("Porfavor escoje una de las 2 opciones");
        }
    
    } while (opcion < 1 || opcion > 2); //Ya cuando es elegido
    if (opcion == 1) {
        sexo = 'M';
    }
    else {
        sexo = 'F';
    }
    
        System.out.println(" ");
        System.out.println("HISTORIAL CLINICO");

        String[] tiposSangre = {"O+", "O-", "A+", "A-", "B+", "B-", "AB+", "AB-"}; //Arreglo con todos los tipos de sangre
        int opcionSangre = 0;
        do {
            System.out.println("Tipo de sangre:");
            System.out.println("1. O+");
            System.out.println("2. O-");
            System.out.println("3. A+");
            System.out.println("4. A-");
            System.out.println("5. B+");
            System.out.println("6. B-");
            System.out.println("7. AB+");
            System.out.println("8. AB-");
            System.out.print("Digite su opcion: ");
            opcionSangre = scanner.nextInt();
            if (opcionSangre < 1 || opcionSangre > 8) { System.out.println("Porfavor elija una de las opciones del menu"); }
        } while (opcionSangre < 1 || opcionSangre > 8);

        //Se guarda el tipo de la sangre elejida
        String tipoSangre = tiposSangre[opcionSangre - 1]; //Se resta 1 ya que el usuario ve las opciones desde 1, pero el arreglo empieza en 0
        scanner.nextLine();

        System.out.print("Enfermedades (Ninguna si no tiene): ");
        String enfermedades = scanner.nextLine();

        System.out.print("Alergias (Ninguna si no tiene): ");
        String alergias = scanner.nextLine();

        //Ahora con el objeto PACIENTES dejamos la informacion guardada
        listaPacientes[numeroDePacientes] = new PACIENTES(nombre, documento, telefono, edad, sexo, tipoSangre, enfermedades, alergias);

        numeroDePacientes = numeroDePacientes + 1; //Para el siguiente que se guarde

        System.out.println(" ");
        System.out.println("Paciente registrado");
        System.out.println("IDPACIENTE-" + numeroDePacientes);
    }

    public static void registrarOdontologo() {
        System.out.println("");
        if (numeroDeOdontologos >= 10) { System.out.println("Se ha alcanzado el maximo de odontologos"); 
        return; }

        scanner.nextLine();
        System.out.println("REGISTRAR ODONTOLOGO");

        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();

        System.out.print("Numero de documento: ");
        int documento = scanner.nextInt();

        scanner.nextLine();
        System.out.print("Telefono: ");
        String telefono = scanner.nextLine();

        listaOdontologos[numeroDeOdontologos] = new ODONTOLOGOS(nombre, documento, telefono, 0); //Ese 0 es porque asi viene el idConsultorio 
        numeroDeOdontologos = numeroDeOdontologos + 1;

        System.out.println(" ");
        System.out.println("Odontologo registrado");
        System.out.println("IDODONTOLOGO-" + numeroDeOdontologos);
    }

    public static void registrarAsistente() {
        System.out.println(" ");
        if (numeroDeAsistentes >= 10) { System.out.println("Se ha alcanzado el maximo de asistentes");
        return; }

        scanner.nextLine();
        System.out.println("REGISTRAR ASISTENTE");

        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();

        System.out.print("Numero de documento: ");
        int documento = scanner.nextInt();

        scanner.nextLine();
        System.out.print("Telefono: ");
        String telefono = scanner.nextLine();

        listaAsistentes[numeroDeAsistentes] = new ASISTENTES(nombre, documento, telefono, 0);
        numeroDeAsistentes = numeroDeAsistentes + 1;

        System.out.println(" ");
        System.out.println("Asistente registrado");
        System.out.println("IDASISTENTE-" + numeroDeAsistentes);
    }

    public static void crearCita() {
        System.out.println(" ");
        System.out.println("CREAR CITA");

        //Primeramente se revisa que no haya datos registrados, y si es asi se muestra un mensaje y se sale del metodo sin crear la cita.
        if (numeroDePacientes == 0) { System.out.println("No hay pacientes registrados.");
        return; }
        if (numeroDeOdontologos == 0) { System.out.println("No hay odontologos registrados.");
        return; }
        if (numeroDeAsistentes == 0){ System.out.println("No hay asistentes registrados.");
        return; }
        if (numeroDeCitas >= 1000000) { System.out.println("Limite de citas alcanzado.");
        return; }

        int opcionSolicitante = 0; //se pregunta quien va a crear la cita
        do {
            System.out.println("Quien solicita la cita?:");
            System.out.println("1. Paciente");
            System.out.println("2. Asistente");
            System.out.println("3. Odontologo");
            System.out.print("Digite su opcion: ");
            opcionSolicitante = scanner.nextInt();
            if (opcionSolicitante < 1 || opcionSolicitante > 3) { System.out.println("Porfavor escoja una de las opciones del menu"); }
        } while (opcionSolicitante < 1 || opcionSolicitante > 3);

        //Ahora se muestra la lista de pacientes para que el usuario escoja a cual paciente le va a crear la cita
        System.out.println(" ");
        System.out.println("Pacientes registrados:");
        for (int i = 0; i < numeroDePacientes; i = i + 1) {
            System.out.println((i + 1) + ". " + listaPacientes[i].getNombre() + " / Documento: " + listaPacientes[i].getDocumento()+ " / Telefono: " + listaPacientes[i].getTelefono());
        }
        int indicePaciente = -1; //Guarda al paciente elegido, empieza en -1 para saber que aun no se ha elegido
        do {
            System.out.print("Seleccione paciente: ");
        
            indicePaciente = scanner.nextInt() - 1; 
            if (indicePaciente < 0 || indicePaciente >= numeroDePacientes) { System.out.println("Porfavor elije a un paciente que este registrado"); }
        } while (indicePaciente < 0 || indicePaciente >= numeroDePacientes); //Se repite hasta escoger un paciente registrado

        int date = 0, month = 0, year = 0;
        do {
            System.out.println(" ");
            System.out.print("Dia de la cita (1-31): ");
            date = scanner.nextInt();
            System.out.print("Mes de la cita (1-12): ");
            month = scanner.nextInt();
            System.out.print("Año de la cita: ");
            year = scanner.nextInt();
            if (fechaEsValida(date, month, year) == 0) {
                System.out.println("Porfavor ingrese una fecha correcta");
            }
        } while (fechaEsValida(date, month, year) == 0); //Repite si la fecha no es valida

        System.out.println(" ");
        System.out.println("HORARIOS DISPONIBLES:");
        System.out.println("MAÑANA:");
        for (int i = 0; i <= 10; i = i + 1) {
            System.out.println((i + 1) + ". " + horarios[i]);//Se mira el arreglo de horarios
        }
        System.out.println("RECESO DE 12:30 A 13:30");

        System.out.println("TARDE:");
        for (int i = 11; i < 24; i = i + 1) {
            System.out.println((i + 1) + ". " + horarios[i]);
        }
        int indiceHora = -1;
        do {
            System.out.print("Sellecione un horario: ");
            indiceHora = scanner.nextInt();
            if (indiceHora < 1 || indiceHora > 24) { 
                System.out.println("Porfavor escoje un horario que este en el menu"); }
        } while (indiceHora < 1 || indiceHora > 24); //Hata escojer un horario que si este

        //Guardan los datos anteriores
        int indiceOdontologo  = -1;
        int indiceAsistente   = -1;
        int indiceConsultorio = -1;

        //Empezamos por el 1 que es el paciente debido a que este tiene unos limites ya que no lo hace manual
        if (opcionSolicitante == 1) {
            System.out.println(" ");
            System.out.println("Cita solicitada por paciente.");
            System.out.println("Buscando...");

            for (int i = 0; i < numeroDeOdontologos; i = i + 1) { //Se busca por cada odontologo registrado
                int ocupado = 0; //Y miramos si esta ocupado o no, empieza en 0 para decir que esta libre

                //Se mira cada cita que esta para ver esta en la misma fecha y horario, y si es asi se mira si el odontologo de esa cita es el mismo que el que estamos revisando
                for (int j = 0; j < numeroDeCitas; j = j + 1) {
                    if (listaCitas[j].getDate() == date 
                            && listaCitas[j].getMonth()== month
                            && listaCitas[j].getYear() == year
                            && listaCitas[j].getHorarioCita() == indiceHora
                            && listaCitas[j].getIdOdontologo() == i) {
                        ocupado = 1; 
                    }
                }

                if (ocupado == 0 && indiceOdontologo == -1) { indiceOdontologo = i; } //Si esta libre, se asigna ese odontologo y se guarda en el indice de este
            }

            //Ahora haremos lo mismo pero con el asistente
            for (int i = 0; i < numeroDeAsistentes; i = i + 1) {
                int ocupado = 0;
                for (int j = 0; j < numeroDeCitas; j = j + 1) {
                    if (listaCitas[j].getDate() == date
                            && listaCitas[j].getMonth() == month
                            && listaCitas[j].getYear() == year
                            && listaCitas[j].getHorarioCita() == indiceHora
                            && listaCitas[j].getIdAsistente() == i) {
                        ocupado = 1;
                    }
                }
                if (ocupado == 0 && indiceAsistente == -1) { indiceAsistente = i; }
            }

            //Ahora con el consultorio
            for (int i = 0; i < numeroDeConsultorios; i = i + 1) {
                int ocupado = 0;
                for (int j = 0; j < numeroDeCitas; j = j + 1) {
                    if (listaCitas[j].getDate() == date
                            && listaCitas[j].getMonth() == month
                            && listaCitas[j].getYear() == year
                            && listaCitas[j].getHorarioCita() == indiceHora
                            && listaCitas[j].getIdConsultorio() == i) {
                        ocupado = 1;
                    }
                }
                if (ocupado == 0 && indiceConsultorio == -1) { indiceConsultorio = i; }
            }

            //Si uno de estos 3 esta en -1, es porque no esat disponible
            if (indiceOdontologo == -1 || indiceAsistente == -1 || indiceConsultorio == -1) {
                System.out.println(" ");
                System.out.println("No encontramos citas disponibles para esa fecha y horario");
                if (indiceOdontologo == -1) System.out.println("- Odontologos: Ninguno disponible");
                if (indiceAsistente == -1) System.out.println("- Asistentes: Ninguno disponible");
                if (indiceConsultorio == -1) System.out.println("- Consultorios: Ninguno disponible");
                System.out.println("  Intente con otra fecha u horario.");
                return; //Se sale sin crear la cita
            }

            System.out.println(" "); //Si estan disponible los 3 
            System.out.println("Se asigno tu cita automaticamente: ");
            System.out.println("- Odontologo: " + listaOdontologos[indiceOdontologo].getNombre());
            System.out.println("- Asistente: " + listaAsistentes[indiceAsistente].getNombre());
            System.out.println("- Consultorio: " + listaConsultorios[indiceConsultorio].getNumero());

        //Ahora seguimos con el 2 y 3 que son los odontologos y asistentes ya que este es manual
        } else {

            //Mostramos la lista y el usuario elige el odontologo
            System.out.println(" ");
            System.out.println("Odontologos registrados:");
            for (int i = 0; i < numeroDeOdontologos; i = i + 1) {
                System.out.println("   " + (i + 1) + ". " + listaOdontologos[i].getNombre()); //Se muestra la lista de odontologos para que el usuario escoja
            }
            do {
                System.out.print("Seleccione odontologo: ");
                indiceOdontologo = scanner.nextInt() - 1;
                if (indiceOdontologo < 0 || indiceOdontologo >= numeroDeOdontologos) { System.out.println("Porfavor escoje una de las opciones que esten"); }
            } while (indiceOdontologo < 0 || indiceOdontologo >= numeroDeOdontologos);//Se repite hasta que se escoja un odontologo registrado

            //Asistente
            System.out.println(" ");
            System.out.println("Asistentes registrados:");
            for (int i = 0; i < numeroDeAsistentes; i = i + 1) {
                System.out.println("   " + (i + 1) + ". " + listaAsistentes[i].getNombre());
            }
            do {
                System.out.print("Seleccione asistente: ");
                indiceAsistente = scanner.nextInt() - 1;
                if (indiceAsistente < 0 || indiceAsistente >= numeroDeAsistentes) { System.out.println("Porfavor escoje una de las opciones que esten"); }
            } while (indiceAsistente < 0 || indiceAsistente >= numeroDeAsistentes);

            //Consultorio
            System.out.println(" ");
            System.out.println("Consultorios disponibles:");
            for (int i = 0; i < numeroDeConsultorios; i = i + 1) {
                System.out.println("   " + (i + 1) + ". Consultorio " + listaConsultorios[i].getNumero());
            }
            do {
                System.out.print("Seleccione consultorio: ");
                indiceConsultorio = scanner.nextInt() - 1;
                if (indiceConsultorio < 0 || indiceConsultorio >= numeroDeConsultorios) { System.out.println("Porfavor escoje una de las opciones que esten"); }
            } while (indiceConsultorio < 0 || indiceConsultorio >= numeroDeConsultorios);

            //Se verifican si estan disponibles 
            int consultorioOcupado = 0;
            int odontologoOcupado = 0;
            int asistenteOcupado = 0;

            for (int i = 0; i < numeroDeCitas; i = i + 1) { //Se mira cada cita registrada

                //Primero verificamos si esta cita existente es en la misma fecha y horario
                if (listaCitas[i].getDate() == date
                        && listaCitas[i].getMonth() == month
                        && listaCitas[i].getYear() == year
                        && listaCitas[i].getHorarioCita() == indiceHora) {

                    //Si hay conflicto de fecha y horario, revisamos si es el mismo recurso
                    if (listaCitas[i].getIdConsultorio() == indiceConsultorio) { consultorioOcupado = 1; }
                    if (listaCitas[i].getIdOdontologo() == indiceOdontologo) { odontologoOcupado = 1; }
                    if (listaCitas[i].getIdAsistente() == indiceAsistente) { asistenteOcupado = 1; }
                }
            }

            //Si uno de los 3 estan ocupados, muestra un mensaje de que esta ocupado
            if (consultorioOcupado == 1 || odontologoOcupado == 1 || asistenteOcupado == 1) {
                System.out.println("");
                System.out.println("Estos se encuentran ocupados en esa misma fecha y horario:");
                if (consultorioOcupado == 1) { System.out.println("- Consultorio " + listaConsultorios[indiceConsultorio].getNumero() + " ocupado"); }
                if (odontologoOcupado == 1) { System.out.println("- Odontologo " + listaOdontologos[indiceOdontologo].getNombre() + " ocupado"); }
                if (asistenteOcupado == 1) { System.out.println("- Asistente " + listaAsistentes[indiceAsistente].getNombre() + " ocupado"); }
                System.out.println("Intente con otra fecha u horario");
                return; //Y si es asi no se crea la cita
            }
        }

        //Es para guardar la cita con todos esos datos y si estos tambien estan disponibles
        listaCitas[numeroDeCitas] = new CALENDARIO(
            numeroDeCitas + 1,
            date, month, year,
            indiceHora,
            indicePaciente,
            indiceOdontologo,
            indiceAsistente,
            indiceConsultorio);

        numeroDeCitas = numeroDeCitas + 1; //+1 para la proxima cita

        System.out.println(" ");
        System.out.println("CITA CREADA EXITOSAMENTE");
        System.out.println("Detalles de la cita:");
        System.out.println("Paciente: " + listaPacientes[indicePaciente].getNombre());
        System.out.println("Odontologo: " + listaOdontologos[indiceOdontologo].getNombre());
        System.out.println("Asistente: " + listaAsistentes[indiceAsistente].getNombre());
        System.out.println("Consultorio: " + listaConsultorios[indiceConsultorio].getNumero());
        System.out.println("Fecha: " + fechaATexto(date, month, year));//Se combinan los 3 variables en una misma
        System.out.println("Horario: " + horarios[indiceHora - 1]);
        System.out.println(" ");
    }

    public static void cancelarCita() {
        System.out.println(" ");
        if (numeroDeCitas == 0) { System.out.println("No hay citas registradas");
        return; } //Si no hay citas creadas

        // Mostramos todas las citas para que el usuario vea los IDs disponibles
        System.out.println("CITAS REGISTRADAS:");
        System.out.println(" ");
        for (int i = 0; i < numeroDeCitas; i = i + 1) {
            CALENDARIO cita = listaCitas[i]; // Variable temporal para no escribir listaCitas[i] tantas veces
            System.out.println( "Cita ID: " + cita.getIdCita() +" / "+ "Fecha: " + fechaATexto(cita.getDate(), cita.getMonth(), cita.getYear()) + " / "+ "Horario: " + horarios[cita.getHorarioCita() - 1] + " / "+ "Paciente: " + listaPacientes[cita.getIdPaciente()].getNombre() + " / "+ "Odontologo: "  + listaOdontologos[cita.getIdOdontologo()].getNombre() + " / "+ "Asistente: "   + listaAsistentes[cita.getIdAsistente()].getNombre() + " / "+ "Consultorio: " + listaConsultorios[cita.getIdConsultorio()].getNumero()
            );
        }
        System.out.println(" ");

        System.out.print("Ingresa el ID de la cita que queiras cancelar: ");
        int idBuscado = scanner.nextInt();

        int encontrada = 0; 
        for (int i = 0; i < numeroDeCitas; i = i + 1) { //Se busca la cita con el ID que se ingreso
            if (listaCitas[i].getIdCita() == idBuscado) { //Si se encuentra el ID de la cita, se elimina y se liberan los recursos
                encontrada = 1; //Se marca como encontrada para no mostrar el mensaje de que no se encontro

                for (int j = i; j < numeroDeCitas - 1; j = j + 1) { //Se elimina la cita moviendo las siguientes para atras
                    listaCitas[j] = listaCitas[j + 1];
                }

                listaCitas[numeroDeCitas - 1] = null; //Se libera la memoria que estaba ocupando esa cita, y no quede una cita vacia ahi

                numeroDeCitas = numeroDeCitas - 1;//Debido a que se borro una cita, ahora hay una cita menos registrada

                System.out.println(" ");
                System.out.println("Eliminando cita...");
                System.out.println("Cita eliminada");
            }
        }
        if (encontrada == 0) {
            System.out.println(" ");
            System.out.println("Porfavor escoje una cita que este registrada"); //Si no se encontro el ID
        }
    }

    public static void verTodasLasCitas() {
        System.out.println(" ");
        if (numeroDeCitas == 0) { System.out.println("No se ha creado una cita");
        return; } //Si no hay citas creadas

        System.out.println("CITAS REGISTRADAS");
        System.out.println(" ");
        for (int i = 0; i < numeroDeCitas; i = i + 1) { //Se muestra la informacion de cada cita registrada
            CALENDARIO cita = listaCitas[i];
            System.out.println(
                "Cita ID: " + cita.getIdCita() + " / " +"Fecha: " + fechaATexto(cita.getDate(), cita.getMonth(), cita.getYear()) + " / " + "Horario: " + horarios[cita.getHorarioCita() - 1] + " / " +"Paciente: " + listaPacientes[cita.getIdPaciente()].getNombre() + " / " + "Odontologo: "  + listaOdontologos[cita.getIdOdontologo()].getNombre() + " / " + "Asistente: " + listaAsistentes[cita.getIdAsistente()].getNombre() + " / " + "Consultorio: " + listaConsultorios[cita.getIdConsultorio()].getNumero()
            );
        }
        System.out.println(" ");
    }

    public static void verHistorialClinico() {
        System.out.println(" ");
        if (numeroDePacientes == 0) { System.out.println("No hay pacientes registrados");
        return; }

        System.out.println("HISTORIAL CLINICO DE PACIENTES");
        System.out.println(" ");
        for (int i = 0; i < numeroDePacientes; i = i + 1) {
            PACIENTES p = listaPacientes[i];
            System.out.println( (i + 1) + "/" + "Nombre: " + p.getNombre() + " / " + "Doc: " + p.getDocumento() + " / " + "Tel: " + p.getTelefono() + " / " + "Edad: " + p.getEdad() + " / " + "Sexo: " + p.getSexo() + " / " + "Sangre: " + p.getTipoSangre() + " / " + "Enfermedades: " + p.getEnfermedades() + " / " + "Alergias: " + p.getAlergias()
            );
            System.out.println(" ");
        }
    }
}