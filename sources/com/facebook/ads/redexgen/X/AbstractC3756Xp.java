package com.facebook.ads.redexgen.X;

import com.facebook.ads.redexgen.X.AbstractC3757Xq;
import com.facebook.ads.redexgen.X.C3758Xr;
import java.lang.Exception;
import java.util.ArrayDeque;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3756Xp<I extends C3758Xr, O extends AbstractC3757Xq, E extends Exception> implements BB<I, O, E> {
    public int A00;
    public int A01;
    public int A02;
    public I A03;
    public E A04;
    public boolean A05;
    public boolean A06;
    public final Object A07;
    public final Thread A08;
    public final ArrayDeque<I> A09;
    public final ArrayDeque<O> A0A;
    public final I[] A0B;
    public final O[] A0C;

    public abstract I A0T();

    public abstract O A0V();

    public abstract E A0W(I r1, O r2, boolean r3);

    public abstract E A0X(Throwable r1);

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Xp != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Xr, O extends com.facebook.ads.redexgen.X.Xq, E extends java.lang.Exception> */
    public AbstractC3756Xp(I[] r4, O[] r5) {
        this.A07 = new Object();
        this.A09 = new ArrayDeque();
        this.A0A = new ArrayDeque();
        this.A0B = r4;
        this.A00 = r4.length;
        int r2 = 0;
    L4:
        if (r2 >= this.A00) goto L6;
        ((I[]) this.A0B)[r2] = A0T();
        r2 = r2 + 1;
        goto L4
    L6:
        this.A0C = r5;
        this.A01 = r5.length;
        int r3 = 0;
    L8:
        if (r3 >= this.A01) goto L10;
        ((O[]) this.A0C)[r3] = A0V();
        r3 = r3 + 1;
        goto L8
    L10:
        BE r0 = new BE(this);
        this.A08 = r0;
        r0.start();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Xp != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Xr, O extends com.facebook.ads.redexgen.X.Xq, E extends java.lang.Exception> */
    private void A0K() {
        if (A0Q() == false) goto L6;
        this.A07.notify();
        return;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Xp != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Xr, O extends com.facebook.ads.redexgen.X.Xq, E extends java.lang.Exception> */
    private void A0L() throws Exception {
        E r0 = this.A04;
        if (r0 != null) goto L5;
        return;
    L5:
        throw r0;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Xp != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Xr, O extends com.facebook.ads.redexgen.X.Xq, E extends java.lang.Exception> */
    private void A0M() {
    L9:
        if (A0R() == true) goto L9;
        return;
    L6:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Xp != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Xr, O extends com.facebook.ads.redexgen.X.Xq, E extends java.lang.Exception> */
    private void A0N(I inputBuffer) {
        inputBuffer.A07();
        I[] r2 = this.A0B;
        int r1 = this.A00;
        this.A00 = r1 + 1;
        r2[r1] = inputBuffer;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Xp != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Xr, O extends com.facebook.ads.redexgen.X.Xq, E extends java.lang.Exception> */
    private void A0O(O outputBuffer) {
        outputBuffer.A07();
        O[] r2 = this.A0C;
        int r1 = this.A01;
        this.A01 = r1 + 1;
        r2[r1] = outputBuffer;
    }

    public static /* synthetic */ void A0P(AbstractC3756Xp r0) {
        r0.A0M();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Xp != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Xr, O extends com.facebook.ads.redexgen.X.Xq, E extends java.lang.Exception> */
    private boolean A0Q() {
        if (this.A09.isEmpty() == false) goto L5;
    L8:
        return false;
    L5:
        if (this.A01 <= 0) goto L8;
        return true;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Xp != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Xr, O extends com.facebook.ads.redexgen.X.Xq, E extends java.lang.Exception> */
    private boolean A0R() throws InterruptedException {
        Object r6 = this.A07;
        monitor-enter(r6);
    L60:
    L53:
        th = move-exception;
        throw th;
    L5:
        if (this.A06 == true) goto L10;
        if (A0Q() == true) goto L10;
        this.A07.wait();     // Catch: Throwable -> L53
    L10:
        if (this.A06 == false) goto L13;
        monitor-exit(r6);     // Catch: Throwable -> L53
        return false;
    L13:
        I r2 = this.A09.removeFirst();     // Catch: Throwable -> L53
        O[] r1 = this.A0C;     // Catch: Throwable -> L53
        int r0 = this.A01 - 1;     // Catch: Throwable -> L53
        this.A01 = r0;     // Catch: Throwable -> L53
        O r3 = r1[r0];     // Catch: Throwable -> L53
        boolean r4 = this.A05;     // Catch: Throwable -> L53
        this.A05 = false;     // Catch: Throwable -> L53
        monitor-exit(r6);     // Catch: Throwable -> L53
        if (r2.A04() == false) goto L22;
        r3.A00(4);
    L18:
        Object r5 = this.A07;
        monitor-enter(r5);
    L45:
        th = move-exception;
        throw th;
    L35:
        if (this.A05 == false) goto L41;
        A0O(r3);     // Catch: Throwable -> L45
    L37:
        A0N(r2);     // Catch: Throwable -> L45
        monitor-exit(r5);     // Catch: Throwable -> L45
        return true;
    L41:
        if (r3.A03() == false) goto L43;
        this.A02++;     // Catch: Throwable -> L45
        A0O(r3);     // Catch: Throwable -> L45
        goto L37
    L43:
        r3.A00 = this.A02;     // Catch: Throwable -> L45
        this.A02 = 0;     // Catch: Throwable -> L45
        this.A0A.addLast(r3);     // Catch: Throwable -> L45
        goto L37
    L22:
        if (r2.A03() == false) goto L61;
        r3.A00(Integer.MIN_VALUE);
    L61:
        this.A04 = A0W(r2, r3, r4);     // Catch: OutOfMemoryError -> L25 RuntimeException -> L27
    L30:
        if (this.A04 == null) goto L18;
        Object r7 = this.A07;
        monitor-enter(r7);
        monitor-exit(r7);     // Catch: Throwable -> L50
        return false;
    L50:
        th = move-exception;
        throw th;
    L25:
        e = move-exception;
        this.A04 = (E) A0X(e);
    L27:
        e = move-exception;
        this.A04 = (E) A0X(e);
        goto L30
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Xp != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Xr, O extends com.facebook.ads.redexgen.X.Xq, E extends java.lang.Exception> */
    public final I A0S() throws Exception {
        Object r3 = this.A07;
        monitor-enter(r3);
        A0L();     // Catch: Throwable -> L15
        if (this.A03 != null) goto L7;
        boolean r0 = true;
    L8:
        AbstractC3336Ha.A04(r0);     // Catch: Throwable -> L15
        int r1 = this.A00;     // Catch: Throwable -> L15
        if (r1 != 0) goto L11;
        I r2 = null;
    L12:
        this.A03 = r2;     // Catch: Throwable -> L15
        monitor-exit(r3);     // Catch: Throwable -> L15
        return r2;
    L11:
        I[] r4 = this.A0B;     // Catch: Throwable -> L15
        int r5 = r1 - 1;     // Catch: Throwable -> L15
        this.A00 = r5;     // Catch: Throwable -> L15
        r2 = r4[r5];     // Catch: Throwable -> L15
        goto L12
    L7:
        r0 = false;
    L15:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Xp != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Xr, O extends com.facebook.ads.redexgen.X.Xq, E extends java.lang.Exception> */
    public final O A0U() throws Exception {
        Object r1 = this.A07;
        monitor-enter(r1);
        A0L();     // Catch: Throwable -> L12
        if (this.A0A.isEmpty() == false) goto L9;
        monitor-exit(r1);     // Catch: Throwable -> L12
        return null;
    L9:
        O r0 = this.A0A.removeFirst();     // Catch: Throwable -> L12
        monitor-exit(r1);     // Catch: Throwable -> L12
        return r0;
    L12:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Xp != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Xr, O extends com.facebook.ads.redexgen.X.Xq, E extends java.lang.Exception> */
    public final void A0Y(int r5) {
        int r3 = 0;
        if (this.A00 != this.A0B.length) goto L8;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        I[] r2 = this.A0B;
        int r1 = r2.length;
    L6:
        if (r3 >= r1) goto L9;
        r2[r3].A09(r5);
        r3 = r3 + 1;
        goto L6
    L9:
        return;
    L8:
        r0 = false;
        goto L5
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Xp != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Xr, O extends com.facebook.ads.redexgen.X.Xq, E extends java.lang.Exception> */
    public final void A0Z(I inputBuffer) throws Exception {
        Object r1 = this.A07;
        monitor-enter(r1);
        A0L();     // Catch: Throwable -> L11
        if (inputBuffer != this.A03) goto L7;
        boolean r0 = true;
    L8:
        AbstractC3336Ha.A03(r0);     // Catch: Throwable -> L11
        this.A09.addLast(inputBuffer);     // Catch: Throwable -> L11
        A0K();     // Catch: Throwable -> L11
        this.A03 = null;     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return;
    L7:
        r0 = false;
    L11:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Xp != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Xr, O extends com.facebook.ads.redexgen.X.Xq, E extends java.lang.Exception> */
    public void A0a(O outputBuffer) {
        Object r1 = this.A07;
        monitor-enter(r1);
        A0O(outputBuffer);     // Catch: Throwable -> L7
        A0K();     // Catch: Throwable -> L7
        monitor-exit(r1);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Xp != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Xr, O extends com.facebook.ads.redexgen.X.Xq, E extends java.lang.Exception> */
    @Override // com.facebook.ads.redexgen.X.BB
    public final /* bridge */ /* synthetic */ Object A54() throws Exception {
        return A0S();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Xp != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Xr, O extends com.facebook.ads.redexgen.X.Xq, E extends java.lang.Exception> */
    @Override // com.facebook.ads.redexgen.X.BB
    public final /* bridge */ /* synthetic */ Object A55() throws Exception {
        return A0U();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Xp != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Xr, O extends com.facebook.ads.redexgen.X.Xq, E extends java.lang.Exception> */
    @Override // com.facebook.ads.redexgen.X.BB
    public final /* bridge */ /* synthetic */ void AEG(Object r1) throws Exception {
        A0Z((C3758Xr) r1);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Xp != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Xr, O extends com.facebook.ads.redexgen.X.Xq, E extends java.lang.Exception> */
    @Override // com.facebook.ads.redexgen.X.BB
    public final void AEV() {
        Object r1 = this.A07;
        monitor-enter(r1);
        this.A06 = true;     // Catch: Throwable -> L10
        this.A07.notify();     // Catch: Throwable -> L10
        monitor-exit(r1);     // Catch: Throwable -> L10
        this.A08.join();     // Catch: InterruptedException -> L8
        return;
    L8:
        Thread.currentThread().interrupt();
        return;
    L10:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Xp != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.Xr, O extends com.facebook.ads.redexgen.X.Xq, E extends java.lang.Exception> */
    @Override // com.facebook.ads.redexgen.X.BB
    public final void flush() {
        Object r1 = this.A07;
        monitor-enter(r1);
        this.A05 = true;     // Catch: Throwable -> L16
        this.A02 = 0;     // Catch: Throwable -> L16
        I r0 = this.A03;     // Catch: Throwable -> L16
        if (r0 == null) goto L9;
        A0N(r0);     // Catch: Throwable -> L16
        this.A03 = null;     // Catch: Throwable -> L16
    L9:
        if (this.A09.isEmpty() == true) goto L12;
        A0N(this.A09.removeFirst());     // Catch: Throwable -> L16
    L12:
        if (this.A0A.isEmpty() == true) goto L14;
        A0O(this.A0A.removeFirst());     // Catch: Throwable -> L16
        goto L12
    L14:
        monitor-exit(r1);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }
}
