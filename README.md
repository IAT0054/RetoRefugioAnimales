Sistema de Gestión de Refugio y Adopciones


Queremos crear un programa que gestione los animales, adoptantes y adopciones de un refugio de animales y adopciones.

1. Modelado de Datos y Estructura (POO) 
Clase Abstracta Animal: Contiene ID (chip) autogenerado, nombre (String), fechaIngreso (LocalDate), EstadoSalud (ENUM) y Tamaño (ENUM), fechaNac (LocalDate), personalidad (String). Método visualizar() (polimorfismo en las clases).
Subclases Perro, Gato y Otros.
Perro: Raza (String), pelaje (String).
Gato: Raza (String), Color (String). 
Otros: Especie (String), necesitaTerrario (Boolean), Exotico (boolean).
Clase Adoptante: Contiene DNI (String), nombre (String), apellido (String), fechNac (LocalDate), listaAnimalesAdoptados (HashMap<String, Animales>).
Enumeraciones (ENUM):
EstadoSalud: SANO, EN_TRATAMIENTO, CUARENTENA.
Tamaño: PEQUEÑO, MEDIANO, GRANDE.
2. Ficheros
Animales: Almacena los objetos de tipo Animal.
Adoptantes: Almacena DNI, nombre y preferenciaRaza, animalesAdoptados
PendientesAdopcion: almacena Dni y chip.


3. Menú de la Aplicación 
El programa mostrará el siguiente menú recurrente hasta seleccionar la opción "Salir":


1) Registro de Animales (Altas) 
Primero se preguntará el tipo de animal a adoptar. Se solicitan los datos (Nombre, Especie, Tamaño, Estado…). La fecha de ingreso será la del sistema. Se guarda en el fichero Animales.
2) Gestión de Adoptantes y Adopciones 
El usuario introduce un DNI:
Si el adoptante ya existe en Adoptantes: Se muestran sus datos. Se le permite solicitar un animal preguntando primero el tipo de animal que le gustaría solicitar y posteriormente mostrando una lista de ellos.
Si el animal seleccionado está en CUARENTENA, el sistema denegará la  adopción informando del riesgo.
Si el animal está SANO, se procederá a meter en la lista de espera de la adopción
Si el adoptante no existe: Se registra como nuevo usuario pidiendo los datos correspondientes del adoptante y se realizara lo dicho arriba
3) Estadísticas y Listado de Ocupación 
Generar un informe por pantalla recorriendo los ficheros que muestre:


Se permitirá buscar por dos opciones distintas:
por tiempo dentro del refugio:
Un listado de animales ordenado por tiempo de estancia (de mayor a menor).
Cálculo de la media de días de estancia de los animales que están actualmente en el refugio.
Total de adopciones realizadas con éxito.
por edad (de menor a mayor):
Un listado de los animales ordenados por FechNac de animal, 
Mostrar en la lista la edad del animal y un cálculo de la media de edad de los animales en el refugio
Total de adopciones realizadas con éxito.
4) Aceptar trámites pendientes de adopción
Se muestra en pantalla una lista de los trámites pendientes de adopción y buscando por dni se pregunta si se quiere aceptar dicho trámite de adopción.
5) Mostrar Adoptantes 
El sistema mostrará por pantalla el listado completo de todos los adoptantes registrados.
6) Modificar datos del animal
Se permitirá cambiar alguno de los datos de los animales, cómo su estado de salud o personalidad. Se pedirá el chip del animal para ello.
7) Borrar un animal del refugio
Se solicita el chip del animal y se elimina del fichero con ayuda de un fichero auxiliar
8) Salir


