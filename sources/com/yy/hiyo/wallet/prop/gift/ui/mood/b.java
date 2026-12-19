package com.yy.hiyo.wallet.prop.gift.ui.mood;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends com.yy.hiyo.wallet.base.revenue.gift.bean.e implements Comparable<b> {
    private final long b;
    private final int c;

    @NotNull
    private final String d;

    @NotNull
    private final String f;

    public b(@NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r2, long r3, int r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r2, "result");
        Intrinsics.checkNotNullParameter(r6, "svgaUrl");
        Intrinsics.checkNotNullParameter(r7, "moodBgSvga");
        super(r2);
        this.b = r3;
        this.c = r5;
        this.d = r6;
        this.f = r7;
    }

    public int b(@NotNull b r5) {
        Intrinsics.checkNotNullParameter(r5, "other");
        return Intrinsics.i(this.b, r5.b);
    }

    @NotNull
    public final String c() {
        return this.f;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(b r1) {
        return b(r1);
    }

    @NotNull
    public final String d() {
        return this.d;
    }
}
