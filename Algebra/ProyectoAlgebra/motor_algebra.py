import csv
import math

# ==========================================================
# 1. FUNCIONES DE ÁLGEBRA LINEAL (Operaciones en R^n)
# ==========================================================

def producto_punto(u, v):
    """Calcula u · v = u1*v1 + u2*v2 + ... + un*vn"""
    if len(u) != len(v):
        raise ValueError("Los vectores deben tener la misma dimensión.")
    
    suma = 0.0
    for i in range(len(u)):
        suma += u[i] * v[i]
    return suma

def norma_euclidiana(v):
    """Calcula ||v|| = sqrt(v1^2 + v2^2 + ... + vn^2)"""
    suma_cuadrados = 0.0
    for componente in v:  # En Python puedes recorrer los elementos directamente (como un for-each)
        suma_cuadrados += componente ** 2
    return math.sqrt(suma_cuadrados)

def similitud_coseno(u, v):
    """Calcula cos(theta) = (u · v) / (||u|| * ||v||)"""
    punto = producto_punto(u, v)
    norma_u = norma_euclidiana(u)
    norma_v = norma_euclidiana(v)
    
    # Evitamos división por cero si algún vector es el vector nulo [0,0,0,0,0,0]
    if norma_u == 0 or norma_v == 0:
        return 0.0
        
    return punto / (norma_u * norma_v)

def calcular_vector_promedio(lista_vectores):
    """Suma k vectores en R^6 y multiplica por el escalar 1/k para crear el perfil"""
    k = len(lista_vectores)
    dimension = len(lista_vectores[0])
    vector_suma = [0.0] * dimension  # Crea [0.0, 0.0, 0.0, 0.0, 0.0, 0.0]
    
    for vec in lista_vectores:
        for i in range(dimension):
            vector_suma[i] += vec[i]
            
    # Multiplicación por escalar (1/k)
    vector_perfil = [coord / k for coord in vector_suma]
    return vector_perfil

# ==========================================================
# 2. CARGA DE LOS 1,200 VECTORES DESDE EL CSV
# ==========================================================

catalogo = []  # Aquí guardaremos diccionarios con los datos de cada canción

with open("canciones_6d.csv", mode="r", encoding="utf-8") as archivo:
    lector = csv.reader(archivo)
    next(lector)  # Saltamos la primera fila (los encabezados)
    
    for fila in lector:
        id_cancion = int(fila[0])
        nombre = fila[1]
        # Convertimos las columnas 2 a la 7 en una lista de 6 floats (nuestro vector en R^6)
        vector = [float(x) for x in fila[2:8]]
        
        catalogo.append({
            "id": id_cancion,
            "nombre": nombre,
            "vector": vector
        })

print(f"Se cargaron exitosamente {len(catalogo)} vectores de dimensión {len(catalogo[0]['vector'])}.")

# ==========================================================
# 3. PRUEBA DEL MOTOR CON LOS 1,200 DATOS
# ==========================================================

# Supongamos que al usuario le gustan las canciones con ID 1 y ID 2
gustos_usuario = [catalogo[0]["vector"], catalogo[1]["vector"]]
vector_usuario = calcular_vector_promedio(gustos_usuario)

print("Vector perfil del usuario:", [round(x, 4) for x in vector_usuario])

# Calculamos la similitud del coseno contra TODAS las 1,200 canciones
resultados = []
for cancion in catalogo:
    sim = similitud_coseno(vector_usuario, cancion["vector"])
    angulo_grados = math.degrees(math.acos(min(1.0, max(-1.0, sim))))  # Ángulo en grados
    resultados.append((sim, angulo_grados, cancion["id"], cancion["nombre"]))

# Ordenamos de mayor a menor similitud (reverse=True)
resultados.sort(reverse=True)

print("\n--- TOP 10 RECOMENDACIONES MÁS CERCANAS ANGULARMENTE ---")
for sim, angulo, id_c, nombre in resultados[:10]:
    print(f"ID: {id_c:<4} | {nombre:<18} | Coseno: {sim:.4f} | Ángulo: {angulo:.2f}°")