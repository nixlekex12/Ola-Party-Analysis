package com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom;

import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class PK_BOTTOM_INIT extends a {
    private final boolean a;
    private final boolean b;

    public PK_BOTTOM_INIT(boolean r2, boolean r3) {
        super(null);
        this.a = r2;
        this.b = r3;
    }

    public final boolean a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }

    @Keep
    @NotNull
    public String toString() {
        return "PK_BOTTOM_INIT(isOwner=" + this.a + ", isNotLost=" + this.b + ')';
    }
}
