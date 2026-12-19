package com.yy.hiyo.wallet.ad.v3;

import com.yy.weight.extensions.k;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class AdCacheTask {

    @NotNull
    private final ArrayList<com.yy.socialplatformbase.callback.c> a;
    private volatile boolean b;

    @Nullable
    private com.yy.socialplatformbase.data.a c;
    private boolean d;
    private int e;

    @Nullable
    private String f;

    public AdCacheTask() {
        this.a = new ArrayList();
        this.e = -1;
    }

    public static final /* synthetic */ ArrayList a(AdCacheTask r0) {
        return r0.a;
    }

    public final synchronized boolean b(@Nullable com.yy.socialplatformbase.callback.c r4) {
        monitor-enter(this);
        boolean r1 = true;
        if (this.b == true) goto L6;
        if (r4 == null) goto L14;
        this.a.add(r4);     // Catch: Throwable -> L19
    L14:
        if (this.a.size() > 1) goto L17;
        r1 = false;
    L17:
        monitor-exit(this);
        return r1;
    L6:
        if (this.d == false) goto L9;
        if (r4 == null) goto L17;
        r4.n(this.c);     // Catch: Throwable -> L19
        goto L17
    L9:
        if (r4 == null) goto L17;
        r4.onError(this.e, this.f);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }

    public final synchronized void c(@Nullable final com.yy.socialplatformbase.data.a r2) {
        monitor-enter(this);
        this.c = r2;     // Catch: Throwable -> L6
        this.d = true;     // Catch: Throwable -> L6
        this.b = true;     // Catch: Throwable -> L6
        k.w(this, new AdCacheTask$onAdLoadSuccess$1(this, r2));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void d(final int r2, @Nullable final String r3) {
        monitor-enter(this);
        this.e = r2;     // Catch: Throwable -> L6
        this.f = r3;     // Catch: Throwable -> L6
        this.b = true;     // Catch: Throwable -> L6
        k.w(this, new AdCacheTask$onError$1(this, r2, r3));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
