package com.yy.hiyo.share.hagoshare.core;

import com.yy.hiyo.share.hagoshare.data.CardData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    @NotNull
    public static final c a = null;

    @Nullable
    private static b b;

    @Nullable
    private static b c;

    static {
        a = new c();
    }

    private c() {
    }

    private final b a() {
        b r0 = b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return new a();
    }

    private final b b() {
        b r0 = c;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return new ImShare();
    }

    public final void c(@NotNull CardData r2) {
        Intrinsics.checkNotNullParameter(r2, "cardData");
        b r0 = a();
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    public final void d(@NotNull CardData r2) {
        Intrinsics.checkNotNullParameter(r2, "cardData");
        b r0 = b();
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }
}
