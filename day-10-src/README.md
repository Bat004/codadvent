# Chapitre 10 — La traque

## Repérer les ouvertures

```sh
grep ' DANGER$' surveillance.log
```

## Lister toutes les zones touchées

Le tri suivi de `uniq` permet de ne conserver chaque zone qu’une fois, même si elle n’a été touchée qu’une seule fois.

```sh
grep ' DANGER$' surveillance.log | cut -d' ' -f2 | sort -u
```

## Compter les ouvertures et les répartir par zone

```sh
# Nombre total d’ouvertures
grep ' DANGER$' surveillance.log | wc -l

# Nombre d’ouvertures par zone
grep ' DANGER$' surveillance.log | cut -d' ' -f2 | sort | uniq -c | sort -nr
```

## Déterminer la première et la dernière apparition

Les horodatages ISO se trient chronologiquement. Le tri est nécessaire car certaines lignes du journal sont désordonnées.

```sh
# Première apparition
grep ' DANGER$' surveillance.log | sort -k1,1 | head -1

# Dernière apparition
grep ' DANGER$' surveillance.log | sort -k1,1 | tail -1
```

## Repérer les zones les plus instables

Ici, l’instabilité est mesurée par le nombre d’observations `DANGER` par zone. Les zones les plus souvent signalées apparaissent en premier.

```sh
grep ' DANGER$' surveillance.log | cut -d' ' -f2 | sort | uniq -c | sort -nr
```