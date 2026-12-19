package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3395Jl {
    public static byte[] A04;
    public static String[] A05;
    public final EnumC3394Jk A00;
    public final Long A01;
    public final String A02;
    public final String A03;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public C3395Jl(C31087f r14, String r15, String r16, EnumC3390Jg r17) throws C3387Jc {
        String r9 = A01(270, 21, 101);
        String r8 = A01(291, 11, 100);
        String r10 = A01(247, 14, 65);
        String r6 = A01(310, 4, 74);
        String r4 = A01(302, 8, 85);
        if (TextUtils.isEmpty(r15) == false) goto L35;
        this.A00 = EnumC3394Jk.A03;
        this.A01 = null;
        this.A03 = null;
        this.A02 = null;
        return;
    L35:
        JSONObject r1 = new JSONObject(r15);     // Catch: JSONException -> L32
        switch(C3393Jj.A00[EnumC3394Jk.valueOf(r1.getString(r6).toUpperCase()).ordinal()]) {
            case 1: goto L10;
            default: goto L9;
        };     // Catch: JSONException -> L32
    L10:
        this.A00 = EnumC3394Jk.A02;     // Catch: JSONException -> L32
        Long r7 = Long.valueOf(r1.getString(A01(241, 6, 45)));     // Catch: JSONException -> L32
        this.A01 = r7;     // Catch: JSONException -> L32
        if (r1.has(r10) == false) goto L24;
        this.A02 = r1.getString(r10);     // Catch: JSONException -> L32
    L13:
        this.A03 = r1.getString(A01(261, 9, 2));     // Catch: JSONException -> L32
        if (r1.getString(r8).equals(r14.A04().A8I()) == false) goto L31;
        if (r1.getString(r9).equals(r16) == false) goto L29;
        HashSet r0 = new HashSet(Arrays.asList(new Integer[]{Integer.valueOf(EnumC3390Jg.A0G.A03()), Integer.valueOf(EnumC3390Jg.A0J.A03()), Integer.valueOf(EnumC3390Jg.A0H.A03()), Integer.valueOf(EnumC3390Jg.A0I.A03())}));     // Catch: JSONException -> L32
        if (r1.getInt(r4) != r17.A03()) goto L20;
        return;
    L20:
        if (r0.contains(Integer.valueOf(r1.getInt(r4))) == false) goto L26;
        if (r0.contains(Integer.valueOf(r17.A03())) == false) goto L26;
        return;
    L26:
        throw new C3387Jc(AdErrorType.BID_IMPRESSION_MISMATCH, String.format(Locale.US, A01(LocationRequest.PRIORITY_LOW_POWER, 48, 77), new Object[]{r7, Integer.valueOf(r1.getInt(r4)), r17}));     // Catch: JSONException -> L32
    L29:
        throw new C3387Jc(AdErrorType.BID_IMPRESSION_MISMATCH, String.format(Locale.US, A01(54, 50, 34), new Object[]{r7, r1.getString(r9), r16}));     // Catch: JSONException -> L32
    L31:
        throw new C3387Jc(AdErrorType.BID_IMPRESSION_MISMATCH, String.format(Locale.US, A01(0, 54, 78), new Object[]{r7, r1.getString(r8), r14.A04().A8I()}));     // Catch: JSONException -> L32
    L24:
        this.A02 = null;     // Catch: JSONException -> L32
        goto L13
    L9:
        throw new C3387Jc(AdErrorType.BID_PAYLOAD_ERROR, A01(210, 28, 16) + r1.getString(r6));     // Catch: JSONException -> L32
    L32:
        e = move-exception;
        r14.A07().A9a(A01(238, 3, 37), C8A.A0P, new C8B(e));
        throw new C3387Jc(AdErrorType.BID_PAYLOAD_ERROR, A01(152, 18, 27), e);
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 99);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A04 = new byte[]{-13, 26, 21, -47, -42, 21, -47, 23, 32, 35, -47, 4, -11, -4, -47, 39, 22, 35, 36, 26, 32, 31, -47, -42, 36, -47, 19, 22, 26, 31, 24, -47, 38, 36, 22, 21, -47, 32, 31, -47, 4, -11, -4, -47, 39, 22, 35, 36, 26, 32, 31, -47, -42, 36, -57, -18, -23, -91, -86, -23, -91, -21, -12, -9, -91, -11, -15, -26, -24, -22, -14, -22, -13, -7, -91, -86, -8, -91, -25, -22, -18, -13, -20, -91, -6, -8, -22, -23, -91, -12, -13, -91, -11, -15, -26, -24, -22, -14, -22, -13, -7, -91, -86, -8, -14, 25, 20, -48, -43, 20, -48, 22, 31, 34, -48, 36, 21, 29, 32, 28, 17, 36, 21, -48, -43, 35, -48, 18, 21, 25, 30, 23, -48, 37, 35, 21, 20, -48, 31, 30, -48, 36, 21, 29, 32, 28, 17, 36, 21, -48, -43, 35, -57, -20, -12, -33, -22, -25, -30, -98, -64, -25, -30, -50, -33, -9, -22, -19, -33, -30, 15, 32, 40, 43, 39, 28, 47, 32, -37, -32, 46, -37, 36, 46, -37, 41, 42, 47, -37, 49, 28, 39, 36, 31, -37, 29, 28, 41, 41, 32, 45, -37, 47, 32, 40, 43, 39, 28, 47, 32, -56, -31, -26, -24, -29, -29, -30, -27, -25, -40, -41, -109, -75, -36, -41, -61, -44, -20, -33, -30, -44, -41, -109, -25, -20, -29, -40, -109, -23, -8, -15, -14, -7, -12, -17, -7, -12, 6, 13, 8, 3, 24, 13, 17, 9, 3, 24, 19, 15, 9, 18, -55, -54, -37, -50, -56, -54, -60, -50, -55, 58, 45, 59, 55, 52, 62, 45, 44, 39, 56, 52, 41, 43, 45, 53, 45, 54, 60, 39, 49, 44, 58, 43, 50, 38, 61, 44, 57, 58, 48, 54, 53, 44, 29, 37, 40, 36, 25, 44, 29, 33, 38, 29, 18};
    }

    static {
        A05 = new String[]{"YPLhW1YthHwH", "C5pYKBzTNFhaTyoOn8CLtRZjld8VucJT", "nwsPGMG6WiL6DBh0FHrHZ0R5IXcuLobJ", "gK87iCVuQY9qRaZHEz4I1", "yLpaI56t1HZbTv34O8DVm8KvrNdbdGTz", "u7C3r8DCX9eoMUGzC5EwjUGrObNKQaYD", "hw4dG9XbulEGH2HnH1CXedNx1Lx9pLFE", "teiwDyYVI0VIQpP4hHHpy5xIPHWhYAA5"};
        A02();
    }

    public C3395Jl() {
        this.A00 = EnumC3394Jk.A03;
        this.A01 = null;
        this.A03 = null;
        this.A02 = null;
    }

    public static EnumC3390Jg A00(String r4) throws C3387Jc {
        return EnumC3390Jg.A00(new JSONObject(r4).getInt(A01(302, 8, 85)));
    L4:
        e = move-exception;
        throw new C3387Jc(AdErrorType.BID_PAYLOAD_ERROR, A01(152, 18, 27), e);
    }

    public static void A03(EnumC3390Jg r6) throws C3387Jc {
        if (EnumC3390Jg.A0F.equals(r6) == false) goto L5;
        return;
    L5:
        if (EnumC3390Jg.A0D.equals(r6) == false) goto L7;
        return;
    L7:
        if (EnumC3390Jg.A0E.equals(r6) == false) goto L9;
        return;
    L9:
        if (EnumC3390Jg.A0C.equals(r6) == false) goto L12;
        return;
    L12:
        throw new C3387Jc(AdErrorType.BID_IMPRESSION_MISMATCH, String.format(Locale.US, A01(170, 40, 88), new Object[]{Integer.valueOf(r6.A03())}));
    }

    public final String A04() {
        Long r0 = this.A01;
        if (r0 != null) goto L6;
        return null;
    L6:
        String r3 = r0.toString();
        if (A05[5].charAt(0) == 'P') goto L11;
        A05[2] = "nWWGWN2JOSzWcz2EKeaa2WFuGi6FMoRa";
        return r3;
    L11:
        throw new RuntimeException();
    }

    public final String A05() {
        return this.A02;
    }

    public final boolean A06() {
        if (this.A00 == EnumC3394Jk.A03) goto L6;
        return true;
    L6:
        return false;
    }
}
