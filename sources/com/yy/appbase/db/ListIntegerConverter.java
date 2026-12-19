package com.yy.appbase.db;

import android.text.TextUtils;
import com.yy.base.utils.r;
import io.objectbox.converter.PropertyConverter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ListIntegerConverter implements PropertyConverter<List<? extends Integer>, String> {

    public static final class a extends com.google.gson.reflect.a<List<? extends Integer>> {
        a() {
        }
    }

    public ListIntegerConverter() {
    }

    @Override // io.objectbox.converter.PropertyConverter
    public /* bridge */ /* synthetic */ String convertToDatabaseValue(List<? extends Integer> r1) {
        return convertToDatabaseValue2(r1);
    }

    @NotNull
    /* JADX INFO: renamed from: convertToDatabaseValue, reason: avoid collision after fix types in other method */
    public String convertToDatabaseValue2(@Nullable List<Integer> r2) {
        if (r.f(r2) == true) goto L6;
        String r3 = com.yy.base.utils.json.a.o(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "toJson(entityProperty)");
        return r3;
    L6:
        return "";
    }

    @Override // io.objectbox.converter.PropertyConverter
    public /* bridge */ /* synthetic */ List<? extends Integer> convertToEntityProperty(String r1) {
        return convertToEntityProperty2(r1);
    }

    @Nullable
    /* JADX INFO: renamed from: convertToEntityProperty, reason: avoid collision after fix types in other method */
    public List<Integer> convertToEntityProperty2(@Nullable String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return null;
    L5:
        return (List) com.yy.base.utils.json.a.l(r2, new a().getType());
    }
}
