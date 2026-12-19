package com.facebook.ads.internal.exoplayer2.thirdparty.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.view.Surface;
import com.facebook.ads.redexgen.X.AbstractC3336Ha;
import com.facebook.ads.redexgen.X.IF;
import com.facebook.ads.redexgen.X.IK;
import com.facebook.ads.redexgen.X.IL;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class DummySurface extends Surface {
    public static int A03;
    public static boolean A04;
    public static byte[] A05;
    public boolean A00;
    public final boolean A01;
    public final IL A02;

    static {
        A04();
    }

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 19);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A05 = new byte[]{75, 73, 66, 81, 75, 86, 90, 81, 126, 124, 97, 122, 107, 109, 122, 107, 106, 81, 109, 97, 96, 122, 107, 96, 122, 9, 11, 0, 19, 7, 4, 30, 19, Utf8.REPLACEMENT_BYTE, 57, 62, 42, 45, 47, 41, 32, 41, Utf8.REPLACEMENT_BYTE, Utf8.REPLACEMENT_BYTE, 19, 47, 35, 34, 56, 41, 52, 56, 46, 21, 8, 14, 11, 11, 20, 9, 15, 30, 31, 91, 11, 9, 18, 20, 9, 91, 15, 20, 91, 58, 43, 50, 91, 23, 30, 13, 30, 23, 91, 74, 76, 51, Utf8.REPLACEMENT_BYTE, 90, 93, 94, 91, 19, 28, 22, 0, 29, 27, 22, 92, 26, 19, 0, 22, 5, 19, 0, 23, 92, 4, 0, 92, 26, 27, 21, 26, 45, 2, 23, 0, 20, 29, 0, 31, 19, 28, 17, 23, 117, 103, 107, 117, 115, 104, 97};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static synchronized boolean A05(Context r4) {
        monitor-enter(DummySurface.class);
        boolean r2 = true;
        if (A04 == false) goto L7;
    L11:
        if (A03 != 0) goto L15;
        r2 = false;
    L15:
        monitor-exit(DummySurface.class);
        return r2;
    L7:
        if (IF.A02 >= 24) goto L9;
        int r0 = 0;
    L10:
        A03 = r0;     // Catch: Throwable -> L17
        A04 = true;     // Catch: Throwable -> L17
        goto L11
    L9:
        r0 = A00(r4);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }

    public DummySurface(IL r1, SurfaceTexture r2, boolean r3) {
        super(r2);
        this.A02 = r1;
        this.A01 = r3;
    }

    public /* synthetic */ DummySurface(IL r1, SurfaceTexture r2, boolean r3, IK r4) {
        this(r1, r2, r3);
    }

    public static int A00(Context r5) {
        if (IF.A02 >= 26) goto L10;
        if (A02(127, 7, 21).equals(IF.A05) == false) goto L7;
    L8:
        return 0;
    L7:
        if (A02(85, 6, 120).equals(IF.A06) == true) goto L8;
    L10:
        if (IF.A02 < 26) goto L12;
    L14:
        String r3 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
        if (r3 != null) goto L18;
        return 0;
    L18:
        if (r3.contains(A02(0, 25, 29)) == true) goto L21;
        return 0;
    L21:
        if (r3.contains(A02(25, 27, 95)) == false) goto L24;
        return 1;
    L24:
        return 2;
    L12:
        if (r5.getPackageManager().hasSystemFeature(A02(91, 36, 97)) == true) goto L14;
        return 0;
    }

    public static DummySurface A01(Context r2, boolean r3) {
        A03();
        int r1 = 0;
        if (r3 == true) goto L5;
    L6:
        boolean r0 = true;
    L7:
        AbstractC3336Ha.A04(r0);
        IL r4 = new IL();
        if (r3 == false) goto L11;
        r1 = A03;
    L11:
        return r4.A04(r1);
    L5:
        if (A05(r2) == true) goto L6;
        r0 = false;
        goto L7
    }

    public static void A03() {
        if (IF.A02 < 17) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException(A02(52, 33, LocationRequest.PRIORITY_LOW_POWER));
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        IL r1 = this.A02;
        monitor-enter(r1);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.A00 == true) goto L7;
        this.A02.A05();     // Catch: Throwable -> L9
        this.A00 = true;     // Catch: Throwable -> L9
    L7:
        monitor-exit(r1);     // Catch: Throwable -> L9
    }
}
