# SpamGuard 
Application détection de spams 
## Equipe
ONDOH MATHIEU ERWAN : ITT3-IR
GUILIBEB A MOUKON DURELLE: ITT3-IR


5574 messages chargés
label
ham     0.866
spam    0.134
Name: proportion, dtype: float64
     label                                                                                                                                                            texte
1447   ham  Looks like u wil b getting a headstart im leaving here bout 2.30ish but if u r desperate for my company I could head in earlier-we were goin to meet in rummer.
2032   ham                                                                                                   I noe la... U wana pei bf oso rite... K lor, other days den...
4432   ham                                                                                                                   2mro i am not coming to gym machan. Goodnight.
4888  spam             Todays Vodafone numbers ending with 4882 are selected to a receive a £350 award. If your number matches call 09064019014 to receive your £350 award.
5276   ham                                                            Hi. Hope ur day * good! Back from walk, table booked for half eight. Let me know when ur coming over.

* Naive Bayes
              precision    recall  f1-score   support

         ham      0.987     0.999     0.993       966
        spam      0.993     0.913     0.951       149

    accuracy                          0.987      1115
   macro avg      0.990     0.956     0.972      1115
weighted avg      0.988     0.987     0.987      1115

Matrice de confusion (lignes = réalité, colonnes = prédiction) [ham, spam] :[96 51]
 [13 136]]

* Régression logistique 
              precision    recall  f1-score   support

         ham      0.990     0.991     0.990       966
        spam      0.939     0.933     0.936       149

    accuracy                          0.983      1115
   macro avg      0.964     0.962     0.963      1115
weighted avg      0.983     0.983     0.983      1115

Matrice de confusion (lignes = réalité, colonnes = prédiction) [ham, spam] :
[[957   9]
 [ 10 139]]

>>> Modèle retenu : Naive Bayes
{
  "algorithme": "Naive Bayes",
  "exactitude": 0.9874,
  "precision_spam": 0.9927,
  "rappel_spam": 0.9128,
  "f1_spam": 0.951,
  "nb_entrainement": 4459,
  "nb_test": 1115,
  "date_entrainement": "2026-12-02 14:44"
}

P(spam)  Message
100.0%  WINNER!! You have won a 1000 cash prize. Call 09061701461 now to claim.
  0.0%  Hey, are we still meeting at the library at 5pm?
 79.0%  URGENT: your account is blocked. Send your PIN to unlock it.
  0.1%  Can you buy some bread on your way home please

  Captures d'écran des tests
  1. <img width="479" height="1080" alt="spam" src="https://github.com/user-attachments/assets/9a3c63d5-614d-4995-9f00-1f2ff854e28a" />
  2. <img width="479" height="1080" alt="fiable" src="https://github.com/user-attachments/assets/1dead761-1ffe-47a2-90e4-1c055a08751a" />
3. <img width="479" height="1080" alt="Modele" src="https://github.com/user-attachments/assets/5eb97bb2-90ed-4154-b884-a84aa835c225" />
4. <img width="479" height="1080" alt="Historique" src="https://github.com/user-attachments/assets/03661ef7-4ff1-47fe-9a35-1cb53062ddfa" />

Réponses aux questions:
étape 5: 
1. Que devient l'historique ?
Il est perdu: à la réouverture de l'application, toutes les analyses effectuées précédemment ont disparu.
Dans l'architecture actuelle de l'application, l'historique est stocké uniquement en mémoire vive (RAM) à l'intérieur d'une liste (List / LiveData) gérée par le Repository (qui est un singleton en mémoire).
- Tant que l'application reste ouverte ou en arrière-plan, le processus survit et les données restent accessibles entre MainActivity et HistoriqueActivity.
- Dès que l'utilisateur tue le processus (fermeture complète), le système Android libère toute la mémoire allouée à l'application, effaçant le singleton et son contenu.
  
  2.  Comment le conserver ?
Pour rendre les données persistantes entre deux exécutions, il faut les enregistrer dans un stockage local non volatil sur l'appareil (mémoire flash). Comme dans le TP « Carnet de Personnes », la solution recommandée sous Android consiste à utiliser une base de données locale SQLite via la bibliothèque Room :
  - Créer une entité (@Entity) :
  - Annoter la classe modèle Analyse pour représenter une table SQLite.
  - Définir un DAO (@Dao) :
  - Créer une interface AnalyseDao contenant les requêtes d'insertion ( @Insert), de lecture triée retournant un LiveData<List<Analyse>>, et de suppression (@Query("DELETE FROM analyse")).
  - Configurer la base (@Database) :
  - Créer une classe héritant de RoomDatabase en singleton et relier le Repository à ce DAO au lieu d'une simple liste en mémoire.

    étape 1:
 Exactitude obtenue :Environ 87 % (plus précisément autour de 86,6 % – 87,0 %). Sur les 5574 SMS du dataset SMS Spam Collection, environ 87 % sont des messages légitimes (ham) et seulement ~13 % sont des spams (spam). Un modèle naïf qui prédit systématiquement ham aura donc raison sur ~87 % des messages du jeu de test (1 115 messages).
Pourquoi l'exactitude seule est trompeuse :Le dataset est déséquilibré (imbalanced) : la classe majoritaire (ham) domine largement.
 Un modèle qui prédit toujours ham affiche une exactitude élevée (~87 %) tout en étant totalement inutile pour la tâche : son rappel sur la classe spam est de 0 % (il laisse passer 100 % des arnaques).
  Un faux négatif se produit lorsqu'un vrai spam (une arnaque, un lien de phishing, une demande de code/PIN) est classé à tort comme ham et arrive dans la boîte de réception de l'utilisateur. C'est critique car l'utilisateur reste exposé à l'arnaque (perte d'argent, vol de données).
  Nuance à garder en tête : un faux positif (FP, un vrai SMS légitime classé comme spam) reste gênant (un message important de banque, de livraison ou d'un proche peut être manqué), mais sur un filtre anti-arnaque, laisser passer une arnaque (FN) est généralement plus risqué que d'envoyer un message douteux en indésirable.

  Métriques à surveiller en priorité :
  Le rappel (recall / rappel sur la classe spam) en priorité pour s'assurer qu'un maximum d'arnaques sont interceptées (minimiser les faux négatifs).
 Le score F1 (f1-score sur la classe spam) comme indicateur d'équilibre global, car il combine précision (éviter de bloquer trop de vrais messages) et rappel (attraper un maximum de spams), ce qui est particulièrement pertinent sur un dataset déséquilibré.
