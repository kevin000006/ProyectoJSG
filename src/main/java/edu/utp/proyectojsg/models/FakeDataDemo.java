package edu.utp.proyectojsg.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class FakeDataDemo {
    
    public static List<ProfesionModel> obtenerListaProfesiones() {
        List<ProfesionModel> listaProfesiones = new ArrayList<>();

        // 10 Profesiones de ejemplo
        listaProfesiones.add(new ProfesionModel(101, "Ingeniero de Software", "Diseña, desarrolla y mantiene sistemas de software.", true));
        listaProfesiones.add(new ProfesionModel(102, "Contador Público", "Registra y audita las transacciones financieras de una entidad.", true));
        listaProfesiones.add(new ProfesionModel(103, "Diseñador Gráfico", "Crea conceptos visuales, utilizando software o a mano.", true));
        listaProfesiones.add(new ProfesionModel(104, "Médico General", "Diagnostica y trata enfermedades y lesiones comunes.", true));
        listaProfesiones.add(new ProfesionModel(105, "Arquitecto", "Planifica y diseña edificios y otras estructuras.", true));
        listaProfesiones.add(new ProfesionModel(106, "Abogado", "Representa a clientes en asuntos legales y defiende causas.", true));
        listaProfesiones.add(new ProfesionModel(107, "Técnico de Redes", "Instala, mantiene y repara equipos de red y comunicación.", true));
        listaProfesiones.add(new ProfesionModel(108, "Chef", "Supervisa la cocina, planifica menús y prepara platos.", true));
        listaProfesiones.add(new ProfesionModel(109, "Docente", "Enseña materias específicas en un nivel educativo.", true));
        listaProfesiones.add(new ProfesionModel(110, "Analista de Datos", "Recopila, procesa y analiza grandes conjuntos de datos.", true));

        return listaProfesiones;
    }
    
    public static List<PerfilModel> obtenerListaPerfiles() {
        List<PerfilModel> listaPerfiles = new ArrayList<>();

        // 3 Perfiles definidos
        listaPerfiles.add(new PerfilModel(1, "Administrador", true, "Acceso total y gestión completa del sistema."));
        listaPerfiles.add(new PerfilModel(2, "Supervisor", true, "Gestión de equipos, reportes y tareas específicas."));
        listaPerfiles.add(new PerfilModel(3, "Colaborador", true, "Ejecución de tareas asignadas y registro de actividades."));

        return listaPerfiles;
    }
    
    
    public static List<EmpleadoModel> obtenerListaEmpleados() {
        List<ProfesionModel> profesiones = obtenerListaProfesiones();
        List<PerfilModel> perfiles = obtenerListaPerfiles();
        List<EmpleadoModel> listaEmpleados = new ArrayList<>();

        if (perfiles.size() < 3 || profesiones.isEmpty()) {
            System.err.println("Error: No hay suficientes perfiles o profesiones definidos.");
            return listaEmpleados;
        }

        // --- Perfiles ---
        PerfilModel admin = perfiles.get(0);    // Asumo index 0
        PerfilModel supervisor = perfiles.get(1); // Asumo index 1
        PerfilModel colaborador = perfiles.get(2); // Asumo index 2
        
        int contador = 1; // Para el código de empleado

        // 1. ADMINISTRADOR
        listaEmpleados.add(new EmpleadoModel(
            "EMP" + String.format("%03d", contador++), "Ana", "Gómez", "ana.gomez@empresa.com", "Femenino", 40,
            profesiones.get(0), "anagomez_admin", admin, "claveA"
        ));

        // 2. 4 SUPERVISORES
        String[] nombresSup = {"Carlos", "Diana", "Enrique", "Fernanda"};
        String[] apellidosSup = {"Pérez", "Castro", "Ríos", "Méndez"};
        for (int i = 0; i < 4; i++) {
            listaEmpleados.add(new EmpleadoModel(
                "EMP" + String.format("%03d", contador++), 
                nombresSup[i], apellidosSup[i], 
                nombresSup[i].toLowerCase() + "@empresa.com", 
                (i % 2 == 0) ? "Masculino" : "Femenino", 38 - i,
                profesiones.get((i + 1) % profesiones.size()), // Rota entre profesiones
                "sup" + (i + 1), supervisor, "claveS" + (i + 1)
            ));
        }

        // 3. 30 COLABORADORES
        int totalColaboradores = 30;
        String[] generos = {"Masculino", "Femenino"};
        for (int i = 0; i < totalColaboradores; i++) {
            int profIndex = (i + 5) % profesiones.size(); // Para rotar las profesiones
            String nombre = "Colab" + (i + 1);
            String apellido = "Trabajo" + (i + 1);
            String genero = generos[i % 2];
            int edad = 25 + (i % 10);
            
            listaEmpleados.add(new EmpleadoModel(
                "EMP" + String.format("%03d", contador++), 
                nombre, apellido, 
                "colab" + (i + 1) + "@empresa.com", 
                genero, edad,
                profesiones.get(profIndex), 
                "colab" + (i + 1), colaborador, "claveC" + (i + 1)
            ));
        }

        return listaEmpleados;
    }
    
    public static List<EmpleadoModel> obtenerListaEmpleadosPaginada(
        int registrosPorPagina,
        int numeroPagina
    ) {
        List<EmpleadoModel> listaCompleta = obtenerListaEmpleados();
        
        if (listaCompleta == null || listaCompleta.isEmpty()) {
            return new ArrayList<>();
        }

        // Calcula el índice de inicio
        int indiceInicio = (numeroPagina - 1) * registrosPorPagina;
        
        // Si el índice de inicio es mayor o igual al tamaño de la lista, retorna una lista vacía
        if (indiceInicio >= listaCompleta.size()) {
            return new ArrayList<>();
        }
        
        // Calcula el índice de fin (el índice exclusivo de la sublista)
        int indiceFin = Math.min(indiceInicio + registrosPorPagina, listaCompleta.size());

        // Retorna la sublista paginada
        return listaCompleta.subList(indiceInicio, indiceFin);
    }
    
    public static List<ComboListItem> getProfesionesComboList() {
        // Obtener la lista completa de ProfesionModel
        List<ProfesionModel> profesiones = obtenerListaProfesiones();
        List<ComboListItem> comboList = new ArrayList<>();

        for (ProfesionModel profesion : profesiones) {
            // Se asume que ProfesionModel tiene un método getCodigo() y getNombre()
            comboList.add(new ComboListItem(profesion.getCodigo(), profesion.getNombre()));
        }
        
        return comboList;
    }
    
    public static List<ComboListItem> getPerfilesComboList() {
        // Obtener la lista completa de PerfilModel
        List<PerfilModel> perfiles = obtenerListaPerfiles();
        List<ComboListItem> comboList = new ArrayList<>();

        for (PerfilModel perfil : perfiles) {
            // Se asume que PerfilModel tiene un método getCodigo() y getNombre()
            comboList.add(new ComboListItem(perfil.getCodigo(), perfil.getNombre()));
        }
        
        return comboList;
    }
    
    public static List<ComboListItemString> getGenerosComboList() {
        List<ComboListItemString> comboList = new ArrayList<>();
        
        // El ID puede ser un número simple (1, 2, 3...) o un código (M, F, O)
        comboList.add(new ComboListItemString("", "--Seleccionar Genero--"));
        comboList.add(new ComboListItemString("M", "Masculino"));
        comboList.add(new ComboListItemString("F", "Femenino"));
        comboList.add(new ComboListItemString("O", "Otro")); 
        
        return comboList;
    }
 
    public static List<EstadoTareaModel> obtenerListaEstados() {
        List<EstadoTareaModel> listaEstados = new ArrayList<>();

        // --- ESTADOS INICIALES ---

        // 1. CREADA (INICIO) - Rol: Administrador
        listaEstados.add(new EstadoTareaModel(
            1, "Creada", "Tarea recién definida por el Administrador. Lista para asignar.",
            "#A9A9A9", // Gris oscuro
            "#FFFFFF", // Blanco
            true
        ));

        // 2. ASIGNADA - Rol: Supervisor (en su bandeja)
        listaEstados.add(new EstadoTareaModel(
            2, "Asignada", "Tarea asignada a un equipo o supervisor, pendiente de delegación al trabajador.",
            "#008080", // Verde azulado
            "#FFFFFF", // Blanco
            true
        ));

        // --- ESTADOS DEL TRABAJADOR ---

        // 3. PENDIENTE - Rol: Trabajador (en su bandeja)
        listaEstados.add(new EstadoTareaModel(
            3, "Pendiente", "Tarea en la bandeja del Trabajador, lista para ser iniciada o devuelta.",
            "#FFC107", // Amarillo/Ámbar
            "#343A40", // Negro oscuro
            true
        ));

        // 4. EN CURSO - Rol: Trabajador (Trabajando)
        listaEstados.add(new EstadoTareaModel(
            4, "En Curso", "El Trabajador está realizando activamente las tareas asignadas.",
            "#007BFF", // Azul brillante
            "#FFFFFF", // Blanco
            true
        ));

        // 5. DEVUELTA - Rol: Supervisor (Reacción a devolución del Trabajador)
        listaEstados.add(new EstadoTareaModel(
            5, "Devuelta", "El Trabajador regresó la tarea al Supervisor por dudas o bloqueo.",
            "#F08080", // Rojo claro/Coral
            "#343A40", // Negro oscuro
            true
        ));
        
        // 6. REVISIÓN - Rol: Supervisor (Aprobación final)
        listaEstados.add(new EstadoTareaModel(
            6, "En Revisión", "El Trabajador ha finalizado y la tarea está esperando la aprobación del Supervisor.",
            "#800080", // Púrpura
            "#FFFFFF", // Blanco
            true
        ));

        // --- ESTADOS FINALES ---

        // 7. CANCELADA - Rol: Supervisor (Cancelación previa al cierre)
        listaEstados.add(new EstadoTareaModel(
            7, "Cancelada", "La tarea fue descartada por el Supervisor y está pendiente de cierre final.",
            "#343A40", // Gris muy oscuro
            "#FFFFFF", // Blanco
            true
        ));
        
        // 8. CERRADA (FINAL)
        listaEstados.add(new EstadoTareaModel(
            8, "Cerrada", "El ciclo de vida de la tarea ha finalizado (ya sea por éxito o cancelación).",
            "#28A745", // Verde para éxito/fin
            "#FFFFFF", // Blanco
            true
        ));

        return listaEstados;
    }
    
    public static List<PrioridadTareaModel> obtenerListaPrioridades() {
        List<PrioridadTareaModel> listaPrioridades = new ArrayList<>();

        // 1. BAJO (Generalmente, color verde/azul claro)
        listaPrioridades.add(new PrioridadTareaModel(
            1, "Bajo", "La tarea puede esperar. No es crítica para la operación inmediata.",
            "#28A745", // Verde claro (Éxito)
            "#FFFFFF", // Blanco
            true,
            1
        ));

        // 2. MEDIO (Generalmente, color amarillo/naranja)
        listaPrioridades.add(new PrioridadTareaModel(
            2, "Medio", "La tarea debe realizarse pronto, pero no interrumpe el trabajo actual.",
            "#FFC107", // Amarillo/Ámbar (Advertencia)
            "#343A40", // Negro oscuro
            true,
                2
        ));

        // 3. ALTO (Generalmente, color rojo)
        listaPrioridades.add(new PrioridadTareaModel(
            3, "Alto", "La tarea es crítica y debe ser atendida inmediatamente. Bloquea otras tareas.",
            "#DC3545", // Rojo (Peligro)
            "#FFFFFF", // Blanco
            true,
               3
        ));

        return listaPrioridades;
    }
    
    public static List<EquipoModel> obtenerListaEquipos() {
        // 1. Obtener la lista de empleados para encontrar a los supervisores
        List<EmpleadoModel> empleados = obtenerListaEmpleados();
        List<EquipoModel> listaEquipos = new ArrayList<>();

        // Buscar a los supervisores: (Asumo que el supervisor tiene el perfil 'Supervisor')
        // En la lista de 35 empleados, los supervisores van de EMP002 a EMP005 (los 4 primeros después del Admin)
        EmpleadoModel supervisor1 = empleados.stream()
                .filter(e -> e.getPerfil().getNombre().equals("Supervisor"))
                .findFirst() // El primer supervisor encontrado
                .orElse(null);

        EmpleadoModel supervisor2 = empleados.stream()
                .filter(e -> e.getPerfil().getNombre().equals("Supervisor"))
                .skip(1) // Salta al primer supervisor para obtener el segundo
                .findFirst()
                .orElse(null);
        
         EmpleadoModel supervisor3 = empleados.stream()
                .filter(e -> e.getPerfil().getNombre().equals("Supervisor"))
                .skip(3) // Salta al primer supervisor para obtener el segundo
                .findFirst()
                .orElse(null);

        // 2. Crear los 2 equipos
        if (supervisor1 != null) {
            listaEquipos.add(new EquipoModel(
                201, 
                "Equipo Alpha", 
                "Encargado del desarrollo de la plataforma principal.", 
                supervisor1, // Carlos Pérez (EMP002)
                15,          // cntTareasAsignadas
                10,          // cntColaboradores
                true
            ));
        }

        if (supervisor2 != null) {
            listaEquipos.add(new EquipoModel(
                202, 
                "Equipo Beta", 
                "Responsable de las pruebas de calidad y automatización.", 
                supervisor2, // Diana Castro (EMP003)
                20,          // cntTareasAsignadas
                8,           // cntColaboradores
                true
            ));
        }
        
        if (supervisor3 != null) {
            listaEquipos.add(new EquipoModel(
                202, 
                "Equipo Gamma", 
                "Responsable de las pruebas de calidad y automatización.", 
                supervisor3, // Diana Castro (EMP003)
                10,          // cntTareasAsignadas
                4,           // cntColaboradores
                true
            ));
        }
        
        return listaEquipos;
    }
    
    public static List<TareaModel> obtenerListaTareas() {
        List<TareaModel> listaTareas = new ArrayList<>();

        // 1. Obtener datos de apoyo
        List<EmpleadoModel> empleados = obtenerListaEmpleados();
        List<EstadoTareaModel> estados = obtenerListaEstados();
        List<PrioridadTareaModel> prioridades = obtenerListaPrioridades();
        List<EquipoModel> equipos = obtenerListaEquipos();
        
        // Asignación de Roles y Objetos
        EmpleadoModel admin = empleados.get(0);              
        EmpleadoModel supervisor = empleados.get(1);         
        EmpleadoModel colaborador1 = empleados.get(5);       
        EmpleadoModel colaborador2 = empleados.get(6);   
        EmpleadoModel colaborador3 = empleados.get(7);
        
        EquipoModel equipoAlpha = equipos.get(0);
        EquipoModel equipoBeta = equipos.get(1);
        
        // Estados y Prioridades
        EstadoTareaModel CREADA = estados.get(0);
        EstadoTareaModel ASIGNADA = estados.get(1);
        EstadoTareaModel PENDIENTE = estados.get(2);
        EstadoTareaModel EN_CURSO = estados.get(3);
        EstadoTareaModel DEVUELTA = estados.get(4);
        EstadoTareaModel REVISION = estados.get(5);
        EstadoTareaModel CANCELADA = estados.get(6);
        EstadoTareaModel CERRADA = estados.get(7);

        PrioridadTareaModel BAJA = prioridades.get(0);
        PrioridadTareaModel MEDIA = prioridades.get(1);
        PrioridadTareaModel ALTA = prioridades.get(2);

        // --- Generación de las 15 Tareas (AJUSTANDO A NULL) ---
        LocalDateTime hoy = LocalDateTime.now();
        LocalDateTime manana = hoy.plusDays(1);
        LocalDateTime pasado = hoy.plusDays(2);
/*
        // 1. Tarea Crítica - En curso (ALTA)
        listaTareas.add(new TareaModel(1, "Fix de Emergencia en API de Clientes", "Error 500 al procesar pagos. Requiere atención inmediata.", 
            admin, equipoAlpha, colaborador1, EN_CURSO, ALTA, hoy.minusDays(1), hoy.plusHours(4), Optional.empty()));

        // 2. Tarea de Desarrollo Principal - Asignada al Equipo, sin responsable.
        listaTareas.add(new TareaModel(2, "Implementar Módulo de Notificaciones", "Desarrollo del nuevo servicio de envío de correos.", 
            admin, equipoAlpha, null, ASIGNADA, MEDIA, hoy.minusDays(3), hoy.plusDays(10), Optional.empty())); 

        // 3. Tarea Administrativa - Creada, sin equipo ni responsable.
        listaTareas.add(new TareaModel(3, "Actualizar Documentación de Licencias", "Revisar y actualizar la lista de licencias de software.", 
            admin, null, null, CREADA, BAJA, hoy.minusDays(5), hoy.plusWeeks(2), Optional.empty())); 

        // 4. Tarea de QA - En Revisión
        listaTareas.add(new TareaModel(4, "Revisar Casos de Prueba 4.1", "El colaborador 2 terminó la creación de casos, pendiente de aprobación.", 
            admin, equipoAlpha, colaborador2, REVISION, ALTA, hoy.minusDays(2), hoy.minusDays(1), Optional.empty()));

        // 5. Tarea Devuelta
        listaTareas.add(new TareaModel(5, "Ajustar Layout del Dashboard", "El trabajador lo devolvió por dudas sobre la librería X.", 
            admin, equipoAlpha, colaborador1, DEVUELTA, MEDIA, hoy.minusDays(7), hoy.plusDays(3), Optional.empty()));

        // 6. Tarea Finalizada - Cerrada
        listaTareas.add(new TareaModel(6, "Instalar Servidor de Desarrollo", "Instalación del nuevo servidor de preproducción.", 
            supervisor, equipoAlpha, colaborador2, CERRADA, BAJA, hoy.minusWeeks(3), hoy.minusWeeks(2), Optional.of(hoy.minusWeeks(2).plusHours(4))));

        // 7. Tarea en Curso
        listaTareas.add(new TareaModel(7, "Optimización de Consultas SQL Lentas", "Analizar y optimizar las 5 consultas más lentas.", 
            supervisor, equipoAlpha, colaborador2, EN_CURSO, MEDIA, hoy.minusDays(4), hoy.plusDays(5), Optional.empty()));
            
        // 8. Tarea Pendiente
        listaTareas.add(new TareaModel(8, "Revisar Bug de Inserción", "Error reportado por el cliente A. Urgente.", 
            admin, equipoAlpha, colaborador1, PENDIENTE, ALTA, hoy.minusDays(1), hoy.plusDays(2), Optional.empty()));

        // 9. Tarea Pendiente
        listaTareas.add(new TareaModel(9, "Refactorizar Código Antiguo", "Mejora continua en el módulo de inventario.", 
            supervisor, equipoAlpha, colaborador2, PENDIENTE, BAJA, hoy.minusDays(10), hoy.plusDays(20), Optional.empty()));

        // 10. Tarea Cancelada, sin responsable.
        listaTareas.add(new TareaModel(10, "Integración con Sistema Legacy Z", "El proyecto fue cancelado.", 
            admin, equipoAlpha, null, CANCELADA, ALTA, hoy.minusWeeks(4), hoy.minusDays(10), Optional.empty())); 

        // 11. Tarea Creada, sin asignar.
        listaTareas.add(new TareaModel(11, "Diseño de Base de Datos para Módulo Nuevo", "Definición de tablas y relaciones.", 
            admin, null, null, CREADA, MEDIA, hoy.minusDays(2), hoy.plusWeeks(1), Optional.empty())); 
            
        // 12. Tarea Cerrada
        listaTareas.add(new TareaModel(12, "Migración de Servidor a Cloud", "Tarea crítica ya finalizada con éxito.", 
            admin, equipoAlpha, colaborador1, CERRADA, ALTA, hoy.minusMonths(1), hoy.minusWeeks(3), Optional.of(hoy.minusWeeks(3).plusDays(1))));
            
        // 13. Tarea Devuelta (Urgente)
        listaTareas.add(new TareaModel(13, "Problema con la Generación de PDFs", "Devuelto por trabajador, no se puede replicar el error.", 
            admin, equipoAlpha, colaborador2, DEVUELTA, ALTA, hoy.minusDays(1), hoy.plusHours(12), Optional.empty()));
            
        // 14. Tarea En Curso
        listaTareas.add(new TareaModel(14, "Reunión de Planificación de Sprint", "Preparar la agenda y materiales para el próximo sprint.", 
            supervisor, equipoAlpha, colaborador1, EN_CURSO, BAJA, hoy.minusHours(5), hoy.plusDays(1), Optional.empty()));
            
        // 15. Tarea Pendiente
        listaTareas.add(new TareaModel(15, "Revisar logs de Producción", "Revisión diaria de logs en busca de errores silenciosos.", 
            supervisor, equipoAlpha, colaborador2, PENDIENTE, MEDIA, hoy.minusHours(10), hoy.plusDays(1), Optional.empty()));
        
        // 16. Tarea en Revisión (Supervisor debe actuar rápido)
        listaTareas.add(new TareaModel(16, "Refactorizar Componente de Menú Móvil", "Optimización de rendimiento en dispositivos pequeños.", 
            supervisor, equipoAlpha, colaborador3, REVISION, ALTA, hoy.minusDays(5), hoy.minusHours(5), Optional.empty()));

        // 17. Tarea Pendiente (Baja, puede esperar)
        listaTareas.add(new TareaModel(17, "Investigación sobre AI Generativa", "Analizar posibles usos de modelos de IA en el futuro.", 
            admin, equipoBeta, colaborador3, PENDIENTE, BAJA, hoy.minusDays(2), hoy.plusWeeks(4), Optional.empty()));

        // 18. Tarea Cerrada (Exitosa)
        listaTareas.add(new TareaModel(18, "Implementar autenticación de dos factores (2FA)", "Implementación del segundo factor de seguridad.", 
            admin, equipoBeta, colaborador1, CERRADA, ALTA, hoy.minusMonths(2), hoy.minusWeeks(1), Optional.of(hoy.minusWeeks(1).plusHours(2))));

        // 19. Tarea Creada (sin asignar a equipo ni persona)
        listaTareas.add(new TareaModel(19, "Definición de Nuevos KPIs de Usabilidad", "El administrador necesita definir la métrica antes de asignar.", 
            admin, null, null, CREADA, MEDIA, hoy.minusDays(1), manana.plusDays(7), Optional.empty()));

        // 20. Tarea en Curso (Equipo Beta)
        listaTareas.add(new TareaModel(20, "Diseño de UX para la página de 'Contacto'", "Crear wireframes y prototipos finales.", 
            supervisor, equipoBeta, colaborador3, EN_CURSO, MEDIA, hoy.minusHours(10), manana, Optional.empty()));
            
        // 21. Tarea Devuelta (Falta información crítica)
        listaTareas.add(new TareaModel(21, "Actualización de dependencias NPM", "Devuelta al supervisor porque la nueva versión requiere un cambio estructural no autorizado.", 
            colaborador3, equipoAlpha, colaborador3, DEVUELTA, ALTA, hoy.minusDays(1), hoy.plusHours(12), Optional.empty()));

        // 22. Tarea Asignada (Lista para el Supervisor de Beta)
        listaTareas.add(new TareaModel(22, "Actualizar Certificados SSL", "Renovación de los certificados del servidor de producción.", 
            admin, equipoBeta, null, ASIGNADA, ALTA, hoy.minusHours(2), hoy.plusHours(6), Optional.empty()));

        // 23. Tarea Pendiente (Media)
        listaTareas.add(new TareaModel(23, "Test de Carga para el Servidor de Imágenes", "Realizar pruebas de estrés en el nuevo CDN.", 
            supervisor, equipoAlpha, colaborador1, PENDIENTE, MEDIA, hoy.minusDays(8), hoy.plusDays(4), Optional.empty()));

        // 24. Tarea Cancelada (por obsolescencia)
        listaTareas.add(new TareaModel(24, "Creación de Reporte de Uso Mensual (Versión Antigua)", "El formato antiguo fue reemplazado, esta tarea es obsoleta.", 
            admin, equipoAlpha, null, CANCELADA, BAJA, hoy.minusMonths(3), hoy.minusMonths(1), Optional.empty()));

        // 25. Tarea en Curso (Media)
        listaTareas.add(new TareaModel(25, "Implementar sistema de caché en base de datos", "Uso de Redis para reducir latencia.", 
            supervisor, equipoBeta, colaborador3, EN_CURSO, MEDIA, hoy.minusDays(1), pasado, Optional.empty()));

        // 26. Tarea Creada, sin asignar
        listaTareas.add(new TareaModel(26, "Reunión para Definir Alcance del Proyecto Z", "Se requiere la definición de la dirección antes de la asignación.", 
            admin, null, null, CREADA, ALTA, hoy.minusHours(4), hoy.plusDays(3), Optional.empty()));

        // 27. Tarea Cerrada (Baja)
        listaTareas.add(new TareaModel(27, "Limpieza de Logs de Desarrollo", "Mantenimiento periódico de los archivos de registro.", 
            supervisor, equipoAlpha, colaborador1, CERRADA, BAJA, hoy.minusDays(15), hoy.minusDays(7), Optional.of(hoy.minusDays(7).plusHours(1))));

        // 28. Tarea Devuelta (Urgente por Supervisor)
        listaTareas.add(new TareaModel(28, "Revisar Fugas de Memoria en el Backend", "El supervisor devolvió la tarea con notas de optimización.", 
            supervisor, equipoBeta, colaborador3, DEVUELTA, ALTA, hoy.minusDays(3), manana, Optional.empty()));
            
        // 29. Tarea Pendiente (Baja)
        listaTareas.add(new TareaModel(29, "Mejorar la documentación interna del código", "Añadir Javadocs a las clases principales.", 
            colaborador3, equipoAlpha, colaborador1, PENDIENTE, BAJA, hoy.minusWeeks(2), hoy.plusWeeks(2), Optional.empty()));
            
        // 30. Tarea Asignada (Lista para delegar)
        listaTareas.add(new TareaModel(30, "Preparación de Entorno para Nuevos Colaboradores", "Configurar 5 nuevas cuentas y entornos de desarrollo.", 
            admin, equipoBeta, null, ASIGNADA, MEDIA, hoy.minusHours(8), hoy.plusDays(5), Optional.empty()));
        */
        return listaTareas;
    }
    
    public static List<TareaModel> obtenerTareasPaginadas(
        int numeroPagina, 
        int tamanoPagina) 
    {
        List<TareaModel> listaCompleta = obtenerListaTareas();
        
        if (listaCompleta == null || listaCompleta.isEmpty() || tamanoPagina <= 0) {
            return new ArrayList<>();
        }

        // Aseguramos que el número de página sea al menos 1
        int paginaActual = Math.max(1, numeroPagina);
        
        // 1. Calcular el índice de inicio (offset)
        // Ejemplo: Página 1 * 5 elementos = 5. Pero el índice debe ser 0.
        // Índice de inicio = (Página - 1) * Tamaño de Página
        int indiceInicio = (paginaActual - 1) * tamanoPagina;
        
        // 2. Calcular el índice de fin
        // El índice de fin es el índice de inicio + el tamaño de la página
        int indiceFin = indiceInicio + tamanoPagina;
        
        // 3. Validar si el índice de inicio está fuera del límite de la lista
        if (indiceInicio >= listaCompleta.size()) {
            // Si la página solicitada es mayor que la última página real, devolvemos una lista vacía.
            return new ArrayList<>();
        }
        
        // 4. Asegurar que el índice de fin no se exceda del tamaño real de la lista
        // Si el índice de fin calculado es mayor que el tamaño total, usamos el tamaño total como límite.
        indiceFin = Math.min(indiceFin, listaCompleta.size());
        
        // 5. Usar subList() para obtener la porción
        // subList(fromIndex, toIndex) es exclusivo en el toIndex
        return listaCompleta.subList(indiceInicio, indiceFin);
    }
    
    private static EstadoTareaModel buscarEstadoPorCodigo(int codigo) {
        return obtenerListaEstados().stream()
                .filter(e -> e.getCodigo() == codigo)
                .findFirst()
                .orElse(null);
    }
    
    private static EmpleadoModel buscarEmpleadoPorCodigo(String codigo) {
        return obtenerListaEmpleados().stream()
                .filter(e -> e.getCodigo() == codigo)
                .findFirst()
                .orElse(null);
    }
    
    public static List<BitacoraTareaModel> simularBitacoraCancelada(TareaModel tarea) {
    
        List<BitacoraTareaModel> historial = new ArrayList<>();
        
        // Empleados: Admin (1), Supervisor (2), Trabajador (el 6to de la lista es colaborador, código 6)
        EmpleadoModel admin = obtenerListaEmpleados().get(0); 
        EmpleadoModel supervisor = obtenerListaEmpleados().get(2); 
        EmpleadoModel trabajador = obtenerListaEmpleados().get(6); // Asumiendo que el código 6 es el trabajador 'Colaborador1'
        
        // Estados: CREADA(1), ASIGNADA(2), PENDIENTE(3), EN_CURSO(4), DEVUELTA(5), CANCELADA(7), CERRADA(8)
        EstadoTareaModel CREADA = buscarEstadoPorCodigo(1);
        EstadoTareaModel ASIGNADA = buscarEstadoPorCodigo(2);
        EstadoTareaModel PENDIENTE = buscarEstadoPorCodigo(3);
        EstadoTareaModel EN_CURSO = buscarEstadoPorCodigo(4);
        EstadoTareaModel DEVUELTA = buscarEstadoPorCodigo(5);
        EstadoTareaModel CANCELADA = buscarEstadoPorCodigo(7);
        EstadoTareaModel CERRADA = buscarEstadoPorCodigo(8);

        LocalDateTime t1 = LocalDateTime.of(2025, 11, 20, 9, 0);
        
        // 1. CREADA (ID 1): Origen=CREADA, Destino=CREADA. (Normalmente la primera entrada, pero se puede simplificar a CREADA -> ASIGNADA)
        // Usaremos esta para representar la creación inicial por el Administrador.
        historial.add(new BitacoraTareaModel(1, tarea, admin, null, CREADA, 
            "Tarea definida para el nuevo servicio de notificaciones.", t1));
            
        // 2. CREADA -> ASIGNADA (ID 2)
        historial.add(new BitacoraTareaModel(2, tarea, admin, CREADA, ASIGNADA, 
            "Asignada al Equipo Beta para delegación.", t1.plusHours(1).plusMinutes(30)));
            
        // 3. ASIGNADA -> PENDIENTE (ID 3)
        historial.add(new BitacoraTareaModel(3, tarea, supervisor, ASIGNADA, PENDIENTE, 
            "Tarea delegada al trabajador Javi.", t1.plusHours(6)));
            
        // 4. PENDIENTE -> EN CURSO (ID 4)
        historial.add(new BitacoraTareaModel(4, tarea, trabajador, PENDIENTE, EN_CURSO, 
            "Empezando la implementación del backend de envío.", t1.plusDays(1).plusMinutes(30)));
            
        // 5. EN CURSO -> DEVUELTA (ID 5)
        historial.add(new BitacoraTareaModel(5, tarea, trabajador, EN_CURSO, DEVUELTA, 
            "Necesito el endpoint de la API de Terceros para continuar. Tarea bloqueada.", t1.plusDays(1).plusHours(7)));
            
        // 6. DEVUELTA -> CANCELADA (ID 6 - Supervisor actúa)
        historial.add(new BitacoraTareaModel(6, tarea, supervisor, DEVUELTA, CANCELADA, 
            "El requisito del endpoint ha cambiado y la funcionalidad será obsoleta. Tarea se cancela.", t1.plusDays(2).plusHours(1)));
            
        // 7. CANCELADA -> CERRADA (ID 7 - Cierre Final)
        historial.add(new BitacoraTareaModel(7, tarea, supervisor, CANCELADA, CERRADA, 
            "Tarea finalizada como CANCELADA por decisión ejecutiva.", t1.plusDays(2).plusHours(1).plusMinutes(5)));
            
        return historial;
        
        
    }
    
    
}
