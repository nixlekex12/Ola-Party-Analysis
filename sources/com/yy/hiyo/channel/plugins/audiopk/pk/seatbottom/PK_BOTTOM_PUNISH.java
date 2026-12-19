package com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class PK_BOTTOM_PUNISH extends a {

    @NotNull
    private final String a;
    private final long b;

    public PK_BOTTOM_PUNISH(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "punishDesc");
        super(null);
        this.a = r2;
        this.b = r3;
    }

    public final long a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @Keep
    @NotNull
    public String toString() {
        return "PK_BOTTOM_PUNISH(punishDesc='" + this.a + "')";
    }
}
