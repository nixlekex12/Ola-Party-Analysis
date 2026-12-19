package com.facebook.ads.redexgen.X;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3723Wi implements DQ {
    public static byte[] A02;
    public MediaCodecInfo[] A00;
    public final int A01;

    static {
        A02();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 45);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A02 = new byte[]{3, -11, -13, 5, 2, -11, -67, 0, -4, -15, 9, -14, -15, -13, -5};
    }

    public C3723Wi(boolean r1) {
        this.A01 = r1 ? 1 : 0;
    }

    private void A01() {
        if (this.A00 != null) goto L6;
        this.A00 = new MediaCodecList(this.A01).getCodecInfos();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.DQ
    public final int A6U() {
        A01();
        return this.A00.length;
    }

    @Override // com.facebook.ads.redexgen.X.DQ
    public final MediaCodecInfo A6V(int r2) {
        A01();
        return this.A00[r2];
    }

    @Override // com.facebook.ads.redexgen.X.DQ
    public final boolean A9H(String r4, MediaCodecInfo.CodecCapabilities r5) {
        return r5.isFeatureSupported(A00(0, 15, 99));
    }

    @Override // com.facebook.ads.redexgen.X.DQ
    public final boolean AFf() {
        return true;
    }
}
