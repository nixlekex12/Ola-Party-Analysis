package com.yy.hiyo.channel.base.bean.family;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.family.Prize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    @Nullable
    private final Long a;

    @Nullable
    private final String b;

    @NotNull
    private final List<Prize> c;
    private int d;

    public c(@Nullable Long r2, @Nullable String r3, @NotNull List<Prize> r4) {
        Intrinsics.checkNotNullParameter(r4, "prizes");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @Nullable
    public final Long a() {
        return this.a;
    }

    @NotNull
    public final List<Prize> b() {
        return this.c;
    }

    public final int c() {
        return this.d;
    }

    public final void d(int r1) {
        this.d = r1;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof c) == true) goto L8;
        return false;
    L8:
        c r6 = (c) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        Long r0 = this.a;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        String r4 = this.b;
        if (r4 == null) goto L11;
        r1 = r4.hashCode();
    L11:
        return ((r3 + r1) * 31) + this.c.hashCode();
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "GainLuckyBagRsp(code=" + this.a + ", msg=" + this.b + ", prizes=" + this.c + ')';
    }
}
