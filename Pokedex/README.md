# Pokédex

Proyecto final de Programación de 1º de DAM. Es un gestor de entrenadores Pokémon: cada entrenador tiene un equipo de hasta 6 Pokémon que puede capturar, subir de nivel, liberar y poner a combatir contra los de otros entrenadores. Todo se guarda en una base de datos **MySQL**, y el programa se puede usar **por consola o con una ventana**.

![Ventana de la Pokédex](docs/ventana.png)

## Qué se puede hacer

- Crear y borrar entrenadores. Al borrar uno, sus Pokémon se borran también.
- Capturar Pokémon con número de la Pokédex, nombre, tipo y nivel. Pueden ser normales o legendarios.
- Subir de nivel y liberar Pokémon.
- **Combates:** cada Pokémon ataca con su nivel multiplicado por la ventaja de tipo (Fuego gana a Planta, Agua a Fuego, Eléctrico no afecta a Tierra…) más un poco de suerte. El ganador sube un nivel. Los legendarios pegan un 50 % más.
- Guardar el equipo de un entrenador en un fichero de texto.

## Qué se practica

| Tema | Dónde |
|---|---|
| Clases, encapsulación y constructores | `modelo/Pokemon`, `modelo/Entrenador` |
| Herencia, `@Override` y polimorfismo | `PokemonLegendario` extiende `Pokemon` y cambia el nivel mínimo y el poder |
| `enum` con métodos | `modelo/Tipo`, con la tabla de ventajas |
| Colecciones | `ArrayList` para el equipo y las listas de la base de datos |
| Excepciones propias | `DatoInvalidoException` y `EquipoLlenoException` |
| Bases de datos con JDBC | `datos/`: `PreparedStatement`, `ResultSet`, clave ajena con `ON DELETE CASCADE` |
| Ficheros | `datos/FicheroEquipo`, con `BufferedWriter` |
| Interfaz gráfica con Swing | `vista/VentanaPokedex`: tabla, formulario y diálogos |
| Interfaces | La ventana implementa `ActionListener` para atender los botones |
| Pruebas con JUnit 5 | `src/test`: 23 pruebas del modelo |

## Cómo ponerlo en marcha

1. Abre **MySQL Workbench**, conéctate con tu usuario `root` y ejecuta entero el script [`sql/pokedex.sql`](sql/pokedex.sql). Crea la base de datos `pokedex`, dos entrenadores de ejemplo y el usuario `pokedex_app`, que solo tiene permiso sobre esa base de datos.
2. Abre la carpeta del proyecto en **NetBeans** (*File → Open Project*). Es un proyecto Maven, así que NetBeans descarga solo el driver de MySQL y JUnit.
3. Pulsa **Run** y elige `1` para la consola o `2` para la ventana.
4. Para pasar las pruebas: botón derecho sobre el proyecto → **Test**.

La conexión se configura en [`Conexion.java`](src/main/java/pokedex/datos/Conexion.java). La contraseña que aparece ahí es de un usuario de prueba creado solo para este proyecto.

## Estructura

```
src/main/java/pokedex/
├── Pokedex.java            Programa principal: elige consola o ventana
├── modelo/                 Clases del juego (no saben nada de la base de datos)
│   ├── Tipo.java           enum con los tipos y sus ventajas
│   ├── Pokemon.java
│   ├── PokemonLegendario.java
│   ├── Entrenador.java
│   ├── Combate.java
│   ├── DatoInvalidoException.java
│   └── EquipoLlenoException.java
├── datos/                  Todo lo que lee o escribe datos
│   ├── Conexion.java       Conexión con MySQL
│   ├── EntrenadorDAO.java  Tabla entrenador
│   ├── PokemonDAO.java     Tabla pokemon
│   └── FicheroEquipo.java  Exportar un equipo a .txt
└── vista/
    ├── MenuConsola.java
    └── VentanaPokedex.java
src/test/java/pokedex/modelo/   Pruebas JUnit
sql/pokedex.sql                 Script de la base de datos
```

## Autor

Roberto Fernández Sánchez, 1º DAM.
