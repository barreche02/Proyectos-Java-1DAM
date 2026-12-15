# Proyectos de Java · 1º de DAM

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white) ![NetBeans](https://img.shields.io/badge/NetBeans-1B6AC6?style=flat-square&logo=apachenetbeanside&logoColor=white) ![Consola](https://img.shields.io/badge/Programas-de_consola-4D4D4D?style=flat-square) ![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=flat-square&logo=mysql&logoColor=white) ![JUnit](https://img.shields.io/badge/JUnit_5-25A162?style=flat-square&logo=junit5&logoColor=white)

Una selección de los programas que hice en Programación durante el primer curso de Desarrollo de Aplicaciones Multiplataforma (DAM), en Davante Medac (Málaga). Están ordenados de más sencillo a más completo, así que se ve cómo fui aprendiendo: de los bucles y los arrays a las clases, las colecciones, los ficheros y las bases de datos.

Casi todos son programas de consola: se juega o se usa escribiendo en el teclado. La Pokédex, el proyecto final, también tiene ventana y base de datos.

## Proyecto final: Pokédex

[![Ventana de la Pokédex](Pokedex/docs/ventana.png)](Pokedex)

[**Pokedex**](Pokedex) junta todo lo del curso en un solo programa. Es un gestor de entrenadores Pokémon con equipos de hasta 6, donde se puede capturar, subir de nivel, liberar y hacer combates con ventajas de tipo. Los datos se guardan en **MySQL** y se puede usar por consola o con una **ventana hecha con Swing**. Incluye herencia, un `enum`, excepciones propias, JDBC, ficheros y 23 pruebas con **JUnit**. Su [README](Pokedex/README.md) explica cómo crear la base de datos y ponerlo en marcha.

## Juegos

| Proyecto | De qué va | Qué practica |
|---|---|---|
| [**HundirLaFlota**](HundirLaFlota) | El clásico de hundir barcos en un tablero de 10 × 10 con 15 fallos como máximo. Los barcos se colocan al azar. | Matrices y números aleatorios |
| [**Laberinto**](Laberinto) | Lleva la `o` hasta la salida moviéndote con el teclado. Si te chocas 5 veces con la pared, pierdes. | Matrices y control de límites |
| [**AventuraPirata**](AventuraPirata) | Un mapa con piratas, cofres y una sirena que toca tres notas con el sintetizador MIDI de Java: hay que repetirlas para ganar. | Herencia, clases abstractas, interfaces y sonido MIDI |
| [**Practica2-BuscaLaBomba**](Practica2-BuscaLaBomba) | Encuentra la bomba escondida en un array, y otros ejercicios para recorrer, invertir y desplazar arrays. | Arrays |
| [**Practica4-Tamagotchi**](Practica4-Tamagotchi) | Cuida de cinco mascotas: dales de comer, juega con ellas y mándalas a dormir antes de que el tiempo acabe con ellas. | Clases y objetos |
| [**Tema3-ControlDeFlujo**](Tema3-ControlDeFlujo) | Siete y medio contra la máquina, Quién es quién, adivina el número y adivina la letra. | Condicionales y bucles |
| [**Tema4-Arrays**](Tema4-Arrays) | Ahorcado, el escondite con un fantasma que cambia de sitio, parejas, salto de obstáculos, el juego del arcano y un menú con BuscaMedac, MemoryPez y un sudoku de 4 × 4 con marcador de puntos. | Arrays y matrices |

## Aplicaciones

| Proyecto | De qué va | Qué practica |
|---|---|---|
| [**Practica3-ReservaDeMesas**](Practica3-ReservaDeMesas) | Gestiona las reservas de un restaurante: coger y dejar mesas, y buscar reservas por número de comensales. | Matrices y menús |
| [**Practica5-EnvioDePaquetes**](Practica5-EnvioDePaquetes) | Calcula el coste y los días de entrega de envíos normales, exprés e internacionales. | Herencia y polimorfismo |
| [**Practica6-SondaEspacial**](Practica6-SondaEspacial) | Lee los datos de los sensores de una sonda desde `telemetria.txt`, pasa las libras a newtons y guarda el resultado en `resultado.txt`. | Ficheros y excepciones propias |
| [**Practica7-BarajaDeCartas**](Practica7-BarajaDeCartas) | Crea una baraja, separa las cartas repetidas, las agrupa por palo y deja eliminar un palo entero. | Listas, conjuntos y mapas |
| [**POO**](POO) | Un Cluedo para descubrir al asesino, un control de aduanas por DNI, la gestión de notas de una clase y un combate por turnos. | Clases, constructores y arrays de objetos |
| [**Colecciones**](Colecciones) | Reparto de Pokémon entre jugadores, reparto de fichas de dominó y ejercicios con listas y conjuntos. | `ArrayList`, `LinkedList`, `HashSet` y `TreeSet` |
| [**Ficheros**](Ficheros) | Una agenda de contactos que se guarda en un archivo, un filtro que censura insultos en un texto y un registro de personas con su propio archivo de errores. | Lectura y escritura de ficheros y excepciones |
| [**Biblioteca**](Biblioteca) | Una biblioteca con sus libros y una liga fantasy que reparte futbolistas al azar entre cinco jugadores. | Composición de clases |
| [**Robots**](Robots) | Dos robots de limpieza, uno que barre y otro que friega, recorren un tablero del tamaño que elijas. | Clases abstractas |

## Cómo abrirlos

Cada carpeta es un proyecto de [Apache NetBeans](https://netbeans.apache.org/) con su propia clase principal.

1. Descarga el repositorio con **Code → Download ZIP** o con:
   ```
   git clone https://github.com/barreche02/Proyectos-Java-1DAM.git
   ```
2. En NetBeans, elige **File → Open Project** y abre la carpeta del proyecto que quieras.
3. Pulsa **Run ▶**. Los proyectos están configurados para Java 24, así que necesitas el JDK 24 o una versión posterior.

Los proyectos que tienen varios programas, como `POO` o `Tema4-Arrays`, se ejecutan de uno en uno: clic derecho sobre el archivo → **Run File**.

La Pokédex es un proyecto Maven y necesita MySQL: los pasos están en [su README](Pokedex/README.md).

## Licencia

[MIT](LICENSE): puedes usar y modificar el código siempre que mantengas mi nombre.


## Autor

Roberto Fernández Sánchez, estudiante de Desarrollo de Aplicaciones Multiplataforma en Málaga. [GitHub](https://github.com/barreche02) · [LinkedIn](https://www.linkedin.com/in/roberto-fern%C3%A1ndez-s%C3%A1nchez)
