# Ecosistema Sostenible — Simulador Ecológico en Java

Proyecto capstone de **Programación 1** (Jala University, 2026). Simulador en consola sobre una grilla 2D con árboles, animales y cuerpos de agua que evolucionan generación a generación según reglas de supervivencia, reproducción y movimiento.

**Java 16 · POO · Javadoc · sin dependencias externas**

## Vista rápida

```
java -cp out Principal.principal w=10 h=5 g=8 s=0 n=1 m=rnd
```

```
width=[10]
height= [5]
generations= [8]
speed= [0]
mapa= [rnd]
n=[1]
🐑 🌲 🐑 🌲 🐑 🐑 🐑 💧 💧 🐑
💧 . 🌲 💧 💧 🌲 💧 . 💧 .
🐑 🐑 💧 💧 🐑 🌲 🌲 🌲 . 💧
🐑 🐑 💧 🐑 🐑 🐑 💧 . 🐑 🐑
. . 🐑 . 🌲 💧 🐑 . 💧 .

. 🐑 . 🐑 🐑 🐑 🐑 💧 💧 🐑
💧 . 🌲 💧 💧 🌲 💧 . 💧 .
...
```

**Leyenda:** `.` vacío · 🌲 árbol · 🐑 animal · 💧 agua

## Reglas del ecosistema

Cada celda de la matriz guarda un número: `0` vacío, `1` árbol, `2` animal, `3` agua.

- **Supervivencia (todas las generaciones):**
  - Un árbol sobrevive si hay agua a distancia ≤ 2 (vecindad de radio 2). Si no, muere.
  - Un animal sobrevive si hay agua **y** árbol a distancia ≤ 2. Si no, muere.
- **Reproducción (generaciones impares):**
  - Nace un árbol en una celda vacía vecina (radio 1) de otro árbol.
  - Nace un animal en una celda vacía con agua y árbol a radio 2, y exactamente 2 animales en su vecindad (radio 1).
  - En cada generación nace como máximo un árbol y un animal.
- **Movimiento (generaciones pares):**
  - Los animales se mueven en la dirección indicada por `n`: `1` derecha, `2` abajo, `3` izquierda, `4` arriba.
  - Se mueven a celdas vacías o consumen árboles; no pueden entrar al agua ni a una celda ocupada por otro animal. Si salen del mapa, no se mueven.
- **Agua (cada 3 generaciones, desde la generación 3):**
  - Nace agua en la celda vacía inmediatamente debajo de otra agua (misma columna).
  - En cada generación nace como máximo una celda de agua.

## Entrada por línea de comandos

Los parámetros se pasan como `clave=valor`, en cualquier orden y sin distinguir mayúsculas.

| Parámetro | Descripción | Valores válidos |
|---|---|---|
| `w=` | Ancho de la grilla | `5`, `10`, `15`, `20`, `40`, `80` |
| `h=` | Alto de la grilla | `5`, `10`, `15`, `20`, `40` |
| `g=` | Cantidad de generaciones a simular | entero (ej. `8`) |
| `s=` | Pausa en milisegundos entre generación y generación | `0`, `250`, `500`, `1000`, `5000` |
| `n=` | Dirección de movimiento de los animales | `1` derecha, `2` abajo, `3` izquierda, `4` arriba (por defecto `1`) |
| `m=` | Mapa inicial | `rnd` (aleatorio) o filas de dígitos separadas por `#` |

Ejemplo con un mapa fijo:

```
java -cp out Principal.principal w=5 h=5 g=4 s=0 n=1 "m=00100#00100#11011#00100#00000"
```

Si el mapa indicado tiene menos filas o columnas que la grilla, las celdas restantes se completan con `0` (vacío).

## Cómo compilar y ejecutar

Desde la raíz del proyecto, con JDK 16 o superior:

```bash
javac -encoding UTF-8 -d out src/Principal/principal.java src/Reglas/reglas.java src/Entrada/verificador.java
java -cp out Principal.principal w=10 h=5 g=8 s=0 n=1 m=rnd
```

En Windows, para que los emojis se vean bien en la consola, agregá las opciones de encoding (entre comillas en PowerShell):

```
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" -cp out Principal.principal w=10 h=5 g=8 s=0 n=1 m=rnd
```

El proyecto también se puede abrir directamente en **Apache NetBeans** (incluye `build.xml` y `nbproject/`) o en IntelliJ IDEA.

## Estructura del proyecto

```
src/
├── Principal/
│   └── principal.java     # Punto de entrada: loop de generaciones y temporizador
├── Entrada/
│   └── verificador.java   # Parseo/validación de argumentos, carga e impresión del mapa
└── Reglas/
    └── reglas.java        # Supervivencia, reproducción, movimiento y generación de agua
```

- `principal.java`: lee los parámetros, muestra el mapa inicial y ejecuta el ciclo de generaciones.
- `verificador.java`: valida los valores de `w`, `h`, `s`, `n`, arma la matriz (fija o aleatoria) y la imprime con iconos.
- `reglas.java`: contiene las reglas del ecosistema, separadas en métodos con Javadoc (búsqueda de agua/árboles/animales en vecindades, movimiento, reproducción).
- `LICENSE`: licencia MIT del proyecto.

## Conceptos aplicados

- Programación en Java: métodos estáticos, arreglos y matrices 2D, `switch`, `enum`-like con enteros, manejo de excepciones.
- Validación de datos de entrada y valores por defecto.
- Modularización en paquetes y documentación con Javadoc.
- Algoritmos de vecindad (radio 1 y radio 2) con control de límites de la matriz.
- Uso de Git/GitLab y trabajo con issues y ramas.

## Autor

**Franco Leonel Thurler** — Estudiante de Ingeniería en Software Comercial, Jala University.
[GitHub](https://github.com/LeonelThurler) · [LinkedIn](https://linkedin.com/in/franco-leonel-thurler-ab5905361)

## Licencia

Este proyecto se distribuye bajo licencia MIT. Ver [LICENSE](LICENSE).
