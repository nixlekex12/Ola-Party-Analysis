package com.yy.appbase.data;

import android.text.TextUtils;
import com.yy.base.utils.r;
import io.objectbox.converter.PropertyConverter;
import java.util.Map;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class MapStringConverter implements PropertyConverter<Map<String, ? extends String>, String> {

    public static final class a extends com.google.gson.reflect.a<Map<String, ? extends String>> {
        a() {
        }
    }

    public MapStringConverter() {
    }

    @Override // io.objectbox.converter.PropertyConverter
    public /* bridge */ /* synthetic */ String convertToDatabaseValue(Map<String, ? extends String> r1) {
        return convertToDatabaseValue2(r1);
    }

    @Nullable
    /* JADX INFO: renamed from: convertToDatabaseValue, reason: avoid collision after fix types in other method */
    public String convertToDatabaseValue2(@Nullable Map<String, String> r2) {
        if (r.g(r2) == false) goto L5;
        return "";
    L5:
        return com.yy.base.utils.json.a.o(r2);
    }

    @Override // io.objectbox.converter.PropertyConverter
    public /* bridge */ /* synthetic */ Map<String, ? extends String> convertToEntityProperty(String r1) {
        return convertToEntityProperty2(r1);
    }

    @Nullable
    /* JADX INFO: renamed from: convertToEntityProperty, reason: avoid collision after fix types in other method */
    public Map<String, String> convertToEntityProperty2(@Nullable String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return null;
    L5:
        return (Map) com.yy.base.utils.json.a.l(r2, new a().getType());
    }
}
