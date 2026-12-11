#SpamGuard/ Réponses PARTIE A (explorer l'API)
 ## 1. Voici les routes que j'ai testées(elles sont sous lq forme:méthode/URL/Corps envoyé (JSON)/ code http recu/réponse (JSON)
GET | /api/sante | Corps envoyé : Aucun | Code reçu : 200 | Réponse : {"statut":"ok"}

GET | /api/modele | Corps envoyé : Aucun | Code reçu : 200 | Réponse : {"algorithme":"Naive Bayes","exactitude":0.9874,"precision_spam":0.9927,"rappel_spam":0.9128,"f1_spam":0.951,"nb_entrainement":4459,"nb_test":1115,"date_entrainement":"2026-11-11 19:17"}

POST | /api/analyser | Corps envoyé : {"texte":"Vous avez gagné un Iphone, cliquez ici"} | Code reçu : 200| Réponse : Réponse : {"spam":true;,"label":"spam","probabilite_spam":0.8807}

POST | /api/analyser | Corps envoyé : {"texte":""} | Code reçu : 422| Réponse : {"status": 422,"message": "Le texte doit contenir entre 1 et 1000 caractères."}
 ## QUESTION4
Interface Java qui décrit les appels : ApiService.java dans network / com.supptic.spamguard.network
Elle contient @GET("api/sante"), @GET("api/modele"), @POST("api/analyser")

Classe Java pour la réponse de /api/analyser : ReponseAnalyse.java dans model / com.supptic.spamguard.model
Elle contient les champs spam, label, probabilite_spam, qui correspondent au JSON {"spam":true,"label":"spam","probabilite_spam":0.8807}
Partie B - Passer en production

B1.Base URL changée dans RetrofitClient.java:

PARTIE B:
AVANT : http://10.0.2.2:8000/
APRES : https://spamguard.sikapal.org/
La base URL se termine bien par / comme exigé par Retrofit.

B2 - Nettoyage HTTP local :
- Supprimé android:usesCleartextTraffic="true" dans AndroidManifest.xml
- Supprimé android:networkSecurityConfig="@xml/network_security_config"
- Supprimé le fichier res/xml/network_security_config.xml
- Conservé <uses-permission android:name="android.permission.INTERNET" /> car indispensable pour accéder à internet.

B3 - Test sur appareil :
Je n'ai pas de téléphone Android physique, test réalisé sur émulateur Android.
Ancienne version désinstallée, nouvelle version installée.

B4 - Test avec l'exemple d'arnaque :
Texte testé : "Vous avez gagné 500 000 FCFA. Envoyez vos coordonnées bancaires..."
Résultat attendu : carte rouge SPAM affichée, probabilité proche de celle obtenue dans /docs (ex : 88% pour l'exemple précédent).

B5 - Icône :
Icône de l'APK changée, fichier ic_launcher remplacé.