# DreamTok — première maquette Android

DreamTok est une première maquette Android au thème rose pastel. Elle contient une navigation Accueil / Découvrir / Créer / Messages / Profil et des personnages fictifs de démonstration.

## Important
Cette version est une **maquette locale** : les personnages, vidéos et interactions affichés sont des exemples. Elle ne génère pas encore de vraies vidéos, photos ou réponses IA. Pour cela, il faudra ensuite connecter un backend et des fournisseurs IA, avec des clés API protégées côté serveur.

## Compiler sans ordinateur avec GitHub Actions
1. Crée un compte GitHub si nécessaire : https://github.com/
2. Crée un dépôt public ou privé nommé `DreamTok`.
3. Ajoute tous les fichiers de ce dossier au dépôt en conservant exactement l'arborescence.
4. Ouvre l'onglet **Actions** du dépôt.
5. Autorise les workflows si GitHub le demande.
6. Lance **Build DreamTok APK** avec **Run workflow** (ou attends le lancement automatique après un push).
7. Quand le workflow est terminé en vert, ouvre son exécution et télécharge l'artefact **DreamTok-debug-apk**.
8. Décompresse l'artefact : tu trouveras `app-debug.apk`. Ouvre-le sur ton téléphone Android pour l'installer.

## Compiler avec Android Studio
Ouvre ce dossier dans Android Studio, attends la synchronisation Gradle, puis lance `gradle assembleDebug` dans le terminal intégré. L'APK debug sera créé dans `app/build/outputs/apk/debug/app-debug.apk`.

## Configuration
- Application ID : `com.dreamtok.app`
- Version : `0.1.0`
- SDK minimum : Android 6.0 (API 23)
- SDK cible : Android 15 (API 35)
