package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.dto.AdCookieData;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.android.HwBuildEx;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.pushsvc.BuildConfig;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okio.Utf8;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8T, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8T {
    public static byte[] A0F;
    public static final AdPlacementType A0G = null;
    public static final String A0H = null;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public AdPlacementType A0B;
    public List<AdCookieData> A0C;
    public boolean A0D;
    public final long A0E;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public C8T(Map<String, String> r8) {
        this.A01 = -1;
        this.A00 = -1;
        this.A0B = A0G;
        this.A03 = 1;
        this.A0A = 0;
        this.A04 = 0;
        this.A05 = 20;
        this.A08 = 0;
        this.A09 = 1000;
        this.A06 = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
        this.A07 = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        this.A02 = BuildConfig.VERSION_CODE;
        this.A0D = false;
        this.A0C = null;
        this.A0E = System.currentTimeMillis();
        Iterator<Map.Entry<String, String>> r6 = r8.entrySet().iterator();
    L4:
        if (r6.hasNext() == false) goto L63;
        Map.Entry<String, String> r3 = r6.next();
        String r5 = r3.getKey();
        switch(r5.hashCode()) {
            case -1561601017: goto L61;
            case -856794442: goto L58;
            case -726276175: goto L55;
            case -634541425: goto L52;
            case -553208868: goto L49;
            case 3575610: goto L46;
            case 700812481: goto L43;
            case 858630459: goto L40;
            case 986744879: goto L37;
            case 1085444827: goto L34;
            case 1183549815: goto L31;
            case 1503616961: goto L28;
            case 2002133996: goto L25;
            default: goto L7;
        };
    L7:
        byte r0 = -1;
    L8:
        switch(r0) {
            case 0: goto L21;
            case 1: goto L20;
            case 2: goto L19;
            case 3: goto L18;
            case 4: goto L17;
            case 5: goto L16;
            case 6: goto L15;
            case 7: goto L14;
            case 8: goto L13;
            case 9: goto L12;
            case 10: goto L11;
            case 11: goto L10;
            case 12: goto L64;
            default: goto L4;
        };
    L64:
        this.A07 = Integer.parseInt(r3.getValue());     // Catch: NumberFormatException -> L23
    L23:
        this.A07 = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        goto L4
    L10:
        this.A06 = Integer.parseInt(r3.getValue());
        goto L4
    L11:
        this.A09 = Integer.parseInt(r3.getValue());
        goto L4
    L12:
        this.A08 = Integer.parseInt(r3.getValue());
        goto L4
    L13:
        this.A00 = Integer.parseInt(r3.getValue());
        goto L4
    L14:
        this.A01 = Integer.parseInt(r3.getValue());
        goto L4
    L15:
        this.A0D = Boolean.valueOf(r3.getValue()).booleanValue();
        goto L4
    L16:
        this.A02 = Integer.parseInt(r3.getValue());
        goto L4
    L17:
        this.A05 = Integer.parseInt(r3.getValue());
        goto L4
    L18:
        this.A04 = Integer.parseInt(r3.getValue());
        goto L4
    L19:
        this.A0A = Integer.parseInt(r3.getValue());
        goto L4
    L20:
        this.A03 = Integer.parseInt(r3.getValue());
        goto L4
    L21:
        this.A0B = AdPlacementType.fromString(r3.getValue());
        goto L4
    L25:
        if (r5.equals(A01(83, 15, 59)) == false) goto L7;
        r0 = 7;
        goto L8
    L28:
        if (r5.equals(A01(67, 16, 3)) == false) goto L7;
        r0 = 8;
        goto L8
    L31:
        if (r5.equals(A01(168, 31, 73)) == false) goto L7;
        r0 = 9;
        goto L8
    L34:
        if (r5.equals(A01(98, 7, 62)) == false) goto L7;
        r0 = 3;
        goto L8
    L37:
        if (r5.equals(A01(141, 27, 73)) == false) goto L7;
        r0 = 12;
        goto L8
    L40:
        if (r5.equals(A01(225, 24, 94)) == false) goto L7;
        r0 = 2;
        goto L8
    L43:
        if (r5.equals(A01(41, 26, 72)) == false) goto L7;
        r0 = 1;
        goto L8
    L46:
        if (r5.equals(A01(137, 4, 17)) == false) goto L7;
        r0 = 0;
        goto L8
    L49:
        if (r5.equals(A01(0, 9, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY)) == false) goto L7;
        r0 = 6;
        goto L8
    L52:
        if (r5.equals(A01(9, 32, 87)) == false) goto L7;
        r0 = 5;
        goto L8
    L55:
        if (r5.equals(A01(122, 15, 35)) == false) goto L7;
        r0 = 11;
        goto L8
    L58:
        if (r5.equals(A01(199, 26, 64)) == false) goto L7;
        r0 = 10;
        goto L8
    L61:
        if (r5.equals(A01(LocationRequest.PRIORITY_NO_POWER, 17, 70)) == false) goto L7;
        r0 = 4;
        goto L8
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0F, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 114);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A0F = new byte[]{119, 117, 119, 124, 113, 117, 118, 120, 113, 76, 75, 83, 68, 73, 76, 65, 68, 81, 76, 74, 75, 122, 65, 80, 87, 68, 81, 76, 74, 75, 122, 76, 75, 122, 86, 64, 70, 74, 75, 65, 86, 87, 83, 84, 101, 76, 83, 95, 77, 91, 88, 83, 86, 83, 78, 67, 101, 74, 95, 72, 89, 95, 84, 78, 91, 93, 95, 1, 29, 16, 18, 20, 28, 20, 31, 5, 46, 25, 20, 24, 22, 25, 5, 57, 37, 40, 42, 44, 36, 44, 39, 61, 22, 62, 32, 45, 61, 33, 62, 41, 42, 62, 41, Utf8.REPLACEMENT_BYTE, 36, 70, 81, 82, 70, 81, 71, 92, 107, 64, 92, 70, 81, 71, 92, 91, 88, 80, 35, 52, 32, 36, 52, 34, 37, 14, 37, 56, 60, 52, 62, 36, 37, 23, 26, 19, 6, 77, 82, 95, 94, 84, 100, 79, 82, 86, 94, 100, 75, 84, 87, 87, 82, 85, 92, 100, 82, 85, 79, 94, 73, 77, 90, 87, 77, 82, 94, 76, 90, 89, 82, 87, 82, 79, 66, 100, 88, 83, 94, 88, 80, 100, 82, 85, 82, 79, 82, 90, 87, 100, 95, 94, 87, 90, 66, 68, 91, 87, 69, 83, 80, 91, 94, 91, 70, 75, 109, 81, 90, 87, 81, 89, 109, 91, 92, 70, 87, 64, 68, 83, 94, 90, 69, 73, 91, 77, 78, 69, 64, 69, 88, 85, 115, 79, 68, 73, 79, 71, 115, 88, 69, 79, 71, 73, 94};
    }

    static {
        A02();
        A0H = C8T.class.getSimpleName();
        A0G = AdPlacementType.UNKNOWN;
    }

    public static C8T A00(JSONObject r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        Iterator<String> r3 = r4.keys();
        HashMap r2 = new HashMap();
    L7:
        if (r3.hasNext() == false) goto L10;
        String r1 = r3.next();
        r2.put(r1, String.valueOf(r4.opt(r1)));
        goto L7
    L10:
        return new C8T(r2);
    }

    public final int A03() {
        return this.A02 * 1000;
    }

    public final int A04() {
        return this.A03;
    }

    public final int A05() {
        return this.A06;
    }

    public final int A06() {
        return this.A07;
    }

    public final int A07() {
        return this.A08;
    }

    public final int A08() {
        return this.A09;
    }

    public final int A09() {
        return this.A0A;
    }

    public final long A0A() {
        return this.A04 * 1000;
    }

    public final long A0B() {
        return this.A05 * 1000;
    }

    public final long A0C() {
        return this.A0E;
    }

    public final AdPlacementType A0D() {
        return this.A0B;
    }

    public final boolean A0E() {
        return this.A0D;
    }
}
