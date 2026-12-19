package io.objectbox.converter;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class NullToEmptyStringConverter implements PropertyConverter<String, String> {
    public NullToEmptyStringConverter() {
    }

    @Override // io.objectbox.converter.PropertyConverter
    public /* bridge */ /* synthetic */ String convertToDatabaseValue(String r1) {
        return convertToDatabaseValue2(r1);
    }

    /* JADX INFO: renamed from: convertToDatabaseValue, reason: avoid collision after fix types in other method */
    public String convertToDatabaseValue2(String r1) {
        return r1;
    }

    @Override // io.objectbox.converter.PropertyConverter
    public /* bridge */ /* synthetic */ String convertToEntityProperty(@Nullable String r1) {
        return convertToEntityProperty2(r1);
    }

    /* JADX INFO: renamed from: convertToEntityProperty, reason: avoid collision after fix types in other method */
    public String convertToEntityProperty2(@Nullable String r1) {
        if (r1 != null) goto L5;
        return "";
    L5:
        return r1;
    }
}
