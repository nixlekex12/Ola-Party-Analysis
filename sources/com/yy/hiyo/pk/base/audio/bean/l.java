package com.yy.hiyo.pk.base.audio.bean;

import net.ihago.channel.srv.innerpk.State;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    @NotNull
    public static final l a = null;

    static {
        a = new l();
    }

    private l() {
    }

    public final int a(int r2) {
        if (r2 != State.STATE_READY.getValue()) goto L6;
        return 99;
    L6:
        if (r2 != State.STATE_PK.getValue()) goto L9;
        return 100;
    L9:
        if (r2 != State.STATE_PK_RESULT.getValue()) goto L12;
        return 300;
    L12:
        if (r2 != State.STATE_PK_PUNISHMENT.getValue()) goto L15;
        return 301;
    L15:
        if (r2 != State.STATE_FINISH.getValue()) goto L17;
        return 500;
    L17:
        return 0;
    }
}
