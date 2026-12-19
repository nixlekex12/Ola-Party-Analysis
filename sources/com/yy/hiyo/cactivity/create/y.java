package com.yy.hiyo.cactivity.create;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.callact.AwardRankType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
final class y {

    @NotNull
    private final AwardRankType a;

    @NotNull
    private final String b;

    @NotNull
    private final List<b0> c;

    public y(@NotNull AwardRankType r2, @NotNull String r3, @NotNull List<b0> r4) {
        Intrinsics.checkNotNullParameter(r2, "type");
        Intrinsics.checkNotNullParameter(r3, "title");
        Intrinsics.checkNotNullParameter(r4, "items");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public /* synthetic */ y(AwardRankType r1, String r2, List r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L5;
        r2 = ActivityCreateWindow_AwardKt.j(r1);
    L5:
        this(r1, r2, r3);
    }

    @NotNull
    public final List<b0> a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    @NotNull
    public final AwardRankType c() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof y) == true) goto L8;
        return false;
    L8:
        y r6 = (y) r5;
        if (this.a == r6.a) goto L12;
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
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        return "AwardCard(type=" + this.a + ", title=" + this.b + ", items=" + this.c + ')';
    }
}
