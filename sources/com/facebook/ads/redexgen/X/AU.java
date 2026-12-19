package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AU {
    public static byte[] A02;
    public static final AU A03 = null;
    public final int A00;
    public final int[] A01;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 1);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A02 = new byte[]{95, 83, -90, -88, -93, -93, -94, -91, -89, -104, -105, 120, -95, -106, -94, -105, -100, -95, -102, -90, 112, 110, -94, -111, -106, -100, 112, -114, -99, -114, -113, -106, -103, -106, -95, -106, -110, -96, -120, -102, -114, -91, 112, -107, -114, -101, -101, -110, -103, 112, -100, -94, -101, -95, 106, -122, -116, -103, -113, -99, -102, -108, -113, 89, -104, -112, -113, -108, -116, 89, -116, -114, -97, -108, -102, -103, 89, 115, 111, 120, 116, -118, 108, -128, 111, 116, 122, -118, 123, 119, -128, 114, -93, -80, -90, -76, -79, -85, -90, 112, -81, -89, -90, -85, -93, 112, -89, -70, -74, -76, -93, 112, -125, -105, -122, -117, -111, -95, -110, -114, -105, -119, -95, -107, -106, -125, -106, -121, 126, -117, -127, -113, -116, -122, -127, 75, -118, -126, -127, -122, 126, 75, -126, -107, -111, -113, 126, 75, 98, 107, 96, 108, 97, 102, 107, 100, 112, 127, -116, -126, -112, -115, -121, -126, 76, -117, -125, -126, -121, 127, 76, -125, -106, -110, -112, 127, 76, 107, 95, 118, 125, 97, 102, 95, 108, 108, 99, 106, 125, 97, 109, 115, 108, 114};
    }

    static {
        A03();
        A03 = new AU(new int[]{2}, 2);
    }

    public AU(int[] r2, int r3) {
        if (r2 == null) goto L7;
        int[] r0 = Arrays.copyOf(r2, r2.length);
        this.A01 = r0;
        Arrays.sort(r0);
    L5:
        this.A00 = r3;
        return;
    L7:
        this.A01 = new int[0];
        goto L5
    }

    public static AU A00(Context r3) {
        return A01(AbstractC3430Kx.A00(r3, null, new IntentFilter(A02(56, 36, 42))));
    }

    public static AU A01(Intent r5) {
        if (r5 == null) goto L6;
        if (r5.getIntExtra(A02(92, 36, 65), 0) == 0) goto L6;
        return new AU(r5.getIntArrayExtra(A02(org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3, 29, 28)), r5.getIntExtra(A02(157, 37, 29), 0));
    L6:
        return A03;
    }

    public final boolean A04(int r2) {
        if (Arrays.binarySearch(this.A01, r2) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof AU) == true) goto L8;
        return false;
    L8:
        AU r5 = (AU) r4;
        if (Arrays.equals(this.A01, r5.A01) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.A00 != r5.A00) goto L13;
        return true;
    }

    public final int hashCode() {
        return this.A00 + (Arrays.hashCode(this.A01) * 31);
    }

    public final String toString() {
        return A02(21, 34, 44) + this.A00 + A02(0, 21, 50) + Arrays.toString(this.A01) + A02(55, 1, 40);
    }
}
