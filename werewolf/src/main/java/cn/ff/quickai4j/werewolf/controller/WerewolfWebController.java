package cn.ff.quickai4j.werewolf.controller;

import cn.ff.quickai4j.werewolf.helper.event.GameEvent;
import cn.ff.quickai4j.werewolf.helper.event.GameEventEmitter;
import cn.ff.quickai4j.werewolf.helper.event.WerewolfWebGame;
import cn.ff.quickai4j.werewolf.helper.localization.LocalizationBundle;
import cn.ff.quickai4j.werewolf.helper.localization.LocalizationFactory;
import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@RestController
@RequestMapping("/api/game")
@CrossOrigin(origins = "*")
public class WerewolfWebController {

    private final LocalizationFactory localizationFactory;

    public WerewolfWebController(LocalizationFactory localizationFactory) {
        this.localizationFactory = localizationFactory;
    }

    @PostMapping(value = "/start", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ServerSentEvent<GameEvent>> startGame(
            @RequestParam(name = "lang", defaultValue = "zh-CN") String lang) {

        LocalizationBundle bundle = localizationFactory.createBundle(lang);
        GameEventEmitter emitter = new GameEventEmitter();
        WerewolfWebGame game = new WerewolfWebGame(emitter, bundle);

        Mono.fromRunnable(
                        () -> {
                            try {
                                game.start();
                            } catch (Exception e) {
                                emitter.emitError("Game error: " + e.getMessage());
                            } finally {
                                emitter.complete();
                            }
                        })
                .subscribeOn(Schedulers.boundedElastic())
                .subscribe();

        return emitter.getEventStream()
                .map(
                        event ->
                                ServerSentEvent.<GameEvent>builder()
                                        .event(event.getType().name().toLowerCase())
                                        .data(event)
                                        .build());
    }
}
