package com.yy.hiyo.plugintools.voter.data;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.vote.OptionItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends c {

    @NotNull
    private final OptionItem d;
    private long e;

    public d(@NotNull OptionItem r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "mItem");
        super(r2, r3);
        this.d = r2;
        this.e = r3;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof d) == true) goto L8;
        return false;
    L8:
        d r9 = (d) r8;
        if (Intrinsics.c(this.d, r9.d) == true) goto L12;
        return false;
    L12:
        if (this.e == r9.e) goto L14;
        return false;
    L14:
        return true;
    }

    @NotNull
    public final OptionItem f() {
        return this.d;
    }

    public final long g() {
        return this.e;
    }

    public final void h(long r1) {
        this.e = r1;
    }

    public int hashCode() {
        return (this.d.hashCode() * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e);
    }

    @NotNull
    public String toString() {
        return "VoteTextItem(mItem=" + this.d + ", mNum=" + this.e + ')';
    }
}
