package com.yy.appbase.data;

import android.text.TextUtils;
import com.yy.base.utils.r;
import io.objectbox.converter.PropertyConverter;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class MapIntegerConverter implements PropertyConverter<Map<String, ? extends Integer>, String> {

    public static final class a extends com.google.gson.reflect.a<Map<String, ? extends Integer>> {
        a() {
        }
    }

    public MapIntegerConverter() {
    }

    @Override // io.objectbox.converter.PropertyConverter
    public /* bridge */ /* synthetic */ String convertToDatabaseValue(Map<String, ? extends Integer> r1) {
        return convertToDatabaseValue2(r1);
    }

    @NotNull
    /* JADX INFO: renamed from: convertToDatabaseValue, reason: avoid collision after fix types in other method */
    public String convertToDatabaseValue2(@Nullable Map<String, Integer> r2) {
        if (r.g(r2) == true) goto L6;
        String r3 = com.yy.base.utils.json.a.o(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "toJson(entityProperty)");
        return r3;
    L6:
        return "";
    }

    @Override // io.objectbox.converter.PropertyConverter
    public /* bridge */ /* synthetic */ Map<String, ? extends Integer> convertToEntityProperty(String r1) {
        return convertToEntityProperty2(r1);
    }

    @Nullable
    /* JADX INFO: renamed from: convertToEntityProperty, reason: avoid collision after fix types in other method */
    public Map<String, Integer> convertToEntityProperty2(@Nullable String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return null;
    L5:
        return (Map) com.yy.base.utils.json.a.l(r2, new a().getType());
    }
}
