# Preguntas — Arquitectura en Capas

## 1. ¿Qué es un controlador y de qué se encarga?
Un controlador es la capa que recibe las peticiones HTTP de los clientes (navegador, Postman, etc.) y las traduce en llamadas a la capa de servicio. Su única responsabilidad es atender el request, delegar el trabajo y devolver la respuesta en el formato correcto.

## 2. ¿Qué responsabilidad tiene la capa de servicio?
La capa de servicio contiene la lógica de negocio de la aplicación. Orquesta el flujo entre el controlador y el repositorio, aplica reglas (como normalizar datos o calcular valores) y convierte entre entidades y DTOs.

## 3. ¿Qué hace el repositorio y de qué se encarga?
El repositorio es la capa que se comunica directamente con la base de datos. Se encarga de persistir, consultar, actualizar y eliminar registros, sin contener lógica de negocio.

## 4. ¿Qué es una entidad y a qué se mapea en la base de datos?
Una entidad es una clase que representa una tabla de la base de datos. Cada instancia corresponde a una fila y sus atributos se mapean a las columnas de esa tabla mediante anotaciones JPA como `@Entity` y `@Table`.

## 5. ¿Para qué sirve un DTO y por qué no devolvemos la entidad directamente?
Un DTO (Data Transfer Object) define exactamente qué datos entran y salen de la API. No devolvemos la entidad directamente porque queremos controlar qué información se expone al cliente, evitar acoplar la API al modelo de base de datos y poder incluir campos calculados sin guardarlos.

## 6. ¿Cuál es la diferencia entre un Request y un Response?
Un Request es el DTO que recibe la API en el body de una petición (lo que el cliente envía). Un Response es el DTO que la API devuelve al cliente (lo que el cliente recibe). Pueden tener campos distintos según lo que necesite cada dirección.

## 7. ¿Por qué separamos la aplicación en capas? Menciona una ventaja.
Separar en capas permite que cada parte tenga una responsabilidad clara. Una ventaja es la mantenibilidad: si cambia la lógica de negocio, solo modificamos el servicio sin tocar el controlador ni el repositorio.

## 8. ¿Qué anotación se usa para marcar un controlador REST? ¿Y un servicio?
Para un controlador REST se usa `@RestController`. Para un servicio se usa `@Service`. Ambas son detectadas por Spring para registrar los componentes y gestionar la inyección de dependencias.

## 9. ¿Qué hace `@RequestBody` en un endpoint?
`@RequestBody` indica que el parámetro del método debe construirse a partir del cuerpo (body) de la petición HTTP, normalmente un JSON que Spring deserializa automáticamente al DTO indicado.

## 10. ¿Cuál es el flujo que sigue un request desde que llega hasta que se guarda en la base de datos?
El cliente envía un request HTTP al controlador. El controlador recibe el DTO de entrada y llama al servicio. El servicio aplica la lógica de negocio, convierte el DTO en entidad y llama al repositorio con `save()`. El repositorio persiste la entidad en la base de datos y la respuesta viaja de vuelta por servicio y controlador hasta el cliente.
