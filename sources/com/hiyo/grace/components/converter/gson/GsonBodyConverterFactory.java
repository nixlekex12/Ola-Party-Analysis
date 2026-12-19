package com.hiyo.grace.components.converter.gson;

import com.google.gson.e;
import com.google.gson.r;
import com.hiyo.grace.bridge.c;
import com.hiyo.grace.bridge.l;
import com.hiyo.grace.d;
import com.hiyo.grace.j;
import com.hiyo.grace.n1;
import com.hiyo.grace.s1;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class GsonBodyConverterFactory implements j.a {

    @NotNull
    private final kotlin.j a;

    public GsonBodyConverterFactory() {
        this.a = k.b(GsonBodyConverterFactory$mGson$2.INSTANCE);
    }

    private final e d() {
        return (e) this.a.getValue();
    }

    @Override // com.hiyo.grace.j.a
    @Nullable
    public <T> j<T, d> a(@Nullable c r5) {
        if (r5 == null) goto L4;
        e r1 = d();
        e r2 = d();
        Class<?> r6 = r5.a();
        Intrinsics.f(r6, "null cannot be cast to non-null type java.lang.reflect.Type");
        com.google.gson.reflect.a<?> r7 = com.google.gson.reflect.a.get(r6);
        Intrinsics.f(r7, "null cannot be cast to non-null type com.google.gson.reflect.TypeToken<T of com.hiyo.grace.components.converter.gson.GsonBodyConverterFactory.requestBodyConverter>");
        r<T> r8 = r2.n(r7);
        Intrinsics.checkNotNullExpressionValue(r8, "mGson.getAdapter(TypeTok…as Type) as TypeToken<T>)");
        return new a(r1, r8);
    L4:
        return null;
    }

    @Override // com.hiyo.grace.j.a
    @Nullable
    public <T> j<s1, T> b(@Nullable l r4) {
        if (r4 == null) goto L4;
        Object r5 = r4.a();
        Intrinsics.f(r5, "null cannot be cast to non-null type java.lang.reflect.Type");
        com.google.gson.reflect.a<?> r6 = com.google.gson.reflect.a.get((Type) r5);
        e r1 = d();
        r<T> r7 = d().n(r6);
        Intrinsics.f(r7, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.hiyo.grace.components.converter.gson.GsonBodyConverterFactory.responseConverter>");
        return new b(r1, r7);
    L4:
        return null;
    }

    @Override // com.hiyo.grace.j.a
    @Nullable
    public <T> n1<T> c(@Nullable l r1) {
        return null;
    }
}
