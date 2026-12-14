# Git Training

## Equipo
- Izan Trenzano
- Carles Vilar
- Julio Castellón
- Marc Peiró

## Objetivo
Práctica de introducción al trabajo colaborativo con Git y GitHub.

## Funcionalidades
- Menú
- Miembros
- Tecnologías
- Información

## Cómo ejecutarlo
Desde la carpeta del proyecto:

```
javac -d out src/*.java
java -cp out Main
```

## ¿Que hemos aprendido?

### ¿Para que sirve una rama?
para trabajar en una funcionalidad sin tocar main. cada uno hace su parte en su rama y cuando esta lista se integra

### ¿Para que sirve una Pull Request?
para proponer que los cambios de una rama entren en main. asi otro compañero puede revisar el codigo y comentar antes de hacer el merge

### ¿Que diferencia existe entre Git y GitHub?
git es el programa que guarda el historial de versiones en nuestro ordenador. github es una web donde se sube el repositorio para compartirlo y trabajar en equipo con issues y pull requests

### ¿Que es un conflicto?
pasa cuando dos ramas cambian la misma parte de un archivo de forma distinta. git no sabe cual dejar y una persona tiene que decidir el resultado final

### ¿Por que no deberiamos trabajar todos directamente sobre main?
porque main tiene que ser siempre la version que funciona. si todos suben a main a la vez se pisan los cambios, aparecen errores y nadie revisa el codigo
