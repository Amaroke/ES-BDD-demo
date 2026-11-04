# Validation des virements par un conseiller

En tant que responsable conformité de la Banque,
je veux qu'un virement qui porte le cumul de la journée d'un client au-delà de 10 000 € attende la validation d'un conseiller,
afin de repérer les mouvements inhabituels avant qu'ils ne partent.

## Règles

- Le seuil sans validation est de 10 000 € par client et par jour.
- Le cumul compte les virements déjà exécutés dans la journée plus le nouveau virement.
- Un cumul égal au seuil passe sans validation.
- Au-delà du seuil, le virement attend la validation d'un conseiller au lieu d'être exécuté.

## Exemples issus de la discussion du trio

| Déjà viré aujourd'hui | Nouveau virement | Résultat attendu |
| --- | --- | --- |
| 0 € | 9 000 € | exécuté |
| 9 000 € | 1 000 € | exécuté |
| 9 000 € | 9 000 € | en attente d'un conseiller |
