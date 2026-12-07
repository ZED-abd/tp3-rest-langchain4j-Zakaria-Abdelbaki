# Journal d'utilisation de l'IA — TP 3

- **Mon prompt** : Mon endpoint REST doit renvoyer un objet JSON avec la ville ou le pays, les lieux à visiter et le prix d’un repas. Comment configurer LangChain4j et vérifier la réponse avant de la renvoyer ?
- **Réponse / action de l'IA** : Activer ResponseFormat.JSON, puis vérifier les trois champs et le nombre de lieux avec Jakarta JSON-P. Renvoyer HTTP 502 si la réponse est invalide

- **Mon prompt** : Comment ajouter ?nb=4 à mon endpoint JAX-RS, garder deux lieux par défaut et refuser les valeurs hors de 1 à 10 avant d’appeler Gemini ?
- **Réponse / action de l'IA** : Lire nb avec @QueryParam et @DefaultValue("2"). Renvoyer HTTP 400 si la valeur est invalide. Transmettre le nombre au message système avec @V("nb")

- **Mon prompt** : Mon endpoint renvoie 503 avec gemini-3.1-flash-lite. Comment vérifier si le problème vient de Payara ou de Gemini, en limitant les tentatives pour préserver mon quota ?
- **Réponse / action de l'IA** : Vérifier que Payara voit la clé et initialise le client. Après deux 503 sur Nice, passer à gemini-3.5-flash-lite. Le Maroc et le nouvel essai de Paris ont ensuite renvoyé HTTP 200

- **Mon prompt** :Comment fournir la clé Gemini à mon application Payara sans la mettre dans le code ni l’afficher dans les logs ?
- **Réponse / action de l'IA** : Lire GEMINI_KEY avec System.getenv dans le processus Payara. Ignorer les fichiers .env* et vérifier l’historique Git sans afficher la clé.

- **Mon prompt** : J’ai demandé à l’agent de vérifier le projet, de tester son fonctionnement et de m’expliquer comment corriger les écarts.
- **Réponse / action de l’IA** : l’agent a compilé le projet avec Java 25 et vérifié les routes sur Payara. Le guide de Nice a renvoyé HTTP 200 avec deux lieux et un prix en euros. Les valeurs `nb=0` et `nb=abc` ont renvoyé HTTP 400. Ce contrôle a utilisé un appel Gemini. Les quatre sources testées correspondaient à la version de référence.
- **Ce que j’ai fait ensuite** : J’ai retiré ces quatre sources de mon dossier de travail et rétabli `failOnMissingWebXml` à `false`.


- **Mon prompt** : J’ai partagé mes résultats PowerShell avec l’agent pour vérifier pourquoi les requêtes avec `nb=0` et `nb=abc` renvoyaient encore `200`.
- **Réponse / action de l’IA** : L’agent a comparé la classe déployée au code local. Il a constaté que Payara utilisait encore un ancien WAR qui ignorait `nb`. Il m’a montré comment récupérer Maven depuis l’archive locale, reconstruire le WAR et redéployer `tp3-zakaria`.
- **Ce que j’ai fait ensuite** : J’ai recompilé et redéployé l’application. Les deux requêtes invalides ont ensuite renvoyé `400 Bad Request`. Le test Gemini effectué auparavant sur Nice avait donné `200 OK`, deux lieux à visiter et un prix moyen de `25 EUR`. J’ai enregistré le code de Gemini et du bonus dans le commit `3898134`. Le plafond d’appels Gemini a été dépassé et le résultat à quatre lieux reste à valider.

## Ce que j’ai compris grâce à l’aide de l’IA

J’ai compris que Payara doit avoir accès à GEMINI_KEY dans son propre environnement. J’ai aussi compris qu’après une modification du code Java, je dois recompiler et redéployer le WAR avant de tester. Je l’ai constaté avec nb. L’ancienne version renvoyait 200 même pour des valeurs invalides. Après le redéploiement, nb=0 et nb=abc ont renvoyé 400, car mon code vérifie le paramètre avant d’appeler Gemini.