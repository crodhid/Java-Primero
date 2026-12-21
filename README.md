# Java - Primer curso

Recopilación de todas las prácticas, ejercicios y exámenes de programación en Java de primer año. Todos los proyectos están terminados.

## Contenido

### Prácticas
| Carpeta | Descripción |
|---|---|
| `prPrac3` … `prPrac25` | Prácticas del curso, en orden cronológico |

### Exámenes y repaso
| Carpeta | Descripción |
|---|---|
| `prExamenAñoPasado` | Examen de años anteriores resuelto |
| `prExamenesRepaso` | Ejercicios de repaso para exámenes |
| `prExamenEstructuras` | Examen de estructuras de datos |
| `prExamenObjetos` | Examen de programación orientada a objetos |

### Bases de datos
| Carpeta | Descripción |
|---|---|
| `ProyectoPruebasBDMySQL_A` | Pruebas de conexión y consultas con MySQL (JDBC) |
| `ProyectoPruebasBDMySQL_B` | Segunda parte de las pruebas con MySQL |
| `ProyectosEjemploFireBird` | Ejemplos de conexión con Firebird |
| `TennisLeague` | Aplicación de gestión de una liga de tenis (MVC + MySQL) |

### Otros
| Carpeta | Descripción |
|---|---|
| `prFechas` | Manejo de fechas en Java |
| `prPrueba` | Pruebas generales |
| `prPruebaClases` | Pruebas con clases y objetos |
| `prPruebaRecursividad` | Ejercicios de recursividad |

## Temas trabajados

- Fundamentos: variables, condicionales, bucles y métodos
- Arrays y cadenas
- Recursividad
- Programación orientada a objetos: clases, herencia, interfaces y excepciones
- Colecciones y estructuras de datos
- Ficheros
- Fechas (`java.time`)
- Interfaces gráficas con Swing
- Patrón MVC
- Acceso a bases de datos con JDBC (MySQL y Firebird)

## Cómo abrir los proyectos

1. Clona el repositorio:
   ```bash
   git clone git@github.com:crodhid/Java-Primero.git
   ```
2. En Eclipse: **File → Import → General → Existing Projects into Workspace** y selecciona la carpeta del proyecto.
3. Ejecuta la clase que contiene el `main`.

### Proyectos con base de datos

Los proyectos de MySQL necesitan:

- Un servidor MySQL en marcha (`localhost:3306`).
- El conector JDBC (`mysql-connector-j`) añadido al *Build Path*. La ruta guardada en `.classpath` es la de mi equipo, así que hay que cambiarla por la tuya.
- Crear la base de datos con el script `.sql` incluido en cada proyecto (por ejemplo, `tenis_liga_BD.sql` en `TennisLeague`).

## Archivos excluidos

Con `.gitignore` no se suben:

- Carpetas `bin/` y archivos `.class` (código compilado)
- Archivos `.zip` y `.rar`
- Imágenes generadas en `prPrac25/src/Ejercicio05/`, porque superan el límite de 100 MB de GitHub

## Autor

Proyectos realizados durante el primer curso de programación.
