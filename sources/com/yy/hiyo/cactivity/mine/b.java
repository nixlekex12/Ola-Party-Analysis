package com.yy.hiyo.cactivity.mine;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.callact.AwardWinnerStatus;
import net.ihago.channel.srv.callact.WinAward;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
final class b {

    @NotNull
    private final WinAward a;

    @NotNull
    private AwardWinnerStatus b;

    public b(@NotNull WinAward r2, @NotNull AwardWinnerStatus r3) {
        Intrinsics.checkNotNullParameter(r2, "award");
        Intrinsics.checkNotNullParameter(r3, "status");
        this.a = r2;
        this.b = r3;
    }

    public /* synthetic */ b(WinAward r1, AwardWinnerStatus r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        Integer r5 = r1.winner.status;
        Intrinsics.checkNotNullExpressionValue(r5, "award.winner.status");
        r2 = AwardWinnerStatus.fromValue(r5.intValue());
        Intrinsics.checkNotNullExpressionValue(r2, "fromValue(award.winner.status)");
    L5:
        this(r1, r2);
    }

    @NotNull
    public final WinAward a() {
        return this.a;
    }

    @NotNull
    public final AwardWinnerStatus b() {
        return this.b;
    }

    public final void c(@NotNull AwardWinnerStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof b) == true) goto L8;
        return false;
    L8:
        b r6 = (b) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "AwardItem(award=" + this.a + ", status=" + this.b + ')';
    }
}
