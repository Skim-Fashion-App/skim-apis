package app.skim.api.identity.internal;

import app.skim.api.identity.Language;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/** Stocke la langue sous son code ISO 639-1 ({@code fr}, {@code en}). */
@Converter
class LanguageConverter implements AttributeConverter<Language, String> {

    @Override
    public String convertToDatabaseColumn(Language language) {
        return language == null ? null : language.code();
    }

    @Override
    public Language convertToEntityAttribute(String code) {
        return code == null ? null : Language.fromCode(code);
    }
}
