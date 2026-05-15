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

<pre class="overflow-visible! px-0!" data-start="1517" data-end="1745"><div class="relative w-full mt-4 mb-1"><div class=""><div class="relative"><div class="h-full min-h-0 min-w-0"><div class="h-full min-h-0 min-w-0"><div class="border border-token-border-light border-radius-3xl corner-superellipse/1.1 rounded-3xl"><div class="h-full w-full border-radius-3xl bg-token-bg-elevated-secondary corner-superellipse/1.1 overflow-clip rounded-3xl lxnfua_clipPathFallback"><div class="pointer-events-none absolute end-1.5 top-1 z-2 md:end-2 md:top-1"></div><div class="relative"><div class="pe-11 pt-3"><div class="relative z-0 flex max-w-full"><div id="code-block-viewer" dir="ltr" class="q9tKkq_viewer cm-editor z-10 light:cm-light dark:cm-light flex h-full w-full flex-col items-stretch ͼs ͼ16"><div class="cm-scroller"><pre class="cm-content q9tKkq_readonly m-0"><code><span>================== SISTEMA DE GESTIÓN - TECHLAB ==================</span><br/><br/><span>1) Agregar producto</span><br/><span>2) Listar productos</span><br/><span>3) Buscar/Actualizar producto</span><br/><span>4) Eliminar producto</span><br/><span>5) Crear pedido</span><br/><span>6) Listar pedidos</span><br/><span>7) Salir</span><br/><br/><span>Elija una opción:</span></code></pre></div></div></div></div></div></div></div></div></div><div class=""><div class=""></div></div></div></div></div></pre>

---

## Ejemplo de flujo de uso

**1️⃣ Agregar Producto**

<pre class="overflow-visible! px-0!" data-start="1810" data-end="1953"><div class="relative w-full mt-4 mb-1"><div class=""><div class="relative"><div class="h-full min-h-0 min-w-0"><div class="h-full min-h-0 min-w-0"><div class="border border-token-border-light border-radius-3xl corner-superellipse/1.1 rounded-3xl"><div class="h-full w-full border-radius-3xl bg-token-bg-elevated-secondary corner-superellipse/1.1 overflow-clip rounded-3xl lxnfua_clipPathFallback"><div class="pointer-events-none absolute end-1.5 top-1 z-2 md:end-2 md:top-1"></div><div class="relative"><div class="pe-11 pt-3"><div class="relative z-0 flex max-w-full"><div id="code-block-viewer" dir="ltr" class="q9tKkq_viewer cm-editor z-10 light:cm-light dark:cm-light flex h-full w-full flex-col items-stretch ͼs ͼ16"><div class="cm-scroller"><pre class="cm-content q9tKkq_readonly m-0"><code><span>Nombre del producto: Café Premium</span><br/><span>Precio: 150</span><br/><span>Stock: 20</span><br/><span>[✓] Producto añadido: [ID: 1] Nombre: Café Premium | Precio: $150.0 | Stock: 20</span></code></pre></div></div></div></div></div></div></div></div></div><div class=""><div class=""></div></div></div></div></div></pre>

**2️⃣ Crear Pedido**

<pre class="overflow-visible! px-0!" data-start="1978" data-end="2243"><div class="relative w-full mt-4 mb-1"><div class=""><div class="relative"><div class="h-full min-h-0 min-w-0"><div class="h-full min-h-0 min-w-0"><div class="border border-token-border-light border-radius-3xl corner-superellipse/1.1 rounded-3xl"><div class="h-full w-full border-radius-3xl bg-token-bg-elevated-secondary corner-superellipse/1.1 overflow-clip rounded-3xl lxnfua_clipPathFallback"><div class="pointer-events-none absolute end-1.5 top-1 z-2 md:end-2 md:top-1"></div><div class="relative"><div class="pe-11 pt-3"><div class="relative z-0 flex max-w-full"><div id="code-block-viewer" dir="ltr" class="q9tKkq_viewer cm-editor z-10 light:cm-light dark:cm-light flex h-full w-full flex-col items-stretch ͼs ͼ16"><div class="cm-scroller"><pre class="cm-content q9tKkq_readonly m-0"><code><span>Ingrese ID del producto a añadir (0 para finalizar): 1</span><br/><span>Cantidad: 2</span><br/><span>[✓] Producto añadido al pedido. Stock restante: 18</span><br/><br/><span>Ingrese ID del producto a añadir (0 para finalizar): 0</span><br/><span>*Pedido creado exitosamente!</span><br/><span>Pedido ID: 1</span><br/><span> - Café Premium x2 = $300.0</span><br/><span>Total: $300.0</span></code></pre></div></div></div></div></div></div></div></div></div><div class=""><div class=""></div></div></div></div></div></pre>

**3️⃣ Listar Pedidos**

<pre class="overflow-visible! px-0!" data-start="2270" data-end="2360"><div class="relative w-full mt-4 mb-1"><div class=""><div class="relative"><div class="h-full min-h-0 min-w-0"><div class="h-full min-h-0 min-w-0"><div class="border border-token-border-light border-radius-3xl corner-superellipse/1.1 rounded-3xl"><div class="h-full w-full border-radius-3xl bg-token-bg-elevated-secondary corner-superellipse/1.1 overflow-clip rounded-3xl lxnfua_clipPathFallback"><div class="pointer-events-none absolute end-1.5 top-1 z-2 md:end-2 md:top-1"></div><div class="relative"><div class="pe-11 pt-3"><div class="relative z-0 flex max-w-full"><div id="code-block-viewer" dir="ltr" class="q9tKkq_viewer cm-editor z-10 light:cm-light dark:cm-light flex h-full w-full flex-col items-stretch ͼs ͼ16"><div class="cm-scroller"><pre class="cm-content q9tKkq_readonly m-0"><code><span>Pedido ID: 1</span><br/><span> - Café Premium x2 = $300.0</span><br/><span>Total: $300.0</span><br/><span></span></code></pre></div></div></div></div></div></div></div></div></div><div class=""><div class=""></div></div></div></div></div></pre>
