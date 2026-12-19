package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdPlacementType;
import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum EnumC3390Jg extends Enum<EnumC3390Jg> {
    public static byte[] A01;
    public static final /* synthetic */ EnumC3390Jg[] A02 = null;

    @Deprecated
    public static final EnumC3390Jg A03 = null;
    public static final EnumC3390Jg A04 = null;
    public static final EnumC3390Jg A05 = null;
    public static final EnumC3390Jg A06 = null;
    public static final EnumC3390Jg A07 = null;
    public static final EnumC3390Jg A08 = null;
    public static final EnumC3390Jg A09 = null;
    public static final EnumC3390Jg A0A = null;
    public static final EnumC3390Jg A0B = null;
    public static final EnumC3390Jg A0C = null;
    public static final EnumC3390Jg A0D = null;
    public static final EnumC3390Jg A0E = null;
    public static final EnumC3390Jg A0F = null;
    public static final EnumC3390Jg A0G = null;
    public static final EnumC3390Jg A0H = null;
    public static final EnumC3390Jg A0I = null;
    public static final EnumC3390Jg A0J = null;
    public final int A00;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 60);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A01 = new byte[]{-104, -117, -98, -109, -96, -113, -87, 124, 127, 122, -55, -68, -49, -60, -47, -64, -38, -67, -68, -55, -55, -64, -51, -92, -105, -86, -97, -84, -101, -75, -85, -92, -95, -92, -91, -83, -92, -45, -58, -40, -62, -45, -59, -58, -59, -32, -41, -54, -59, -58, -48, -52, -59, -62, -59, -58, -50, -59, -61, -65, -52, -69, -82, -63, -74, -61, -78, -52, -71, -82, -69, -79, -64, -80, -82, -67, -78, -52, -98, -93, -52, -90, -54, -58, -45, -62, -75, -56, -67, -54, -71, -45, -60, -61, -58, -56, -58, -75, -67, -56, -45, -83, -45, -91, -86, -25, -29, -16, -33, -46, -27, -38, -25, -42, -16, -28, -30, -26, -46, -29, -42, -16, -62, -16, -62, -51, -55, -42, -55, -68, -50, -72, -55, -69, -68, -69, -42, -51, -64, -69, -68, -58, -19, -37, -40, -20, -33, -37, -19, -11, -40, -41, -28, -28, -37, -24, -11, -56, -53, -58, -85, -103, -106, -86, -99, -103, -85, -77, -106, -107, -94, -94, -103, -90, -77, -119, -124, -69, -87, -90, -70, -83, -87, -69, -61, -90, -91, -78, -78, -87, -74, -61, -99, -108, -80, -98, -101, -81, -94, -98, -80, -72, -101, -102, -89, -89, -98, -85, -72, -91, -98, -96, -102, -100, -78, -109, -127, 126, -110, -123, -127, -109, -101, -123, -118, -112, -127, -114, -113, -112, -123, -112, -123, 125, -120, -101, -124, -117, -114, -123, -106, -117, -118, -112, 125, -120, -28, -46, -49, -29, -42, -46, -28, -20, -42, -37, -31, -46, -33, -32, -31, -42, -31, -42, -50, -39, -20, -31, -50, -49, -39, -46, -31, -96, -114, -117, -97, -110, -114, -96, -88, -110, -105, -99, -114, -101, -100, -99, -110, -99, -110, -118, -107, -88, -98, -105, -108, -105, -104, -96, -105, -59, -77, -80, -60, -73, -77, -59, -51, -73, -68, -62, -77, -64, -63, -62, -73, -62, -73, -81, -70, -51, -60, -77, -64, -62, -73, -79, -81, -70};
    }

    static {
        A02();
        EnumC3390Jg r20 = new EnumC3390Jg(A01(51, 7, 59), 0, 0);
        A07 = r20;
        EnumC3390Jg r19 = new EnumC3390Jg(A01(194, 21, 29), 1, 4);
        A0F = r19;
        EnumC3390Jg r18 = new EnumC3390Jg(A01(160, 17, 24), 2, 5);
        A0D = r18;
        EnumC3390Jg r17 = new EnumC3390Jg(A01(177, 17, 40), 3, 6);
        A0E = r17;
        EnumC3390Jg r14 = new EnumC3390Jg(A01(142, 18, 90), 4, 7);
        A0C = r14;
        EnumC3390Jg r13 = new EnumC3390Jg(A01(273, 28, 13), 5, 100);
        A0I = r13;
        EnumC3390Jg r12 = new EnumC3390Jg(A01(215, 31, 0), 6, 101);
        A0G = r12;
        EnumC3390Jg r11 = new EnumC3390Jg(A01(301, 29, 50), 7, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        A0J = r11;
        EnumC3390Jg r10 = new EnumC3390Jg(A01(246, 27, 81), 8, 103);
        A0H = r10;
        EnumC3390Jg r9 = new EnumC3390Jg(A01(23, 14, 26), 9, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        A05 = r9;
        EnumC3390Jg r8 = new EnumC3390Jg(A01(10, 13, 63), 10, 500);
        A04 = r8;
        EnumC3390Jg r7 = new EnumC3390Jg(A01(82, 23, 56), 11, 800);
        A09 = r7;
        EnumC3390Jg r6 = new EnumC3390Jg(A01(58, 24, 49), 12, 801);
        A08 = r6;
        EnumC3390Jg r5 = new EnumC3390Jg(A01(LocationRequest.PRIORITY_NO_POWER, 20, 85), 13, 802);
        A0A = r5;
        EnumC3390Jg r4 = new EnumC3390Jg(A01(125, 17, 59), 14, 803);
        A0B = r4;
        EnumC3390Jg r3 = new EnumC3390Jg(A01(0, 10, 14), 15, 201);
        A03 = r3;
        EnumC3390Jg r15 = new EnumC3390Jg(A01(37, 14, 69), 16, 400);
        A06 = r15;
        A02 = new EnumC3390Jg[]{r20, r19, r18, r17, r14, r13, r12, r11, r10, r9, r8, r7, r6, r5, r4, r3, r15};
    }

    public EnumC3390Jg(String r1, int r2, int r3) {
        super(r1, r2);
        this.A00 = r3;
    }

    public static EnumC3390Jg A00(int r5) {
        EnumC3390Jg[] r4 = values();
        int r3 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L8;
        EnumC3390Jg r1 = r4[r2];
        if (r1.A00 == r5) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r1;
    L8:
        return null;
    }

    public final int A03() {
        return this.A00;
    }

    public final AdPlacementType A04() {
        switch(C3389Jf.A00[ordinal()]) {
            case 1: goto L13;
            case 2: goto L13;
            case 3: goto L13;
            case 4: goto L13;
            case 5: goto L11;
            case 6: goto L11;
            case 7: goto L11;
            case 8: goto L11;
            case 9: goto L9;
            case 10: goto L9;
            case 11: goto L9;
            case 12: goto L9;
            case 13: goto L7;
            case 14: goto L7;
            default: goto L5;
        };
    L5:
        return AdPlacementType.UNKNOWN;
    L7:
        return AdPlacementType.REWARDED_VIDEO;
    L9:
        return AdPlacementType.INTERSTITIAL;
    L11:
        return AdPlacementType.BANNER;
    L13:
        return AdPlacementType.NATIVE;
    }

    public static EnumC3390Jg valueOf(String r1) {
        return (EnumC3390Jg) Enum.valueOf(EnumC3390Jg.class, r1);
    }

    public static EnumC3390Jg[] values() {
        return (EnumC3390Jg[]) A02.clone();
    }
}
