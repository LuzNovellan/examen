import pandas as pd

def es_progresion_aritmetica(lista):
    if len(lista) < 2:
        return False

    diferencias = []

    for i in range(1, len(lista)):
        diferencias.append(lista[i] - lista[i-1])

    if len(set(diferencias)) == 1:
        return True
    else:
        return False


entrada = input("Ingresa números separados por coma: ")

numeros = [int(x) for x in entrada.split(",")]

serie = pd.Series(numeros)

print("\nSerie ingresada:")
print(serie)

if es_progresion_aritmetica(numeros):
    print("\nLa serie ES una progresión aritmética")
else:
    print("\nLa serie NO es una progresión aritmética")