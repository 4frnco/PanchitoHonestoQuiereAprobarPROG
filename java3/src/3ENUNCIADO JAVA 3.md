
------------------------------------------------- SIMULACRO 3: Xestión de Reservas de Teatro (Enfoque: Matrices bidimensionales e POO)

Este examen es un clásico para evaluar tu control sobre los arrays de dos dimensiones (matrices) y bucles anidados.

Descripción general:
Queremos xestionar a venda de entradas dunha sala de teatro mediante unha matriz bidimensional.

------------------------------------------------- 1. Excepción Personalizada AsientoOcupadoException (1 punto): -------------------------------------------------


Lanzarase cando un cliente intente reservar unha butaca que xa está vendida.

------------------------------------------------- 2. Clase Espectador (2 puntos): -------------------------------------------------


Atributos: dni (String, final), nome (String, privado).

Construtor: Recibe dni e nome.

toString(): Formato -> "Espectador: [Nome] - DNI: [DNI]".

------------------------------------------------- 3. Clase SalaTeatro (4 puntos): -------------------------------------------------


Atributos: obra (String), butacas (Matriz bidimensional de Espectador[][]).

Construtor: Recibe o nome da obra, o número de filas e o número de columnas. Inicializa a matriz con eses tamaños (estará chea de null por defecto).

Métodos:

reservarButaca(int fila, int columna, Espectador e) -> void: Comproba se a posición está dentro dos límites da matriz (se non, lanza IllegalArgumentException). Se a butaca non é null, lanza AsientoOcupadoException. Se está libre, asigna o espectador a esa posición.

butacasLibres() -> int: Percorre a matriz e devolve o número total de posicións que son null.

imprimirMapa() -> void: Imprime a matriz por consola. Se a butaca está libre imprime "[ L ]", se está ocupada imprime "[ X ]".


------------------------------------------------- 4. Clase Principal Taquilla (3 puntos): -------------------------------------------------

Menú con Scanner para: Crear a sala (pedindo filas e columnas), Reservar butaca, Mostrar butacas libres, Imprimir mapa da sala.