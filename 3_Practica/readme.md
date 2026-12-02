# Componente Reloj Digital con Alarma (Java Swing)

Práctica de la unidad de creación de componentes visuales (JavaBeans) para el módulo de **Desarrollo de Interfaces (DI)**, desarrollada en Java Swing con Apache NetBeans.

El objetivo del proyecto es crear un componente reutilizable (`RellotgeDigital`) que pueda arrastrarse e insertarse en cualquier interfaz gráfica desde la paleta de NetBeans, junto con un formulario de prueba para verificar todas sus propiedades y eventos.

---

## Características del componente

El componente `RellotgeDigital` hereda de `JLabel`, implementa `Serializable` y cuenta con las siguientes propiedades configurables tanto por código como desde el panel **Properties** de NetBeans:

* **`format24Hores` (`boolean`)**: Permite alternar la visualización de la hora en tiempo real entre formato de 24 horas (`HH:mm:ss`) y formato de 12 horas con indicador AM/PM (`hh:mm:ss a`).
* **`alarmaActiva` (`boolean`)**: Activa o desactiva el disparo de la alarma.
* **`horaAlarma` (`int`)**: Hora programada para la alarma (escala de `0` a `23`).
* **`minutAlarma` (`int`)**: Minuto programado para la alarma (escala de `0` a `59`).
* **`missatgeAlarma` (`String`)**: Texto personalizado que se enviará cuando salte la alarma.
* **Eventos personalizados**: Cuando la hora del sistema coincide con la hora y minuto programados (y la alarma está activa), el reloj lanza un evento `AlarmaEvent` que es capturado mediante la interfaz `AlarmaListener`.

---

## Estructura del proyecto

```text
src/
 ├── component/
 │    ├── AlarmaEvent.java       # Clase del evento (hereda de EventObject)
 │    ├── AlarmaListener.java    # Interfaz escuchadora del evento de alarma
 │    └── RellotgeDigital.java   # Componente visual principal (JavaBean)
 └── test/
      └── TestRellotgeFrame.java # JFrame de prueba para validar el componente
```

---

## Cómo compilar y ejecutar

### 1. Ejecutar el formulario de prueba
1. Abre el proyecto en **Apache NetBeans**.
2. Asegúrate de tener vinculada la librería **FlatLaf** en *Libraries* (incluida en el proyecto para el estilo visual de la interfaz).
3. Haz clic derecho sobre el proyecto y selecciona **Clean and Build** (`Shift + F11`).
4. Abre `TestRellotgeFrame.java` (dentro del paquete `test`) y ejecútalo con **Run File** (`Shift + F6`).

### 2. Importar el componente en otro proyecto de NetBeans
Si quieres añadir el reloj a otro formulario:
1. Tras hacer **Clean and Build**, se generará el archivo `.jar` compilado dentro de la carpeta `dist/`.
2. En NetBeans, ve a **Tools > Palette > Swing/AWT Components**.
3. Pulsa en **Add from JAR...**, selecciona el `.jar` de la carpeta `dist/` y elige `RellotgeDigital`.
4. Una vez añadido a la paleta, ya se puede arrastrar directamente sobre cualquier `JFrame` o `JPanel` en la vista *Design*.