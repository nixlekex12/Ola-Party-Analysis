package com.facebook.ads.redexgen.X;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class LP implements Closeable {
    public LO A00;
    public boolean A01;
    public final LN A02;
    public final Runnable A03;

    public LP(long r2, Runnable r4) {
        LN r0 = new LN(r2);
        this.A02 = r0;
        r0.A02();
        this.A03 = r4;
        this.A01 = false;
    }

    public static /* synthetic */ LN A00(LP r0) {
        return r0.A02;
    }

    public static /* synthetic */ LO A01(LP r0, LO r1) {
        r0.A00 = r1;
        return r1;
    }

    public static /* synthetic */ Runnable A02(LP r0) {
        return r0.A03;
    }

    private final synchronized void A03() {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 == null) goto L6;
    L11:
        monitor-exit(this);
        return;
    L6:
        if (this.A01 == true) goto L11;
        this.A00 = new LO(this);     // Catch: Throwable -> L13
        monitor-exit(this);
    }

    public final LN A04() {
        return this.A02;
    }

    public final synchronized void A05() {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.A01 == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (this.A00 != null) goto L10;
        this.A00 = new LO(this);     // Catch: Throwable -> L13
    L10:
        this.A00.A00();     // Catch: Throwable -> L13
        monitor-exit(this);
    }

    public final synchronized void A06() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.A02.A05() == true) goto L6;
    L8:
        monitor-exit(this);
        return;
    L6:
        if (this.A01 == true) goto L8;
        A03();     // Catch: Throwable -> L10
        goto L8
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        monitor-enter(this);
        this.A01 = true;     // Catch: Throwable -> L9
        LO executing = this.A00;     // Catch: Throwable -> L9
        monitor-exit(this);     // Catch: Throwable -> L9
        if (executing == null) goto L14;
        executing.close();
        return;
    L14:
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
