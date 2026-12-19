package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;
import javax.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class SY {
    public static byte[] A03;
    public static String[] A04;
    public BlockingDeque<SZ> A00;
    public final int A01;

    @Nullable
    public final String A02;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ LocationRequest.PRIORITY_LOW_POWER);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static String A05(List<Long> r4) {
        StringBuilder r3 = new StringBuilder();
        Iterator<Long> r2 = r4.iterator();
    L4:
        if (r2.hasNext() == false) goto L7;
        A09(r3, A00(r2.next().longValue()));
        goto L4
    L7:
        return A03(r3.toString());
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static String A07(Map<String, Object> r1) {
        return new JSONObject(r1).toString();
    }

    public static void A08() {
        A03 = new byte[]{92, 95, 94, 89, 88, 91, 90, 85, 84, 87, 86, 81, 80, 83, 82, 77, 76, 79, 78, 73, 72, 75, 74, 69, 68, 71, 124, 127, 126, 121, 120, 123, 122, 117, 116, 119, 118, 113, 112, 115, 114, 109, 108, 111, 110, 105, 104, 107, 106, 101, 100, 103, 45, 44, 47, 46, 41, 40, 43, 42, 37, 36, 54, 50, 48, 51, 33, 55, 22, 55, 62, 38, 51, 45, 123, 42, 13, 57, 40, 37, 35, 57, 9, 54, 58, 40, 62, 61, 51, 58, 106, 111, 19, 27, 21, 15, 47, 19, 9, 18, 24, 51, 18, 127, 101, 64, 127, 115, 97, 119, 116, 122, 115, 35, 38, 104, 123, 108, 109, 119, 113, 112, 22, 79, 8, 31, 31, 79, 87, 79, 62, 36, 55, 40, 50, 40, 53, 46, 40, 40, 41, 50, 32, 44, 53, 50, 46, 44, 61, 79, 16};
    }

    static {
        A04 = new String[]{"VT4fMDut957REDv81Zf67ZRXVgx5T5a8", "r", "Z8Owoyb", "FnQ4OiwpcdZoDsiJ2m5WJ2Um26YCJsc9", "WRxJAxd2kL6ougEGyIG1Du6QramXeho", "YseYEaNGGUDDQ4eQqZOUPTvdjgKCIPcf", "c4hktFWkJWdy9he8EQ0DeAgF43U5wP0s", "DRA64HFd"};
        A08();
    }

    public SY(@Nullable String r2) {
        this(r2, AdError.SERVER_ERROR_CODE);
    }

    public SY(@Nullable String r2, int r3) {
        this.A02 = r2;
        this.A01 = r3;
        this.A00 = new LinkedBlockingDeque();
    }

    public static long A00(long r3) {
        return (r3 << 1) ^ (r3 >> 63);
    }

    public static long A01(List<SZ> r11, int r12, int r13) {
        HashMap r6 = new HashMap();
        int r3 = r12 + 1;
    L4:
        if (r3 >= (r12 + r13)) goto L18;
        long r9 = r11.get(r3).A03();
        long r7 = r11.get(r3).A01();
        if (r6.containsKey(Long.valueOf(r9)) == false) goto L15;
        r6.put(Long.valueOf(r9), Integer.valueOf(((Integer) r6.get(Long.valueOf(r9))).intValue() + 1));
    L9:
        if (r6.containsKey(Long.valueOf(r7)) == false) goto L12;
        r6.put(Long.valueOf(r7), Integer.valueOf(((Integer) r6.get(Long.valueOf(r7))).intValue() + 1));
    L11:
        r3 = r3 + 1;
        goto L4
    L12:
        Long r4 = Long.valueOf(r7);
        int i = A04[2].length();
        if (i == 25) goto L17;
        String[] r2 = A04;
        r2[6] = "1vNPfVBSY4dOMHCgW1yzfdLMrSn5bdwR";
        r2[0] = "JWbjY4s0cXOj2VlFs0Pom5JqAlb5V7T0";
        r6.put(r4, 1);
        goto L11
    L17:
        throw new RuntimeException();
    L15:
        r6.put(Long.valueOf(r9), 1);
        goto L9
    L18:
        long r5 = 3333;
        int baseCountMax = 0;
        Iterator r8 = r6.entrySet().iterator();
    L20:
        if (r8.hasNext() == false) goto L24;
        Map.Entry r1 = (Map.Entry) r8.next();
        int r0 = ((Integer) r1.getValue()).intValue();
        if (baseCountMax >= r0) goto L20;
        baseCountMax = r0;
        r5 = ((Long) r1.getKey()).longValue();
        goto L20
    L24:
        int baseCountMax2 = r12 + 1;
    L26:
        if (baseCountMax2 >= (r12 + r13)) goto L32;
        r11.get(baseCountMax2).A09(r11.get(baseCountMax2).A03() - r5);
        r11.get(baseCountMax2).A07(r11.get(baseCountMax2).A01() - r5);
        if (A04[7].length() == 7) goto L31;
        A04[4] = "Qmxl";
        baseCountMax2 = baseCountMax2 + 1;
        goto L26
    L31:
        throw new RuntimeException();
    L32:
        return r5;
    }

    public static String A03(String r10) {
        String r7 = A02(0, 64, 117);
        StringBuilder r6 = new StringBuilder(r10);
        StringBuilder r5 = new StringBuilder();
        StringBuilder p = new StringBuilder();
        int r11 = r6.length() % 3;
        if (r11 <= 0) goto L10;
    L4:
        if (r11 >= 3) goto L10;
        String[] r2 = A04;
        String r1 = r2[6];
        String r3 = r2[0];
        if (r1.charAt(27) != r3.charAt(27)) goto L8;
        A04[2] = "LfiGB0y4";
        p.append('=');
        r6.append(0);
        r11 = r11 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L10:
        int n3 = 0;
    L12:
        if (n3 >= r6.length()) goto L14;
        int r4 = ((r6.charAt(n3) << 16) + (r6.charAt(n3 + 1) << '\b')) + r6.charAt(n3 + 2);
        int r8 = (r4 >> 18) & 63;
        int n4 = (r4 >> 12) & 63;
        int n2 = (r4 >> 6) & 63;
        StringBuilder sb = r5.append(r7.charAt(r8));
        sb.append(r7.charAt(n4)).append(r7.charAt(n2)).append(r7.charAt(r4 & 63));
        n3 = n3 + 3;
        goto L12
    L14:
        StringBuilder r = new StringBuilder();
        String base64chars = r5.substring(0, r5.length() - p.length());
        return r.append(base64chars).append(p).toString();
    }

    @Nullable
    public static String A04(@Nullable List<SZ> r2) {
        if (r2 != null) goto L6;
        return null;
    L6:
        return A06(r2, 0, r2.size(), false);
    }

    @Nullable
    public static String A06(@Nullable List<SZ> r12, int r13, int r14, boolean r15) {
        if (r12 != null) goto L4;
        return null;
    L4:
        if (r12.isEmpty() == true) goto L42;
        if (r13 >= 0) goto L7;
        return null;
    L7:
        if (r13 >= r12.size()) goto L44;
        if (r14 > 0) goto L10;
        return null;
    L10:
        if ((r13 + r14) > r12.size()) goto L46;
        HashMap r3 = new HashMap();
        List<String> r4 = r12.get(r13).A05();
        r3.put(A02(73, 2, 35), r4);
        r3.put(A02(115, 7, 118), 1);
        boolean r11 = false;
        boolean r10 = false;
        if (r14 <= 1) goto L29;
        A0A(r12, r13, r14);
        Long r5 = Long.valueOf(A01(r12, r13, r14));
        r3.put(A02(64, 9, 58), r5);
        ArrayList r6 = new ArrayList();
        List<Long> viewable50FrameTimestampList = new ArrayList();
        List<Long> audioFrameTimestampList = new ArrayList();
        int r7 = r13 + 1;
    L17:
        if (r7 >= (r13 + r14)) goto L26;
        r6.add(Long.valueOf(r12.get(r7).A03()));
        r6.add(Long.valueOf(r12.get(r7).A01()));
        r6.add(Long.valueOf(r12.get(r7).A02()));
        viewable50FrameTimestampList.add(Long.valueOf(r12.get(r7).A00()));
        if (r12.get(r7).A00() == 0) goto L21;
        r11 = true;
    L21:
        if (r15 == false) goto L25;
        audioFrameTimestampList.add(Long.valueOf(r12.get(r7).A04()));
        if (r12.get(r7).A04() == 0) goto L25;
        r10 = true;
    L25:
        r7 = r7 + 1;
        goto L17
    L26:
        r3.put(A02(92, 2, 29), A05(r6));
        r3.put(A02(75, 6, 36), A05(viewable50FrameTimestampList));
        r3.put(A02(94, 9, 20), Boolean.valueOf(r11));
        if (r15 == false) goto L29;
        r3.put(A02(81, 11, 55), A05(audioFrameTimestampList));
        r3.put(A02(103, 12, 126), Boolean.valueOf(r10));
    L29:
        String r8 = A07(r3);
        if (A04[1].length() == 28) goto L37;
        A04[2] = "";
        if (r8.length() > 900000) goto L34;
        return r8;
    L34:
        return A02(122, 29, 5);
    L37:
        throw new RuntimeException();
    L46:
        return null;
    L44:
        return null;
    L42:
        return null;
    }

    public static void A09(StringBuilder r5, long r6) {
    L4:
        if (r6 < org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3) goto L6;
        int b = org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3 - 1;
        char c = (char) ((int) ((((long) b) & r6) | ((long) org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3)));
        r6 = r6 >> 7;
        r5.append(c);
        goto L4
    L6:
        int b2 = (int) r6;
        char r3 = (char) b2;
        String[] r2 = A04;
        String r1 = r2[6];
        String r4 = r2[0];
        int r7 = r1.charAt(27);
        int b3 = r4.charAt(27);
        if (r7 != b3) goto L9;
        String[] r8 = A04;
        r8[6] = "TgLp8xzira9J3G7G7T0jqPUigov5tglm";
        r8[0] = "pcTwByMvDCDs4QWUJjAKPoIFXFV5AKB6";
        r5.append(r3);
        return;
    L9:
        throw new RuntimeException();
    }

    public static void A0A(List<SZ> r10, int r11, int r12) {
        int r6 = (r11 + r12) - 1;
    L3:
        if (r6 <= r11) goto L12;
        int i = r6 - 1;
        r10.get(r6).A09(r10.get(r6).A03() - r10.get(i).A03());
        int i2 = r6 - 1;
        r10.get(r6).A07(r10.get(r6).A01() - r10.get(i2).A01());
        int i3 = r6 - 1;
        r10.get(r6).A08(r10.get(r6).A02() - r10.get(i3).A02());
        SZ r9 = r10.get(r6);
        int i4 = r6 - 1;
        long r4 = 0;
        if (r10.get(i4).A00() != (-1)) goto L11;
        long r2 = 0;
    L7:
        r9.A06(r2);
        SZ r3 = r10.get(r6);
        int i5 = r6 - 1;
        if (r10.get(i5).A04() == (-1)) goto L9;
        int i6 = r6 - 1;
        r4 = r10.get(r6).A04() - r10.get(i6).A04();
    L9:
        r3.A0A(r4);
        r10.get(r6).A08(r10.get(r6).A02() - r10.get(r6).A01());
        r6 = r6 - 1;
        goto L3
    L11:
        int i7 = r6 - 1;
        r2 = r10.get(r6).A00() - r10.get(i7).A00();
        goto L7
    }

    public final List<SZ> A0B() {
        ArrayList r1 = new ArrayList();
        this.A00.drainTo(r1);
        return r1;
    }

    public final void A0C(SZ r7) {
        SZ r5 = this.A00.peekLast();
        if (r5 == null) goto L13;
        long r3 = r5.A03();
        if (A04[7].length() == 7) goto L12;
        A04[1] = "fQhMIvl";
        if (r3 != r7.A03()) goto L13;
        if (r5.A01() != r7.A01()) goto L13;
        return;
    L12:
        throw new RuntimeException();
    L13:
        this.A00.add(r7);
    }
}
