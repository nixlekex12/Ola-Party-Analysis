package com.yy.hiyo.module.homepage.noactionuser;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.act.api.lowactive.Game;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements b {
    private final long a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;
    private final int f;

    public a(long r2, @NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7, int r8) {
        Intrinsics.checkNotNullParameter(r4, "inviterAvatar");
        Intrinsics.checkNotNullParameter(r5, "inviterName");
        Intrinsics.checkNotNullParameter(r6, "gameId");
        Intrinsics.checkNotNullParameter(r7, "gameName");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.f = r8;
    }

    public a(@NotNull Game r11) {
        Intrinsics.checkNotNullParameter(r11, "originData");
        Long r0 = r11.uid;
        Intrinsics.checkNotNullExpressionValue(r0, "originData.uid");
        long r3 = r0.longValue();
        String r5 = r11.avatar;
        Intrinsics.checkNotNullExpressionValue(r5, "originData.avatar");
        String r6 = r11.name;
        Intrinsics.checkNotNullExpressionValue(r6, "originData.name");
        String r7 = r11.game_id;
        Intrinsics.checkNotNullExpressionValue(r7, "originData.game_id");
        String r8 = r11.game_name;
        Intrinsics.checkNotNullExpressionValue(r8, "originData.game_name");
        Integer r12 = r11.before_time;
        Intrinsics.checkNotNullExpressionValue(r12, "originData.before_time");
        this(r3, r5, r6, r7, r8, r12.intValue());
    }

    public final int a() {
        return this.f;
    }

    @NotNull
    public final String b() {
        return this.d;
    }

    @NotNull
    public final String c() {
        return this.e;
    }

    @NotNull
    public final String d() {
        return this.b;
    }

    @NotNull
    public final String e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof a) == true) goto L8;
        return false;
    L8:
        a r9 = (a) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r9.e) == true) goto L24;
        return false;
    L24:
        if (this.f == r9.f) goto L26;
        return false;
    L26:
        return true;
    }

    public final long f() {
        return this.a;
    }

    public int hashCode() {
        return (((((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f;
    }

    @NotNull
    public String toString() {
        return "Game(inviterUid=" + this.a + ", inviterAvatar=" + this.b + ", inviterName=" + this.c + ", gameId=" + this.d + ", gameName=" + this.e + ", beforeTime=" + this.f + ')';
    }
}
