package com.tencent.monet.a;

import android.annotation.TargetApi;
import android.opengl.EGLContext;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(17)
public class c {
    private b a;

    public c() {
        com.tencent.monet.e.b.f("MonetEglEnvironment", "create MonetEGL14Environment!");
    }

    @Nullable
    public synchronized b a(EGLContext r2) {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.a != null) goto L6;
        this.a = d.h(r2);     // Catch: Throwable -> L9
    L6:
        b r3 = this.a;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r3;
    }

    public synchronized void b() {
        monitor-enter(this);
        b r0 = this.a;     // Catch: Throwable -> L11
        if (r0 != null) goto L8;
        com.tencent.monet.e.b.g("MonetEglEnvironment", "no need to release, no init!");     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L8:
        d.j(r0);     // Catch: Throwable -> L11
        this.a = null;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }
}
