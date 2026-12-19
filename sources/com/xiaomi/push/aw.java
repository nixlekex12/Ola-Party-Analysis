package com.xiaomi.push;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class aw {
    private static volatile aw a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f167a;

    private aw(Context r1) {
        this.f167a = r1;
    }

    public static aw a(Context r2) {
        if (a != null) goto L15;
        monitor-enter(aw.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L9;
        a = new aw(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(aw.class);     // Catch: Throwable -> L11
    L15:
        return a;
    }

    @Deprecated
    public void a(String r1, String r2, String r3, String r4) {
    }
}
