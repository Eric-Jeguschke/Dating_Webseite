package com.example.demo;

import com.example.demo.Chat.Chat;
import com.example.demo.Chat.ChatRepository;
import com.example.demo.ChatNachricht.ChatNachricht;
import com.example.demo.ChatNachricht.ChatNachrichtRepository;
import com.example.demo.IceBreakerFrage.IceBreakerFrage;
import com.example.demo.IceBreakerFrage.IceBreakerFrageRepository;
import com.example.demo.IceBreakerFragenPool.IceBreakerFragePool;
import com.example.demo.IceBreakerFragenPool.IceBreakerFragePoolRepository;
import com.example.demo.LogIn.LogIn;
import com.example.demo.LogIn.LogInRepository;
import com.example.demo.Match.Match;
import com.example.demo.Match.MatchRepository;
import com.example.demo.Nachricht.Nachricht;
import com.example.demo.Nachricht.NachrichtRepository;
import com.example.demo.NutzerFilter.NutzerFilter;
import com.example.demo.NutzerFilter.NutzerFilterRepository;
import com.example.demo.NutzerProfil.NutzerProfil;
import com.example.demo.NutzerProfil.NutzerProfilRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.sql.Date;
import java.sql.Time;
import java.util.List;


@SpringBootApplication
public class main {
    public static void main(String[] args) {
        ConfigurableApplicationContext applicationContext = SpringApplication.run(main.class, args);
        //dummyDaten(applicationContext);
        //dummyChat(applicationContext);
        dummyBeispielVoll(applicationContext);
    }

    public static void dummyBeispielVoll(ConfigurableApplicationContext applicationContext) {
        LogInRepository login_datenRepository = applicationContext.getBean(LogInRepository.class);
        if (login_datenRepository.findById("123").isEmpty()) {
            LogIn david = LogIn.logInDaten("123", "123");
            LogIn felepe = LogIn.logInDaten("1", "1");
            LogIn manuel = LogIn.logInDaten("12@12", "12");

            login_datenRepository.save(david);
            login_datenRepository.save(felepe);
            login_datenRepository.save(manuel);

            NutzerProfil nutzer1 = NutzerProfil.nutzerProfil("David", "Neu", 20, "Männlich", "Köln", david);
            NutzerProfil nutzer2 = NutzerProfil.nutzerProfil("Felepe", "Philip", 18, "Weiblich", "Köln", felepe);
            NutzerProfil nutzer3 = NutzerProfil.nutzerProfil("Manuel", "Kretsch", 22, "Männlich", "Köln", manuel);

            NutzerProfilRepository nutzerProfilRepository = applicationContext.getBean(NutzerProfilRepository.class);

            nutzerProfilRepository.save(nutzer1);
            nutzerProfilRepository.save(nutzer2);
            nutzerProfilRepository.save(nutzer3);

            IceBreakerFragePoolRepository iceBreakerFragePoolRepository = applicationContext.getBean(IceBreakerFragePoolRepository.class);

            iceBreakerFragePoolRepository.saveAll(List.of(
                    IceBreakerFragePool.iceBreakerFragePool("Pizza mit Ananas: Lecker oder absolutes No-Go?"),
                    IceBreakerFragePool.iceBreakerFragePool("Hund oder Katze: Welches Haustier passt besser zu dir?"),
                    IceBreakerFragePool.iceBreakerFragePool("Bist du der Typ für Kaffee oder Tee?"),
                    IceBreakerFragePool.iceBreakerFragePool("Berge oder Meer: Was ist dein Lieblingsreiseziel?"),
                    IceBreakerFragePool.iceBreakerFragePool("Sommer oder Winter: Welche Jahreszeit liebst du mehr?"),
                    IceBreakerFragePool.iceBreakerFragePool("Kino oder Streaming: Wie schaust du lieber Filme?"),
                    IceBreakerFragePool.iceBreakerFragePool("Frühaufsteher oder Nachteule: Was bist du?"),
                    IceBreakerFragePool.iceBreakerFragePool("Kochen oder Bestellen: Wie genießt du dein Essen lieber?"),
                    IceBreakerFragePool.iceBreakerFragePool("Hörst du lieber Pop oder Rockmusik?"),
                    IceBreakerFragePool.iceBreakerFragePool("Buch oder Film: Was gefällt dir besser?"),
                    IceBreakerFragePool.iceBreakerFragePool("Camping oder Luxushotel: Wie verbringst du deinen Urlaub?"),
                    IceBreakerFragePool.iceBreakerFragePool("Superheld oder Superschurke: Was wäre dein alter Ego?"),
                    IceBreakerFragePool.iceBreakerFragePool("Schokolade oder Chips: Wofür schlägt dein Herz?"),
                    IceBreakerFragePool.iceBreakerFragePool("Zeitreise: In die Vergangenheit oder in die Zukunft?"),
                    IceBreakerFragePool.iceBreakerFragePool("Marvel oder DC: Was ist dein Favorit?"),
                    IceBreakerFragePool.iceBreakerFragePool("Telefonieren oder Schreiben: Wie kommunizierst du lieber?"),
                    IceBreakerFragePool.iceBreakerFragePool("Actionfilm oder Liebeskomödie: Was schaust du lieber?"),
                    IceBreakerFragePool.iceBreakerFragePool("Regen oder Sonnenschein: Welches Wetter gefällt dir mehr?"),
                    IceBreakerFragePool.iceBreakerFragePool("Stadt oder Land: Wo fühlst du dich wohler?")
            ));

            ChatRepository chat_datenRepository = applicationContext.getBean(ChatRepository.class);

            Chat chat1 = Chat.chat();

            chat_datenRepository.save(chat1);

            MatchRepository matchRepository = applicationContext.getBean(MatchRepository.class);

            matchRepository.save(Match.match(1, 3, 50, chat1));


            ChatNachricht chatNachricht1 = ChatNachricht.chatNachricht("Hallo");
            ChatNachricht chatNachricht2 = ChatNachricht.chatNachricht("Hallo. Wie geht's?");
            ChatNachricht chatNachricht3 = ChatNachricht.chatNachricht("Du stinkst nach Problemen. Bitte hör auf!");

            ChatNachrichtRepository chatNachrichtRepository = applicationContext.getBean(ChatNachrichtRepository.class);

            chatNachrichtRepository.save(chatNachricht1);
            chatNachrichtRepository.save(chatNachricht2);
            chatNachrichtRepository.save(chatNachricht3);


            NutzerFilter filter1 = NutzerFilter.filter("Freunde", "Männlich", "Köln", 18, 30, nutzer1);
            NutzerFilter filter2 = NutzerFilter.filter("Freunde", "Männlich", "Köln", 18, 30, nutzer2);
            NutzerFilter filter3 = NutzerFilter.filter("Freunde", "Männlich", "Köln", 18, 30, nutzer3);

            NutzerFilterRepository nutzerFilterRepository = applicationContext.getBean(NutzerFilterRepository.class);

            nutzerFilterRepository.save(filter1);
            nutzerFilterRepository.save(filter2);
            nutzerFilterRepository.save(filter3);

            IceBreakerFrage icebreaker1 = IceBreakerFrage.iceBreakerFrage("Der, die oder das Nutella?", "Was ist dieses Nutella?", "Ich mag Bananen");
            IceBreakerFrage icebreaker2 = IceBreakerFrage.iceBreakerFrage("Berge oder Meer: Was ist dein Lieblingsreiseziel?", "Meer << Berge", "Meer > Berge, wer was anders sagt hat ne Schraube locker");

            IceBreakerFrageRepository iceBreakerFrageRepository = applicationContext.getBean(IceBreakerFrageRepository.class);

            iceBreakerFrageRepository.save(icebreaker1);
            iceBreakerFrageRepository.save(icebreaker2);

            Nachricht nachricht0 = Nachricht.chatnachrichten(
                    Time.valueOf("10:10:00"), Date.valueOf("2025-01-08"),
                    0, chat1, null, icebreaker1);
            Nachricht nachricht1 = Nachricht.chatnachrichten(
                    Time.valueOf("10:15:00"), Date.valueOf("2025-01-09"),
                    1, chat1, chatNachricht1, null);
            Nachricht nachricht2 = Nachricht.chatnachrichten(
                    Time.valueOf("10:20:00"), Date.valueOf("2025-01-10"),
                    3, chat1, chatNachricht2, null);
            Nachricht nachricht4 = Nachricht.chatnachrichten(
                    Time.valueOf("10:25:00"), Date.valueOf("2025-01-11"),
                    0, chat1, null, icebreaker2);
            Nachricht nachricht5 = Nachricht.chatnachrichten(
                    Time.valueOf("22:23:15"), Date.valueOf("2025-01-12"),
                    3, chat1, chatNachricht3, null);

            NachrichtRepository nachrichtRepository = applicationContext.getBean(NachrichtRepository.class);

            nachrichtRepository.save(nachricht0);
            nachrichtRepository.save(nachricht1);
            nachrichtRepository.save(nachricht2);
            nachrichtRepository.save(nachricht4);
            nachrichtRepository.save(nachricht5);
        }
    }

    public static void dummyDaten(ConfigurableApplicationContext applicationContext) {
        LogIn david = LogIn.logIn("123", "123", "USER");

        LogIn manuel = LogIn.logIn("123", "1234", "USER");

        LogInRepository login_datenRepository = applicationContext.getBean(LogInRepository.class);


        login_datenRepository.save(david);
        login_datenRepository.save(manuel);

        NutzerProfil nutzer1 = NutzerProfil.nutzerProfil("david", "Neu", 20, "Männlich", "Köln", david);

        NutzerProfil nutzer2 = NutzerProfil.nutzerProfil("manuel", "Kretsch", 22, "Männlich", "Köln", manuel);

        NutzerProfilRepository nutzerProfilRepository = applicationContext.getBean(NutzerProfilRepository.class);

        nutzerProfilRepository.save(nutzer1);
        nutzerProfilRepository.save(nutzer2);

        //NutzerFilter filter1 = NutzerFilter.filter("Freunde", "Männlich", "Köln", 18, 30, nutzer1);
        //NutzerFilter filter2 = NutzerFilter.filter("Freunde", "Männlich", "Köln", 18, 30, nutzer2);

        //NutzerFilterRepository nutzerFilterRepository = applicationContext.getBean(NutzerFilterRepository.class);

        //nutzerFilterRepository.save(filter1);
        //nutzerFilterRepository.save(filter2);
    }

    public static void dummyChat(ConfigurableApplicationContext applicationContext) {
        ChatRepository chat_datenRepository = applicationContext.getBean(ChatRepository.class);
        if (chat_datenRepository.findById(1).isEmpty()) {
            Chat chat = new Chat();
            chat_datenRepository.save(chat);
        }
    }
}