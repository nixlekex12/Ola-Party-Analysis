package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import com.facebook.ads.AdError;
import com.facebook.ads.S2SRewardedVideoAdExtendedListener;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3832aG extends C2I implements S2SRewardedVideoAdExtendedListener {
    public static byte[] A02;
    public final C3842aQ A00;
    public final C2F A01;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 24);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A02 = new byte[]{103, 96, 122, 113, 107, 124, 124, 97, 124, 113, 109, 97, 106, 107, 113, 101, 107, 119, 34, 37, Utf8.REPLACEMENT_BYTE, 52, 57, 61, 52, 61, 34, 47, 46, 36, 52, 47, 62, 57, 42, Utf8.REPLACEMENT_BYTE, 34, 36, 37, 52, 32, 46, 50, 62, 61, 60, 53, 45, 59, 60, 36, 51, 62, 59, 54, 51, 38, 59, 61, 60, 45, 38, 59, Utf8.REPLACEMENT_BYTE, 55, 45, 57, 55, 43, 74, 77, 75, 70, 92, 75, 75, 86, 75, 70, 84, 92, 74, 74, 88, 94, 92, 70, 82, 92, 64};
    }

    public C3832aG(String r1, C2K r2, C3842aQ r3, C2F r4) {
        super(r1, r2);
        this.A00 = r3;
        this.A01 = r4;
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdClicked(com.facebook.ads.Ad r5) {
        this.A00.ACJ(2104, this.A01, null);
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdLoaded(com.facebook.ads.Ad r7) {
        Bundle r4 = new Bundle();
        long r2 = this.A00.A0F();
        r4.putLong(A00(43, 26, 106), r2);
        int r3 = this.A01.A00;
        r4.putInt(A00(18, 25, 115), r3);
        this.A00.ACJ(AdError.BROKEN_MEDIA_ERROR_CODE, this.A01, r4);
    }

    @Override // com.facebook.ads.AdListener
    public final void onError(com.facebook.ads.Ad r5, AdError r6) {
        Bundle r3 = new Bundle();
        r3.putString(A00(69, 21, 1), r6.getErrorMessage());
        r3.putInt(A00(0, 18, 54), r6.getErrorCode());
        this.A00.ACJ(2103, this.A01, r3);
    }

    @Override // com.facebook.ads.AdListener
    public final void onLoggingImpression(com.facebook.ads.Ad r5) {
        this.A00.ACJ(2105, this.A01, null);
    }

    @Override // com.facebook.ads.S2SRewardedVideoAdListener
    public final void onRewardServerFailed() {
        this.A00.ACJ(3002, this.A01, null);
    }

    @Override // com.facebook.ads.S2SRewardedVideoAdListener
    public final void onRewardServerSuccess() {
        this.A00.ACJ(AdError.MEDIATION_ERROR_CODE, this.A01, null);
    }

    @Override // com.facebook.ads.RewardedVideoAdExtendedListener
    public final void onRewardedVideoActivityDestroyed() {
        this.A00.ACJ(2106, this.A01, null);
    }

    @Override // com.facebook.ads.RewardedVideoAdListener
    public final void onRewardedVideoClosed() {
        this.A00.ACJ(2110, this.A01, null);
    }

    @Override // com.facebook.ads.RewardedVideoAdListener
    public final void onRewardedVideoCompleted() {
        this.A00.ACJ(3000, this.A01, null);
    }
}
