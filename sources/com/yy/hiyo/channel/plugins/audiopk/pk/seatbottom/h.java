package com.yy.hiyo.channel.plugins.audiopk.pk.seatbottom;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
final class h {
    private boolean a;

    public h() {
        this(false, 1, null);
    }

    public h(boolean r1) {
        this.a = r1;
    }

    public /* synthetic */ h(boolean r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        this(r1);
    }

    public final boolean a() {
        return this.a;
    }

    public final void b(boolean r1) {
        this.a = r1;
    }
}
