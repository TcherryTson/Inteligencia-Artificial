def fila_poucos(f):
    grau = (10 - f) / 10.0
    if grau < 0: return 0.0
    if grau > 1: return 1.0
    return grau

def fila_razoavel(f):
    if f <= 5:
        grau = (f - 5) / 5.0
    else:
        grau = (15 - f) / 5.0
        
    if grau < 0: return 0.0
    if grau > 1: return 1.0
    return grau

def fila_muitos(f):
    grau = (f - 10) / 10.0
    if grau < 0: return 0.0
    if grau > 1: return 1.0
    return grau
def fluxo_baixo(fl):
    grau = (10 - fl) / 10.0
    if grau < 0: return 0.0
    if grau > 1: return 1.0
    return grau

def fluxo_medio(fl):
    if fl <= 5:
        grau = (fl - 5) / 5.0
    else:
        grau = (15 - fl) / 5.0
        
    if grau < 0: return 0.0
    if grau > 1: return 1.0
    return grau

def fluxo_alto(fl):
    grau = (fl - 10) / 10.0
    if grau < 0: return 0.0
    if grau > 1: return 1.0
    return grau

def calcular_tempo_semaforo(fila, fluxo):

    peso_zero = fila_muitos(fila)
    if fluxo_baixo(fluxo) > peso_zero:
        peso_zero = fluxo_baixo(fluxo)
    
    peso_medio = fila_razoavel(fila)
    if fluxo_medio(fluxo) < peso_medio:
        peso_medio = fluxo_medio(fluxo)
        
    peso_longo = fila_poucos(fila)
    if fluxo_alto(fluxo) < peso_longo:
        peso_longo = fluxo_alto(fluxo)
    
    soma_pesos = peso_zero + peso_medio + peso_longo
    
    if soma_pesos == 0:
        return 0.0
        
    tempo_calculado = (peso_zero * 0 + peso_medio * 20 + peso_longo * 30) / soma_pesos
    return tempo_calculado

carros_na_fila = 8.0
carros_no_fluxo = 12.0

tempo_extra = calcular_tempo_semaforo(carros_na_fila, carros_no_fluxo)

print("--- RESULTADO DO SEMÁFORO FUZZY ---")
print("Carros na fila (Vermelho):", carros_na_fila)
print("Carros no fluxo (Verde)  :", carros_no_fluxo)
print("Tempo extra liberado     :", round(tempo_extra, 1), "segundos")
