package cn.ff.quickai4j.werewolf.helper.localization;


import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.springframework.context.MessageSource;

public class MessageSourceLanguageConfig implements LanguageConfig {

    private final MessageSource messageSource;
    private final Locale locale;

    public MessageSourceLanguageConfig(MessageSource messageSource, Locale locale) {
        this.messageSource = messageSource;
        this.locale = locale;
    }

    @Override
    public List<String> getPlayerNames() {
        String names = messageSource.getMessage("config.player.names", null, locale);
        return Arrays.asList(names.split(","));
    }
}