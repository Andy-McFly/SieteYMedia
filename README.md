# Siete y Media

> Juego de cartas para 2–4 jugadores en Java con interfaz gráfica AWT · Patrón MVC

Implementación del clásico juego de cartas **Siete y Media** para hasta cuatro jugadores en local. Desarrollado como proyecto de clase, destaca por su arquitectura MVC bien definida, su diseño visual y una lógica de juego completa con gestión de rondas, puntuaciones y reglas del juego.

---

## 🖥️ Capturas de pantalla

<table>
  <tr>
    <td align="center"><img src="screenshots/01Inicio.png" width="220"/><br/><sub>Pantalla de inicio</sub></td>
    <td align="center"><img src="screenshots/02Menu.png" width="220"/><br/><sub>Menú de opciones</sub></td>
    <td align="center"><img src="screenshots/03NumeroJugadores.png" width="220"/><br/><sub>Selección de jugadores</sub></td>
    <td align="center"><img src="screenshots/04NombreJugadores.png" width="220"/><br/><sub>Nombres de jugadores</sub></td>
  </tr>
  <tr>
    <td align="center"><img src="screenshots/07Partida.png" width="220"/><br/><sub>Partida en juego</sub></td>
    <td align="center"><img src="screenshots/10Partida.png" width="220"/><br/><sub>Jugador pasado de 7½</sub></td>
    <td align="center"><img src="screenshots/14Partida.png" width="220"/><br/><sub>Final de ronda</sub></td>
    <td align="center"><img src="screenshots/21Puntuaciones.png" width="220"/><br/><sub>Top 10 mejores puntuaciones</sub></td>
  </tr>
</table>

---

## 🎮 Reglas implementadas

- El objetivo es acercarse lo máximo posible a **7,5 puntos** sin pasarse
- Las cartas numéricas (1–7) valen su número. Las figuras (J, Q, R) valen **0,5 puntos**
- En cada turno el jugador puede **pedir carta** o **plantarse**
- Si el jugador supera 7,5 puntos, **pierde la ronda** y sus puntos se anulan
- Al finalizar todos los turnos se comparan las puntuaciones y **gana quien más se acerque a 7,5** sin pasarse. En caso de empate, todos los empatados ganan la ronda
- Las puntuaciones se **acumulan por rondas** y se muestra el ganador al terminar la partida

---

## ⚙️ Arquitectura MVC

El proyecto aplica el patrón **Modelo-Vista-Controlador** de forma clara:

```
Principal.java          → Punto de entrada
    │
    ├── Vista.java      → Pantallas del menú y configuración (AWT Frame)
    ├── Partida.java    → Vista de la partida + lógica de eventos (Frame + Listeners)
    ├── Modelo.java     → Estado del juego: mazo, puntuaciones, turno actual
    └── Controlador.java → Coordina Vista, Modelo y Partida
```

`Partida.java` extiende `Frame` e implementa `WindowListener`, `ActionListener` y `MouseListener`, gestionando todos los eventos de la partida y delegando al `Modelo` los cambios de estado.

El mazo completo de **40 cartas** (4 palos × 10 valores) se representa como un array de strings y se baraja aleatoriamente al inicio de cada ronda. Las imágenes de las cartas se cargan desde recursos y se renderizan directamente en el `Frame` con `Graphics.drawImage`.

---

## 🛠️ Tecnologías

| Tecnología | Uso |
|-----------|-----|
| **Java SE** | Lenguaje principal |
| **AWT (Frame, Graphics, Button)** | Interfaz gráfica y renderizado de cartas |
| **Event Listeners** | Gestión de eventos de ratón, botón y ventana |
| **Eclipse IDE** | Entorno de desarrollo |

---

## 📚 Aprendizajes clave

- Implementación del patrón **MVC** en una aplicación de escritorio Java desde cero
- Renderizado de **gráficos 2D** con `Graphics.drawImage` sobre un `Frame` AWT
- Gestión de **múltiples listeners** sobre el mismo componente para distinguir tipos de interacción
- Lógica de **gestión de turnos** para N jugadores con estados por jugador (puntos de ronda, estado activo/eliminado)
- Diseño de un **sistema de puntuación acumulada** por rondas con detección de empates

---

*Desarrollado como proyecto del CFGS en Desarrollo de Aplicaciones Multiplataforma (DAM) — Grupo Studium Formación, Sevilla.*
