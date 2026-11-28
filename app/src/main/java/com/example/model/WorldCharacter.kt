package com.example.model

import androidx.compose.ui.graphics.Color
import com.example.content.lt
import com.example.ui.theme.BerryCoral
import com.example.ui.theme.LearnBlue
import com.example.ui.theme.LearnGreen
import com.example.ui.theme.LearnOrange
import com.example.ui.theme.LearnPink
import com.example.ui.theme.LearnPurple
import com.example.ui.theme.LearnTeal

data class WorldResident(
    val worldId: StoryWorldId,
    val name: LocalizedText,
    val role: LocalizedText,
    val greeting: LocalizedText,
    val cheering: LocalizedText,
    val accentColor: Color,
    val signatureCue: SoundCue
)

object WorldResidents {
    val all: Map<StoryWorldId, WorldResident> = mapOf(
        StoryWorldId.RAINBOW_MEADOW to WorldResident(
            worldId = StoryWorldId.RAINBOW_MEADOW,
            name = lt("Zâna Iris", "Fairy Iris", "Fée Iris", "Hada Iris", "Fee Iris", "Fata Iris"),
            role = lt("Pictorița Curcubeului", "Rainbow Painter", "Peintre Arc-en-Ciel", "Pintora Arcoíris", "Regenbogenmalerin", "Pittrice Arcobaleno"),
            greeting = lt(
                "Bună! Sunt Zâna Iris! Hai să pictăm curcubeul!",
                "Hi! I'm Fairy Iris! Let's paint the rainbow!",
                "Coucou ! Je suis Iris ! Peignons l'arc-en-ciel !",
                "¡Hola! ¡Soy Iris! ¡Pintemos el arcoíris!",
                "Hallo! Ich bin Fee Iris! Malen wir den Regenbogen!",
                "Ciao! Sono Fata Iris! Dipingiamo l'arcobaleno!"
            ),
            cheering = lt(
                "Culorile strălucesc magic!",
                "The colors shine like magic!",
                "Les couleurs brillent !",
                "¡Los colores brillan!",
                "Die Farben leuchten magisch!",
                "I colori brillano magici!"
            ),
            accentColor = BerryCoral,
            signatureCue = SoundCue.CHIME
        ),
        StoryWorldId.CORAL_LAGOON to WorldResident(
            worldId = StoryWorldId.CORAL_LAGOON,
            name = lt("Căpitanul Otto", "Captain Otto", "Capitaine Otto", "Capitán Otto", "Kapitän Otto", "Capitan Otto"),
            role = lt("Exploratorul Mărilor", "Ocean Explorer", "Explorateur Marin", "Explorador Marino", "Meeresforscher", "Esploratore Marino"),
            greeting = lt(
                "Ahoy! Sunt Căpitanul Otto! Numărăm comorile?",
                "Ahoy! I'm Captain Otto! Ready to count treasures?",
                "Ohé ! Capitaine Otto ! Comptons les trésors !",
                "¡Ahoy! ¡Soy el Capitán Otto! ¿Contamos tesoros?",
                "Ahoi! Kapitän Otto! Zählen wir Schätze?",
                "Ahoy! Sono Capitan Otto! Contiamo i tesori?"
            ),
            cheering = lt(
                "Bloop-bloop! Ești un marinar isteț!",
                "Bloop-bloop! What a smart sailor!",
                "Plouf ! Quel marin malin !",
                "¡Bloop! ¡Qué marinero tan listo!",
                "Blubb! Was für ein schlauer Seemann!",
                "Bloop! Che marinaio furbo!"
            ),
            accentColor = LearnBlue,
            signatureCue = SoundCue.POP
        ),
        StoryWorldId.ENCHANTED_FOREST to WorldResident(
            worldId = StoryWorldId.ENCHANTED_FOREST,
            name = lt("Ariciul Pufi", "Bramble", "Hérisson Pufi", "Erizo Púas", "Igel Pufi", "Riccio Pufi"),
            role = lt("Paznicul Pădurii", "Forest Ranger", "Garde Forestier", "Guarda del Bosque", "Waldhüter", "Guardiano del Bosco"),
            greeting = lt(
                "Salutare! Sunt Ariciul Pufi! Să ascultăm animalele!",
                "Hello! I'm Bramble! Let's meet our forest friends!",
                "Coucou ! Je suis Pufi ! Écoutons les animaux !",
                "¡Hola! ¡Soy Púas! ¡Escuchemos a los animales!",
                "Hallo! Ich bin Igel Pufi! Hör den Tieren zu!",
                "Ciao! Sono Riccio Pufi! Ascoltiamo gli animali!"
            ),
            cheering = lt(
                "Toată pădurea te aplaudă!",
                "The whole forest cheers for you!",
                "Toute la forêt t'applaudit !",
                "¡Todo el bosque te aplaude!",
                "Der ganze Wald jubelt dir zu!",
                "Tutto il bosco ti applaude!"
            ),
            accentColor = LearnGreen,
            signatureCue = SoundCue.ANIMAL_OWL
        ),
        StoryWorldId.CLOUD_KINGDOM to WorldResident(
            worldId = StoryWorldId.CLOUD_KINGDOM,
            name = lt("Vrăjitorul Nor", "Wizard Nimbus", "Mage Nuage", "Mago Nube", "Wolkenzauberer", "Mago Nuvola"),
            role = lt("Păstrătorul Viselor", "Sky Keeper", "Gardien du Ciel", "Guardián del Cielo", "Himmelswächter", "Custode del Cielo"),
            greeting = lt(
                "Puf! Sunt Vrăjitorul Nor! Învățăm rutine și ordine!",
                "Poof! I'm Wizard Nimbus! Let's sort the sky!",
                "Pouf ! Mage Nuage ! Mettons de l'ordre dans le ciel !",
                "¡Puf! ¡Soy Mago Nube! ¡Ordenemos el cielo!",
                "Puff! Ich bin Wolkenzauberer Nimbus!",
                "Puff! Sono Mago Nuvola! Impariamo le routine!"
            ),
            cheering = lt(
                "Norii dansează de fericire!",
                "The clouds are dancing with joy!",
                "Les nuages dansent de joie !",
                "¡Las nubes bailan felices!",
                "Die Wolken tanzen vor Freude!",
                "Le nuvole danzano felici!"
            ),
            accentColor = LearnPurple,
            signatureCue = SoundCue.CHIME
        ),
        StoryWorldId.STAR_GALAXY to WorldResident(
            worldId = StoryWorldId.STAR_GALAXY,
            name = lt("Astro-Pisica Nova", "Astro-Cat Nova", "Astro-Chat Nova", "Astro-Gata Nova", "Astro-Katze Nova", "Astro-Gatta Nova"),
            role = lt("Căpitan Galactic", "Space Captain", "Capitaine Galactique", "Capitana Espacial", "Raumkapitänin", "Capitana Spaziale"),
            greeting = lt(
                "Miau galactic! Sunt Nova! Pregătim racheta?",
                "Space meow! I'm Nova! Ready for rocket launch?",
                "Miaou spatial ! Je suis Nova ! Prêt au décollage ?",
                "¡Miau espacial! ¡Soy Nova! ¿Listos para despegar?",
                "Weltraum-Miau! Ich bin Nova! Starten wir!",
                "Miao spaziale! Sono Nova! Pronti al lancio?"
            ),
            cheering = lt(
                "Vuuuum! Până la stele și înapoi!",
                "Whoosh! To the stars and back!",
                "Vroum ! Jusqu'aux étoiles !",
                "¡Fiuuu! ¡Hasta las estrellas!",
                "Wusch! Zu den Sternen!",
                "Vuuuum! Fino alle stelle!"
            ),
            accentColor = LearnTeal,
            signatureCue = SoundCue.ROCKET_WHOOSH
        ),
        StoryWorldId.DINO_VALLEY to WorldResident(
            worldId = StoryWorldId.DINO_VALLEY,
            name = lt("Rexy Dinozaurul", "Rexy the Dino", "Rexy le Dino", "Rexy el Dino", "Rexy der Dino", "Rexy il Dino"),
            role = lt("Explorator Preistoric", "Dino Explorer", "Explorateur Dino", "Explorador Dino", "Dino-Entdecker", "Esploratore Dino"),
            greeting = lt(
                "Raaawr prietenos! Sunt Rexy și ador fructele!",
                "Friendly raaawr! I'm Rexy and I love crunchy snacks!",
                "Graou gentil ! Je suis Rexy !",
                "¡Raaawr amigo! ¡Soy Rexy!",
                "Liebes Raaawr! Ich bin Rexy!",
                "Raaawr amico! Sono Rexy e adoro gli spuntini!"
            ),
            cheering = lt(
                "Miam-miam! Ești cel mai bun prieten dino!",
                "Roar-some! Best dino buddy ever!",
                "Génial ! Meilleur ami dino !",
                "¡Genial! ¡El mejor amigo dino!",
                "Dino-stark! Klasse gemacht!",
                "Gnam! Sei il miglior amico dino!"
            ),
            accentColor = LearnOrange,
            signatureCue = SoundCue.DINO_ROAR
        ),
        StoryWorldId.MUSIC_TOWN to WorldResident(
            worldId = StoryWorldId.MUSIC_TOWN,
            name = lt("Maestro Cip", "Maestro Pip", "Maestro Pip", "Maestro Pío", "Maestro Piep", "Maestro Pip"),
            role = lt("Dirijorul Vesel", "Happy Conductor", "Chef d'Orchestre", "Director Musical", "Fröhlicher Dirigent", "Direttore d'Orchestra"),
            greeting = lt(
                "Cip-cirip! Sunt Maestro Cip! Hai să cântăm!",
                "Chirp! I'm Maestro Pip! Let's make music together!",
                "Cui-cui ! Je suis Maestro Pip ! Faisons de la musique !",
                "¡Pío! ¡Soy Maestro Pío! ¡Hagamos música!",
                "Piep! Ich bin Maestro Piep! Musizieren wir!",
                "Cip! Sono Maestro Pip! Suoniamo insieme!"
            ),
            cheering = lt(
                "Bis! Ce melodie minunată!",
                "Encore! What a wonderful melody!",
                "Bravo ! Quelle belle mélodie !",
                "¡Bravo! ¡Qué linda melodía!",
                "Zugabe! Was für eine Melodie!",
                "Bis! Che melodia meravigliosa!"
            ),
            accentColor = LearnPink,
            signatureCue = SoundCue.XYLOPHONE_SCALE
        ),
        StoryWorldId.SWEET_BAKERY to WorldResident(
            worldId = StoryWorldId.SWEET_BAKERY,
            name = lt("Chef Briosa", "Chef Mimi", "Chef Mimi", "Chef Mimi", "Chefin Mimi", "Chef Mimi"),
            role = lt("Maestră Cofetar", "Pastry Bunny", "Pâtissière Magique", "Pastelera Mágica", "Zuckerbäckerin", "Pasticcera Magica"),
            greeting = lt(
                "Miam! Sunt Chef Briosa! Ce coacem delicios azi?",
                "Yum! I'm Chef Mimi! What sweet treat shall we bake?",
                "Miam ! Je suis Chef Mimi ! Préparons un gâteau !",
                "¡Ñam! ¡Soy Chef Mimi! ¡Horneemos algo dulce!",
                "Lecker! Ich bin Chef Mimi! Backen wir etwas!",
                "Gnam! Sono Chef Mimi! Cosa prepariamo di dolce?"
            ),
            cheering = lt(
                "Delicios! Miroase a prăjituri magice!",
                "Delicious! Smells like magic cupcakes!",
                "Délicieux ! Quel bon gâteau !",
                "¡Delicioso! ¡Qué rico pastel!",
                "Köstlich! Ein Zauberkuchen!",
                "Delizioso! Che profumo di dolcetti!"
            ),
            accentColor = BerryCoral,
            signatureCue = SoundCue.CRUNCH_BITE
        ),
        StoryWorldId.SUNNY_FARM to WorldResident(
            worldId = StoryWorldId.SUNNY_FARM,
            name = lt("Văcuța Bella", "Bella the Cow", "Bella la Vache", "Bella la Vaca", "Kuh Bella", "Mucca Bella"),
            role = lt("Prietena Fermei", "Farm Helper", "Amie de la Ferme", "Amiga de la Granja", "Bauernhof-Freundin", "Amica della Fattoria"),
            greeting = lt(
                "Muuu! Sunt Văcuța Bella! Hrănim animalele și culegem porumb!",
                "Mooo! I'm Bella! Let's help around the sunny farm!",
                "Meuh ! Je suis Bella ! Allons à la ferme ensoleillée !",
                "¡Muuu! ¡Soy Bella! ¡Ayudemos en la granja!",
                "Muh! Ich bin Bella! Helfen wir auf dem Bauernhof!",
                "Muuu! Sono Bella! Aiutiamo gli amici in fattoria!"
            ),
            cheering = lt(
                "Muuu de bucurie! Ce fermier priceput ești!",
                "Happy Mooo! What a great little farmer!",
                "Meuh joyeux ! Quel super fermier !",
                "¡Muuu feliz! ¡Qué buen granjero eres!",
                "Fröhliches Muh! Toller Bauernhof-Helfer!",
                "Muuu felice! Che bravo piccolo contadino!"
            ),
            accentColor = LearnGreen,
            signatureCue = SoundCue.ANIMAL_COW
        ),
        StoryWorldId.ARCTIC_ICE to WorldResident(
            worldId = StoryWorldId.ARCTIC_ICE,
            name = lt("Pinguinul Pip", "Pip the Penguin", "Pip le Pingouin", "Pip el Pingüino", "Pinguin Pip", "Pinguino Pip"),
            role = lt("Ghidul Polar", "Polar Explorer", "Guide Polaire", "Guía Polar", "Polar-Entdecker", "Guida Polare"),
            greeting = lt(
                "Cip-cip! Sunt Pip! Hai să patinăm pe gheața fermecată!",
                "Chirp! I'm Pip! Let's glide across the sparkling snow!",
                "Coucou ! Je suis Pip ! Glissons sur la banquise !",
                "¡Pío! ¡Soy Pip! ¡Patina sobre el hielo brillante!",
                "Piep! Ich bin Pip! Auf ins Eiswunderland!",
                "Cip! Sono Pip! Scivoliamo sul ghiaccio brillante!"
            ),
            cheering = lt(
                "Brr-bravo! Strălucești ca aurora boreală!",
                "Cool-tastic! You shine bright like the aurora!",
                "Génial ! Tu brilles comme les aurores !",
                "¡Genial! ¡Brillas como la aurora polar!",
                "Eis-stark! Du strahlst wie das Polarlicht!",
                "Bravissimo! Brilli come l'aurora polare!"
            ),
            accentColor = LearnTeal,
            signatureCue = SoundCue.PENGUIN_CHIRP
        )
    )

    fun forWorld(worldId: StoryWorldId): WorldResident =
        all[worldId] ?: all.getValue(StoryWorldId.RAINBOW_MEADOW)
}
