package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.invite;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.ymicro.api.interactivegamematch.InviteNotify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final InviteNotify a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;

    public a(@NotNull InviteNotify r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r2, "notify");
        Intrinsics.checkNotNullParameter(r3, "myAvatar");
        Intrinsics.checkNotNullParameter(r4, "inviterAvatar");
        Intrinsics.checkNotNullParameter(r5, "inviterName");
        Intrinsics.checkNotNullParameter(r6, "gameName");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
    }

    @NotNull
    public final String a() {
        return this.e;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    @NotNull
    public final String c() {
        return this.d;
    }

    @NotNull
    public final String d() {
        return this.b;
    }

    @NotNull
    public final InviteNotify e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
    }

    @NotNull
    public String toString() {
        return "InviteInfo(notify=" + this.a + ", myAvatar=" + this.b + ", inviterAvatar=" + this.c + ", inviterName=" + this.d + ", gameName=" + this.e + ')';
    }
}
