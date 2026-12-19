package com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom;

import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class PK_BOTTOM_RECEIVE_INVITE extends a {
    private final int a;

    public PK_BOTTOM_RECEIVE_INVITE() {
        this(0, 1, null);
    }

    public PK_BOTTOM_RECEIVE_INVITE(int r2) {
        super(null);
        this.a = r2;
    }

    public /* synthetic */ PK_BOTTOM_RECEIVE_INVITE(int r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = 30;
    L5:
        this(r1);
    }

    public final int a() {
        return this.a;
    }

    @Keep
    @NotNull
    public String toString() {
        return "PK_BOTTOM_RECEIVE_INVITE(duration='" + this.a + "')";
    }
}
