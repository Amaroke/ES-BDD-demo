# Bonnes pratiques Gherkin

Référence commune des skills gherkin-writer et gherkin-review.

## 1. Déclaratif

Le scénario décrit la règle métier, pas l'écran. Signal d'alerte : clic, bouton, champ, page, saisie, connexion.

```gherkin
Given a customer has already transferred €9,000 today
When they issue a new transfer of €9,000
Then the transfer is pending approval
```

## 2. Un comportement par scénario

Un seul `When`, suivi des `Then` qui le vérifient. Le titre du scénario énonce la règle testée. Un échec pointe alors une seule règle cassée.

## 3. Langage métier

Les mots du trio, lisibles à voix haute en réunion. Signal d'alerte : endpoint, code HTTP, nom de colonne ou de constante, montant en centimes, valeur technique comme `PENDING_APPROVAL`. Le détail technique vit dans les step definitions.

## 4. Rôle des mots-clés

`Given` pose un état déjà acquis, `When` décrit une action unique, `Then` vérifie un résultat observable par le métier.

## 5. Exemples aux frontières

Montants concrets et réalistes. Chaque seuil a au moins un exemple qui reste dessous et un qui le franchit, plus le cas égal quand la règle dit de quel côté il tombe.

## 6. Factorisation

`Scenario Outline` avec `Examples` quand seules les données changent. `Background` pour les `Given` communs à tous les scénarios du fichier.

## 7. Scénario autonome

Chaque scénario s'exécute seul et dans n'importe quel ordre. Son état de départ est entièrement posé par ses `Given` et le `Background`.

## 8. Vocabulaire du projet

Mots-clés Gherkin en anglais. Les phrases reprennent la langue et les tournures des features de `src/test/resources/features/`, et un step déjà défini est réutilisé mot pour mot.
