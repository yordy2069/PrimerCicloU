import csv
import random

random.seed(42)

# Definimos perfiles reales en R^6 para cada género:
# [Energia, Bailabilidad, Acustica, Valencia(Alegria), Instrumentalidad, Tempo_Norm]
perfiles_genero = {
    "Electronica": [(0.80, 0.99), (0.70, 0.95), (0.01, 0.15), (0.50, 0.90), (0.40, 0.85), (0.75, 0.99)],
    "Urbano/Pop":  [(0.65, 0.90), (0.75, 0.98), (0.05, 0.30), (0.60, 0.95), (0.01, 0.10), (0.55, 0.80)],
    "Rock":        [(0.75, 0.98), (0.35, 0.65), (0.01, 0.20), (0.30, 0.75), (0.10, 0.50), (0.60, 0.90)],
    "Acustica":    [(0.15, 0.45), (0.30, 0.60), (0.70, 0.98), (0.25, 0.70), (0.05, 0.35), (0.20, 0.50)],
    "Lo-Fi Chill": [(0.10, 0.40), (0.45, 0.75), (0.60, 0.95), (0.20, 0.60), (0.75, 0.99), (0.25, 0.55)]
}

palabras_titulo = ["Noche", "Fuego", "Eco", "Luz", "Horizonte", "Pulso", "Sombra", "Verano", "Viento", "Orbita", "Ciudad", "Ritmo"]
adjetivos = ["Eterno", "Suave", "Electrico", "Perdido", "Dorado", "Nocturno", "Libre", "Lejano", "Intenso", "Azul"]
artistas = ["Luna Nova", "Los Andes", "Kairo", "Nora Vibe", "Solaris", "Aura", "Boreal", "Marea", "Vortex", "Eco Urbano"]

generos = list(perfiles_genero.keys())

with open("canciones_6d.csv", mode="w", newline="", encoding="utf-8") as archivo:
    escritor = csv.writer(archivo)
    escritor.writerow([
        "ID", "Titulo", "Artista", "Genero",
        "Energia", "Bailabilidad", "Acustica", "Valencia", "Instrumentalidad", "Tempo_Norm"
    ])
    
    for i in range(1, 1201):
        genero = generos[(i - 1) % len(generos)]  # Distribuye los géneros equitativamente
        titulo = f"{random.choice(palabras_titulo)} {random.choice(adjetivos)} #{i}"
        artista = random.choice(artistas)
        
        # Generamos las 6 coordenadas respetando el estilo real del género
        rangos = perfiles_genero[genero]
        vector_6d = [round(random.uniform(r[0], r[1]), 2) for r in rangos]
        
        escritor.writerow([i, titulo, artista, genero, *vector_6d])

print("Catálogo realista generado: 1,200 canciones con género, artista y vector en R^6.")