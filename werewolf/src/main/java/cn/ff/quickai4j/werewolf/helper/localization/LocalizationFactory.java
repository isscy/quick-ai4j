package cn.ff.quickai4j.werewolf.helper.localization;


import java.util.Locale;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Component;

@Component
public class LocalizationFactory {

    private final MessageSource messageSource;

    public LocalizationFactory(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    public LocalizationBundle createBundle(Locale locale) {
        return new LocalizationBundle(
                locale,
                new MessageSourcePromptProvider(messageSource, locale),
                new MessageSourceGameMessages(messageSource, locale),
                new MessageSourceLanguageConfig(messageSource, locale));
    }

    public LocalizationBundle createBundle(String langTag) {
        Locale locale = parseLocale(langTag);
        return createBundle(locale);
    }

    private Locale parseLocale(String langTag) {
        if (langTag == null || langTag.isEmpty()) {
            return Locale.CHINA;
        }
        Locale locale = Locale.forLanguageTag(langTag);
        if (locale.getLanguage().isEmpty()) {
            return Locale.CHINA;
        }
        return locale;
    }
}