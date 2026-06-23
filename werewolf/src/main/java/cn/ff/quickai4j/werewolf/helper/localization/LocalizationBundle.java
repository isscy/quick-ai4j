package cn.ff.quickai4j.werewolf.helper.localization;




import java.util.Locale;

public record LocalizationBundle(
        Locale locale, PromptProvider prompts, GameMessages messages, LanguageConfig langConfig) {
}