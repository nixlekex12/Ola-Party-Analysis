package com.yy.hiyo.channel.cbase.module.radio.config;

import android.content.SharedPreferences;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    @NotNull
    public static final d a = null;

    static {
        a = new d();
    }

    private d() {
    }

    public final int a(boolean r3) {
        a r0 = a.a;
        if (r0.a() == false) goto L9;
        if (r3 == false) goto L6;
        SharedPreferences r4 = com.yy.hiyo.voice.base.channelvoice.c.a.b();
        int r1 = 3;
        String r2 = "audience_trans_last_quality";
    L10:
        return r4.getInt(r2, r1);
    L6:
        r4 = com.yy.hiyo.voice.base.channelvoice.c.a.b();
        r1 = r0.c();
        r2 = "audience_last_quality";
        goto L10
    L9:
        return r0.c();
    }
}
