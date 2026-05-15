# Sistema de Gestión de Productos y Pedidos - TechLab

## Descripción

Aplicación de consola en Java para  **gestionar productos y pedidos** .

Permite agregar, listar, actualizar y eliminar productos, así como crear pedidos que actualizan automáticamente el stock.

Organizada por  **POO, excepciones personalizadas y servicios** , lista para ampliaciones futuras.

---

## Funcionalidades

| Función                    | Descripción                                                             |
| --------------------------- | ------------------------------------------------------------------------ |
| **Agregar producto**  | Nombre, precio y stock                                                   |
| **Listar productos**  | Mostrar ID, nombre, precio y stock                                       |
| **Buscar/Actualizar** | Buscar por ID, actualizar precio o stock                                 |
| **Eliminar producto** | Remover por ID                                                           |
| **Crear pedido**      | Selección de productos, validar stock, calcular total y disminuir stock |
| **Listar pedidos**    | Mostrar pedidos realizados con total                                     |
| **Salir**             | Termina la ejecución del programa                                       |

---

## Menú principal

```text
================== SISTEMA DE GESTIÓN - TECHLAB ==================

1) Agregar producto
2) Listar productos
3) Buscar/Actualizar producto
4) Eliminar producto
5) Crear pedido
6) Listar pedidos
7) Salir

Elija una opción:
```


---

## Ejemplo de flujo de uso

**1️⃣ Agregar Producto**

```text
Nombre del producto: Café Premium
Precio: 150
Stock: 20
[✓] Producto añadido: [ID: 1] Nombre: Café Premium | Precio: $150.0 | Stock: 20
```


**2️⃣ Crear Pedido**

```text
Ingrese ID del producto a añadir (0 para finalizar): 1
Cantidad: 2
[✓] Producto añadido al pedido. Stock restante: 18

Ingrese ID del producto a añadir (0 para finalizar): 0
*Pedido creado exitosamente!
Pedido ID: 1
 - Café Premium x2 = $300.0
Total: $300.0
```


**3️⃣ Listar Pedidos**

```text
Pedido ID: 1
 - Café Premium x2 = \$300.0
Total: \$300.0
```
