package com.facebook.ads.redexgen.X;

import com.facebook.ads.ExtraHints;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.RewardedVideoAd;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3432Kz {
    public static byte[] A00;

    static {
        A04();
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 39);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A00 = new byte[]{121, 123, 110, 111, -120, 119, 126, 118, -120, 106, 109, 124, -120, 119, 120, -120, 108, 113, 106, 114, 119, -71, -73, -55, -71, -73, -70, -69, -70, -75, -73, -70, -25, -6, -10, -12, -29, -31, -26, -29, -10, -29, -82, -81, -76, -70, -71, -58, -57, -58, -69, -64, -71, -63, -58, -67, -68, -73, -71, -68, -53, -8, -6};
    }

    public C3432Kz() {
    }

    public static int A00(C3780Yn r3, int r4) {
        return KE.A00(r3).getInt(A01(0, 21, 2), r4);
    }

    public static String A02(C3780Yn r5, String r6) {
        int r7 = A00(r5, -1);
        if (r7 != (-1)) goto L8;
        return null;
    L8:
        return new ExtraHints.Builder().extraData(A03(r6, A01(47, 14, 49), Integer.valueOf(r7))).build().getHints();
    L6:
        return null;
    }

    public static String A03(String r5, String r6, Object r7) throws JSONException {
        String r4 = A01(61, 2, 86);
        if (r5 != null) goto L6;
    L4:
        JSONObject r0 = new JSONObject(r4);
        r0.put(r6, r7);
        String extraData = r0.toString();
        return extraData;
    L6:
        JSONObject r3 = new JSONObject(r5);
        String extraData2 = A01(42, 5, 31);
        JSONObject r8 = r3.getJSONObject(extraData2);
        String extraData3 = A01(32, 10, 91);
        r4 = r8.optString(extraData3, r4);
        goto L4
    }

    public static boolean A05(String r5) throws JSONException {
        if (r5 != null) goto L5;
        return false;
    L5:
        if (new JSONObject(new JSONObject(r5).getJSONObject(A01(42, 5, 31)).optString(A01(32, 10, 91), A01(61, 2, 86))).optBoolean(A01(21, 11, 47), false) == false) goto L9;
        return true;
    L9:
        return false;
    }

    public final InterstitialAd A06(C3780Yn r7, String r8, String r9) {
        if (r7 != null) goto L8;
        return null;
    L8:
        InterstitialAd r4 = new InterstitialAd(r7, r8);     // Catch: JSONException -> L7
        r4.setExtraHints(new ExtraHints.Builder().extraData(A03(r9, A01(21, 11, 47), true)).build());     // Catch: JSONException -> L7
        return r4;
    L7:
        return null;
    }

    public final RewardedVideoAd A07(C3780Yn r7, String r8, String r9) {
        if (r7 != null) goto L8;
        return null;
    L8:
        RewardedVideoAd r4 = new RewardedVideoAd(r7, r8);     // Catch: JSONException -> L7
        r4.setExtraHints(new ExtraHints.Builder().extraData(A03(r9, A01(21, 11, 47), true)).build());     // Catch: JSONException -> L7
        return r4;
    L7:
        return null;
    }

    public final void A08(C3780Yn r5, boolean r6) {
        int r3 = 0;
        String r2 = A01(0, 21, 2);
        if (r6 == true) goto L5;
        int lastNonChainedAds = KE.A00(r5).getInt(r2, 0);
        r3 = lastNonChainedAds + 1;
    L5:
        KE.A00(r5).edit().putInt(r2, r3).apply();
    }

    public final boolean A09(C3780Yn r4, String r5, int r6) {
        if (r6 > 0) goto L13;
        return false;
    L13:
        if (A05(r5) == true) goto L11;
        int lastNonChainedAds = A00(r4, r6 - 1);     // Catch: JSONException -> L12
        if (lastNonChainedAds < (r6 - 1)) goto L15;
        return true;
    L15:
        return false;
    L11:
        return false;
    }
}
