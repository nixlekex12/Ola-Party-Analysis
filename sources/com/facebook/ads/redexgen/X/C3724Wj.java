package com.facebook.ads.redexgen.X;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3724Wj implements DQ {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 89);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{-47, -60, -65, -64, -54, -118, -68, -47, -66};
    }

    public C3724Wj() {
    }

    public /* synthetic */ C3724Wj(DN r1) {
        this();
    }

    @Override // com.facebook.ads.redexgen.X.DQ
    public final int A6U() {
        return MediaCodecList.getCodecCount();
    }

    @Override // com.facebook.ads.redexgen.X.DQ
    public final MediaCodecInfo A6V(int r2) {
        return MediaCodecList.getCodecInfoAt(r2);
    }

    @Override // com.facebook.ads.redexgen.X.DQ
    public final boolean A9H(String r4, MediaCodecInfo.CodecCapabilities r5) {
        return A00(0, 9, 2).equals(r4);
    }

    @Override // com.facebook.ads.redexgen.X.DQ
    public final boolean AFf() {
        return false;
    }
}
