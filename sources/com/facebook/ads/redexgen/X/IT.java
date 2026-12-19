package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.WindowManager;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class IT {
    public static byte[] A0C;
    public static String[] A0D;
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public boolean A08;
    public final WindowManager A09;
    public final IR A0A;
    public final IS A0B;

    public static String A02(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A0C, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = (r7[r8] - r6) - 91;
        if (A0D[5].length() != 13) goto L8;
        A0D[2] = "fcjVOHbVEUruwwj";
        r7[r8] = (byte) r3;
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A04() {
        A0C = new byte[]{-13, -8, 2, -1, -5, -16, 8, 29, 15, 20, 10, 21, 29};
    }

    static {
        A0D = new String[]{"xjDjhxCoR5E9PaR", "vpLFoDls1yXd", "vp7lX6ix760xQFA", "plC", "mnLR5dwnrEQUmTikV", "t5Nzngx1C9ROF", "WJjUxBMWNKZwORVrQ", "T20oC"};
        A04();
    }

    public IT() {
        this(null);
    }

    public IT(Context r5) {
        IR r3 = null;
        if (r5 == null) goto L14;
        r5 = r5.getApplicationContext();
        this.A09 = (WindowManager) r5.getSystemService(A02(7, 6, 75));
    L6:
        if (this.A09 != null) goto L8;
        this.A0A = null;
        this.A0B = null;
    L11:
        this.A06 = -9223372036854775807L;
        this.A07 = -9223372036854775807L;
        return;
    L8:
        if (IF.A02 < 17) goto L10;
        r3 = A01(r5);
    L10:
        this.A0A = r3;
        this.A0B = IS.A00();
        goto L11
    L14:
        this.A09 = null;
        goto L6
    }

    public static long A00(long r5, long r7, long r9) {
        long vsyncCount = r9 * ((r5 - r7) / r9);
        long r8 = r7 + vsyncCount;
        if (r5 > r8) goto L9;
        long r3 = r8 - r9;
    L6:
        if ((r8 - r5) >= (r5 - r3)) goto L14;
        return r8;
    L14:
        return r3;
    L9:
        r3 = r8;
        if (A0D[5].length() != 13) goto L12;
        A0D[7] = "KRnDU";
        r8 = r8 + r9;
        goto L6
    L12:
        throw new RuntimeException();
    }

    private IR A01(Context r4) {
        DisplayManager r1 = (DisplayManager) r4.getSystemService(A02(0, 7, 52));
        if (r1 != null) goto L7;
        return null;
    L7:
        return new IR(this, r1);
    }

    private void A03() {
        Display defaultDisplay = this.A09.getDefaultDisplay();
        if (defaultDisplay == null) goto L6;
        long r2 = (long) (1.0E9d / ((double) defaultDisplay.getRefreshRate()));
        this.A06 = r2;
        this.A07 = (r2 * 80) / 100;
        return;
    }

    public static /* synthetic */ void A05(IT r0) {
        r0.A03();
    }

    private boolean A06(long r6, long r8) {
        long r7 = r6 - this.A04;
        long elapsedFrameTimeNs = this.A05;
        if (Math.abs((r8 - elapsedFrameTimeNs) - r7) <= 20000000) goto L6;
        return true;
    L6:
        return false;
    }

    public final long A07(long r19, long r21) {
        long r6 = 1000 * r19;
        long r14 = r6;
        long r2 = r21;
        if (this.A08 == false) goto L13;
        if (r19 == this.A02) goto L7;
        this.A01++;
        this.A00 = this.A03;
    L7:
        long r0 = this.A01;
        if (r0 < 6) goto L23;
        long r4 = this.A00 + ((r6 - this.A04) / r0);
        if (A06(r4, r21) == false) goto L21;
        this.A08 = false;
        goto L13
    L21:
        r2 = (this.A05 + r4) - this.A04;
        r14 = r4;
        goto L13
    L23:
        if (A06(r6, r21) == false) goto L13;
        this.A08 = false;
    L13:
        if (this.A08 == true) goto L15;
        this.A04 = r6;
        this.A05 = r21;
        this.A01 = 0;
        this.A08 = true;
    L15:
        this.A02 = r19;
        this.A03 = r14;
        IS r7 = this.A0B;
        if (r7 == null) goto L27;
        long r5 = this.A06;
        if (A0D[2].length() != 15) goto L20;
        A0D[3] = "GMIC0";
        if (r5 == (-9223372036854775807L)) goto L27;
        long r8 = r7.A04;
        if (r8 != (-9223372036854775807L)) goto L32;
        return r2;
    L32:
        return A00(r2, r8, this.A06) - this.A07;
    L20:
        throw new RuntimeException();
    L27:
        return r2;
    }

    public final void A08() {
        if (this.A09 == null) goto L9;
        IR r0 = this.A0A;
        if (r0 == null) goto L7;
        r0.A01();
    L7:
        this.A0B.A07();
        return;
    }

    public final void A09() {
        this.A08 = false;
        if (this.A09 == null) goto L9;
        this.A0B.A06();
        IR r0 = this.A0A;
        if (r0 == null) goto L7;
        r0.A00();
    L7:
        A03();
        return;
    }
}
