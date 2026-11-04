---
name: bdd-report
description: Génère le rapport HTML Cucumber et résume les échecs en langage métier.
disable-model-invocation: true
---

# bdd-report

Produit le rapport HTML de l'exécution des tests, puis le lit pour l'équipe. L'agent diagnostique, l'humain tranche et corrige.

## Étapes

1. **Générer le rapport.** Depuis la racine du dépôt, lancer `.claude/skills/bdd-report/scripts/report.sh`, ou `.claude/skills/bdd-report/scripts/report.ps1` sous Windows. Le script réussit même avec des tests en échec et affiche les chemins du rapport HTML et des résultats JSON. Fini quand ces deux chemins sont affichés. Une sortie en erreur signale une compilation cassée, à montrer à l'utilisateur.
2. **Lire les résultats JSON.** Fini quand chaque scénario est classé passé, en échec ou undefined, avec pour chaque échec le step fautif et son `error_message`.
3. **Remonter à la cause.** Pour chaque échec, lire la step definition du step fautif puis le code du domaine qu'elle appelle. Fini quand chaque échec pointe la ligne qui produit la valeur obtenue, classée en cause code, scénario ou environnement.
4. **Résumer à l'utilisateur.**
   - Bilan chiffré des scénarios passés et en échec.
   - Pour chaque échec, la règle métier cassée en une phrase lisible par le trio, la ligne d'exemple concernée, l'attendu et l'obtenu, la cause probable avec le fichier et la ligne.
   - Le chemin du rapport HTML à ouvrir dans un navigateur.
