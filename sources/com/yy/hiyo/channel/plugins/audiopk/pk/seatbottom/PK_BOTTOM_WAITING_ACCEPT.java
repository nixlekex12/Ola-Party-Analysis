package com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom;

import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class PK_BOTTOM_WAITING_ACCEPT extends a {
    private final boolean a;
    private final boolean b;
    private final int c;

    public PK_BOTTOM_WAITING_ACCEPT(boolean r2, boolean r3, int r4) {
        super(null);
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public final int a() {
        return this.c;
    }

    @Keep
    @NotNull
    public String toString() {
        return "PK_BOTTOM_WAITING_ACCEPT(isManager=" + this.a + ", isNotLost=" + this.b + ", seconds=" + this.c + ')';
    }
}
