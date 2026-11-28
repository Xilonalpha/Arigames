package com.example.content

import com.example.model.AppLanguage
import com.example.model.CompanionAccessory
import com.example.model.CompanionAura
import com.example.model.CompanionColor
import com.example.model.CompanionSpecies
import com.example.model.DifficultyLevel
import com.example.model.EvolutionStage
import com.example.model.SkillDomain
import com.example.model.StoryWorldId

data class UiCopy(
    val navWorlds: String,
    val navListenStories: String,
    val navCompanion: String,
    val navParents: String,
    val greetingPrefix: String,
    val pickAdventure: String,
    val starsLabel: String,
    val stageLabel: String,
    val nextEvolutionHint: String,
    val maxEvolutionReached: String,
    val ageYearsSuffix: String,
    val playStoryCta: String,
    val chapterProgress: String,
    val tapToDiscoverHint: String,
    val listenAgain: String,
    val storyCompleteTitle: String,
    val storyCompleteBody: String,
    val continuePlaying: String,
    val backToMap: String,
    val evolutionBannerTitle: String,
    val evolutionBannerSubtitle: String,
    val tryAnotherGentle: String,
    val studioTitle: String,
    val studioSubtitle: String,
    val tapToTickle: String,
    val tabSpecies: String,
    val tabColors: String,
    val tabHats: String,
    val tabMagic: String,
    val lockedAtXp: String,
    val companionNameLabel: String,
    val saveName: String,
    val parentGateTitle: String,
    val parentGatePrompt: String,
    val parentGateSolve: String,
    val parentGateWrong: String,
    val parentTitle: String,
    val parentSubtitle: String,
    val statSessions: String,
    val statStars: String,
    val statStage: String,
    val masterySectionTitle: String,
    val languageExposureTitle: String,
    val settingsSectionTitle: String,
    val childNameLabel: String,
    val bilingualEchoLabel: String,
    val bilingualEchoDesc: String,
    val soundEffectsLabel: String,
    val voiceNarrationLabel: String,
    val recentJournalTitle: String,
    val emptyJournalTip: String,
    val resetProgressCta: String,
    val resetConfirmTitle: String,
    val resetConfirmBody: String,
    val confirmYes: String,
    val cancel: String,
    val accuracyLabel: String,
    val completedBadge: String
)

object Localization {
    fun copy(lang: AppLanguage): UiCopy = when (lang) {
        AppLanguage.RO -> UiCopy(
            navWorlds = "Povești",
            navListenStories = "Ascultă",
            navCompanion = "Prietenul",
            navParents = "Părinți",
            greetingPrefix = "Salut",
            pickAdventure = "Alege o poveste magică!",
            starsLabel = "Stele",
            stageLabel = "Stadiu",
            nextEvolutionHint = "Încă %d stele până la evoluție!",
            maxEvolutionReached = "Gardian al Poveștilor — nivel maxim!",
            ageYearsSuffix = "ani",
            playStoryCta = "Începe povestea",
            chapterProgress = "Scena %d din %d",
            tapToDiscoverHint = "Atinge elementele magice pentru a le trezi!",
            listenAgain = "Ascultă din nou",
            storyCompleteTitle = "Bravo! Poveste completă!",
            storyCompleteBody = "Ai adus magia înapoi în lume și ai câștigat +%d stele!",
            continuePlaying = "Joacă din nou",
            backToMap = "Înapoi la lumi",
            evolutionBannerTitle = "EVOLUȚIE MAGICĂ!",
            evolutionBannerSubtitle = "%s a crescut și a devenit %s!",
            tryAnotherGentle = "Haha! Încearcă altul!",
            studioTitle = "Atelierul lui %s",
            studioSubtitle = "Personalizează-ți prietenul care crește odată cu tine",
            tapToTickle = "Atinge personajul să râdă!",
            tabSpecies = "Specie",
            tabColors = "Culoare",
            tabHats = "Accesorii",
            tabMagic = "Aură",
            lockedAtXp = "%d XP",
            companionNameLabel = "Numele prietenului",
            saveName = "Salvează",
            parentGateTitle = "Colțul Părinților",
            parentGatePrompt = "Verificare rapidă pentru părinți",
            parentGateSolve = "Cât face %d + %d?",
            parentGateWrong = "Încearcă încă o dată.",
            parentTitle = "Progres & Pregătire Grădiniță",
            parentSubtitle = "Monitorizare locală pentru %s",
            statSessions = "Povești",
            statStars = "Stele",
            statStage = "Evoluție",
            masterySectionTitle = "Competențe pentru grădiniță",
            languageExposureTitle = "Expunere la limbi străine",
            settingsSectionTitle = "Setări de învățare",
            childNameLabel = "Numele copilului",
            bilingualEchoLabel = "Ecou bilingv",
            bilingualEchoDesc = "Rostește cuvintele în două limbi (RO + EN)",
            soundEffectsLabel = "Sunete amuzante",
            voiceNarrationLabel = "Voce narator",
            recentJournalTitle = "Jurnal recent de activități",
            emptyJournalTip = "Finalizați prima poveste pentru a vedea progresul copilului aici.",
            resetProgressCta = "Resetează progresul",
            resetConfirmTitle = "Resetezi progresul?",
            resetConfirmBody = "Toate stelele, evoluția personajului și jurnalul vor reveni la început.",
            confirmYes = "Resetează",
            cancel = "Renunță",
            accuracyLabel = "Acuratețe",
            completedBadge = "Completat"
        )
        AppLanguage.EN -> UiCopy(
            navWorlds = "Stories",
            navListenStories = "Listen",
            navCompanion = "Buddy",
            navParents = "Parents",
            greetingPrefix = "Hi",
            pickAdventure = "Choose a magical story!",
            starsLabel = "Stars",
            stageLabel = "Stage",
            nextEvolutionHint = "%d more XP to evolve!",
            maxEvolutionReached = "Story Guardian — max stage!",
            ageYearsSuffix = "yrs",
            playStoryCta = "Start Story",
            chapterProgress = "Scene %d of %d",
            tapToDiscoverHint = "Tap the magical friends to wake them up!",
            listenAgain = "Hear again",
            storyCompleteTitle = "Hooray! Story Complete!",
            storyCompleteBody = "You brought magic back to the world and earned +%d stars!",
            continuePlaying = "Play Again",
            backToMap = "Back to Worlds",
            evolutionBannerTitle = "MAGICAL EVOLUTION!",
            evolutionBannerSubtitle = "%s grew into a %s!",
            tryAnotherGentle = "Giggle! Let's try another!",
            studioTitle = "%s's Workshop",
            studioSubtitle = "Customize your buddy who grows with you",
            tapToTickle = "Tap your buddy for a giggle!",
            tabSpecies = "Species",
            tabColors = "Color",
            tabHats = "Hats",
            tabMagic = "Magic",
            lockedAtXp = "%d XP",
            companionNameLabel = "Buddy name",
            saveName = "Save",
            parentGateTitle = "Parent Corner",
            parentGatePrompt = "Quick grown-up check",
            parentGateSolve = "What is %d + %d?",
            parentGateWrong = "Try one more time.",
            parentTitle = "Kindergarten Readiness",
            parentSubtitle = "Progress overview for %s",
            statSessions = "Stories",
            statStars = "Stars",
            statStage = "Stage",
            masterySectionTitle = "Developmental Skill Mastery",
            languageExposureTitle = "Multilingual Exposure",
            settingsSectionTitle = "Learning Preferences",
            childNameLabel = "Child's name",
            bilingualEchoLabel = "Bilingual Echo",
            bilingualEchoDesc = "Speak vocabulary in two languages",
            soundEffectsLabel = "Playful Sound Effects",
            voiceNarrationLabel = "Storyteller Voice",
            recentJournalTitle = "Recent Learning Journal",
            emptyJournalTip = "Complete a magical story to start tracking learning milestones.",
            resetProgressCta = "Reset Progress",
            resetConfirmTitle = "Reset all progress?",
            resetConfirmBody = "Stars, companion evolution, and learning history will start fresh.",
            confirmYes = "Reset",
            cancel = "Cancel",
            accuracyLabel = "Accuracy",
            completedBadge = "Done"
        )
        AppLanguage.FR -> UiCopy(
            navWorlds = "Histoires",
            navListenStories = "Contes",
            navCompanion = "Ami",
            navParents = "Parents",
            greetingPrefix = "Coucou",
            pickAdventure = "Choisis une histoire magique !",
            starsLabel = "Étoiles",
            stageLabel = "Stade",
            nextEvolutionHint = "Encore %d XP pour évoluer !",
            maxEvolutionReached = "Gardien des Histoires — niveau max !",
            ageYearsSuffix = "ans",
            playStoryCta = "Commencer",
            chapterProgress = "Scène %d sur %d",
            tapToDiscoverHint = "Touche les objets magiques pour les réveiller !",
            listenAgain = "Réécouter",
            storyCompleteTitle = "Bravo ! Histoire terminée !",
            storyCompleteBody = "Tu as ramené la magie et gagné +%d étoiles !",
            continuePlaying = "Rejouer",
            backToMap = "Retour aux mondes",
            evolutionBannerTitle = "ÉVOLUTION MAGIQUE !",
            evolutionBannerSubtitle = "%s est devenu %s !",
            tryAnotherGentle = "Hihi ! Essaie un autre !",
            studioTitle = "Atelier de %s",
            studioSubtitle = "Personnalise ton compagnon qui grandit avec toi",
            tapToTickle = "Touche ton ami pour le faire rire !",
            tabSpecies = "Espèce",
            tabColors = "Couleur",
            tabHats = "Chapeaux",
            tabMagic = "Aura",
            lockedAtXp = "%d XP",
            companionNameLabel = "Nom de l'ami",
            saveName = "Enregistrer",
            parentGateTitle = "Espace Parents",
            parentGatePrompt = "Vérification rapide",
            parentGateSolve = "Combien font %d + %d ?",
            parentGateWrong = "Essaie encore.",
            parentTitle = "Suivi Maternelle",
            parentSubtitle = "Progrès de %s",
            statSessions = "Histoires",
            statStars = "Étoiles",
            statStage = "Évolution",
            masterySectionTitle = "Compétences clés",
            languageExposureTitle = "Exposition aux langues",
            settingsSectionTitle = "Préférences",
            childNameLabel = "Prénom de l'enfant",
            bilingualEchoLabel = "Écho bilingue",
            bilingualEchoDesc = "Prononce les mots en deux langues",
            soundEffectsLabel = "Sons amusants",
            voiceNarrationLabel = "Voix du conteur",
            recentJournalTitle = "Journal récent",
            emptyJournalTip = "Terminez une première histoire pour voir le suivi ici.",
            resetProgressCta = "Réinitialiser",
            resetConfirmTitle = "Réinitialiser les progrès ?",
            resetConfirmBody = "Les étoiles, l'évolution et le journal seront remis à zéro.",
            confirmYes = "Oui",
            cancel = "Annuler",
            accuracyLabel = "Précision",
            completedBadge = "Fait"
        )
        AppLanguage.ES -> UiCopy(
            navWorlds = "Cuentos",
            navListenStories = "Escuchar",
            navCompanion = "Amigo",
            navParents = "Padres",
            greetingPrefix = "Hola",
            pickAdventure = "¡Elige un cuento mágico!",
            starsLabel = "Estrellas",
            stageLabel = "Nivel",
            nextEvolutionHint = "¡%d XP más para evolucionar!",
            maxEvolutionReached = "Guardián de Cuentos — ¡nivel máximo!",
            ageYearsSuffix = "años",
            playStoryCta = "Empezar cuento",
            chapterProgress = "Escena %d de %d",
            tapToDiscoverHint = "¡Toca los elementos mágicos para despertarlos!",
            listenAgain = "Escuchar otra vez",
            storyCompleteTitle = "¡Bravo! ¡Cuento completado!",
            storyCompleteBody = "¡Devolviste la magia y ganaste +%d estrellas!",
            continuePlaying = "Jugar otra vez",
            backToMap = "Volver a mundos",
            evolutionBannerTitle = "¡EVOLUCIÓN MÁGICA!",
            evolutionBannerSubtitle = "¡%s creció y ahora es %s!",
            tryAnotherGentle = "¡Jiji! ¡Prueba otro!",
            studioTitle = "Taller de %s",
            studioSubtitle = "Personaliza tu amigo que crece contigo",
            tapToTickle = "¡Toca a tu amigo para que ría!",
            tabSpecies = "Especie",
            tabColors = "Color",
            tabHats = "Sombreros",
            tabMagic = "Magia",
            lockedAtXp = "%d XP",
            companionNameLabel = "Nombre del amigo",
            saveName = "Guardar",
            parentGateTitle = "Rincón de Padres",
            parentGatePrompt = "Verificación para adultos",
            parentGateSolve = "¿Cuánto es %d + %d?",
            parentGateWrong = "Inténtalo de nuevo.",
            parentTitle = "Progreso Preescolar",
            parentSubtitle = "Resumen de aprendizaje de %s",
            statSessions = "Cuentos",
            statStars = "Estrellas",
            statStage = "Evolución",
            masterySectionTitle = "Habilidades preescolares",
            languageExposureTitle = "Idiomas explorados",
            settingsSectionTitle = "Ajustes de aprendizaje",
            childNameLabel = "Nombre del niño",
            bilingualEchoLabel = "Eco bilingüe",
            bilingualEchoDesc = "Escucha las palabras en dos idiomas",
            soundEffectsLabel = "Sonidos divertidos",
            voiceNarrationLabel = "Voz narradora",
            recentJournalTitle = "Actividad reciente",
            emptyJournalTip = "Completa el primer cuento para registrar los avances.",
            resetProgressCta = "Reiniciar progreso",
            resetConfirmTitle = "¿Reiniciar progreso?",
            resetConfirmBody = "Las estrellas, la evolución y el historial volverán a cero.",
            confirmYes = "Reiniciar",
            cancel = "Cancelar",
            accuracyLabel = "Precisión",
            completedBadge = "Listo"
        )
        AppLanguage.DE -> UiCopy(
            navWorlds = "Märchen",
            navListenStories = "Hören",
            navCompanion = "Freund",
            navParents = "Eltern",
            greetingPrefix = "Hallo",
            pickAdventure = "Wähle ein magisches Märchen!",
            starsLabel = "Sterne",
            stageLabel = "Stufe",
            nextEvolutionHint = "Noch %d XP bis zur Entwicklung!",
            maxEvolutionReached = "Märchenwächter — höchste Stufe!",
            ageYearsSuffix = "Jahre",
            playStoryCta = "Märchen starten",
            chapterProgress = "Szene %d von %d",
            tapToDiscoverHint = "Tippe auf die magischen Dinge!",
            listenAgain = "Nochmal hören",
            storyCompleteTitle = "Super! Märchen geschafft!",
            storyCompleteBody = "Du hast die Magie gerettet und +%d Sterne gewonnen!",
            continuePlaying = "Nochmal spielen",
            backToMap = "Zurück zur Karte",
            evolutionBannerTitle = "MAGISCHE ENTWICKLUNG!",
            evolutionBannerSubtitle = "%s ist jetzt ein %s!",
            tryAnotherGentle = "Hihi! Probier ein anderes!",
            studioTitle = "%s Werkstatt",
            studioSubtitle = "Gestalte deinen Freund, der mit dir wächst",
            tapToTickle = "Tippe deinen Freund an!",
            tabSpecies = "Art",
            tabColors = "Farbe",
            tabHats = "Hüte",
            tabMagic = "Magie",
            lockedAtXp = "%d XP",
            companionNameLabel = "Name des Freundes",
            saveName = "Speichern",
            parentGateTitle = "Elternbereich",
            parentGatePrompt = "Kurze Elternprüfung",
            parentGateSolve = "Was ist %d + %d?",
            parentGateWrong = "Bitte nochmal versuchen.",
            parentTitle = "Vorschul-Fortschritt",
            parentSubtitle = "Lernübersicht für %s",
            statSessions = "Märchen",
            statStars = "Sterne",
            statStage = "Stufe",
            masterySectionTitle = "Kompetenzbereiche",
            languageExposureTitle = "Sprach-Entdeckung",
            settingsSectionTitle = "Lerneinstellungen",
            childNameLabel = "Name des Kindes",
            bilingualEchoLabel = "Zweisprachiges Echo",
            bilingualEchoDesc = "Spricht Wörter in zwei Sprachen",
            soundEffectsLabel = "Lustige Geräusche",
            voiceNarrationLabel = "Erzählstimme",
            recentJournalTitle = "Letzte Aktivitäten",
            emptyJournalTip = "Beendet das erste Märchen, um Fortschritte zu sehen.",
            resetProgressCta = "Fortschritt zurücksetzen",
            resetConfirmTitle = "Alles zurücksetzen?",
            resetConfirmBody = "Sterne, Entwicklung und Lernverlauf starten neu.",
            confirmYes = "Zurücksetzen",
            cancel = "Abbrechen",
            accuracyLabel = "Genauigkeit",
            completedBadge = "Fertig"
        )
        AppLanguage.IT -> UiCopy(
            navWorlds = "Storie",
            navListenStories = "Ascolta",
            navCompanion = "Amico",
            navParents = "Genitori",
            greetingPrefix = "Ciao",
            pickAdventure = "Scegli una storia magica!",
            starsLabel = "Stelle",
            stageLabel = "Livello",
            nextEvolutionHint = "Ancora %d XP per evolvere!",
            maxEvolutionReached = "Guardiano delle Storie — livello massimo!",
            ageYearsSuffix = "anni",
            playStoryCta = "Inizia storia",
            chapterProgress = "Scena %d di %d",
            tapToDiscoverHint = "Tocca gli amici magici per svegliarli!",
            listenAgain = "Ascolta ancora",
            storyCompleteTitle = "Bravo! Storia completata!",
            storyCompleteBody = "Hai riportato la magia nel mondo e vinto +%d stelle!",
            continuePlaying = "Gioca ancora",
            backToMap = "Torna ai mondi",
            evolutionBannerTitle = "EVOLUZIONE MAGICA!",
            evolutionBannerSubtitle = "%s è cresciuto ed è diventato %s!",
            tryAnotherGentle = "Ihih! Provane un altro!",
            studioTitle = "Officina di %s",
            studioSubtitle = "Personalizza il tuo amico che cresce con te",
            tapToTickle = "Tocca il tuo amico per farlo ridere!",
            tabSpecies = "Specie",
            tabColors = "Colore",
            tabHats = "Cappelli",
            tabMagic = "Magia",
            lockedAtXp = "%d XP",
            companionNameLabel = "Nome dell'amico",
            saveName = "Salva",
            parentGateTitle = "Angolo Genitori",
            parentGatePrompt = "Controllo rapido per adulti",
            parentGateSolve = "Quanto fa %d + %d?",
            parentGateWrong = "Riprova ancora una volta.",
            parentTitle = "Progressi & Scuola dell'Infanzia",
            parentSubtitle = "Riepilogo di %s",
            statSessions = "Storie",
            statStars = "Stelle",
            statStage = "Evoluzione",
            masterySectionTitle = "Competenze prescolari",
            languageExposureTitle = "Esposizione alle lingue",
            settingsSectionTitle = "Impostazioni",
            childNameLabel = "Nome del bambino",
            bilingualEchoLabel = "Eco bilingue",
            bilingualEchoDesc = "Pronuncia le parole in due lingue",
            soundEffectsLabel = "Suoni divertenti",
            voiceNarrationLabel = "Voce narrante",
            recentJournalTitle = "Attività recenti",
            emptyJournalTip = "Completa la prima storia per vedere i progressi qui.",
            resetProgressCta = "Azzera progressi",
            resetConfirmTitle = "Azzerare i progressi?",
            resetConfirmBody = "Stelle, evoluzione e cronologia torneranno all'inizio.",
            confirmYes = "Azzera",
            cancel = "Annulla",
            accuracyLabel = "Precisione",
            completedBadge = "Fatto"
        )
    }

    fun difficultyName(level: DifficultyLevel, lang: AppLanguage): String = when (level) {
        DifficultyLevel.DISCOVERY -> when (lang) {
            AppLanguage.RO -> "Descoperire"
            AppLanguage.EN -> "Discovery"
            AppLanguage.FR -> "Découverte"
            AppLanguage.ES -> "Descubrir"
            AppLanguage.DE -> "Entdecken"
            AppLanguage.IT -> "Scoperta"
        }
        DifficultyLevel.ADVENTURE -> when (lang) {
            AppLanguage.RO -> "Aventură"
            AppLanguage.EN -> "Adventure"
            AppLanguage.FR -> "Aventure"
            AppLanguage.ES -> "Aventura"
            AppLanguage.DE -> "Abenteuer"
            AppLanguage.IT -> "Avventura"
        }
        DifficultyLevel.KINDERGARTEN -> when (lang) {
            AppLanguage.RO -> "Grădiniță"
            AppLanguage.EN -> "Kindergarten"
            AppLanguage.FR -> "Maternelle"
            AppLanguage.ES -> "Preescolar"
            AppLanguage.DE -> "Vorschule"
            AppLanguage.IT -> "Asilo"
        }
    }

    fun worldName(world: StoryWorldId, lang: AppLanguage): String = when (world) {
        StoryWorldId.RAINBOW_MEADOW -> when (lang) {
            AppLanguage.RO -> "Poiana Curcubeului"
            AppLanguage.EN -> "Rainbow Meadow"
            AppLanguage.FR -> "Prairie Arc-en-Ciel"
            AppLanguage.ES -> "Pradera Arcoíris"
            AppLanguage.DE -> "Regenbogenwiese"
            AppLanguage.IT -> "Prato Arcobaleno"
        }
        StoryWorldId.CORAL_LAGOON -> when (lang) {
            AppLanguage.RO -> "Laguna de Coral"
            AppLanguage.EN -> "Coral Lagoon"
            AppLanguage.FR -> "Lagune de Corail"
            AppLanguage.ES -> "Laguna de Coral"
            AppLanguage.DE -> "Korallenlagune"
            AppLanguage.IT -> "Laguna di Corallo"
        }
        StoryWorldId.ENCHANTED_FOREST -> when (lang) {
            AppLanguage.RO -> "Pădurea Fermecată"
            AppLanguage.EN -> "Enchanted Forest"
            AppLanguage.FR -> "Forêt Enchantée"
            AppLanguage.ES -> "Bosque Encantado"
            AppLanguage.DE -> "Zauberwald"
            AppLanguage.IT -> "Bosco Incantato"
        }
        StoryWorldId.CLOUD_KINGDOM -> when (lang) {
            AppLanguage.RO -> "Regatul Norilor"
            AppLanguage.EN -> "Cloud Kingdom"
            AppLanguage.FR -> "Royaume des Nuages"
            AppLanguage.ES -> "Reino de Nubes"
            AppLanguage.DE -> "Wolkenreich"
            AppLanguage.IT -> "Regno delle Nuvole"
        }
        StoryWorldId.STAR_GALAXY -> when (lang) {
            AppLanguage.RO -> "Galaxia Steluțelor"
            AppLanguage.EN -> "Star Galaxy"
            AppLanguage.FR -> "Galaxie Étoilée"
            AppLanguage.ES -> "Galaxia Estelar"
            AppLanguage.DE -> "Sternengalaxie"
            AppLanguage.IT -> "Galassia Stellare"
        }
        StoryWorldId.DINO_VALLEY -> when (lang) {
            AppLanguage.RO -> "Valea Dinozaurilor"
            AppLanguage.EN -> "Dino Valley"
            AppLanguage.FR -> "Vallée des Dinos"
            AppLanguage.ES -> "Valle de Dinos"
            AppLanguage.DE -> "Dino-Tal"
            AppLanguage.IT -> "Valle dei Dinosauri"
        }
        StoryWorldId.MUSIC_TOWN -> when (lang) {
            AppLanguage.RO -> "Orășelul Muzical"
            AppLanguage.EN -> "Music Town"
            AppLanguage.FR -> "Ville Musicale"
            AppLanguage.ES -> "Ciudad Musical"
            AppLanguage.DE -> "Musikstadt"
            AppLanguage.IT -> "Città della Musica"
        }
        StoryWorldId.SWEET_BAKERY -> when (lang) {
            AppLanguage.RO -> "Cofetăria Magică"
            AppLanguage.EN -> "Sweet Bakery"
            AppLanguage.FR -> "Pâtisserie Magique"
            AppLanguage.ES -> "Pastelería Mágica"
            AppLanguage.DE -> "Zauberbäckerei"
            AppLanguage.IT -> "Pasticceria Magica"
        }
        StoryWorldId.SUNNY_FARM -> when (lang) {
            AppLanguage.RO -> "Ferma Veselă"
            AppLanguage.EN -> "Sunny Farm"
            AppLanguage.FR -> "Ferme Ensoleillée"
            AppLanguage.ES -> "Granja Soleada"
            AppLanguage.DE -> "Sonnen-Bauernhof"
            AppLanguage.IT -> "Fattoria Allegra"
        }
        StoryWorldId.ARCTIC_ICE -> when (lang) {
            AppLanguage.RO -> "Regatul Gheții"
            AppLanguage.EN -> "Arctic Ice"
            AppLanguage.FR -> "Royaume Polaire"
            AppLanguage.ES -> "Reino Ártico"
            AppLanguage.DE -> "Eiswelt"
            AppLanguage.IT -> "Regno Artico"
        }
    }

    fun worldTagline(world: StoryWorldId, lang: AppLanguage): String = when (world) {
        StoryWorldId.RAINBOW_MEADOW -> when (lang) {
            AppLanguage.RO -> "Culori & magie"
            AppLanguage.EN -> "Colors & mixing"
            AppLanguage.FR -> "Couleurs & magie"
            AppLanguage.ES -> "Colores y magia"
            AppLanguage.DE -> "Farben & Magie"
            AppLanguage.IT -> "Colori e magia"
        }
        StoryWorldId.CORAL_LAGOON -> when (lang) {
            AppLanguage.RO -> "Numere & forme"
            AppLanguage.EN -> "Numbers & shapes"
            AppLanguage.FR -> "Nombres & formes"
            AppLanguage.ES -> "Números y formas"
            AppLanguage.DE -> "Zahlen & Formen"
            AppLanguage.IT -> "Numeri e forme"
        }
        StoryWorldId.ENCHANTED_FOREST -> when (lang) {
            AppLanguage.RO -> "Animale & fructe"
            AppLanguage.EN -> "Animals & fruits"
            AppLanguage.FR -> "Animaux & fruits"
            AppLanguage.ES -> "Animales y frutas"
            AppLanguage.DE -> "Tiere & Früchte"
            AppLanguage.IT -> "Animali e frutta"
        }
        StoryWorldId.CLOUD_KINGDOM -> when (lang) {
            AppLanguage.RO -> "Logică & rutine"
            AppLanguage.EN -> "Logic & routines"
            AppLanguage.FR -> "Logique & routines"
            AppLanguage.ES -> "Lógica y rutinas"
            AppLanguage.DE -> "Logik & Routinen"
            AppLanguage.IT -> "Logica e routine"
        }
        StoryWorldId.STAR_GALAXY -> when (lang) {
            AppLanguage.RO -> "Planete & rachete"
            AppLanguage.EN -> "Space & counting"
            AppLanguage.FR -> "Espace & étoiles"
            AppLanguage.ES -> "Espacio y estrellas"
            AppLanguage.DE -> "Weltall & Sterne"
            AppLanguage.IT -> "Spazio e razzi"
        }
        StoryWorldId.DINO_VALLEY -> when (lang) {
            AppLanguage.RO -> "Dino & vulcani"
            AppLanguage.EN -> "Dinos & nature"
            AppLanguage.FR -> "Dinos & nature"
            AppLanguage.ES -> "Dinos y volcán"
            AppLanguage.DE -> "Dinos & Vulkane"
            AppLanguage.IT -> "Dinosauri e vulcani"
        }
        StoryWorldId.MUSIC_TOWN -> when (lang) {
            AppLanguage.RO -> "Sunete & vehicule"
            AppLanguage.EN -> "Music & vehicles"
            AppLanguage.FR -> "Musique & trains"
            AppLanguage.ES -> "Música y trenes"
            AppLanguage.DE -> "Musik & Züge"
            AppLanguage.IT -> "Musica e treni"
        }
        StoryWorldId.SWEET_BAKERY -> when (lang) {
            AppLanguage.RO -> "Dulciuri & sortare"
            AppLanguage.EN -> "Treats & sorting"
            AppLanguage.FR -> "Gâteaux & tri"
            AppLanguage.ES -> "Dulces y formas"
            AppLanguage.DE -> "Kuchen & Farben"
            AppLanguage.IT -> "Dolci e colori"
        }
        StoryWorldId.SUNNY_FARM -> when (lang) {
            AppLanguage.RO -> "Fermă & recoltă"
            AppLanguage.EN -> "Farm & harvest"
            AppLanguage.FR -> "Ferme & récolte"
            AppLanguage.ES -> "Granja y cosecha"
            AppLanguage.DE -> "Hof & Ernte"
            AppLanguage.IT -> "Fattoria e raccolto"
        }
        StoryWorldId.ARCTIC_ICE -> when (lang) {
            AppLanguage.RO -> "Zăpadă & gheață"
            AppLanguage.EN -> "Arctic & aurora"
            AppLanguage.FR -> "Neige & aurore"
            AppLanguage.ES -> "Nieve y aurora"
            AppLanguage.DE -> "Eis & Polarlicht"
            AppLanguage.IT -> "Neve e aurora"
        }
    }

    fun infiniteSagaTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Saga Infinită Magică (∞)"
        AppLanguage.EN -> "Endless Story Surprise (∞)"
        AppLanguage.FR -> "Aventure Infinie (∞)"
        AppLanguage.ES -> "Aventura Infinita (∞)"
        AppLanguage.DE -> "Endloses Märchen (∞)"
        AppLanguage.IT -> "Saga Infinita Magica (∞)"
    }

    fun infiniteSagaSubtitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Capitole noi la nesfârșit • Surpriză!"
        AppLanguage.EN -> "Endless new chapters & surprises!"
        AppLanguage.FR -> "Nouveaux chapitres à l'infini !"
        AppLanguage.ES -> "¡Capítulos nuevos sin fin!"
        AppLanguage.DE -> "Unendlich viele neue Kapitel!"
        AppLanguage.IT -> "Nuovi capitoli infiniti e sorprese!"
    }

    fun chapterLabel(chapter: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Cap. $chapter"
        AppLanguage.EN -> "Ch. $chapter"
        AppLanguage.FR -> "Ch. $chapter"
        AppLanguage.ES -> "Cap. $chapter"
        AppLanguage.DE -> "Kap. $chapter"
        AppLanguage.IT -> "Cap. $chapter"
    }

    fun nextChapterCta(nextChapter: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Capitolul $nextChapter →"
        AppLanguage.EN -> "Next: Chapter $nextChapter →"
        AppLanguage.FR -> "Chapitre $nextChapter →"
        AppLanguage.ES -> "Capítulo $nextChapter →"
        AppLanguage.DE -> "Kapitel $nextChapter →"
        AppLanguage.IT -> "Capitolo $nextChapter →"
    }

    fun listenSecretSound(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Ascultă sunetul secret!"
        AppLanguage.EN -> "Tap to hear the clue!"
        AppLanguage.FR -> "Écoute le son secret !"
        AppLanguage.ES -> "¡Escucha la pista!"
        AppLanguage.DE -> "Hör den Geheimton!"
        AppLanguage.IT -> "Ascolta il suono segreto!"
    }

    fun skillDomainName(domain: SkillDomain, lang: AppLanguage): String = when (domain) {
        SkillDomain.COLORS -> when (lang) {
            AppLanguage.RO -> "Culori & Artă"
            AppLanguage.EN -> "Colors & Art"
            AppLanguage.FR -> "Couleurs & Art"
            AppLanguage.ES -> "Colores y Arte"
            AppLanguage.DE -> "Farben & Kunst"
            AppLanguage.IT -> "Colori e Arte"
        }
        SkillDomain.NUMBERS_SHAPES -> when (lang) {
            AppLanguage.RO -> "Numere & Forme"
            AppLanguage.EN -> "Numbers & Shapes"
            AppLanguage.FR -> "Nombres & Formes"
            AppLanguage.ES -> "Números y Formas"
            AppLanguage.DE -> "Zahlen & Formen"
            AppLanguage.IT -> "Numeri e Forme"
        }
        SkillDomain.ANIMALS_NATURE -> when (lang) {
            AppLanguage.RO -> "Animale & Natură"
            AppLanguage.EN -> "Animals & Nature"
            AppLanguage.FR -> "Animaux & Nature"
            AppLanguage.ES -> "Animales y Naturaleza"
            AppLanguage.DE -> "Tiere & Natur"
            AppLanguage.IT -> "Animali e Natura"
        }
        SkillDomain.LOGIC_ROUTINES -> when (lang) {
            AppLanguage.RO -> "Logică & Rutine"
            AppLanguage.EN -> "Logic & Routines"
            AppLanguage.FR -> "Logique & Routines"
            AppLanguage.ES -> "Lógica y Rutinas"
            AppLanguage.DE -> "Logik & Routinen"
            AppLanguage.IT -> "Logica e Routine"
        }
        SkillDomain.LANGUAGES -> when (lang) {
            AppLanguage.RO -> "Limbi Străine"
            AppLanguage.EN -> "Languages"
            AppLanguage.FR -> "Langues"
            AppLanguage.ES -> "Idiomas"
            AppLanguage.DE -> "Fremdsprachen"
            AppLanguage.IT -> "Lingue Straniere"
        }
    }

    fun evolutionStageName(stage: EvolutionStage, lang: AppLanguage): String = when (stage) {
        EvolutionStage.SPROUT -> when (lang) {
            AppLanguage.RO -> "Pui Stelar"
            AppLanguage.EN -> "Star Sprout"
            AppLanguage.FR -> "Bébé Étoile"
            AppLanguage.ES -> "Brote Estelar"
            AppLanguage.DE -> "Sternenbaby"
            AppLanguage.IT -> "Cucciolo Stellare"
        }
        EvolutionStage.EXPLORER -> when (lang) {
            AppLanguage.RO -> "Mic Explorator"
            AppLanguage.EN -> "Little Explorer"
            AppLanguage.FR -> "Petit Explorateur"
            AppLanguage.ES -> "Explorador"
            AppLanguage.DE -> "Entdecker"
            AppLanguage.IT -> "Piccolo Esploratore"
        }
        EvolutionStage.COLOR_MAGE -> when (lang) {
            AppLanguage.RO -> "Magician al Culorilor"
            AppLanguage.EN -> "Color Mage"
            AppLanguage.FR -> "Mage des Couleurs"
            AppLanguage.ES -> "Mago de Colores"
            AppLanguage.DE -> "Farbenmagier"
            AppLanguage.IT -> "Mago dei Colori"
        }
        EvolutionStage.STORY_GUARDIAN -> when (lang) {
            AppLanguage.RO -> "Gardian al Poveștilor"
            AppLanguage.EN -> "Story Guardian"
            AppLanguage.FR -> "Gardien des Contes"
            AppLanguage.ES -> "Guardián Mágico"
            AppLanguage.DE -> "Märchenwächter"
            AppLanguage.IT -> "Guardiano delle Storie"
        }
    }

    fun speciesName(species: CompanionSpecies, lang: AppLanguage): String = when (species) {
        CompanionSpecies.STAR_FOX -> when (lang) {
            AppLanguage.RO -> "Vulpiță"
            AppLanguage.EN -> "Star Fox"
            AppLanguage.FR -> "Renard"
            AppLanguage.ES -> "Zorrito"
            AppLanguage.DE -> "Sternfuchs"
            AppLanguage.IT -> "Volpina"
        }
        CompanionSpecies.RAINBOW_DRAGON -> when (lang) {
            AppLanguage.RO -> "Dragonel"
            AppLanguage.EN -> "Dragon"
            AppLanguage.FR -> "Dragonnet"
            AppLanguage.ES -> "Dragón"
            AppLanguage.DE -> "Drache"
            AppLanguage.IT -> "Draghetto"
        }
        CompanionSpecies.MAGIC_OWL -> when (lang) {
            AppLanguage.RO -> "Bufniță"
            AppLanguage.EN -> "Magic Owl"
            AppLanguage.FR -> "Hibou"
            AppLanguage.ES -> "Búho"
            AppLanguage.DE -> "Eule"
            AppLanguage.IT -> "Gufetto"
        }
        CompanionSpecies.CLOUD_BEAR -> when (lang) {
            AppLanguage.RO -> "Ursuleț"
            AppLanguage.EN -> "Cloud Bear"
            AppLanguage.FR -> "Ourson"
            AppLanguage.ES -> "Osito"
            AppLanguage.DE -> "Bärchen"
            AppLanguage.IT -> "Orsetto"
        }
    }

    fun colorName(color: CompanionColor, lang: AppLanguage): String = when (color) {
        CompanionColor.SOLAR_GOLD -> when (lang) {
            AppLanguage.RO -> "Auriu"
            AppLanguage.EN -> "Solar Gold"
            AppLanguage.FR -> "Or Solaire"
            AppLanguage.ES -> "Dorado"
            AppLanguage.DE -> "Sonnengold"
            AppLanguage.IT -> "Oro Solare"
        }
        CompanionColor.CORAL_BERRY -> when (lang) {
            AppLanguage.RO -> "Zmeură"
            AppLanguage.EN -> "Berry"
            AppLanguage.FR -> "Framboise"
            AppLanguage.ES -> "Coral"
            AppLanguage.DE -> "Beere"
            AppLanguage.IT -> "Lampone"
        }
        CompanionColor.MEADOW_MINT -> when (lang) {
            AppLanguage.RO -> "Mentă"
            AppLanguage.EN -> "Mint"
            AppLanguage.FR -> "Menthe"
            AppLanguage.ES -> "Menta"
            AppLanguage.DE -> "Minze"
            AppLanguage.IT -> "Menta"
        }
        CompanionColor.SKY_CLOUD -> when (lang) {
            AppLanguage.RO -> "Cer Senin"
            AppLanguage.EN -> "Sky Blue"
            AppLanguage.FR -> "Bleu Ciel"
            AppLanguage.ES -> "Cielo"
            AppLanguage.DE -> "Himmel"
            AppLanguage.IT -> "Cielo"
        }
        CompanionColor.MAGIC_LAVENDER -> when (lang) {
            AppLanguage.RO -> "Lavandă"
            AppLanguage.EN -> "Lavender"
            AppLanguage.FR -> "Lavande"
            AppLanguage.ES -> "Lavanda"
            AppLanguage.DE -> "Lavendel"
            AppLanguage.IT -> "Lavanda"
        }
        CompanionColor.PEACH_STAR -> when (lang) {
            AppLanguage.RO -> "Piersică"
            AppLanguage.EN -> "Peach"
            AppLanguage.FR -> "Pêche"
            AppLanguage.ES -> "Melocotón"
            AppLanguage.DE -> "Pfirsich"
            AppLanguage.IT -> "Pesca"
        }
    }

    fun accessoryName(acc: CompanionAccessory, lang: AppLanguage): String = when (acc) {
        CompanionAccessory.NONE -> when (lang) {
            AppLanguage.RO -> "Fără"
            AppLanguage.EN -> "None"
            AppLanguage.FR -> "Aucun"
            AppLanguage.ES -> "Ninguno"
            AppLanguage.DE -> "Ohne"
            AppLanguage.IT -> "Nessuno"
        }
        CompanionAccessory.LEAF_CROWN -> when (lang) {
            AppLanguage.RO -> "Coroană"
            AppLanguage.EN -> "Leaf Crown"
            AppLanguage.FR -> "Couronne"
            AppLanguage.ES -> "Corona"
            AppLanguage.DE -> "Krone"
            AppLanguage.IT -> "Corona"
        }
        CompanionAccessory.FLOWER_GARLAND -> when (lang) {
            AppLanguage.RO -> "Flori"
            AppLanguage.EN -> "Flowers"
            AppLanguage.FR -> "Fleurs"
            AppLanguage.ES -> "Flores"
            AppLanguage.DE -> "Blumen"
            AppLanguage.IT -> "Fiori"
        }
        CompanionAccessory.EXPLORER_CAP -> when (lang) {
            AppLanguage.RO -> "Șapcă"
            AppLanguage.EN -> "Explorer"
            AppLanguage.FR -> "Casquette"
            AppLanguage.ES -> "Gorra"
            AppLanguage.DE -> "Kappe"
            AppLanguage.IT -> "Cappellino"
        }
        CompanionAccessory.WIZARD_HAT -> when (lang) {
            AppLanguage.RO -> "Magician"
            AppLanguage.EN -> "Wizard"
            AppLanguage.FR -> "Sorcier"
            AppLanguage.ES -> "Mago"
            AppLanguage.DE -> "Zauberhut"
            AppLanguage.IT -> "Cappello Mago"
        }
        CompanionAccessory.STAR_HALO -> when (lang) {
            AppLanguage.RO -> "Aură Stea"
            AppLanguage.EN -> "Star Halo"
            AppLanguage.FR -> "Halo Étoile"
            AppLanguage.ES -> "Halo"
            AppLanguage.DE -> "Sternkranz"
            AppLanguage.IT -> "Aureola Stella"
        }
    }

    fun auraName(aura: CompanionAura, lang: AppLanguage): String = when (aura) {
        CompanionAura.GOLDEN_SPARKLES -> when (lang) {
            AppLanguage.RO -> "Scântei"
            AppLanguage.EN -> "Sparkles"
            AppLanguage.FR -> "Étincelles"
            AppLanguage.ES -> "Chispas"
            AppLanguage.DE -> "Funken"
            AppLanguage.IT -> "Scintille"
        }
        CompanionAura.RAINBOW_BUBBLES -> when (lang) {
            AppLanguage.RO -> "Bule"
            AppLanguage.EN -> "Bubbles"
            AppLanguage.FR -> "Bulles"
            AppLanguage.ES -> "Burbujas"
            AppLanguage.DE -> "Blasen"
            AppLanguage.IT -> "Bolle"
        }
        CompanionAura.FOREST_FIREFLIES -> when (lang) {
            AppLanguage.RO -> "Licurici"
            AppLanguage.EN -> "Fireflies"
            AppLanguage.FR -> "Lucioles"
            AppLanguage.ES -> "Luciérnagas"
            AppLanguage.DE -> "Glühwürmchen"
            AppLanguage.IT -> "Lucciole"
        }
        CompanionAura.HEART_PETALS -> when (lang) {
            AppLanguage.RO -> "Inimioare"
            AppLanguage.EN -> "Hearts"
            AppLanguage.FR -> "Cœurs"
            AppLanguage.ES -> "Corazones"
            AppLanguage.DE -> "Herzen"
            AppLanguage.IT -> "Cuoricini"
        }
        CompanionAura.STARLIGHT_RINGS -> when (lang) {
            AppLanguage.RO -> "Curcubeu"
            AppLanguage.EN -> "Rainbow"
            AppLanguage.FR -> "Arc-en-ciel"
            AppLanguage.ES -> "Arcoíris"
            AppLanguage.DE -> "Regenbogen"
            AppLanguage.IT -> "Arcobaleno"
        }
    }

    fun navAlbum(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Album"
        AppLanguage.EN -> "Stickers"
        AppLanguage.FR -> "Album"
        AppLanguage.ES -> "Álbum"
        AppLanguage.DE -> "Album"
        AppLanguage.IT -> "Album"
    }

    fun stickerAlbumTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Scena Ta de Abțibilduri"
        AppLanguage.EN -> "Magic Sticker Diorama"
        AppLanguage.FR -> "Mon Théâtre d'Autocollants"
        AppLanguage.ES -> "Escena de Pegatinas"
        AppLanguage.DE -> "Magische Sticker-Bühne"
        AppLanguage.IT -> "La Tua Scena di Adesivi"
    }

    fun stickerDioramaHint(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Atinge un abțibild de jos, trage-l pe scenă sau atinge-l să vorbească!"
        AppLanguage.EN -> "Tap a sticker below to place it, drag to move, or tap on stage!"
        AppLanguage.FR -> "Touche un autocollant pour le poser et déplace-le sur la scène !"
        AppLanguage.ES -> "¡Toca una pegatina, muévela en la escena y tócala para oírla!"
        AppLanguage.DE -> "Tippe einen Sticker an, schiebe ihn und hör seinen Klang!"
        AppLanguage.IT -> "Tocca un adesivo qui sotto, spostalo sulla scena e toccalo per ascoltarlo!"
    }

    fun clearSceneLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Curăță"
        AppLanguage.EN -> "Clear"
        AppLanguage.FR -> "Vider"
        AppLanguage.ES -> "Limpiar"
        AppLanguage.DE -> "Leeren"
        AppLanguage.IT -> "Pulisci"
    }

    fun stickersCollectedLabel(unlocked: Int, total: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "$unlocked / $total abțibilduri colecționate"
        AppLanguage.EN -> "$unlocked / $total stickers collected"
        AppLanguage.FR -> "$unlocked / $total autocollants"
        AppLanguage.ES -> "$unlocked / $total pegatinas"
        AppLanguage.DE -> "$unlocked / $total Sticker gesammelt"
        AppLanguage.IT -> "$unlocked / $total adesivi raccolti"
    }

    fun giftBoxTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Cufărul Surpriză"
        AppLanguage.EN -> "Magic Gift Chest"
        AppLanguage.FR -> "Coffre Surprise"
        AppLanguage.ES -> "Cofre Sorpresa"
        AppLanguage.DE -> "Zauberkiste"
        AppLanguage.IT -> "Forziere Sorpresa"
    }

    fun giftBoxReadySub(tapsLeft: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Atinge de $tapsLeft ori să-l deschizi!"
        AppLanguage.EN -> "Tap $tapsLeft times to pop it open!"
        AppLanguage.FR -> "Touche $tapsLeft fois pour l'ouvrir !"
        AppLanguage.ES -> "¡Toca $tapsLeft veces para abrirlo!"
        AppLanguage.DE -> "Tippe noch $tapsLeft-mal zum Öffnen!"
        AppLanguage.IT -> "Tocca ancora $tapsLeft volte per aprirlo!"
    }

    fun giftBoxLockedSub(storiesLeft: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Încă $storiesLeft povești până la următorul cadou"
        AppLanguage.EN -> "$storiesLeft more stories until the next gift"
        AppLanguage.FR -> "Encore $storiesLeft histoires pour le cadeau"
        AppLanguage.ES -> "Faltan $storiesLeft cuentos para otro cofre"
        AppLanguage.DE -> "Noch $storiesLeft Märchen bis zum Geschenk"
        AppLanguage.IT -> "Ancora $storiesLeft storie per il prossimo regalo"
    }

    fun giftRewardTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Surpriză Magică!"
        AppLanguage.EN -> "Magical Surprise!"
        AppLanguage.FR -> "Surprise Magique !"
        AppLanguage.ES -> "¡Sorpresa Mágica!"
        AppLanguage.DE -> "Magische Überraschung!"
        AppLanguage.IT -> "Sorpresa Magica!"
    }

    fun giftRewardBody(stars: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Ai primit +$stars stele aurii!"
        AppLanguage.EN -> "You found +$stars golden stars!"
        AppLanguage.FR -> "Tu as trouvé +$stars étoiles !"
        AppLanguage.ES -> "¡Encontraste +$stars estrellas!"
        AppLanguage.DE -> "Du hast +$stars Sterne gefunden!"
        AppLanguage.IT -> "Hai trovato +$stars stelle d'oro!"
    }

    fun newStickerUnlocked(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Abțibild nou deblocat:"
        AppLanguage.EN -> "New sticker unlocked:"
        AppLanguage.FR -> "Nouvel autocollant :"
        AppLanguage.ES -> "Nueva pegatina:"
        AppLanguage.DE -> "Neuer Sticker:"
        AppLanguage.IT -> "Nuovo adesivo sbloccato:"
    }

    fun musicLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Muzică ambientală"
        AppLanguage.EN -> "Gentle Music Box"
        AppLanguage.FR -> "Boîte à musique"
        AppLanguage.ES -> "Música suave"
        AppLanguage.DE -> "Spieluhr-Musik"
        AppLanguage.IT -> "Musica dolce"
    }

    fun worldBuddiesTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Personajele Lumilor"
        AppLanguage.EN -> "World Buddies"
        AppLanguage.FR -> "Amis des Mondes"
        AppLanguage.ES -> "Amigos de Mundos"
        AppLanguage.DE -> "Welten-Freunde"
        AppLanguage.IT -> "Amici dei Mondi"
    }

    fun tapRevealProgress(current: Int, total: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Atingeri magice: $current / $total"
        AppLanguage.EN -> "Magic taps: $current / $total"
        AppLanguage.FR -> "Touches magiques : $current / $total"
        AppLanguage.ES -> "Toques mágicos: $current / $total"
        AppLanguage.DE -> "Zauber-Tipps: $current / $total"
        AppLanguage.IT -> "Tocchi magici: $current / $total"
    }

    fun feedBuddyCounter(current: Int, total: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Gustări oferite: $current / $total"
        AppLanguage.EN -> "Treats fed: $current / $total"
        AppLanguage.FR -> "Goûters donnés : $current / $total"
        AppLanguage.ES -> "Premios dados: $current / $total"
        AppLanguage.DE -> "Leckerlis: $current / $total"
        AppLanguage.IT -> "Spuntini dati: $current / $total"
    }

    fun floatingCatchCounter(current: Int, total: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Prinse: $current / $total"
        AppLanguage.EN -> "Caught: $current / $total"
        AppLanguage.FR -> "Attrapés : $current / $total"
        AppLanguage.ES -> "Atrapados: $current / $total"
        AppLanguage.DE -> "Gefangen: $current / $total"
        AppLanguage.IT -> "Presi: $current / $total"
    }

    fun melodyWatchListen(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Ascultă melodia..."
        AppLanguage.EN -> "Listen closely..."
        AppLanguage.FR -> "Écoute bien..."
        AppLanguage.ES -> "Escucha atento..."
        AppLanguage.DE -> "Hör gut zu..."
        AppLanguage.IT -> "Ascolta bene..."
    }

    fun melodyYourTurn(step: Int, total: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Rândul tău! Nota ${step + 1} / $total"
        AppLanguage.EN -> "Your turn! Note ${step + 1} / $total"
        AppLanguage.FR -> "À toi ! Note ${step + 1} / $total"
        AppLanguage.ES -> "¡Tu turno! Nota ${step + 1} / $total"
        AppLanguage.DE -> "Du bist dran! Ton ${step + 1} / $total"
        AppLanguage.IT -> "Tocca a te! Nota ${step + 1} / $total"
    }

    fun melodyReplayLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Repetă melodia"
        AppLanguage.EN -> "Replay Melody"
        AppLanguage.FR -> "Réécouter"
        AppLanguage.ES -> "Repetir"
        AppLanguage.DE -> "Nochmal hören"
        AppLanguage.IT -> "Ripeti melodia"
    }

    fun sequenceStepCounter(current: Int, total: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Ordine: $current / $total"
        AppLanguage.EN -> "Order: $current / $total"
        AppLanguage.FR -> "Ordre : $current / $total"
        AppLanguage.ES -> "Orden: $current / $total"
        AppLanguage.DE -> "Reihenfolge: $current / $total"
        AppLanguage.IT -> "Ordine: $current / $total"
    }

    fun peekABooProgress(found: Int, total: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Cucubau! Găsiți: $found / $total"
        AppLanguage.EN -> "Peek-a-boo! Found: $found / $total"
        AppLanguage.FR -> "Coucou ! Trouvés : $found / $total"
        AppLanguage.ES -> "¡Cucú! Encontrados: $found / $total"
        AppLanguage.DE -> "Kuckuck! Gefunden: $found / $total"
        AppLanguage.IT -> "Bubù-settete! Trovati: $found / $total"
    }

    fun peekTapToOpen(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Cucubau! Apasă!"
        AppLanguage.EN -> "Peek-a-boo!"
        AppLanguage.FR -> "Coucou !"
        AppLanguage.ES -> "¡Cucú!"
        AppLanguage.DE -> "Kuckuck!"
        AppLanguage.IT -> "Bubù!"
    }

    fun potionMixCounter(added: Int, total: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Amestec magic: $added / $total"
        AppLanguage.EN -> "Magic mix: $added / $total"
        AppLanguage.FR -> "Mélange magique : $added / $total"
        AppLanguage.ES -> "Mezcla mágica: $added / $total"
        AppLanguage.DE -> "Zaubermix: $added / $total"
        AppLanguage.IT -> "Mix magico: $added / $total"
    }

    fun potionReadyLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Cazanul Magic"
        AppLanguage.EN -> "Magic Cauldron"
        AppLanguage.FR -> "Chaudron Magique"
        AppLanguage.ES -> "Caldero Mágico"
        AppLanguage.DE -> "Zauberkessel"
        AppLanguage.IT -> "Calderone Magico"
    }

    fun musicalJamCounter(current: Int, total: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Veselie muzicală: $current / $total"
        AppLanguage.EN -> "Music joy: $current / $total"
        AppLanguage.FR -> "Joie musicale : $current / $total"
        AppLanguage.ES -> "Alegría musical: $current / $total"
        AppLanguage.DE -> "Musikspaß: $current / $total"
        AppLanguage.IT -> "Allegria musicale: $current / $total"
    }

    fun memoryMatchProgress(matchedPairs: Int, totalPairs: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Perechi găsite: $matchedPairs / $totalPairs"
        AppLanguage.EN -> "Pairs matched: $matchedPairs / $totalPairs"
        AppLanguage.FR -> "Paires trouvées : $matchedPairs / $totalPairs"
        AppLanguage.ES -> "Parejas encontradas: $matchedPairs / $totalPairs"
        AppLanguage.DE -> "Paare gefunden: $matchedPairs / $totalPairs"
        AppLanguage.IT -> "Coppie trovate: $matchedPairs / $totalPairs"
    }

    fun stackBuildProgress(stacked: Int, total: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Piese așezate: $stacked / $total"
        AppLanguage.EN -> "Pieces stacked: $stacked / $total"
        AppLanguage.FR -> "Pièces empilées : $stacked / $total"
        AppLanguage.ES -> "Piezas apiladas: $stacked / $total"
        AppLanguage.DE -> "Teile gestapelt: $stacked / $total"
        AppLanguage.IT -> "Pezzi impilati: $stacked / $total"
    }

    fun tracePathProgress(done: Int, total: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Drum magic: $done / $total"
        AppLanguage.EN -> "Magic path: $done / $total"
        AppLanguage.FR -> "Chemin magique : $done / $total"
        AppLanguage.ES -> "Camino mágico: $done / $total"
        AppLanguage.DE -> "Zauberpfad: $done / $total"
        AppLanguage.IT -> "Sentiero magico: $done / $total"
    }

    fun spotAndPopProgress(popped: Int, total: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Găsite: $popped / $total"
        AppLanguage.EN -> "Popped: $popped / $total"
        AppLanguage.FR -> "Trouvés : $popped / $total"
        AppLanguage.ES -> "Encontrados: $popped / $total"
        AppLanguage.DE -> "Gefunden: $popped / $total"
        AppLanguage.IT -> "Presi: $popped / $total"
    }

    fun spotAndPopAvoidLabel(decoyName: String, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Ferește-te de: $decoyName"
        AppLanguage.EN -> "Watch out for: $decoyName"
        AppLanguage.FR -> "Évite : $decoyName"
        AppLanguage.ES -> "Evita: $decoyName"
        AppLanguage.DE -> "Achtung: $decoyName"
        AppLanguage.IT -> "Attento a: $decoyName"
    }

    fun brushRevealProgress(cleared: Int, total: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Curățat: $cleared / $total"
        AppLanguage.EN -> "Uncovered: $cleared / $total"
        AppLanguage.FR -> "Découvert : $cleared / $total"
        AppLanguage.ES -> "Descubierto: $cleared / $total"
        AppLanguage.DE -> "Aufgedeckt: $cleared / $total"
        AppLanguage.IT -> "Scoperto: $cleared / $total"
    }

    fun shadowMatchTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Umbra misterioasă:"
        AppLanguage.EN -> "Mystery shadow:"
        AppLanguage.FR -> "Ombre mystère :"
        AppLanguage.ES -> "Sombra misteriosa:"
        AppLanguage.DE -> "Geheimer Schatten:"
        AppLanguage.IT -> "Ombra misteriosa:"
    }

    fun shadowRevealedLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Găsit!"
        AppLanguage.EN -> "Found!"
        AppLanguage.FR -> "Trouvé !"
        AppLanguage.ES -> "¡Encontrado!"
        AppLanguage.DE -> "Gefunden!"
        AppLanguage.IT -> "Trovato!"
    }

    fun colorPaintProgress(painted: Int, total: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Pictat: $painted / $total"
        AppLanguage.EN -> "Painted: $painted / $total"
        AppLanguage.FR -> "Colorié : $painted / $total"
        AppLanguage.ES -> "Pintado: $painted / $total"
        AppLanguage.DE -> "Gemalt: $painted / $total"
        AppLanguage.IT -> "Colorato: $painted / $total"
    }

    fun tapPaintBucketHint(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Alege culorile de jos pentru a picta!"
        AppLanguage.EN -> "Tap paint buckets below to color!"
        AppLanguage.FR -> "Touche les couleurs ci-dessous !"
        AppLanguage.ES -> "¡Toca los colores de abajo!"
        AppLanguage.DE -> "Tippe die Farben unten an!"
        AppLanguage.IT -> "Tocca i colori qui sotto!"
    }

    fun sortBasketsProgress(sorted: Int, total: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Sortate: $sorted / $total"
        AppLanguage.EN -> "Sorted: $sorted / $total"
        AppLanguage.FR -> "Triés : $sorted / $total"
        AppLanguage.ES -> "Ordenados: $sorted / $total"
        AppLanguage.DE -> "Sortiert: $sorted / $total"
        AppLanguage.IT -> "Ordinati: $sorted / $total"
    }

    fun holdToGrowProgress(steps: Int, total: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Energie: $steps / $total"
        AppLanguage.EN -> "Energy: $steps / $total"
        AppLanguage.FR -> "Énergie : $steps / $total"
        AppLanguage.ES -> "Energía: $steps / $total"
        AppLanguage.DE -> "Energie: $steps / $total"
        AppLanguage.IT -> "Energia: $steps / $total"
    }

    fun holdOrTapButton(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Ține apăsat sau atinge!"
        AppLanguage.EN -> "Hold or tap!"
        AppLanguage.FR -> "Maintiens ou touche !"
        AppLanguage.ES -> "¡Mantén o toca!"
        AppLanguage.DE -> "Halten oder tippen!"
        AppLanguage.IT -> "Tieni premuto o tocca!"
    }

    fun worldStoryTeaser(world: StoryWorldId, lang: AppLanguage): String = when (world) {
        StoryWorldId.RAINBOW_MEADOW -> when (lang) {
            AppLanguage.RO -> "Pipo pictează curcubeul cu fluturi și flori vii."
            AppLanguage.EN -> "Pipo paints the meadow with bright blooms & butterflies."
            AppLanguage.FR -> "Pipo peint la prairie de fleurs et papillons."
            AppLanguage.ES -> "Pipo pinta la pradera con flores y mariposas."
            AppLanguage.DE -> "Pipo malt die Wiese mit bunten Blumen."
            AppLanguage.IT -> "Pipo dipinge il prato con fiori e farfalle."
        }
        StoryWorldId.CORAL_LAGOON -> when (lang) {
            AppLanguage.RO -> "Otto explorează reciful cu bule, scoici și forme."
            AppLanguage.EN -> "Otto explores sunny reefs filled with bubbles & shapes."
            AppLanguage.FR -> "Otto explore le récif aux bulles et formes."
            AppLanguage.ES -> "Otto explora arrecifes llenos de burbujas."
            AppLanguage.DE -> "Otto erkundet bunte Riffe voller Blasen."
            AppLanguage.IT -> "Otto esplora la barriera tra bolle e forme."
        }
        StoryWorldId.ENCHANTED_FOREST -> when (lang) {
            AppLanguage.RO -> "Bruno își vizitează prietenii blănoși printre copaci."
            AppLanguage.EN -> "Bruno visits woodland friends beneath tall oaks."
            AppLanguage.FR -> "Bruno rend visite aux amis de la forêt."
            AppLanguage.ES -> "Bruno visita a sus amigos del bosque encantado."
            AppLanguage.DE -> "Bruno besucht seine Tierfreunde im Zauberwald."
            AppLanguage.IT -> "Bruno visita gli amici tra le querce del bosco."
        }
        StoryWorldId.CLOUD_KINGDOM -> when (lang) {
            AppLanguage.RO -> "Noriko plutește printre nori pufoși, zmee și vise."
            AppLanguage.EN -> "Noriko drifts across fluffy clouds, kites & gentle routines."
            AppLanguage.FR -> "Noriko flotte entre nuages doux et cerfs-volants."
            AppLanguage.ES -> "Noriko flota entre nubes suaves y cometas."
            AppLanguage.DE -> "Noriko schwebt durch weiche Wolken und Drachen."
            AppLanguage.IT -> "Noriko vola tra nuvole soffici e aquiloni."
        }
        StoryWorldId.STAR_GALAXY -> when (lang) {
            AppLanguage.RO -> "Nova zboară cu racheta printre comete și planete."
            AppLanguage.EN -> "Nova blasts off past comets, stars & Saturn's rings."
            AppLanguage.FR -> "Nova décolle vers les comètes et les planètes."
            AppLanguage.ES -> "Nova despega entre cometas y planetas."
            AppLanguage.DE -> "Nova fliegt mit der Rakete durch die Sterne."
            AppLanguage.IT -> "Nova decolla tra comete e pianeti brillanti."
        }
        StoryWorldId.DINO_VALLEY -> when (lang) {
            AppLanguage.RO -> "Rex descoperă ouă de dinozaur și palmieri uriași."
            AppLanguage.EN -> "Rex discovers hatching eggs & friendly jungle valleys."
            AppLanguage.FR -> "Rex découvre des œufs et de grands palmiers."
            AppLanguage.ES -> "Rex descubre huevos y valles prehistóricos."
            AppLanguage.DE -> "Rex entdeckt Dino-Eier und grüne Palmen."
            AppLanguage.IT -> "Rex scopre uova di dino e palme giganti."
        }
        StoryWorldId.MUSIC_TOWN -> when (lang) {
            AppLanguage.RO -> "Maestro dirijează trenuri cântătoare și orchestre."
            AppLanguage.EN -> "Maestro conducts singing trains & joyful street bands."
            AppLanguage.FR -> "Maestro dirige trains chantants et orchestres."
            AppLanguage.ES -> "Maestro dirige trenes musicales y bandas."
            AppLanguage.DE -> "Maestro dirigiert Klangzüge und Orchester."
            AppLanguage.IT -> "Maestro dirige trenini musicali e bande."
        }
        StoryWorldId.SWEET_BAKERY -> when (lang) {
            AppLanguage.RO -> "Pippin coace brioșe calde, covrigi și tarte cu fructe."
            AppLanguage.EN -> "Pippin bakes warm cupcakes, waffles & sweet fruit tarts."
            AppLanguage.FR -> "Pippin prépare cupcakes, gaufres et tartes."
            AppLanguage.ES -> "Pippin hornea magdalenas, gofres y tartas."
            AppLanguage.DE -> "Pippin backt süße Cupcakes und Waffeln."
            AppLanguage.IT -> "Pippin sforna cupcake caldi e crostate."
        }
        StoryWorldId.SUNNY_FARM -> when (lang) {
            AppLanguage.RO -> "Bella pornește tractorul printre hambar, puișori și morcovi."
            AppLanguage.EN -> "Bella drives the green tractor past barns, chicks & fresh carrots."
            AppLanguage.FR -> "Bella conduit le tracteur près de la grange et des poussins."
            AppLanguage.ES -> "Bella conduce el tractor entre graneros, pollitos y zanahorias."
            AppLanguage.DE -> "Bella fährt den Traktor vorbei an Scheunen, Küken und Möhren."
            AppLanguage.IT -> "Bella guida il trattore tra fienili, pulcini e carote fresche."
        }
        StoryWorldId.ARCTIC_ICE -> when (lang) {
            AppLanguage.RO -> "Pip alunecă cu sania sub aurora boreală lângă igloo-ul de gheață."
            AppLanguage.EN -> "Pip glides on snow sleds beneath glowing aurora lights and igloos."
            AppLanguage.FR -> "Pip glisse en traîneau sous les aurores boréales et les igloos."
            AppLanguage.ES -> "Pip se desliza en trineo bajo la aurora polar junto al iglú."
            AppLanguage.DE -> "Pip rodelt unter Polarlichtern an funkelnden Iglus vorbei."
            AppLanguage.IT -> "Pip scivola sulla slitta sotto l'aurora boreale vicino all'igloo."
        }
    }

    fun listenStoriesTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Povești Audio de Ascultat"
        AppLanguage.EN -> "Audio Storytime Library"
        AppLanguage.FR -> "Bibliothèque d'Histoires Audio"
        AppLanguage.ES -> "Biblioteca de Audiocuentos"
        AppLanguage.DE -> "Hörgeschichten-Bibliothek"
        AppLanguage.IT -> "Storie da Ascoltare"
    }

    fun listenStoriesSubtitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Alege o poveste ilustrată și ascult-o oricând dorești!"
        AppLanguage.EN -> "Pick an illustrated tale and listen anytime!"
        AppLanguage.FR -> "Choisis un conte illustré à écouter quand tu veux !"
        AppLanguage.ES -> "¡Elige un cuento ilustrado para escuchar cuando quieras!"
        AppLanguage.DE -> "Wähle eine Vorlesegeschichte für jederzeit!"
        AppLanguage.IT -> "Scegli una fiaba illustrata da ascoltare quando vuoi!"
    }

    fun playStoryButton(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Ascultă povestea"
        AppLanguage.EN -> "Play Story"
        AppLanguage.FR -> "Écouter"
        AppLanguage.ES -> "Escuchar"
        AppLanguage.DE -> "Anhören"
        AppLanguage.IT -> "Ascolta"
    }

    fun pauseStoryButton(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Pauză"
        AppLanguage.EN -> "Pause"
        AppLanguage.FR -> "Pause"
        AppLanguage.ES -> "Pausa"
        AppLanguage.DE -> "Pause"
        AppLanguage.IT -> "Pausa"
    }

    fun previousPageLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Înapoi"
        AppLanguage.EN -> "Prev"
        AppLanguage.FR -> "Précédent"
        AppLanguage.ES -> "Anterior"
        AppLanguage.DE -> "Zurück"
        AppLanguage.IT -> "Indietro"
    }

    fun nextPageLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Înainte"
        AppLanguage.EN -> "Next"
        AppLanguage.FR -> "Suivant"
        AppLanguage.ES -> "Siguiente"
        AppLanguage.DE -> "Weiter"
        AppLanguage.IT -> "Avanti"
    }

    fun pageProgressLabel(current: Int, total: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Pagina $current din $total"
        AppLanguage.EN -> "Page $current of $total"
        AppLanguage.FR -> "Page $current sur $total"
        AppLanguage.ES -> "Página $current de $total"
        AppLanguage.DE -> "Seite $current von $total"
        AppLanguage.IT -> "Pagina $current di $total"
    }

    fun autoReadLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Citire automată"
        AppLanguage.EN -> "Auto-read pages"
        AppLanguage.FR -> "Lecture auto"
        AppLanguage.ES -> "Lectura auto"
        AppLanguage.DE -> "Auto-Weiterlesen"
        AppLanguage.IT -> "Lettura auto"
    }

    fun storyDurationBadge(minutes: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "$minutes min"
        AppLanguage.EN -> "$minutes min"
        AppLanguage.FR -> "$minutes min"
        AppLanguage.ES -> "$minutes min"
        AppLanguage.DE -> "$minutes Min."
        AppLanguage.IT -> "$minutes min"
    }

    fun storyFinishedAudioBanner(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Sfârșit de poveste! Somn ușor sau ascultă din nou!"
        AppLanguage.EN -> "The end! Listen again or pick another tale!"
        AppLanguage.FR -> "Fin de l'histoire ! Réécoute ou choisis un autre conte !"
        AppLanguage.ES -> "¡Colorín colorado! ¡Escucha otra historia!"
        AppLanguage.DE -> "Ende der Geschichte! Hör nochmal zu!"
        AppLanguage.IT -> "Fine della storia! Riascolta o scegline un'altra!"
    }

    fun stackTierBase(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Bază (Jos)"
        AppLanguage.EN -> "Base (Bottom)"
        AppLanguage.FR -> "Base (Bas)"
        AppLanguage.ES -> "Base (Abajo)"
        AppLanguage.DE -> "Basis (Unten)"
        AppLanguage.IT -> "Base (Sotto)"
    }

    fun stackTierMiddle(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Mijloc"
        AppLanguage.EN -> "Middle"
        AppLanguage.FR -> "Milieu"
        AppLanguage.ES -> "Centro"
        AppLanguage.DE -> "Mitte"
        AppLanguage.IT -> "Centro"
    }

    fun stackTierTop(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Vârf (Sus)"
        AppLanguage.EN -> "Top (Crown)"
        AppLanguage.FR -> "Sommet (Haut)"
        AppLanguage.ES -> "Cima (Arriba)"
        AppLanguage.DE -> "Spitze (Oben)"
        AppLanguage.IT -> "Cima (Sopra)"
    }

    fun patternPromptHint(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Ce urmează în șir?"
        AppLanguage.EN -> "What comes next?"
        AppLanguage.FR -> "Qu'est-ce qui suit ?"
        AppLanguage.ES -> "¿Qué sigue después?"
        AppLanguage.DE -> "Was kommt danach?"
        AppLanguage.IT -> "Cosa viene dopo?"
    }

    fun pairConnectProgress(matched: Int, total: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Perechi unite: $matched / $total"
        AppLanguage.EN -> "Pairs matched: $matched / $total"
        AppLanguage.FR -> "Paires reliées : $matched / $total"
        AppLanguage.ES -> "Parejas unidas: $matched / $total"
        AppLanguage.DE -> "Paare verbunden: $matched / $total"
        AppLanguage.IT -> "Coppie unite: $matched / $total"
    }

    fun pairSelectLeftHint(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Alege din stânga, apoi perechea din dreapta!"
        AppLanguage.EN -> "Tap left card, then its matching partner on the right!"
        AppLanguage.FR -> "Touche à gauche puis son partenaire à droite !"
        AppLanguage.ES -> "¡Toca a la izquierda y luego su pareja a la derecha!"
        AppLanguage.DE -> "Tippe links, dann das passende Bild rechts!"
        AppLanguage.IT -> "Tocca a sinistra e poi la coppia a destra!"
    }

    fun balanceScaleTarget(target: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Țintă balanță: $target"
        AppLanguage.EN -> "Target weight: $target"
        AppLanguage.FR -> "Objectif : $target"
        AppLanguage.ES -> "Meta: $target"
        AppLanguage.DE -> "Zielgewicht: $target"
        AppLanguage.IT -> "Obiettivo: $target"
    }

    fun balanceScaleCurrent(current: Int, target: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Acum: $current / $target"
        AppLanguage.EN -> "Now: $current / $target"
        AppLanguage.FR -> "Actuel : $current / $target"
        AppLanguage.ES -> "Ahora: $current / $target"
        AppLanguage.DE -> "Jetzt: $current / $target"
        AppLanguage.IT -> "Ora: $current / $target"
    }

    fun balanceScaleReset(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Golește talerul"
        AppLanguage.EN -> "Clear tray"
        AppLanguage.FR -> "Vider"
        AppLanguage.ES -> "Vaciar"
        AppLanguage.DE -> "Leeren"
        AppLanguage.IT -> "Svuota"
    }

    fun balanceScaleTooHeavy(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Prea greu! Golește și încearcă altă combinație!"
        AppLanguage.EN -> "Too heavy! Clear tray and try another mix!"
        AppLanguage.FR -> "Trop lourd ! Vide et réessaie !"
        AppLanguage.ES -> "¡Demasiado peso! ¡Vacía e intenta otra mezcla!"
        AppLanguage.DE -> "Zu schwer! Leeren und neu probieren!"
        AppLanguage.IT -> "Troppo pesante! Svuota e riprova!"
    }

    fun mazeStepHint(lang: AppLanguage): String = when (lang) {
        AppLanguage.RO -> "Atinge o căsuță alăturată liberă spre țintă!"
        AppLanguage.EN -> "Tap a neighboring open square to reach the goal!"
        AppLanguage.FR -> "Touche une case voisine libre vers l'arrivée !"
        AppLanguage.ES -> "¡Toca una casilla vecina libre hacia la meta!"
        AppLanguage.DE -> "Tippe ein freies Nachbarfeld bis zum Ziel!"
        AppLanguage.IT -> "Tocca una casella vicina libera fino al traguardo!"
    }
}




