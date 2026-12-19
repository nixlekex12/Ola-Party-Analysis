package com.hiyo.grace.common;

import com.hago.kmmbase.LocalStorage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    public final int a(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "scenes");
        LocalStorage r0 = com.hiyo.grace.bridge.d.e();
        if (r0 == null) goto L5;
        int r1 = ((Number) r0.a("prefix_constrandom_" + r6, -1)).intValue();
    L6:
        if (r1 != (-1)) goto L10;
        r1 = l.l(new IntRange(0, 100), Random.Default);
        LocalStorage r2 = com.hiyo.grace.bridge.d.e();
        if (r2 == null) goto L10;
        r2.c("prefix_constrandom_" + r6, Integer.valueOf(r1));
    L10:
        return r1;
    L5:
        r1 = -1;
        goto L6
    }
}
