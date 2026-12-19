package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.support.v4.media.session.PlaybackStateCompat;
import com.facebook.ads.AdError;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class W1 implements InterfaceC3326Gp, HG<Object> {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public final Handler A06;
    public final InterfaceC3325Go A07;
    public final InterfaceC3339Hd A08;
    public final IA A09;

    public W1() {
        this(null, null, 1000000, AdError.SERVER_ERROR_CODE, InterfaceC3339Hd.A00);
    }

    public W1(Handler r2, InterfaceC3325Go r3, long r4, int r6, InterfaceC3339Hd r7) {
        this.A06 = r2;
        this.A07 = r3;
        this.A09 = new IA(r6);
        this.A08 = r7;
        this.A01 = r4;
    }

    public static /* synthetic */ InterfaceC3325Go A00(W1 r0) {
        return r0.A07;
    }

    private void A01(int r10, long r11, long r13) {
        Handler r1 = this.A06;
        if (r1 != null) goto L5;
        return;
    L5:
        if (this.A07 == null) goto L9;
        r1.post(new Gz(this, r10, r11, r13));
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3326Gp
    public final synchronized long A67() {
        monitor-enter(this);
        long r0 = this.A01;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.HG
    public final synchronized void AB1(Object r5, int r6) {
        monitor-enter(this);
        this.A02 += (long) r6;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.HG
    public final synchronized void ADO(Object r17) {
        monitor-enter(this);
    L21:
        th = move-exception;
        throw th;
    L5:
        if (this.A00 <= 0) goto L7;
        boolean r0 = true;
    L8:
        AbstractC3336Ha.A04(r0);     // Catch: Throwable -> L21
        long nowMs = this.A08.A5T();     // Catch: Throwable -> L21
        int r11 = (int) (nowMs - this.A03);     // Catch: Throwable -> L21
        this.A05 += (long) r11;     // Catch: Throwable -> L21
        long r1 = this.A04;     // Catch: Throwable -> L21
        long r5 = this.A02;     // Catch: Throwable -> L21
        this.A04 = r1 + r5;     // Catch: Throwable -> L21
        if (r11 <= 0) goto L15;
        IA r7 = this.A09;     // Catch: Throwable -> L21
        int sampleElapsedTimeMs = (int) Math.sqrt(r5);     // Catch: Throwable -> L21
        r7.A03(sampleElapsedTimeMs, (8000 * r5) / ((long) r11));     // Catch: Throwable -> L21
        if (this.A05 < 2000) goto L13;
    L14:
        this.A01 = (long) this.A09.A02(0.5f);     // Catch: Throwable -> L21
        goto L15
    L13:
        if (this.A04 >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) goto L14;
    L15:
        A01(r11, this.A02, this.A01);     // Catch: Throwable -> L21
        int sampleElapsedTimeMs2 = this.A00 - 1;     // Catch: Throwable -> L21
        this.A00 = sampleElapsedTimeMs2;     // Catch: Throwable -> L21
        if (sampleElapsedTimeMs2 <= 0) goto L18;
        this.A03 = nowMs;     // Catch: Throwable -> L21
    L18:
        this.A02 = 0;     // Catch: Throwable -> L21
        monitor-exit(this);
        return;
    L7:
        r0 = false;
        goto L8
    }

    @Override // com.facebook.ads.redexgen.X.HG
    public final synchronized void ADP(Object r3, C3335Gy r4) {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 != 0) goto L6;
        this.A03 = this.A08.A5T();     // Catch: Throwable -> L9
    L6:
        this.A00++;     // Catch: Throwable -> L9
        monitor-exit(this);
    }
}
