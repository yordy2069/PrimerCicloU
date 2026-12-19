import csv
import math
import matplotlib.pyplot as plt

DIMENSIONES = ["Energía", "Bailabilidad", "Acústica", "Alegría (Valencia)", "Instrumentalidad", "Tempo Rápido"]

# ==========================================================
# 1. OPERACIONES DE ÁLGEBRA LINEAL EN R^6
# ==========================================================

def producto_punto(u, v):
    return sum(u[i] * v[i] for i in range(len(u)))

def norma_euclidiana(v):
    return math.sqrt(sum(c ** 2 for c in v))

def similitud_coseno(u, v):
    norma_u = norma_euclidiana(u)
    norma_v = norma_euclidiana(v)
    if norma_u == 0 or norma_v == 0:
        return 0.0
    return producto_punto(u, v) / (norma_u * norma_v)

def calcular_vector_promedio(lista_vectores):
    k = len(lista_vectores)
    dim = len(lista_vectores[0])
    return [sum(vec[i] for vec in lista_vectores) / k for i in range(dim)]

# ==========================================================
# 2. INTERPRETACIÓN DE VECTORES A LENGUAJE NATURAL
# ==========================================================

def analizar_perfil(vector_u):
    """Identifica las características dominantes del vector usuario."""
    rasgos = []
    for i, valor in enumerate(vector_u):
        if valor >= 0.70:
            rasgos.append(f"Alta {DIMENSIONES[i]} ({int(valor*100)}%)")
        elif valor <= 0.25:
            rasgos.append(f"Baja {DIMENSIONES[i]} ({int(valor*100)}%)")
    return ", ".join(rasgos) if rasgos else "Perfil equilibrado en todas las dimensiones"

def justificar_recomendacion(u, v):
    """Compara componente a componente qué aporta más al producto punto (u_i * v_i)."""
    aportes = []
    for i in range(len(u)):
        # Si ambas canciones tienen valores altos (>0.65) en la misma dimensión, es un punto fuerte en común
        if u[i] >= 0.65 and v[i] >= 0.65:
            aportes.append(f"{DIMENSIONES[i]} ({int(v[i]*100)}%)")
        # Si ambas tienen valores muy bajos (<0.25), también coinciden en estilo (ej. nada acústico)
        elif u[i] <= 0.25 and v[i] <= 0.25:
            aportes.append(f"poca {DIMENSIONES[i]}")
            
    if aportes:
        return "Coincide por: " + ", ".join(aportes[:3])
    return "Proporción armónica general en R^6"

# ==========================================================
# 3. CARGA DEL CATÁLOGO (1,200 CANCIONES)
# ==========================================================

catalogo = {}

with open("canciones_6d.csv", mode="r", encoding="utf-8") as archivo:
    lector = csv.reader(archivo)
    next(lector)
    for fila in lector:
        id_c = int(fila[0])
        catalogo[id_c] = {
            "id": id_c,
            "titulo": fila[1],
            "artista": fila[2],
            "genero": fila[3],
            "vector": [float(x) for x in fila[4:10]]
        }

# ==========================================================
# 4. INTERFAZ DE CONSOLA INTERACTIVA
# ==========================================================

print("=" * 75)
print("   SISTEMA DE RECOMENDACIÓN MUSICAL BASADO EN ESPACIOS VECTORIALES (R^6)")
print("=" * 75)
print("Muestra de canciones disponibles en el catálogo (Total: 1,200):\n")

for i in range(1, 11):
    c = catalogo[i]
    print(f"  ID {c['id']:<3} | {c['titulo']:<22} | {c['artista']:<12} | Género: {c['genero']}")

print("\n(Puedes elegir cualquiera de estos IDs u otros hasta el 1200)")
entrada = input("\nIngresa los IDs de canciones que te gustan separados por coma (ej. 1, 6): ")

ids_favoritos = [int(x.strip()) for x in entrada.split(",") if x.strip().isdigit() and int(x.strip()) in catalogo]
if not ids_favoritos:
    ids_favoritos = [1, 6]

print("\n--- TUS CANCIONES SELECCIONADAS ---")
for i in ids_favoritos:
    c = catalogo[i]
    print(f"  * [{c['genero']}] {c['titulo']} - {c['artista']} -> Vector: {c['vector']}")

# Construimos el vector usuario mediante combinación lineal (promedio)
vector_usuario = calcular_vector_promedio([catalogo[i]["vector"] for i in ids_favoritos])

print("\n--- DIAGNÓSTICO MATEMÁTICO DE TU PERFIL ---")
print(f"Vector Perfil (u): {[round(x, 2) for x in vector_usuario]}")
print(f"Interpretación:    {analizar_perfil(vector_usuario)}")

# Calculamos similitud del coseno contra las 1,200 canciones
ranking = []
for id_c, datos in catalogo.items():
    if id_c not in ids_favoritos:
        sim = similitud_coseno(vector_usuario, datos["vector"])
        angulo = math.degrees(math.acos(min(1.0, max(-1.0, sim))))
        motivo = justificar_recomendacion(vector_usuario, datos["vector"])
        ranking.append((sim, angulo, datos, motivo))

ranking.sort(reverse=True)
top_5 = ranking[:5]

print("\n--- TOP 5 RECOMENDACIONES PERSONALIZADAS ---")
for sim, ang, datos, motivo in top_5:
    porcentaje = sim * 100
    print(f"\n> {datos['titulo']} ({datos['artista']}) | Género: {datos['genero']}")
    print(f"  Afinidad: {porcentaje:.2f}% (Coseno: {sim:.4f} | Ángulo: {ang:.2f}°)")
    print(f"  ¿Por qué?: {motivo}")

# ==========================================================
# 5. GRÁFICA 3D DE PROXIMIDAD VECTORIAL
# ==========================================================

fig = plt.figure(figsize=(9, 7))
ax = fig.add_subplot(111, projection="3d")

muestra = list(catalogo.values())[:250]
ax.scatter(
    [c["vector"][0] for c in muestra],
    [c["vector"][1] for c in muestra],
    [c["vector"][2] for c in muestra],
    color="lightgray", alpha=0.35, label="Catálogo (250 muestras)"
)

ax.scatter(
    [item[2]["vector"][0] for item in top_5],
    [item[2]["vector"][1] for item in top_5],
    [item[2]["vector"][2] for item in top_5],
    color="green", s=70, label="Top 5 Recomendadas"
)

ax.scatter([vector_usuario[0]], [vector_usuario[1]], [vector_usuario[2]], color="red", s=130, label="Tu Perfil (u)")
ax.quiver(0, 0, 0, vector_usuario[0], vector_usuario[1], vector_usuario[2], color="red", linewidth=2)

ax.set_title("Proyección 3D del Perfil de Usuario vs Recomendaciones")
ax.set_xlabel("Energía")
ax.set_ylabel("Bailabilidad")
ax.set_zlabel("Acústica")
ax.legend()
plt.show()