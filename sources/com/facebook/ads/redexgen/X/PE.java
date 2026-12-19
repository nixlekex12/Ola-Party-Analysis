package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.inmobi.commons.core.configs.CrashConfig;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class PE {
    public static byte[] A00;
    public static String[] A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 22 out of bounds for length 17
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static WebResourceResponse A00(C3780Yn r12, WebResourceRequest r13, Uri r14, String r15, HashMap<String, String> r16) throws IOException {
        String r6 = A02(85, 5, 49);
        C3701Vj r1 = R0.A05(r12.A01()).A0F(r12);
        C30856c.A0H(r12, r14.toString());
        PF r17 = new PF(r12.A01(), r14, r1);     // Catch: IOException -> L34
        int r4 = r17.available();
        if (r4 > 0) goto L8;
        A05(r12, 1, new Pair[]{new Pair(A02(61, 9, 77), String.valueOf(r4))});
        return null;
    L8:
        String r0 = A03(r13.getRequestHeaders());
        if (r0 != null) goto L37;
        r12.A0E().A5O();
        A06(r16, r4);
        return new WebResourceResponse(r15, null, CrashConfig.DEFAULT_MAX_NO_OF_LINES, A02(44, 2, 15), r16, r17);
    L37:
        PD r7 = A01(r0);     // Catch: NumberFormatException -> L29
        boolean r8 = r7.A03;
        if (A01[7].charAt(0) == '8') goto L28;
        String[] r2 = A01;
        r2[5] = "V65aPOMRpqA07";
        r2[6] = "uUbGIz9l3eQBVw2CYc6n";
        if (r8 == true) goto L21;
        Pair[] r5 = new Pair[1];
        if (r7.A02 == null) goto L20;
        String r9 = r7.A02;
    L18:
        r5[0] = new Pair(A02(94, 5, 44), r9);
        A05(r12, 0, r5);
        return null;
    L20:
        r9 = A02(90, 4, 76);
        goto L18
    L21:
        int r10 = r7.A01;
        if (r7.A00 != (-1)) goto L26;
        int r11 = r4 - 1;
    L24:
        A06(r16, r4);
        r16.put(A02(31, 13, 81), A02(75, 6, 17) + r10 + A02(1, 1, 52) + r11 + A02(2, 1, 110) + r4);
        r12.A0E().A5O();
        return new WebResourceResponse(r15, null, 206, A02(46, 15, 36), r16, r17);
    L26:
        r11 = r7.A00;
        goto L24
    L28:
        throw new RuntimeException();
    L29:
        e = move-exception;
        A05(r12, 3, new Pair[]{new Pair(r6, e.toString())});
        return null;
    L34:
        e = move-exception;
        A05(r12, 2, new Pair[]{new Pair(r6, e.toString())});
        return null;
    }

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 91);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A00 = new byte[]{-119, -68, -8, -14, -50, -16, -16, -14, -3, 1, -70, -33, -18, -5, -12, -14, 0, -46, -2, -3, 3, -12, -3, 3, -68, -37, -12, -3, -10, 3, -9, -17, 27, 26, 32, 17, 26, 32, -39, -2, 13, 26, 19, 17, -71, -75, -49, -32, -15, -13, -24, -32, -21, -97, -62, -18, -19, -13, -28, -19, -13, 9, 30, 9, 17, 20, 9, 10, 20, 13, -7, 16, 11, -4, 10, -50, -27, -32, -47, -33, -116, 4, 16, 5, 6, -15, -2, -2, -5, -2, 21, 28, 19, 19, -7, -24, -11, -18, -20};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static void A05(C3780Yn r5, int r6, Pair<String, String>[] r7) {
        JSONObject r4 = new JSONObject();
        r4.put(A02(81, 4, 70), r6);     // Catch: JSONException -> L8
        int r3 = r7.length;     // Catch: JSONException -> L8
        int r2 = 0;
    L4:
        if (r2 >= r3) goto L6;
        Pair<String, String> r0 = r7[r2];     // Catch: JSONException -> L8
        r4.put((String) r0.first, r0.second);     // Catch: JSONException -> L8
        r2 = r2 + 1;     // Catch: JSONException -> L8
    L6:
        String r1 = r4.toString();
        r5.A0E().A5N(r1);
    }

    static {
        A01 = new String[]{"CXRchRuqobcH0303RF", "0PvsG2xJSmQLgGTcWH9EYe7sEgRs7pRt", "Ep2muPcKb5OPprn584rkOKVS7ZwPor7u", "ESdTFl6hgzo0PrNou", "ifIc3126Iu24LMQAqXU9MKX3mrrg1qWL", "gYyPZy3RrUjZ7", "cRp6DEQTFSLuVCLvwOm8", "Iag0U1Rq9Q0ZydVPffrz8fjunI2ky4CH"};
        A04();
    }

    public static PD A01(String r7) {
        int r5 = 0;
        if (r7 != null) goto L6;
        PD parseResult = new PD();
        parseResult.A03 = false;
        parseResult.A02 = null;
        return parseResult;
    L6:
        String[] r6 = r7.split(A02(3, 1, 90));
        if (r6.length < 2) goto L10;
        String r3 = r6[0].toLowerCase(Locale.US).trim();
        if (A02(70, 5, 60).equals(r3) == false) goto L10;
        if (r6[1].trim().split(A02(0, 1, 2)).length == 1) goto L16;
        PD r0 = new PD();
        r0.A03 = false;
        r0.A02 = r7;
        return r0;
    L16:
        String[] ranges = r6[1].trim().split(A02(1, 1, 52));
        PD r2 = new PD();
        r2.A03 = true;
        r2.A02 = r7;
        if (TextUtils.isEmpty(ranges[0]) == true) goto L19;
        r5 = Integer.parseInt(ranges[0]);
    L19:
        r2.A01 = r5;
        int r1 = -1;
        if (ranges.length > 1) goto L22;
        r2.A00 = -1;
    L25:
        return r2;
    L22:
        if (TextUtils.isEmpty(ranges[1]) == true) goto L24;
        r1 = Integer.parseInt(ranges[1]);
    L24:
        r2.A00 = r1;
    L10:
        PD r4 = new PD();
        r4.A03 = false;
        r4.A02 = r7;
        return r4;
    }

    public static String A03(Map<String, String> r6) {
        Iterator<String> r5 = r6.keySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        String r4 = r5.next();
        String r3 = r4.toLowerCase(Locale.US);
        if (A02(94, 5, 44).equals(r3) == false) goto L4;
        return r6.get(r4);
    L9:
        return null;
    }

    public static void A06(HashMap<String, String> r4, int r5) {
        r4.put(A02(4, 13, 50), A02(70, 5, 60));
        r4.put(A02(17, 14, 52), String.valueOf(r5));
    }
}
