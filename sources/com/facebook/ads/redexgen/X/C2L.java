package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import com.applovin.mediation.MaxErrorCodes;
import com.facebook.ads.AdExperienceType;
import com.facebook.ads.AdSettings;
import com.facebook.ads.RewardData;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.ads.internal.settings.MultithreadedBundleWrapper;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2L, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C2L {
    public static byte[] A00;
    public static String[] A01;

    public static String A06(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 122);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A07() {
        A00 = new byte[]{-17, -25, -22, -16, -25, -23, -50, -37, -37, -40, -21, -47, -28, -36, -40, -43, -49, -43, -32, -21, -32, -47, -33, -32, -21, -39, -37, -48, -47, -21, -41, -47, -27, -9, 4, 4, 1, 20, -2, 8, 20, -5, 10, 3, 3, -6, 1, 20, 1, 4, -4, -4, -6, -7, 42, 55, 55, 52, 71, 49, 59, 71, 61, 54, 49, 60, 65, 56, 69, 69, 66, 85, 67, Utf8.REPLACEMENT_BYTE, 78, 59, 58, 85, 55, 75, 58, Utf8.REPLACEMENT_BYTE, 59, 68, 57, 59, 85, 65, 59, 79, 57, 70, 70, 67, 86, 73, 77, 86, 61, 56, 64, 67, 86, 70, 69, 86, 58, 56, 58, Utf8.REPLACEMENT_BYTE, 60, 86, 61, 56, 64, 67, 76, 73, 60, 86, 66, 60, 80, -50, -31, -38, -48, -40, -47, -21, -33, -47, -32, -32, -43, -38, -45, -33, -21, -41, -47, -27, -27, -30, -11, -30, 0, -15, -13, -16, -28, -26, -12, -12, -22, -17, -24, 0, -16, -15, -11, -22, -16, -17, -12, 0, -28, -16, -10, -17, -11, -13, -6, 0, -20, -26, -6, 43, 40, 59, 40, 70, 55, 57, 54, 42, 44, 58, 58, 48, 53, 46, 70, 54, 55, 59, 48, 54, 53, 58, 70, 50, 44, 64, -55, -58, -39, -58, -28, -43, -41, -44, -56, -54, -40, -40, -50, -45, -52, -28, -44, -43, -39, -50, -44, -45, -40, -28, -40, -39, -58, -39, -54, -28, -48, -54, -34, -14, -13, -15, -2, -32, -29, -2, -28, -9, -17, -28, -15, -24, -28, -19, -30, -28, -2, -13, -8, -17, -28, 71, 72, 70, 83, 53, 56, 83, 61, 56, 83, Utf8.REPLACEMENT_BYTE, 57, 77, 60, 61, 59, 72, 42, 45, 72, 61, 46, 60, 61, 72, 61, 66, 57, 46, 72, 52, 46, 66, -23, -22, -24, -11, -40, -33, -38, -11, -26, -41, -17, -30, -27, -41, -38, -11, -31, -37, -17, 7, 8, 6, 19, -10, 8, 19, 8, 3, -1, -7, 2, 19, -7, 12, 8, 6, -11, 7, -43, -42, -44, -31, -59, -50, -53, -57, -48, -42, -31, -43, -58, -51, -31, -40, -57, -44, -43, -53, -47, -48, -21, -20, -22, -9, -35, -16, -20, -22, -39, -9, -32, -31, -26, -20, -21, -9, -29, -35, -15, -12, -11, -13, 0, -22, -17, -11, 0, -28, -30, -28, -23, -26, 0, -25, -19, -30, -24, -12, 0, 1, -1, 12, -6, -14, -15, -10, -18, 1, -10, -4, -5, 12, -15, -18, 1, -18, 12, -8, -14, 6, 57, 58, 56, 69, 51, 43, 42, 47, 39, 58, 47, 53, 52, 69, 57, 43, 56, 60, 47, 41, 43, 69, 49, 43, Utf8.REPLACEMENT_BYTE, 52, 53, 51, 64, 49, 45, 34, 36, 38, 46, 38, 47, 53, 64, 44, 38, 58};
    }

    static {
        A01 = new String[]{"WrFk0SRZaWHihd", "fPy0mByJ8yx934956QGB", "g2w1uQWwIR39u5", "pt5wAdKNxNbYnmh6FhOJDmdyWQTuXEAo", "0oNbDl9YVWCdicBGau", "qNPPB6iFKH", "NnJHVO1vLC9QtN9uNw1SMj1zPFME5Rgx", "8fLtOSF3VBMFUbvjmMamHOHsNTShHA1X"};
        A07();
    }

    public static Bundle A00(C31087f r4) {
        Bundle r3 = new Bundle();
        A08(r3, r4);
        String r1 = A06(123, 19, 18);
        Bundle data = A01(r4);
        r3.putBundle(r1, data);
        return r3;
    }

    public static Bundle A01(C31087f r6) {
        Bundle r5 = new Bundle();
        boolean r3 = AdSettings.isMixedAudience();
        r5.putBoolean(A06(67, 23, 124), r3);
        boolean r4 = AdInternalSettings.isExplicitTestMode();
        r5.putBoolean(A06(6, 27, 18), r4);
        String r7 = AdSettings.getTestAdType().getAdTypeString();
        if (r7 == null) goto L5;
        r5.putString(A06(272, 20, 111), r7);
    L5:
        MultithreadedBundleWrapper r8 = AdInternalSettings.sSettingsBundle;
        String adTypeString = A06(177, 27, 109);
        String[] r0 = r8.getStringArray(adTypeString);
        if (r0 == null) goto L8;
        r5.putStringArray(adTypeString, r0);
    L8:
        MultithreadedBundleWrapper r9 = AdInternalSettings.sSettingsBundle;
        String adTypeString2 = A06(142, 35, 39);
        Integer r1 = r9.getInteger(adTypeString2);
        if (r1 == null) goto L11;
        r5.putInt(adTypeString2, r1.intValue());
    L11:
        MultithreadedBundleWrapper r10 = AdInternalSettings.sSettingsBundle;
        String adTypeString3 = A06(MaxErrorCodes.NO_FILL, 33, 11);
        Integer r2 = r10.getInteger(adTypeString3);
        if (r2 == null) goto L14;
        r5.putInt(adTypeString3, r2.intValue());
    L14:
        MultithreadedBundleWrapper r11 = AdInternalSettings.sSettingsBundle;
        String adTypeString4 = A06(412, 25, 108);
        String r12 = r11.getString(adTypeString4, null);
        if (r12 == null) goto L18;
        r5.putString(adTypeString4, r12);
    L18:
        if (A01[3].charAt(31) == 'y') goto L22;
        String[] dpoArr = A01;
        dpoArr[7] = "XpPCLNEmMQwk6Xo71L4f47kqmhAOs7dk";
        r5.putBoolean(A06(54, 13, 110), LE.A05(r6));
        return r5;
    L22:
        throw new RuntimeException();
    }

    public static Bundle A02(String r5, AnonymousClass26 r6) {
        Bundle r4 = new Bundle();
        A08(r4, r6.A05());
        r4.putString(A06(437, 17, 103), r6.A0A());
        r4.putString(A06(259, 13, 122), r5);
        r4.putString(A06(292, 19, 28), r6.A07());
        r4.putString(A06(352, 19, 30), r6.A08());
        r4.putString(A06(390, 22, 51), r6.A09());
        String r3 = C2H.A01(r6.A0B());
        r4.putString(A06(371, 19, 39), r3);
        RewardData r0 = r6.A03();
        if (r0 == null) goto L5;
        C2M.A00(r4, r0);
    L5:
        Bundle r7 = A01(r6.A05());
        r4.putBundle(A06(123, 19, 18), r7);
        return r4;
    }

    public static Bundle A03(String r8, C2F r9) {
        Bundle r7 = new Bundle();
        A08(r7, r9.A0B);
        r7.putString(A06(437, 17, 103), r9.A0D);
        r7.putString(A06(259, 13, 122), r8);
        r7.putString(A06(292, 19, 28), r9.A05);
        r7.putString(A06(352, 19, 30), r9.A06);
        r7.putString(A06(390, 22, 51), r9.A07);
        AdExperienceType r3 = r9.A02;
        if (r3 == null) goto L5;
        r7.putString(A06(237, 22, 37), C2G.A02(r3));
    L5:
        r7.putBoolean(A06(90, 33, 125), r9.A08);
        RewardData r0 = r9.A03;
        if (r0 == null) goto L8;
        C2M.A00(r7, r0);
    L8:
        Bundle r6 = A01(r9.A0B);
        if (A01[4].length() == 31) goto L13;
        A01[7] = "v58AZGn4yW2MXgAwo8zd1tP5lhmEXT01";
        r7.putBundle(A06(123, 19, 18), r6);
        return r7;
    L13:
        throw new RuntimeException();
    }

    public static AnonymousClass26 A04(C3780Yn r9, Bundle r10, String r11) {
        String r8 = r10.getString(A06(437, 17, 103));
        String placement = A06(292, 19, 28);
        String r6 = r10.getString(placement);
        String placement2 = A06(352, 19, 30);
        String r5 = r10.getString(placement2);
        String placement3 = A06(390, 22, 51);
        String sdkVersion = r10.getString(placement3);
        String placement4 = A06(330, 22, 8);
        String r7 = r10.getString(placement4);
        String placement5 = A06(123, 19, 18);
        Bundle r3 = r10.getBundle(placement5);
        if (r3 != null) goto L5;
        r3 = new Bundle();
    L5:
        if (r8 == null) goto L10;
    L6:
        AnonymousClass26 r4 = new AnonymousClass26(r9, null, r8, new C3837aL(r11, r7, r3));
        r4.A0I(r5);
        r4.A0H(r6);
        r4.A0J(sdkVersion);
        String placement6 = A06(371, 19, 39);
        r4.A0K(C2H.A02(r10.getString(placement6)));
        RewardData r0 = C2M.A01(r10);
        if (r0 == null) goto L9;
        r4.A0F(r0);
    L9:
        return r4;
    L10:
        r8 = A06(0, 0, 88);
        goto L6
    }

    public static C2F A05(C3780Yn r11, Bundle r12, String r13) {
        String r9 = r12.getString(A06(437, 17, 103));
        String rvPlacement = A06(292, 19, 28);
        String r7 = r12.getString(rvPlacement);
        String rvPlacement2 = A06(90, 33, 125);
        boolean r6 = r12.getBoolean(rvPlacement2);
        String rvPlacement3 = A06(352, 19, 30);
        String adExperienceType = r12.getString(rvPlacement3);
        String rvPlacement4 = A06(390, 22, 51);
        String mediationData = r12.getString(rvPlacement4);
        String rvPlacement5 = A06(237, 22, 37);
        String r10 = r12.getString(rvPlacement5);
        String rvPlacement6 = A06(330, 22, 8);
        String r8 = r12.getString(rvPlacement6);
        String rvPlacement7 = A06(123, 19, 18);
        Bundle r3 = r12.getBundle(rvPlacement7);
        if (r3 != null) goto L5;
        r3 = new Bundle();
    L5:
        if (r9 == null) goto L10;
    L6:
        C2F r1 = new C2F(r11, r9, null, new C3837aL(r13, r8, r3));
        r1.A06 = adExperienceType;
        r1.A05 = r7;
        r1.A08 = r6;
        r1.A02 = C2G.A00(r10);
        r1.A07 = mediationData;
        RewardData r0 = C2M.A01(r12);
        if (r0 == null) goto L9;
        r1.A03 = r0;
    L9:
        return r1;
    L10:
        r9 = A06(0, 0, 88);
        goto L6
    }

    public static void A08(Bundle r4, C31087f r5) {
        r4.putString(A06(330, 22, 8), A06(0, 6, 63));
        r4.putBoolean(A06(33, 21, 59), AnonymousClass84.A0I(r5));
        if (AbstractC3371Ik.A0B(r5) == false) goto L6;
        String r3 = new C6S().A03(r5);
        String bidderTokenExtras = A06(311, 19, 58);
        r4.putString(bidderTokenExtras, r3);
        return;
    }
}
