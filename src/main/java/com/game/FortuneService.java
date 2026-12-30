package com.game;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class FortuneService {

    private static final List<FortuneEntry> FORTUNES = List.of(
            new FortuneEntry(1,
                    "Ваши суставы не будут ныть, так как вы станете много ходить.",
                    "Your joints will feel just fine, because you'll walk for a long time."),
            new FortuneEntry(2,
                    "Вон в углу стоит веник, а вы заработаете много денег!",
                    "See that broom in the corner? And you'll be a top earner!"),
            new FortuneEntry(3,
                    "Скоро у нас будет новый чемпион: в этом году вы пробежите марафон!",
                    "Soon we'll have a new champion: this year, you'll run a marathon!"),
            new FortuneEntry(4,
                    "Вам срочная радиограмма: вы потеряете 10 килограммов!",
                    "An urgent message for you: you are going to lose 10 kilos, it's true!"),
            new FortuneEntry(5,
                    "Как ни крути, как ни верти, но аист к вам уже в пути…",
                    "Twist and turn, but it's no lie: the stork with a baby is flying to you from the sky…"),
            new FortuneEntry(6,
                    "Это правда, не обман: вас ждёт бурный роман!",
                    "Forget the old melodrama: you'll be swept off your feet by charming karma!"),
            new FortuneEntry(7,
                    "Кто-то ходит в пустыне Гоби, а вы освоите новое хобби!",
                    "Some people wander in the sands of the Gobi, but you'll try a new hobby!"),
            new FortuneEntry(8,
                    "Никогда вам не бывать актёром, но в этом году вы станете волонтёром.",
                    "An actor's path may not be yours, but this year, you'll open volunteer doors."),
            new FortuneEntry(9,
                    "Вас ждёт большая удача: в этом году вы купите дачу!",
                    "Luck is coming, hear its ring: this year, a country house will be your thing!"),
            new FortuneEntry(10,
                    "Вам будет везти и в любви, и в дружбе, а ещё вас ждёт повышение по службе!",
                    "You'll be lucky, loved, devoted, and at work you'll get promoted!"),
            new FortuneEntry(11,
                    "Уйдёт и грусть, уйдёт тоска: в новом году вы заведёте кота!",
                    "Say goodbye to sorrow and dread: this year, you'll get a cat instead!"),
            new FortuneEntry(12,
                    "Поздравляю, бамбино! Ты освоишь игру на пианино!",
                    "Congratulations, my dear, you'll play the piano loud and clear!"),
            new FortuneEntry(13,
                    "Посмотрев за горизонт, вы затеете ремонт.",
                    "Look beyond the sky's wide dome: it's time to redecorate your home!"),
            new FortuneEntry(14,
                    "Вы покорите не одну вершину. А ещё приобретёте машину!",
                    "You'll conquer many peaks on foot, and also buy a car — that's good!"),
            new FortuneEntry(15,
                    "Внимание, барабанная дробь: вас ждёт БОЛЬШАЯ ЛЮБОВЬ!",
                    "Attention, a drumroll, please! A GREAT LOVE will put your heart at ease!"),
            new FortuneEntry(16,
                    "Вот так удача! Ё-маё!!! У вас будет новое жильё!",
                    "What amazing luck, oh boy! A brand-new home will bring you joy!"),
            new FortuneEntry(17,
                    "Не тяните за хвост бегемота: поменяйте свою работу!",
                    "Don't pull a hippo by the tail: it's time to change your job, no fail!"),
            new FortuneEntry(18,
                    "Я могу заявить это смело: ВАМ ПОРА ОТКРЫВАТЬ СВОЁ ДЕЛО!!!",
                    "I can say it loud and clear: IT'S TIME TO START YOUR BUSINESS CAREER!!!"),
            new FortuneEntry(19,
                    "Жить вам целый год без горя: готовьтесь к поездке на море!",
                    "Live a year without a slip: get ready for a seaside trip!"),
            new FortuneEntry(20,
                    "Жизнь пойдёт не как-нибудь, вы начнёте писать модный блог про свой путь!",
                    "Life won't be a boring slog, you'll start a popular life blog!"),
            new FortuneEntry(21,
                    "Кошелёк не будет знать забот: в новом году вы удвоите свой доход!",
                    "Your wallet will have no regrets: your income will double, place your bets!"),
            new FortuneEntry(22,
                    "Синяки под глазами перестанут появляться: в новом году вы сможете отоспаться!",
                    "Dark circles under your eyes will fade away, you'll finally get to sleep in all day!"),
            new FortuneEntry(23,
                    "Вам больше не томиться на дне: вы откроете свой бизнес. Возможно, кафе.",
                    "No more sitting at the bottom, it's a crime — you'll launch a business (a café?) just in time!"),
            new FortuneEntry(24,
                    "Вас ждёт удача, говорю без прикрас: летом вы отправитесь на Кавказ!",
                    "Luck is coming, that's no fib: in summer, to the Caucasus you'll make a trip!"),
            new FortuneEntry(25,
                    "Удивите вы всех выше крыши, побывав на неделе моды в Париже!",
                    "You'll amaze everyone, it's true, attending Paris Fashion Week, woohoo!"),
            new FortuneEntry(26,
                    "На зависть своим коллегам вы станете очень популярным человеком!",
                    "To make your colleagues green with envy, you'll become a celebrity!"),
            new FortuneEntry(27,
                    "Ждите в сердце весну: вы отправитесь в новую для вас страну!",
                    "Wait for spring inside your heart: to a brand-new country you'll depart!"),
            new FortuneEntry(28,
                    "Конец былому равновесию: в новом году вы смените профессию!",
                    "The old routine is obsolete — a brand-new career can't be beat!"),
            new FortuneEntry(29,
                    "Готовьте чай и ждите вестей — весь год у вас будет полно гостей.",
                    "Prepare the tea and wait for calls — you'll have guests in your halls!"),
            new FortuneEntry(30,
                    "Весной, как только сойдёт лёд, в вашей жизни появится пассивный доход!",
                    "When spring arrives, a brand-new thing: a flow of passive income will spring!")
    );

    public List<Fortune> all(String lang) {
        return FORTUNES.stream()
                .map(entry -> entry.toFortune(lang))
                .toList();
    }

    public Fortune random(String lang) {
        int index = ThreadLocalRandom.current().nextInt(FORTUNES.size());
        return FORTUNES.get(index).toFortune(lang);
    }

    public Fortune byId(int id, String lang) {
        return FORTUNES.stream()
                .filter(fortune -> fortune.id() == id)
                .findFirst()
                .map(entry -> entry.toFortune(lang))
                .orElseThrow(() -> new FortuneNotFoundException(id));
    }

    private record FortuneEntry(int id, String ru, String en) {
        Fortune toFortune(String lang) {
            String text = "en".equalsIgnoreCase(lang) ? en : ru;
            return new Fortune(id, text);
        }
    }
}
