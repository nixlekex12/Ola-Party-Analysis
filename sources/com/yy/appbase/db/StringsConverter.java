package com.yy.appbase.db;

import android.text.TextUtils;
import com.yy.base.utils.r;
import io.objectbox.converter.PropertyConverter;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class StringsConverter implements PropertyConverter<List<? extends String>, String> {
    public StringsConverter() {
    }

    @Override // io.objectbox.converter.PropertyConverter
    public /* bridge */ /* synthetic */ String convertToDatabaseValue(List<? extends String> r1) {
        return convertToDatabaseValue2(r1);
    }

    @Nullable
    /* JADX INFO: renamed from: convertToDatabaseValue, reason: avoid collision after fix types in other method */
    public String convertToDatabaseValue2(@Nullable List<String> r2) {
        if (r.f(r2) == false) goto L5;
        return "";
    L5:
        return com.yy.base.utils.json.a.o(r2);
    }

    @Override // io.objectbox.converter.PropertyConverter
    public /* bridge */ /* synthetic */ List<? extends String> convertToEntityProperty(String r1) {
        return convertToEntityProperty2(r1);
    }

    @Nullable
    /* JADX INFO: renamed from: convertToEntityProperty, reason: avoid collision after fix types in other method */
    public List<String> convertToEntityProperty2(@Nullable String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return null;
    L5:
        return com.yy.base.utils.json.a.i(r2, String.class);
    }
}
