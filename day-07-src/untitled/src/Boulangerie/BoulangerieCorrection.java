public class BoulangerieCorrection {

    // ÉTAPE 1 : découper le texte complet en lignes
    static String[] lire(String entree) {
        return entree.split("\n");
    }

    // ÉTAPE 2 : transformer UNE ligne texte en tableau d'entiers
    // renvoie null si la ligne est vide ou invalide (mot, décimal, négatif)
    static int[] parser(String ligne) {
        String propre = ligne.trim();
        if (propre.isEmpty()) return null;

        String[] morceaux = propre.split("\\s+");
        int[] prix = new int[morceaux.length];
        try {
            for (int i = 0; i < morceaux.length; i++) {
                prix[i] = Integer.parseInt(morceaux[i]);
                if (prix[i] < 0) return null;
            }
        } catch (NumberFormatException e) {
            return null;
        }
        return prix;
    }

    // ÉTAPE 3 : somme des prix d'un ticket
    static int total(int[] prix) {
        int somme = 0;
        for (int p : prix) somme += p;
        return somme;
    }

    // ÉTAPE 4 : catégorie selon le total
    static String categorie(int total) {
        if (total < 10) return "PETIT";
        if (total <= 20) return "MOYEN";
        return "GROS";
    }

    // ÉTAPE 5 : résumé de toute la journée
    // renvoie {nbPetit, nbMoyen, nbGros, nbIgnorees}
    static int[] resumer(String entree) {
        int[] r = new int[4];
        for (String ligne : lire(entree)) {
            int[] prix = parser(ligne);
            if (prix == null) { r[3]++; continue; }
            switch (categorie(total(prix))) {
                case "PETIT" -> r[0]++;
                case "MOYEN" -> r[1]++;
                case "GROS"  -> r[2]++;
            }
        }
        return r;
    }

    // ---------- TESTS (ne pas modifier) ----------
    static int ok = 0, ko = 0;

    static void verifier(String nom, Object obtenu, Object attendu) {
        boolean bon = java.util.Objects.deepEquals(obtenu, attendu);
        if (bon) ok++; else ko++;
        System.out.println((bon ? "OK  " : "KO  ") + nom
                + (bon ? "" : "  obtenu=" + aff(obtenu) + "  attendu=" + aff(attendu)));
    }

    static String aff(Object o) {
        if (o instanceof int[] t) return java.util.Arrays.toString(t);
        if (o instanceof String[] t) return java.util.Arrays.toString(t);
        return String.valueOf(o);
    }

    public static void main(String[] args) {
        String entree = """
            3 4 5

            1 2
            x 4
            10 15
            -1 5
            """;

        System.out.println("--- Étape 1 : lire ---");
        verifier("2 lignes", lire("a\nb"), new String[]{"a", "b"});
        verifier("ligne vide gardée", lire("a\n\nb").length, 3);

        System.out.println("--- Étape 2 : parser ---");
        verifier("simple", parser("3 4 5"), new int[]{3, 4, 5});
        verifier("espaces multiples", parser("  2   6 "), new int[]{2, 6});
        verifier("vide", parser("   "), null);
        verifier("mot", parser("x 4"), null);
        verifier("décimal", parser("3.5 2"), null);
        verifier("négatif", parser("-1 5"), null);

        System.out.println("--- Étape 3 : total ---");
        verifier("somme", total(new int[]{3, 4, 5}), 12);
        verifier("un seul", total(new int[]{7}), 7);

        System.out.println("--- Étape 4 : categorie ---");
        verifier("petit", categorie(9), "PETIT");
        verifier("borne 10", categorie(10), "MOYEN");
        verifier("borne 20", categorie(20), "MOYEN");
        verifier("gros", categorie(21), "GROS");

        System.out.println("--- Étape 5 : resumer ---");
        verifier("journée", resumer(entree), new int[]{1, 1, 1, 3});

        System.out.println("\n" + ok + " OK / " + ko + " KO");
    }
}