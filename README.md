# Laboratorio-CVDS-DOSW-01
## Integrante:
- **Nombre:** Samuel Albarracin
- **Correo institucional:** samuel.albarracin-v@mail.escuelaing.edu.co
- **Semestre:** 8


**Nombre de la rama:** feature/AlbarracinSamuel_2025-2

---
## Retos Completados 
### Reto #1: configuracion y creacion de rama
**Evidencia:**
![Captura](imagenes/reto1_config.png)
con esto, podemos ver como gracias a comandos propios de git, logramos crear la rama necesaria para adjuntar nuestros diferentes retos, para luego, hacer un pull e incluirlos al repositorio dado por el profesor. 

## 📌 Reto #1: La Bienvenida (Streams)

- `stream()` sobre `List<Estudiante>`.
- `map()` para formatear cada estudiante con lambda: `e -> ...`.
- `collect(Collectors.joining(" y "))` para unir descripciones y correos.
- Method reference para correos: `Estudiante::getCorreo`.
- Soporta **N** estudiantes sin cambiar la lógica.

![Reto 1 – Saludo](imagenes/imgretosaludo.png)


###Reto #2 saludo
##  Reto 2: Carrera Paralela
- Se generó una lista de números y se aplicaron **Streams paralelos** para simular carreras.  
- Uso de `parallelStream()` para dividir el procesamiento.  
- Imagen de referencia:  
  ![Carrera Paralela](imagenes/carreraParalela.png)

---

##  Reto 3: Operaciones con Streams
- Se trabajó con listas aplicando operaciones de transformación.  
- Uso de `map()` para transformar datos y `filter()` para filtrar resultados.  
- Imagen de referencia:  
  ![Reto 3](imagenes/reto3.png)

---

##  Reto 4: Carrito de Compras
- Se usó un **Stream con mapToDouble()** para obtener el total de precios en un carrito de compras.  
- Ejemplo: `productos.stream().mapToDouble(Producto::getPrecio).sum()`  
- Imagen de referencia:  
  ![Resultado Reto 4](imagenes/resultadoreto4.png)

---

##  Reto 5: Batalla de Conjuntos
- **HashSet**: uso de `stream().filter()` para eliminar múltiplos de 3.  
- **TreeSet**: uso de `stream().filter()` para eliminar múltiplos de 5.  
- Unión con `Stream.concat()` y recolección en `TreeSet`.  
- Impresión con `forEach(n -> ...)`.  
- Imagen de referencia:  
  ![Resultado Reto 5](imagenes/resultadoreto5.png)

---

##  Reto 6: Eco Stream
- Se aplicaron Streams para procesar cadenas con eco.  
- Uso de `forEach()` con lambda para imprimir el eco en consola.  
- Imagen de referencia:  
  ![Eco Stream](imagenes/ecostream.png)

---

##  Imagen Extra: Saludo
- Imagen usada como material de prueba adicional.  
- ![Saludo](imagenes/imgretosaludo.png)

---

###  Tecnologías usadas
- Java 17  
- Streams y Lambdas  
- Colecciones (`HashSet`, `TreeSet`, `ArrayList`)  

---

## Solucion Parte 3 preguntas teoricas:
- **1.Cual es la diferencia entre git merge y git rebase:** git merge combina el historial de dos ramas en una sola, creando un nuevo merge commit.  
git rebase reaplica los commits de una rama sobre otra, reescribiendo el historial.  
Por lo tanto concluimos que el merge preserva el historial tal cual pasó, incluyendo las ramificaciones, mientras que el Rebase reescribe el historial para que parezca lineal.
- **2. Si dos ramas modifican la misma linea de un archivo ¿que sucede al hacer merge?:** Lo que pasaria es que git detectaría un conflicto de merge, ya que no sabría cual cambio conservar, si el de la rama local o en la que se hizo el otro commit, por lo que hit marca el archivo en conflicto, y hay que resolverlo manualmente, para ser editado y marcar el conflicto como resuelto.
- ### 3. ¿Cómo puedes ver gráficamente el historial de merges en la consola?

git log --oneline --graph --all

Muestra un historial compacto en forma de árbol, con ramas y merges.

---

### 4. Explica la diferencia entre un commit y un push
- **Commit**: guarda los cambios en el repositorio local.  
- **Push**: envía esos commits al repositorio remoto.

---

### 5. ¿Para qué sirve git stash y git pop?
- **git stash**: guarda cambios temporales sin necesidad de hacer commit.  
- **git stash pop**: recupera los cambios del stash y los aplica en el área de trabajo.

---

### 6. ¿Qué diferencia hay entre HashMap y HashTable?
- **HashMap**: no es sincronizado, permite `null` en clave y valores.  
- **HashTable**: es sincronizado (seguro para hilos), no permite `null`.

---

### 7. ¿Qué ventajas tiene Collectors.toMap() frente a un bucle tradicional para llenar un mapa?
- Sintaxis más clara y concisa.  
- Permite definir cómo resolver claves duplicadas.  
- Se integra mejor con `streams`.

---

### 8. Si usas List con objetos y luego aplicas stream().map() ¿qué tipo de operación estás haciendo?
Es una operación de **transformación**.  
Convierte cada elemento en otro (puede cambiar su tipo o su valor).

---

### 9. ¿Qué hace el método stream().filter() y qué retorna?
- **filter()**: selecciona elementos que cumplen una condición.  
- **Retorna**: un nuevo `Stream` con solo los elementos filtrados.

---

### 10. Describe el paso a paso de cómo crear una rama desde develop si es una funcionalidad nueva

git checkout develop  
git pull  
git checkout -b feature/nueva-funcionalidad  

Ahora trabajas en la nueva rama basada en `develop`.

---

### 11. ¿Cuál es la diferencia entre crear una rama con git branch y con git checkout -b?
- `git branch nombre`: solo crea la rama.  
- `git checkout -b nombre`: crea la rama **y cambia** a ella de inmediato.

---

### 12. ¿Por qué es recomendable crear ramas feature/ para nuevas funcionalidades en lugar de trabajar en main directamente?
Porque mantiene el `main` estable y limpio, mientras cada funcionalidad se desarrolla de forma aislada.
