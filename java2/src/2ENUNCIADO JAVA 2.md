
------------------------------------------------- SIMULACRO 2: Gestión de una Biblioteca (Enfoque: ArrayList, Strings y Excepciones)
Este examen evalúa tu capacidad para manejar listas dinámicas, manipular cadenas de texto y crear excepciones personalizadas.

Descripción general:
Desenvolver un sistema para xestionar o préstamo de libros dunha pequena biblioteca. O programa organizarase nos seguintes módulos/clases:


------------------------------------------------- 1. Excepción Personalizada LibroPrestadoException (1 punto): -------------------------------------------------

Lanzarase cando se intente prestar un libro que xa non está dispoñible.


------------------------------------------------- 2. Clase Libro (2.5 puntos): -------------------------------------------------

Atributos: isbn (String, privado e final), titulo (String, privado), autor (String, privado), disponible (boolean, privado).

Construtor: Recibe isbn, titulo e autor. O estado disponible inicialízase a true. Ao gardar o título, debe transformarse automaticamente para que estea todo en MAIÚSCULAS (usando métodos da clase String).

Métodos: Getters e setters básicos.

toString(): Formato -> "ISBN: 1234 - TITULO DO LIBRO por Autor | Dispoñible: Si/Non".


------------------------------------------------- 3. Clase Biblioteca (3.5 puntos): -------------------------------------------------

Atributos: nome (String, final), catalogo (ArrayList de Libro).

Métodos:

addLibro(Libro l) -> boolean: Engade o libro se non existe outro co mesmo ISBN.

buscarPorAutor(String autor) -> ArrayList<Libro>: Devolve unha lista cos libros que coincidan co autor indicado.

prestarLibro(String isbn) -> void: Busca o libro. Se non existe, lanza IllegalArgumentException. Se existe pero disponible é falso, lanza LibroPrestadoException. Se todo é correcto, cambia o estado a falso.



------------------------------------------------- 4. Clase Principal AppBiblioteca (3 puntos): -------------------------------------------------

Crea un menú con Scanner para: Engadir libro, Buscar libros dun autor, Prestar libro, e Mostrar todo o catálogo.