package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class F1 {
    public static String[] A04;
    public final int A00;
    public final C3276Eo A01;
    public final long A02;
    public final CopyOnWriteArrayList<F0> A03;

    static {
        A04 = new String[]{"XHo", "ubtbrXFiKU0aMD9WZdFFXMvL5SNCKhBD", "k9cdhOGQS1oEdCdR21VeueSE4nGT", "BZNadIlHUT8LbNbZ8qdMYncW4fXCJJFh", "22DNreJXUwzG5I9t9ymbmjKefjfUTWMr", "OkM0GcBH5aVjMNZagw1JqhxPR8ijdnHI", "ik3Hzc9el9B7KCBCFVHKN4tCPL2D2JGF", "0FgMGgJ2UsG2ZcXwt2m5OtQLezKmVI44"};
    }

    public F1() {
        this(new CopyOnWriteArrayList(), 0, null, 0);
    }

    public F1(CopyOnWriteArrayList<F0> r1, int r2, C3276Eo r3, long r4) {
        this.A03 = r1;
        this.A00 = r2;
        this.A01 = r3;
        this.A02 = r4;
    }

    private long A00(long r6) {
        long r3 = C9W.A01(r6);
        if (r3 != (-9223372036854775807L)) goto L5;
        return -9223372036854775807L;
    L5:
        long mediaTimeMs = this.A02;
        return mediaTimeMs + r3;
    }

    private void A01(Handler r3, Runnable r4) {
        if (r3.getLooper() != Looper.myLooper()) goto L6;
        r4.run();
        return;
    L6:
        r3.post(r4);
    }

    public final F1 A02(int r7, C3276Eo r8, long r9) {
        return new F1(this.A03, r7, r8, r9);
    }

    public final void A03() {
        if (this.A01 == null) goto L9;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        Iterator<F0> r3 = this.A03.iterator();
    L7:
        if (r3.hasNext() == false) goto L10;
        F0 r1 = r3.next();
        F4 listener = r1.A01;
        A01(r1.A00, new RunnableC3279Er(this, listener));
        goto L7
    L10:
        return;
    L9:
        r0 = false;
        goto L5
    }

    public final void A04() {
        if (this.A01 == null) goto L9;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        String[] r2 = A04;
        String r1 = r2[4];
        String r3 = r2[1];
        if (r1.charAt(4) != r3.charAt(4)) goto L8;
        String[] r4 = A04;
        r4[4] = "rYA4ryMG3XFm73cnSWA4HWNW3HUxv7KC";
        r4[1] = "1YJ2rSWw51hvYcz1kikUBhJeKIWd76IZ";
        Iterator<F0> r5 = this.A03.iterator();
    L12:
        if (r5.hasNext() == false) goto L14;
        F0 listenerAndHandler = r5.next();
        F4 r6 = listenerAndHandler.A01;
        A01(listenerAndHandler.A00, new RunnableC3280Es(this, r6));
        goto L12
    L14:
        return;
    L8:
        throw new RuntimeException();
    L9:
        r0 = false;
        goto L5
    }

    public final void A05() {
        if (this.A01 == null) goto L9;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        Iterator<F0> r3 = this.A03.iterator();
    L7:
        if (r3.hasNext() == false) goto L10;
        F0 r1 = r3.next();
        F4 listener = r1.A01;
        A01(r1.A00, new RunnableC3285Ex(this, listener));
        goto L7
    L10:
        return;
    L9:
        r0 = false;
        goto L5
    }

    public final void A06(int r13, Format r14, int r15, Object r16, long r17) {
        A0C(new F3(1, r13, r14, r15, r16, A00(r17), -9223372036854775807L));
    }

    public final void A07(Handler r3, F4 r4) {
        if (r3 == null) goto L7;
        if (r4 == null) goto L7;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A03(r0);
        this.A03.add(new F0(r3, r4));
        return;
    L7:
        r0 = false;
        goto L5
    }

    public final void A08(F2 r5, F3 r6) {
        Iterator<F0> r3 = this.A03.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        F0 r0 = r3.next();
        F4 listener = r0.A01;
        A01(r0.A00, new RunnableC3283Ev(this, listener, r5, r6));
        goto L4
    }

    public final void A09(F2 r5, F3 r6) {
        Iterator<F0> r3 = this.A03.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        F0 r0 = r3.next();
        F4 listener = r0.A01;
        A01(r0.A00, new RunnableC3282Eu(this, listener, r5, r6));
        goto L4
    }

    public final void A0A(F2 r5, F3 r6) {
        Iterator<F0> r3 = this.A03.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        F0 r0 = r3.next();
        F4 listener = r0.A01;
        A01(r0.A00, new RunnableC3281Et(this, listener, r5, r6));
        goto L4
    }

    public final void A0B(F2 r10, F3 r11, IOException r12, boolean r13) {
        Iterator<F0> r1 = this.A03.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        F0 r0 = r1.next();
        F4 r4 = r0.A01;
        A01(r0.A00, new RunnableC3284Ew(this, r4, r10, r11, r12, r13));
        goto L4
    }

    public final void A0C(F3 r5) {
        Iterator<F0> r3 = this.A03.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        F0 r0 = r3.next();
        F4 listener = r0.A01;
        A01(r0.A00, new RunnableC3287Ez(this, listener, r5));
        goto L4
    }

    public final void A0D(F4 r4) {
        Iterator<F0> r2 = this.A03.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        F0 listenerAndHandler = r2.next();
        if (listenerAndHandler.A01 != r4) goto L4;
        this.A03.remove(listenerAndHandler);
        goto L4
    }

    public final void A0E(C3335Gy r22, int r23, int r24, Format r25, int r26, Object r27, long r28, long r30, long r32) {
        A0A(new F2(r22, r32, 0, 0), new F3(r23, r24, r25, r26, r27, A00(r28), A00(r30)));
    }

    public final void A0F(C3335Gy r22, int r23, int r24, Format r25, int r26, Object r27, long r28, long r30, long r32, long r34, long r36) {
        A08(new F2(r22, r32, r34, r36), new F3(r23, r24, r25, r26, r27, A00(r28), A00(r30)));
    }

    public final void A0G(C3335Gy r22, int r23, int r24, Format r25, int r26, Object r27, long r28, long r30, long r32, long r34, long r36) {
        A09(new F2(r22, r32, r34, r36), new F3(r23, r24, r25, r26, r27, A00(r28), A00(r30)));
    }

    public final void A0H(C3335Gy r22, int r23, int r24, Format r25, int r26, Object r27, long r28, long r30, long r32, long r34, long r36, IOException r38, boolean r39) {
        A0B(new F2(r22, r32, r34, r36), new F3(r23, r24, r25, r26, r27, A00(r28), A00(r30)), r38, r39);
    }
}
