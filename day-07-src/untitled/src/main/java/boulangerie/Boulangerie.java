package boulangerie;

import java.util.Arrays;
import java.util.Optional;

public class Boulangerie {

    // ÉTAPE 1 : découper le texte complet en lignes
    static String[] lire(String entree) {
        return entree.split("\n");
    }

    // ÉTAPE 2 : transformer UNE ligne texte en tableau d'entiers
    // renvoie null si la ligne est vide ou invalide (mot, décimal, négatif)
    static int[] parser(String ligne) {
        return Optional.ofNullable(ligne)
                .filter(l->!l.isBlank())
                .map(l->l.trim().split("\\s+"))
                .filter(parts->Arrays.stream(parts).allMatch(s->s.matches("\\d+")))
                .map(parts->Arrays.stream(parts).mapToInt(Integer::parseInt).toArray())
                .orElse(null);
    }

    // ÉTAPE 3 : somme des prix d'un ticket
    static int total(int[] prix) {
        return Arrays.stream(prix).sum();
    }

    // ÉTAPE 4 : catégorie selon le total
    static String categorie(int total) {
        return switch (Integer.valueOf(total)){
            case Integer x when x <10 -> "PETIT";
            case Integer x when x <=20 -> "MOYEN";
            default -> "GROS";
        };
    }

    // ÉTAPE 5 : résumé des ventes
    static int[] resumer(String entree) {
        int[] r = new int[4];                            // petit, moyen, gros, ignorées
        for (String ligne : lire(entree)) {
            int[] prix = parser(ligne);
            if (prix == null) {                          // ligne vide ou invalide
                r[3]++;
                continue;                                // on passe à la suivante
            }
            switch (categorie(total(prix))) {
                case "PETIT" -> r[0]++;
                case "MOYEN" -> r[1]++;
                case "GROS"  -> r[2]++;
            }
        }
        return r;
    }
}