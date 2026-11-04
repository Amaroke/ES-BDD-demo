Feature: Validation des virements par un conseiller

  Background:
    Given le seuil sans validation est de 10 000 €

  Scenario Outline: Cumul de la journée
    Given un client a déjà viré <cumul> aujourd'hui
    When il émet un nouveau virement de <montant>
    Then le virement est <statut>

    Examples:
      | cumul   | montant | statut                   |
      | 0 €     | 9 000 € | exécuté                  |
      | 9 000 € | 1 000 € | exécuté                  |
      | 9 000 € | 9 000 € | en attente de validation |
