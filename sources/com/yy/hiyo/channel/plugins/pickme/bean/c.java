package com.yy.hiyo.channel.plugins.pickme.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.srv.makefriend.CPDiamond;
import net.ihago.room.srv.makefriend.CPShowConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final CPDiamond a;

    @NotNull
    private final List<Long> b;

    @NotNull
    private final List<CPShowConfig> c;
    private final long d;

    public c(@NotNull CPDiamond r2, @NotNull List<Long> r3, @NotNull List<CPShowConfig> r4, long r5) {
        Intrinsics.checkNotNullParameter(r2, "diamond");
        Intrinsics.checkNotNullParameter(r3, "giftList");
        Intrinsics.checkNotNullParameter(r4, "showConfig");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @NotNull
    public final CPDiamond a() {
        return this.a;
    }

    @NotNull
    public final List<Long> b() {
        return this.b;
    }

    @NotNull
    public final List<CPShowConfig> c() {
        return this.c;
    }

    public final long d() {
        return this.d;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof c) == true) goto L8;
        return false;
    L8:
        c r9 = (c) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d);
    }

    @NotNull
    public String toString() {
        return "PickMeConfig(diamond=" + this.a + ", giftList=" + this.b + ", showConfig=" + this.c + ", vipDiamond=" + this.d + ')';
    }
}
