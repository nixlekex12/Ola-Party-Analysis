package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.view.View;
import com.facebook.ads.NativeAdBase;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum LI extends Enum<LI> {
    public static int A02;
    public static byte[] A03;
    public static final /* synthetic */ LI[] A04 = null;
    public static final LI A05 = null;
    public static final LI A06 = null;
    public static final LI A07 = null;
    public static final LI A08 = null;
    public static final LI A09 = null;
    public static final LI A0A = null;
    public static final LI A0B = null;
    public static final LI A0C = null;
    public static final LI A0D = null;
    public static final LI A0E = null;
    public static final LI A0F = null;
    public static final LI A0G = null;
    public static final LI A0H = null;
    public static final LI A0I = null;
    public static final LI A0J = null;
    public final int A00;
    public final NativeAdBase.NativeComponentTag A01;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 61);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A03 = new byte[]{-9, -4, 2, -13, 0, -4, -17, -6, 13, -17, -14, 13, -16, -3, -14, 7, -81, -76, -70, -85, -72, -76, -89, -78, -59, -89, -86, -59, -87, -89, -78, -78, -59, -70, -75, -59, -89, -87, -70, -81, -75, -76, -116, -111, -105, -120, -107, -111, -124, -113, -94, -124, -121, -94, -122, -117, -110, -116, -122, -120, -106, -94, -116, -122, -110, -111, -56, -51, -45, -60, -47, -51, -64, -53, -34, -64, -61, -34, -62, -50, -43, -60, -47, -34, -56, -52, -64, -58, -60, -53, -48, -42, -57, -44, -48, -61, -50, -31, -61, -58, -31, -53, -59, -47, -48, -58, -53, -47, -62, -49, -53, -66, -55, -36, -66, -63, -36, -54, -62, -63, -58, -66, -105, -100, -94, -109, -96, -100, -113, -102, -83, -113, -110, -83, -99, -98, -94, -105, -99, -100, -95, -83, -92, -105, -109, -91, -28, -23, -17, -32, -19, -23, -36, -25, -6, -36, -33, -6, -18, -22, -34, -28, -36, -25, -6, -34, -22, -23, -17, -32, -13, -17, -60, -55, -49, -64, -51, -55, -68, -57, -38, -68, -65, -38, -50, -48, -67, -49, -60, -49, -57, -64, -8, -3, 3, -12, 1, -3, -16, -5, 14, -16, -13, 14, 3, -8, 3, -5, -12, -96, -91, -85, -100, -87, -91, -104, -93, -74, -104, -89, -96, -74, -85, -90, -90, -74, -93, -90, -82, -22, -17, -11, -26, -13, -17, -30, -19, 0, -17, -16, 0, -28, -19, -22, -28, -20, -70, -65, -59, -74, -61, -65, -78, -67, -48, -65, -64, -48, -59, -78, -72, -5, 0, 6, -9, 4, 0, -13, -2, 17, 0, 7, -2, -2, 17, 8, -5, -9, 9, -48, -43, -37, -52, -39, -43, -56, -45, -26, -34, -39, -42, -43, -50, -26, -37, -56, -50, -26, -54, -45, -56, -38, -38};
    }

    static {
        A02();
        LI r19 = new LI(A01(246, 15, 52), 0, 0);
        A0H = r19;
        LI r18 = new LI(A01(229, 17, 100), 1, 1);
        A0G = r18;
        LI r17 = new LI(A01(209, 20, 26), 2, 2);
        A0F = r17;
        LI r14 = new LI(A01(279, 24, 74), 3, 3);
        A0J = r14;
        LI r13 = new LI(A01(261, 18, 117), 4, 4);
        A0I = r13;
        LI r12 = new LI(A01(89, 16, 69), 5, 5, NativeAdBase.NativeComponentTag.AD_ICON);
        A09 = r12;
        LI r11 = new LI(A01(192, 17, 114), 6, 6, NativeAdBase.NativeComponentTag.AD_TITLE);
        A0E = r11;
        LI r10 = new LI(A01(66, 23, 66), 7, 7, NativeAdBase.NativeComponentTag.AD_COVER_IMAGE);
        A08 = r10;
        LI r9 = new LI(A01(172, 20, 62), 8, 8, NativeAdBase.NativeComponentTag.AD_SUBTITLE);
        A0D = r9;
        LI r8 = new LI(A01(0, 16, 113), 9, 9, NativeAdBase.NativeComponentTag.AD_BODY);
        A05 = r8;
        LI r7 = new LI(A01(16, 26, 41), 10, 10, NativeAdBase.NativeComponentTag.AD_CALL_TO_ACTION);
        A06 = r7;
        LI r6 = new LI(A01(146, 26, 94), 11, 11, NativeAdBase.NativeComponentTag.AD_SOCIAL_CONTEXT);
        A0C = r6;
        LI r5 = new LI(A01(42, 24, 6), 12, 12, NativeAdBase.NativeComponentTag.AD_CHOICES_ICON);
        A07 = r5;
        LI r4 = new LI(A01(LocationRequest.PRIORITY_NO_POWER, 17, 64), 13, 13, NativeAdBase.NativeComponentTag.AD_MEDIA);
        A0A = r4;
        LI r15 = new LI(A01(122, 24, 17), 14, 12, NativeAdBase.NativeComponentTag.AD_OPTIONS_VIEW);
        A0B = r15;
        A04 = new LI[]{r19, r18, r17, r14, r13, r12, r11, r10, r9, r8, r7, r6, r5, r4, r15};
        A02 = -1593835521;
    }

    public LI(String r2, int r3, int r4) {
        super(r2, r3);
        this.A00 = r4;
        this.A01 = null;
    }

    public LI(String r1, int r2, int r3, NativeAdBase.NativeComponentTag r4) {
        super(r1, r2);
        this.A00 = r3;
        this.A01 = r4;
    }

    public static LI A00(NativeAdBase.NativeComponentTag r5) {
        LI[] r4 = values();
        int r3 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L8;
        LI r1 = r4[r2];
        if (r1.A01 == r5) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r1;
    L8:
        return null;
    }

    public static void A03(View r2, NativeAdBase.NativeComponentTag r3) {
        LI internalTag = A00(r3);
        if (r2 == null) goto L9;
        if (internalTag != null) goto L6;
        return;
    L6:
        if (Build.VERSION.SDK_INT <= 4) goto L11;
        r2.setTag(A02, r3);
        return;
    L11:
        return;
    }

    public static void A04(View r2, LI r3) {
        if (r2 == null) goto L8;
        if (r3 != null) goto L5;
        return;
    L5:
        if (Build.VERSION.SDK_INT <= 4) goto L10;
        r2.setTag(A02, r3);
        return;
    L10:
        return;
    }

    public final int A05() {
        return this.A00;
    }

    public static LI valueOf(String r1) {
        return (LI) Enum.valueOf(LI.class, r1);
    }

    public static LI[] values() {
        return (LI[]) A04.clone();
    }
}
