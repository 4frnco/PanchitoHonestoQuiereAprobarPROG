
------------------------------------------------- SIMULACRO 4: Torneo de E-Sports (Enfoque: Interfaces, Tipos Xenéricos e ArrayList)

Un examen más avanzado que mezcla la herencia/interfaces con las colecciones y los genéricos.

Descripción general:
Sistema para rexistrar equipos e xogadores nun torneo dixital.

------------------------------------------------- 1. Interface Competitivo (1 punto): -------------------------------------------------


Debe declarar un método abstracto: double calcularNivel();

------------------------------------------------- 2. Clase Xogador (2 puntos): -------------------------------------------------


Implementa: A interface Competitivo.

Atributos: nickname (String, final), puntosExperiencia (int), horasXogadas (int).

Construtor e Getters/Setters.

Método calcularNivel(): Devolve o resultado de dividir os puntos de experiencia entre as horas xogadas.

------------------------------------------------- 3. Clase Xenérica Equipo<T> (4 puntos): -------------------------------------------------


Nota: O tipo T debe estar restrinxido (bounded generic) para que só acepte obxectos que implementen a interface Competitivo (<T extends Competitivo>).

Atributos: nomeEquipo (String), membros (ArrayList de tipo T).

Métodos:

addMembro(T membro): Engade o membro á lista.

nivelMedioEquipo() -> double: Percorre o ArrayList chamando ao método calcularNivel() de cada membro, os suma e devolve a media.

------------------------------------------------- 4. Clase Principal AppTorneo (3 puntos): -------------------------------------------------


Crea obxectos Xogador, engádeos a un Equipo<Xogador> e mostra por consola os datos dos xogadores e o nivel medio do equipo usando o polimorfismo.