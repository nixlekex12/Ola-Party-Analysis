package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class IS implements Choreographer.FrameCallback, Handler.Callback {
    public static byte[] A05;
    public static final IS A06 = null;
    public int A00;
    public Choreographer A01;
    public final Handler A02;
    public final HandlerThread A03;
    public volatile long A04;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 91);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A05() {
        A05 = new byte[]{105, 66, 69, 88, 79, 69, 77, 88, 75, 90, 66, 79, 88, 101, 93, 68, 79, 88, 16, 98, 75, 68, 78, 70, 79, 88};
    }

    static {
        A05();
        A06 = new IS();
    }

    public IS() {
        this.A04 = -9223372036854775807L;
        HandlerThread r0 = new HandlerThread(A01(0, 26, 113));
        this.A03 = r0;
        r0.start();
        Handler r1 = new Handler(r0.getLooper(), this);
        this.A02 = r1;
        r1.sendEmptyMessage(0);
    }

    public static IS A00() {
        return A06;
    }

    private void A02() {
        int r1 = this.A00 + 1;
        this.A00 = r1;
        if (r1 != 1) goto L6;
        this.A01.postFrameCallback(this);
        return;
    }

    private void A03() {
        this.A01 = Choreographer.getInstance();
    }

    private void A04() {
        int r0 = this.A00 - 1;
        this.A00 = r0;
        if (r0 != 0) goto L6;
        this.A01.removeFrameCallback(this);
        this.A04 = -9223372036854775807L;
        return;
    }

    public final void A06() {
        this.A02.sendEmptyMessage(1);
    }

    public final void A07() {
        this.A02.sendEmptyMessage(2);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long r4) {
        this.A04 = r4;
        this.A01.postFrameCallbackDelayed(this, 500);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message r3) {
        switch(r3.what) {
            case 0: goto L10;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        return false;
    L6:
        A04();
        return true;
    L8:
        A02();
        return true;
    L10:
        A03();
        return true;
    }
}
