package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import okio.Segment;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class XN implements InterfaceC3218Bs {
    public static byte[] A0X;
    public static String[] A0Y;
    public static final InterfaceC3221Bv A0Z = null;
    public static final int A0a = 0;
    public static final Format A0b = null;
    public static final byte[] A0c = null;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public InterfaceC3220Bu A0C;
    public CV A0D;
    public C3361Hz A0E;
    public boolean A0F;
    public boolean A0G;
    public C4[] A0H;
    public C4[] A0I;
    public final int A0J;
    public final SparseArray<CV> A0K;
    public final DrmInitData A0L;
    public final C4 A0M;
    public final C3227Ce A0N;
    public final C3361Hz A0O;
    public final C3361Hz A0P;
    public final C3361Hz A0Q;
    public final C3361Hz A0R;
    public final IB A0S;
    public final ArrayDeque<XT> A0T;
    public final ArrayDeque<CU> A0U;
    public final List<Format> A0V;
    public final byte[] A0W;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static int A00(CV r28, int r29, long r30, int r32, C3361Hz r33, int r34) {
        int r5 = r34;
        long r0 = r30;
        r33.A0Y(8);
        int r8 = CJ.A00(r33.A08());
        C3227Ce r6 = r28.A05;
        C3229Cg r4 = r28.A07;
        CP r7 = r4.A07;
        r4.A0E[r29] = r33.A0H();
        r4.A0G[r29] = r4.A05;
        if ((r8 & 1) == 0) goto L6;
        long[] r11 = r4.A0G;
        r11[r29] = r11[r29] + ((long) r33.A08());
    L6:
        if ((r8 & 4) == 0) goto L68;
        boolean r27 = true;
    L8:
        int r26 = r7.A01;
        if (r27 == false) goto L12;
        r26 = r33.A0H();
    L12:
        if ((r8 & 256) == 0) goto L67;
        boolean r25 = true;
    L15:
        if ((r8 & 512) == 0) goto L66;
        boolean r24 = true;
    L18:
        if ((r8 & Segment.SHARE_MINIMUM) == 0) goto L65;
        boolean r23 = true;
    L21:
        if ((r8 & 2048) == 0) goto L64;
        boolean r22 = true;
    L23:
        long r20 = 0;
        if (r6.A08 != null) goto L26;
    L30:
        int[] r2 = r4.A0D;
        int[] r12 = r4.A0C;
        long[] r3 = r4.A0F;
        boolean[] r14 = r4.A0I;
        if (r6.A03 == 2) goto L33;
    L63:
        boolean r17 = false;
    L35:
        int r10 = r5 + r4.A0E[r29];
        long r9 = r6.A06;
        if (r29 <= 0) goto L38;
        r0 = r4.A06;
    L38:
        if (r5 >= r10) goto L71;
        if (r25 == false) goto L62;
        int r13 = r33.A0H();
    L41:
        if (r24 == false) goto L59;
        int r15 = r33.A0H();
    L43:
        if (r5 != 0) goto L56;
        if (r27 == false) goto L56;
        int r16 = r26;
    L46:
        if (r22 == false) goto L55;
        r12[r5] = (int) ((((long) r33.A08()) * 1000) / r9);
    L48:
        r3[r5] = IF.A0F(r0, 1000, r9) - r20;
        r2[r5] = r15;
        if (((r16 >> 16) & 1) != 0) goto L54;
        if (r17 == false) goto L52;
        if (r5 != 0) goto L54;
    L52:
        boolean r18 = true;
    L53:
        r14[r5] = r18;
        r0 = r0 + ((long) r13);
        r5 = r5 + 1;
    L54:
        r18 = false;
        goto L53
    L55:
        r12[r5] = 0;
    L56:
        if (r23 == false) goto L58;
        r16 = r33.A08();
        goto L46
    L58:
        r16 = r7.A01;
        goto L46
    L59:
        r15 = r7.A03;
        if (A0Y[5].charAt(2) == 'C') goto L70;
        A0Y[6] = "dkwnFPd0";
        goto L43
    L70:
        throw new RuntimeException();
    L62:
        r13 = r7.A00;
        goto L41
    L71:
        r4.A06 = r0;
        return r10;
    L33:
        if ((r32 & 1) == 0) goto L63;
        r17 = true;
        goto L35
    L26:
        if (r6.A08.length != 1) goto L30;
        if (r6.A08[0] != 0) goto L30;
        r20 = IF.A0F(r6.A09[0], 1000, r6.A06);
        goto L30
    L64:
        r22 = false;
        goto L23
    L65:
        r23 = false;
        goto L21
    L66:
        r24 = false;
        goto L18
    L67:
        r25 = false;
        goto L15
    L68:
        r27 = false;
        goto L8
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static Pair<Long, C3755Xo> A04(C3361Hz r20, long r21) throws C31699v {
        r20.A0Y(8);
        int r1 = CJ.A01(r20.A08());
        r20.A0Z(4);
        long r19 = r20.A0M();
        if (r1 != 0) goto L10;
        long r15 = r20.A0M();
        long r22 = r21 + r20.A0M();
    L5:
        long r13 = IF.A0F(r15, 1000000, r19);
        r20.A0Z(2);
        int r7 = r20.A0I();
        int[] r6 = new int[r7];
        long[] r8 = new long[r7];
        long[] r4 = new long[r7];
        long[] r3 = new long[r7];
        int r2 = 0;
        long r11 = r13;
    L6:
        if (r2 >= r7) goto L14;
        int r5 = r20.A08();
        if ((Integer.MIN_VALUE & r5) != 0) goto L12;
        long r9 = r20.A0M();
        r6[r2] = Integer.MAX_VALUE & r5;
        r8[r2] = r22;
        r3[r2] = r11;
        r15 = r15 + r9;
        r11 = IF.A0F(r15, 1000000, r19);
        r4[r2] = r11 - r3[r2];
        r20.A0Z(4);
        r22 = r22 + ((long) r6[r2]);
        r2 = r2 + 1;
        goto L6
    L12:
        throw new C31699v(A0A(581, 28, 126));
    L14:
        return Pair.create(Long.valueOf(r13), new C3755Xo(r6, r8, r4, r3));
    L10:
        r15 = r20.A0N();
        r22 = r21 + r20.A0N();
        goto L5
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 12 out of bounds for length 10
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static CV A09(C3361Hz r8, SparseArray<CV> r9) {
        r8.A0Y(8);
        int r7 = CJ.A00(r8.A08());
        CV r6 = A08(r9, r8.A08());
        if (r6 != null) goto L7;
        return null;
    L7:
        if ((r7 & 1) == 0) goto L9;
        long r1 = r8.A0N();
        r6.A07.A05 = r1;
        r6.A07.A04 = r1;
    L9:
        CP r2 = r6.A04;
        if ((r7 & 2) == 0) goto L26;
        int r5 = r8.A0H() - 1;
    L13:
        if ((r7 & 8) == 0) goto L25;
        int r4 = r8.A0H();
    L16:
        if ((r7 & 16) == 0) goto L24;
        int r3 = r8.A0H();
    L19:
        if ((r7 & 32) == 0) goto L23;
        int r10 = r8.A0H();
    L21:
        r6.A07.A07 = new CP(r5, r4, r3, r10);
        return r6;
    L23:
        r10 = r2.A01;
        goto L21
    L24:
        r3 = r2.A03;
        goto L19
    L25:
        r4 = r2.A00;
        goto L16
    L26:
        r5 = r2.A02;
        goto L13
    }

    public static String A0A(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0X, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 103);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0D() {
        A0X = new byte[]{117, 121, 84, 97, 122, 120, 53, 102, 124, 111, 112, 53, 121, 112, 102, 102, 53, 97, 125, 116, 123, 53, 125, 112, 116, 113, 112, 103, 53, 121, 112, 123, 114, 97, 125, 53, 61, 96, 123, 102, 96, 101, 101, 122, 103, 97, 112, 113, 60, 59, 114, 89, 67, 69, 78, 23, 84, 88, 66, 89, 67, 23, 94, 89, 23, 68, 85, 80, 71, 23, 22, 10, 23, 6, 23, 31, 66, 89, 68, 66, 71, 71, 88, 69, 67, 82, 83, 30, 25, 119, 92, 70, 64, 75, 18, 81, 93, 71, 92, 70, 18, 91, 92, 18, 65, 85, 66, 86, 18, 19, 15, 18, 3, 18, 26, 71, 92, 65, 71, 66, 66, 93, 64, 70, 87, 86, 27, 28, 57, 13, 30, 24, 18, 26, 17, 11, 26, 27, 50, 15, 75, 58, 7, 11, 13, 30, 28, 11, 16, 13, 0, 46, 39, 38, 59, 32, 39, 46, 105, 39, 44, 46, 40, 61, 32, Utf8.REPLACEMENT_BYTE, 44, 105, 38, 47, 47, 58, 44, 61, 105, 61, 38, 105, 58, 40, 36, 57, 37, 44, 105, 45, 40, 61, 40, 103, 51, 26, 30, 25, 95, 30, 11, 16, 18, 95, 27, 26, 25, 22, 17, 26, 12, 95, 26, 7, 11, 26, 17, 27, 26, 27, 95, 30, 11, 16, 18, 95, 12, 22, 5, 26, 95, 87, 10, 17, 12, 10, 15, 15, 16, 13, 11, 26, 27, 86, 81, 30, 55, 51, 52, 114, 51, 38, 61, Utf8.REPLACEMENT_BYTE, 114, 37, 59, 38, 58, 114, 62, 55, 60, 53, 38, 58, 114, 108, 114, 96, 99, 102, 101, 102, 106, 97, 100, 102, 101, 114, 122, 39, 60, 33, 39, 34, 34, 61, 32, 38, 55, 54, 123, 124, Utf8.REPLACEMENT_BYTE, 22, 29, 20, 7, 27, 83, 30, 26, 0, 30, 18, 7, 16, 27, 73, 83, 15, 38, 38, 51, 37, 52, 96, 52, 47, 96, 37, 46, 35, 50, 57, 48, 52, 41, 47, 46, 96, 36, 33, 52, 33, 96, 55, 33, 51, 96, 46, 37, 39, 33, 52, 41, 54, 37, 110, 16, 57, 57, 44, 58, 43, 127, 43, 48, 127, 58, 49, 59, 127, 48, 57, 127, 50, 59, 62, 43, 127, 40, 62, 44, 127, 49, 58, 56, 62, 43, 54, 41, 58, 113, 106, 83, 64, 87, 87, 76, 65, 76, 75, 66, 5, 113, 87, 68, 70, 78, 96, 75, 70, 87, 92, 85, 81, 76, 74, 75, 103, 74, 93, 5, 85, 68, 87, 68, 72, 64, 81, 64, 87, 86, 5, 76, 86, 5, 80, 75, 86, 80, 85, 85, 74, 87, 81, 64, 65, 11, 14, 54, 52, 45, 45, 56, 57, 125, 45, 46, 46, 53, 125, 60, 41, 50, 48, 125, 117, 59, 60, 52, 49, 56, 57, 125, 41, 50, 125, 56, 37, 41, 47, 60, 62, 41, 125, 40, 40, 52, 57, 116, 54, 14, 12, 21, 21, 12, 11, 2, 69, 4, 17, 10, 8, 69, 18, 12, 17, 13, 69, 9, 0, 11, 2, 17, 13, 69, 91, 69, 87, 84, 81, 82, 81, 93, 86, 83, 81, 82, 69, 77, 16, 11, 22, 16, 21, 21, 10, 23, 17, 0, 1, 76, 75, 62, 5, 14, 19, 27, 14, 8, 31, 14, 15, 75, 6, 4, 4, 29, 75, 9, 4, 19, 69, 13, 54, 61, 32, 40, 61, 59, 44, 61, 60, 120, 43, 57, 49, 55, 120, 61, 54, 44, 42, 33, 120, 59, 55, 45, 54, 44, 98, 120, 76, 119, 113, 120, 119, 125, 117, 124, 125, 57, 112, 119, 125, 112, 107, 124, 122, 109, 57, 107, 124, 127, 124, 107, 124, 119, 122, 124, 58, 13, 30, 5, 13, 14, 0, 9, 76, 0, 9, 2, 11, 24, 4, 76, 8, 9, 31, 15, 30, 5, 28, 24, 5, 3, 2, 76, 5, 2, 76, 31, 11, 28, 8, 76, 10, 3, 25, 2, 8, 76, 68, 25, 2, 31, 25, 28, 28, 3, 30, 24, 9, 8, 69, 31, 14, 14, 18, 23, 29, 31, 10, 23, 17, 16, 81, 6, 83, 27, 19, 13, 25, 3, 21, 25, 23, 23, 8, 5, 4, 14, 78, 9, 4, 23, 2, 6, 25, 20, 21, 31, 95, 29, 0, 68};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A0K(XT r15) throws C31699v {
        if (this.A0N != null) goto L17;
        boolean r3 = true;
    L5:
        AbstractC3336Ha.A06(r3, A0A(532, 20, 12));
        DrmInitData r11 = this.A0L;
        if (r11 == null) goto L16;
    L7:
        XT r7 = r15.A06(CJ.A0n);
        SparseArray<CP> r4 = new SparseArray();
        long r9 = -9223372036854775807L;
        int r6 = r7.A02.size();
        int r5 = 0;
    L8:
        if (r5 >= r6) goto L18;
        XS r2 = r7.A02.get(r5);
        if (r2.A00 != CJ.A1N) goto L14;
        Pair<Integer, CP> r8 = A03(r2.A00);
        r4.put(((Integer) r8.first).intValue(), (CP) r8.second);
    L12:
        r5 = r5 + 1;
        goto L8
    L14:
        if (r2.A00 != CJ.A0g) goto L12;
        r9 = A01(r2.A00);
        goto L12
    L18:
        SparseArray r10 = new SparseArray();
        int r12 = r15.A01.size();
        int r13 = 0;
    L19:
        if (r13 >= r12) goto L30;
        XT r14 = r15.A01.get(r13);
        if (r14.A00 != CJ.A1M) goto L28;
        XS r16 = r15.A07(CJ.A0o);
        if ((this.A0J & 16) == 0) goto L29;
        boolean r17 = true;
    L25:
        C3227Ce r1 = CO.A0C(r14, r16, r9, r11, r17, false);
        if (r1 == null) goto L28;
        r10.put(r1.A00, r1);
        goto L28
    L29:
        r17 = false;
    L28:
        r13 = r13 + 1;
        goto L19
    L30:
        int r18 = r10.size();
        if (this.A0K.size() != 0) goto L36;
        int r19 = 0;
    L33:
        if (r19 >= r18) goto L42;
        C3227Ce r110 = (C3227Ce) r10.valueAt(r19);
        CV r20 = new CV(this.A0C.AGi(r19, r110.A03));
        r20.A07(r110, A06(r4, r110.A00));
        this.A0K.put(r110.A00, r20);
        this.A08 = Math.max(this.A08, r110.A04);
        r19 = r19 + 1;
        goto L33
    L42:
        A0C();
        this.A0C.A5Y();
        return;
    L36:
        if (this.A0K.size() != r18) goto L41;
        boolean r0 = true;
    L38:
        AbstractC3336Ha.A04(r0);
        int r21 = 0;
    L39:
        if (r21 >= r18) goto L54;
        C3227Ce r22 = (C3227Ce) r10.valueAt(r21);
        this.A0K.get(r22.A00).A07(r22, A06(r4, r22.A00));
        r21 = r21 + 1;
        goto L39
    L54:
        return;
    L41:
        r0 = false;
        goto L38
    L16:
        r11 = A05(r15.A02);
        goto L7
    L17:
        r3 = false;
        goto L5
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static void A0M(XT r7, SparseArray<CV> r8, int r9, byte[] r10) throws C31699v {
        CV r3 = A09(r7.A07(CJ.A1J).A00, r8);
        if (r3 != null) goto L5;
        return;
    L5:
        C3229Cg r6 = r3.A07;
        long r1 = r6.A06;
        r3.A04();
        if (r7.A07(CJ.A1I) != null) goto L8;
    L10:
        A0N(r7, r3, r1, r9);
        C3228Cf r4 = r3.A05.A00(r6.A07.A02);
        XS r0 = r7.A07(CJ.A0v);
        if (r0 == null) goto L13;
        A0P(r4, r0.A00, r6);
    L13:
        XS r2 = r7.A07(CJ.A0u);
        if (r2 == null) goto L16;
        A0S(r2.A00, r6);
    L16:
        XS r5 = r7.A07(CJ.A11);
        if (r5 == null) goto L19;
        A0T(r5.A00, r6);
    L19:
        XS r11 = r7.A07(CJ.A0y);
        XS r12 = r7.A07(CJ.A12);
        if (r11 == null) goto L26;
        if (r12 == null) goto L26;
        C3361Hz r13 = r11.A00;
        C3361Hz r14 = r12.A00;
        if (r4 == null) goto L36;
        String r15 = r4.A02;
    L25:
        A0V(r13, r14, r15, r6);
        goto L26
    L36:
        r15 = null;
    L26:
        int r16 = r7.A02.size();
        int r17 = 0;
    L27:
        if (r17 >= r16) goto L37;
        XS r18 = r7.A02.get(r17);
        if (A0Y[7].length() != 3) goto L31;
        A0Y[7] = "89j";
        XS r19 = r18;
        if (r19.A00 != CJ.A1R) goto L35;
        A0U(r19.A00, r6, r10);
    L35:
        r17 = r17 + 1;
        goto L27
    L31:
        throw new RuntimeException();
    L37:
        return;
    L8:
        if ((r9 & 2) != 0) goto L10;
        r1 = A02(r7.A07(CJ.A1I).A00);
        goto L10
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static void A0P(C3228Cf r6, C3361Hz r7, C3229Cg r8) throws C31699v {
        int r9 = r6.A00;
        r7.A0Y(8);
        boolean r5 = true;
        if ((CJ.A00(r7.A08()) & 1) != 1) goto L5;
        r7.A0Z(8);
    L5:
        int r2 = r7.A0E();
        int r4 = r7.A0H();
        if (r4 != r8.A00) goto L26;
        int r3 = 0;
        if (r2 != 0) goto L16;
        boolean[] r10 = r8.A0H;
        int r1 = 0;
    L10:
        if (r1 >= r4) goto L18;
        int r0 = r7.A0E();
        r3 = r3 + r0;
        if (r0 <= r9) goto L15;
        boolean r11 = true;
    L14:
        r10[r1] = r11;
        r1 = r1 + 1;
        goto L10
    L15:
        r11 = false;
    L18:
        r8.A02(r3);
        if (A0Y[6].length() == 17) goto L24;
        String[] r12 = A0Y;
        r12[2] = "tC3WLCXP6DZ";
        r12[4] = "0Zxl8CEli3D";
        return;
    L24:
        throw new RuntimeException();
    L16:
        if (r2 <= r9) goto L22;
    L17:
        r3 = 0 + (r2 * r4);
        Arrays.fill(r8.A0H, 0, r4, r5);
        goto L18
    L22:
        r5 = false;
        goto L17
    L26:
        throw new C31699v(A0A(290, 17, 20) + r4 + A0A(0, 2, 62) + r8.A00);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static void A0V(C3361Hz r9, C3361Hz r10, String r11, C3229Cg r12) throws C31699v {
        r9.A0Y(8);
        int r1 = r9.A08();
        int r0 = r9.A08();
        int r4 = A0a;
        if (r0 == r4) goto L6;
        return;
    L6:
        if (CJ.A01(r1) != 1) goto L9;
        r9.A0Z(4);
    L9:
        if (r9.A08() != 1) goto L39;
        r10.A0Y(8);
        int r2 = r10.A08();
        if (r10.A08() == r4) goto L13;
        return;
    L13:
        int r3 = CJ.A01(r2);
        if (r3 != 1) goto L26;
        if (r10.A0M() == 0) goto L37;
    L18:
        if (r10.A0M() != 1) goto L35;
        r10.A0Z(1);
        int r5 = r10.A0E();
        int r7 = (r5 & 240) >> 4;
        int r8 = r5 & 15;
        if (r10.A0E() != 1) goto L24;
        boolean r6 = true;
    L22:
        if (r6 == true) goto L28;
        return;
    L28:
        int r13 = r10.A0E();
        byte[] r14 = new byte[16];
        r10.A0c(r14, 0, r14.length);
        byte[] r15 = null;
        if (r6 == false) goto L32;
        if (r13 != 0) goto L32;
        int r16 = r10.A0E();
        r15 = new byte[r16];
        r10.A0c(r15, 0, r16);
    L32:
        r12.A0A = true;
        r12.A08 = new C3228Cf(r6, r11, r13, r14, r7, r8, r15);
        return;
    L24:
        r6 = false;
        goto L22
    L35:
        throw new C31699v(A0A(89, 39, 85));
    L37:
        throw new C31699v(A0A(609, 55, 11));
    L26:
        if (r3 < 2) goto L18;
        r10.A0Z(4);
        goto L18
    L39:
        throw new C31699v(A0A(50, 39, 80));
    }

    static {
        A0Y = new String[]{"XdJWu", "FUlE3E4RGCFuY0n1jkLa4sDNStY", "LTfWg4MeBgD", "ea2mTe", "5aN4xnjUR54", "JRDUjTwIRED0cdRjG5ryaKaac6vLzQ8c", "s80pf3iUB", "VFz"};
        A0D();
        A0Z = new XO();
        A0a = IF.A08(A0A(682, 4, 23));
        A0c = new byte[]{-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
        A0b = Format.A02(null, A0A(664, 18, 25), Long.MAX_VALUE);
    }

    public XN() {
        this(0);
    }

    public XN(int r2) {
        this(r2, null);
    }

    public XN(int r2, IB r3) {
        this(r2, r3, null, null);
    }

    public XN(int r7, IB r8, C3227Ce r9, DrmInitData r10) {
        this(r7, r8, r9, r10, Collections.emptyList());
    }

    public XN(int r8, IB r9, C3227Ce r10, DrmInitData r11, List<Format> closedCaptionFormats) {
        this(r8, r9, r10, r11, closedCaptionFormats, null);
    }

    public XN(int r4, IB r5, C3227Ce r6, DrmInitData r7, List<Format> closedCaptionFormats, C4 r9) {
        if (r6 == null) goto L7;
        int r0 = 8;
    L5:
        this.A0J = r0 | r4;
        this.A0S = r5;
        this.A0N = r6;
        this.A0L = r7;
        this.A0V = Collections.unmodifiableList(closedCaptionFormats);
        this.A0M = r9;
        this.A0O = new C3361Hz(16);
        this.A0R = new C3361Hz(AbstractC3357Hv.A03);
        this.A0Q = new C3361Hz(5);
        this.A0P = new C3361Hz();
        this.A0W = new byte[16];
        this.A0T = new ArrayDeque();
        this.A0U = new ArrayDeque();
        this.A0K = new SparseArray();
        this.A08 = -9223372036854775807L;
        this.A0A = -9223372036854775807L;
        this.A0B = -9223372036854775807L;
        A0B();
        return;
    L7:
        r0 = 0;
        goto L5
    }

    public static long A01(C3361Hz r1) {
        r1.A0Y(8);
        int fullAtom = r1.A08();
        if (CJ.A01(fullAtom) != 0) goto L7;
        return r1.A0M();
    L7:
        return r1.A0N();
    }

    public static long A02(C3361Hz r2) {
        r2.A0Y(8);
        int fullAtom = r2.A08();
        int version = CJ.A01(fullAtom);
        if (version != 1) goto L7;
        return r2.A0N();
    L7:
        return r2.A0M();
    }

    public static Pair<Integer, CP> A03(C3361Hz r6) {
        r6.A0Y(12);
        int defaultSampleDescriptionIndex = r6.A08();
        int trackId = r6.A0H();
        int defaultSampleFlags = r6.A0H();
        int defaultSampleSize = r6.A0H();
        int defaultSampleDuration = r6.A08();
        return Pair.create(Integer.valueOf(defaultSampleDescriptionIndex), new CP(trackId - 1, defaultSampleFlags, defaultSampleSize, defaultSampleDuration));
    }

    public static DrmInitData A05(List<XS> r8) {
        ArrayList r3 = null;
        int r5 = r8.size();
        int r4 = 0;
    L3:
        if (r4 >= r5) goto L17;
        XS r2 = r8.get(r4);
        int leafChildrenSize = r2.A00;
        if (leafChildrenSize != CJ.A0s) goto L15;
        if (r3 != null) goto L8;
        r3 = new ArrayList();
    L8:
        byte[] r7 = r2.A00.A00;
        UUID r6 = AbstractC3225Cb.A02(r7);
        int leafChildrenSize2 = A0Y[3].length();
        if (leafChildrenSize2 != 6) goto L11;
        A0Y[7] = "tzO";
        if (r6 != null) goto L16;
        Log.w(A0A(org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3, 22, 24), A0A(437, 42, 58));
        goto L15
    L16:
        r3.add(new DrmInitData.SchemeData(r6, A0A(696, 9, 23), r7));
        goto L15
    L11:
        throw new RuntimeException();
    L15:
        r4 = r4 + 1;
        goto L3
    L17:
        if (r3 != null) goto L26;
        return null;
    L26:
        return new DrmInitData(r3);
    }

    private CP A06(SparseArray<CP> r3, int r4) {
        if (r3.size() != 1) goto L7;
        return r3.valueAt(0);
    L7:
        return (CP) AbstractC3336Ha.A01(r3.get(r4));
    }

    public static CV A07(SparseArray<CV> r10) {
        CV r9 = null;
        long trunOffset = Long.MAX_VALUE;
        int r5 = r10.size();
        int i = 0;
    L3:
        if (i >= r5) goto L14;
        CV r3 = r10.valueAt(i);
        int r6 = r3.A02;
        if (A0Y[1].length() == 5) goto L13;
        A0Y[0] = "VXm0n";
        if (r6 == r3.A07.A02) goto L8;
        long nextTrackRunOffset = r3.A07.A0G[r3.A02];
        if (nextTrackRunOffset >= trunOffset) goto L8;
        r9 = r3;
        trunOffset = nextTrackRunOffset;
    L8:
        i = i + 1;
        goto L3
    L13:
        throw new RuntimeException();
    L14:
        return r9;
    }

    public static CV A08(SparseArray<CV> r2, int r3) {
        if (r2.size() != 1) goto L7;
        return r2.valueAt(0);
    L7:
        return r2.get(r3);
    }

    private void A0B() {
        this.A02 = 0;
        this.A00 = 0;
    }

    private void A0C() {
        if (this.A0I != null) goto L13;
        C4[] r5 = new C4[2];
        this.A0I = r5;
        int r4 = 0;
        C4 r1 = this.A0M;
        if (r1 == null) goto L8;
        r5[0] = r1;
        r4 = 0 + 1;
    L8:
        if ((this.A0J & 4) == 0) goto L10;
        int emsgTrackOutputCount = r4 + 1;
        r5[r4] = this.A0C.AGi(this.A0K.size(), 4);
        r4 = emsgTrackOutputCount;
    L10:
        C4[] r6 = (C4[]) Arrays.copyOf(this.A0I, r4);
        this.A0I = r6;
        int r3 = r6.length;
        int r2 = 0;
    L11:
        if (r2 >= r3) goto L13;
        r6[r2].A5n(A0b);
        r2 = r2 + 1;
    L13:
        C4[] r7 = this.A0H;
        if (A0Y[6].length() == 17) goto L23;
        A0Y[3] = "8HQd7O";
        if (r7 != null) goto L21;
        this.A0H = new C4[this.A0V.size()];
        int r8 = 0;
    L18:
        int i = this.A0H.length;
        if (r8 >= i) goto L26;
        InterfaceC3220Bu r9 = this.A0C;
        int i2 = this.A0K.size();
        C4 output = r9.AGi((i2 + 1) + r8, 3);
        output.A5n(this.A0V.get(r8));
        this.A0H[r8] = output;
        r8 = r8 + 1;
        goto L18
    L26:
        return;
    L21:
        return;
    L23:
        throw new RuntimeException();
    }

    private void A0E(long r15) {
    L4:
        if (this.A0U.isEmpty() == true) goto L15;
        CU r5 = this.A0U.removeFirst();
        this.A03 -= r5.A00;
        long r8 = r15 + r5.A01;
        IB r0 = this.A0S;
        if (r0 == null) goto L8;
        r8 = r0.A06(r8);
    L8:
        C4[] r4 = this.A0I;
        int r3 = r4.length;
        if (A0Y[7].length() != 3) goto L11;
        A0Y[7] = "ltl";
        int r1 = 0;
    L13:
        if (r1 >= r3) goto L4;
        r4[r1].AFS(r8, 1, r5.A00, this.A03, null);
        r1 = r1 + 1;
        goto L13
    L11:
        throw new RuntimeException();
    }

    private void A0F(long r4) throws C31699v {
    L3:
        if (this.A0T.isEmpty() == true) goto L7;
        if (this.A0T.peek().A00 != r4) goto L7;
        A0I(this.A0T.pop());
    L7:
        A0B();
    }

    private void A0G(InterfaceC3219Bt r4) throws IOException, InterruptedException {
        int r2 = ((int) this.A07) - this.A00;
        C3361Hz r0 = this.A0E;
        if (r0 == null) goto L9;
        r4.readFully(r0.A00, 8, r2);
        int atomPayloadSize = this.A01;
        A0O(new XS(atomPayloadSize, this.A0E), r4.A7i());
    L5:
        A0F(r4.A7i());
        String[] r3 = A0Y;
        String r1 = r3[2];
        String r5 = r3[4];
        int atomPayloadSize2 = r1.length();
        if (atomPayloadSize2 != r5.length()) goto L8;
        A0Y[1] = "jmSEpbOdW733bHBoDHkBty1cmj";
        return;
    L8:
        throw new RuntimeException();
    L9:
        r4.AGP(r2);
        goto L5
    }

    private void A0H(InterfaceC3219Bt r10) throws IOException, InterruptedException {
        CV r2 = null;
        long r3 = Long.MAX_VALUE;
        int r8 = this.A0K.size();
        int r7 = 0;
    L3:
        if (r7 >= r8) goto L10;
        CV nextTrackBundle = this.A0K.valueAt(r7);
        C3229Cg r1 = nextTrackBundle.A07;
        if (r1.A0B == false) goto L9;
        if (r1.A04 >= r3) goto L9;
        r3 = r1.A04;
        r2 = this.A0K.valueAt(r7);
    L9:
        r7 = r7 + 1;
        goto L3
    L10:
        if (r2 != null) goto L13;
        this.A02 = 3;
        return;
    L13:
        int r0 = (int) (r3 - r10.A7i());
        if (r0 < 0) goto L18;
        r10.AGP(r0);
        r2.A07.A04(r10);
        return;
    L18:
        throw new C31699v(A0A(307, 39, 39));
    }

    private void A0I(XT r6) throws C31699v {
        if (r6.A00 != CJ.A0k) goto L6;
        A0K(r6);
        return;
    L6:
        int r4 = r6.A00;
        int r3 = CJ.A0j;
        String[] r2 = A0Y;
        String r1 = r2[2];
        String r0 = r2[4];
        if (r1.length() != r0.length()) goto L9;
        A0Y[6] = "QeKmRdkmErMZReeQj8";
        if (r4 != r3) goto L14;
        A0J(r6);
        return;
    L14:
        if (this.A0T.isEmpty() == true) goto L20;
        XT r5 = this.A0T.peek();
        if (A0Y[6].length() == 17) goto L18;
        A0Y[1] = "g8UpS1NyodMZ5eBXtPatKQwsoR";
        r5.A08(r6);
        return;
    L18:
        A0Y[5] = "mkv5is6F5Mu6y6USr0b4mkDGodGLaqlp";
        r5.A08(r6);
        return;
    L20:
        return;
    L9:
        throw new RuntimeException();
    }

    private void A0J(XT r8) throws C31699v {
        A0L(r8, this.A0K, this.A0J, this.A0W);
        if (this.A0L == null) goto L9;
        DrmInitData r3 = null;
    L5:
        if (r3 == null) goto L15;
        int i = this.A0K.size();
        int trackCount = 0;
    L7:
        if (trackCount >= i) goto L15;
        this.A0K.valueAt(trackCount).A06(r3);
        trackCount = trackCount + 1;
    L15:
        if (this.A0A == (-9223372036854775807L)) goto L23;
        int r6 = this.A0K.size();
        int r4 = 0;
    L17:
        if (r4 >= r6) goto L19;
        this.A0K.valueAt(r4).A05(this.A0A);
        r4 = r4 + 1;
        goto L17
    L19:
        this.A0A = -9223372036854775807L;
        return;
    L23:
        return;
    L9:
        List<XS> r5 = r8.A02;
        int trackCount2 = A0Y[3].length();
        if (trackCount2 != 6) goto L12;
        String[] r2 = A0Y;
        r2[2] = "YTpzURZBrt0";
        r2[4] = "jDJUPBNch9x";
        r3 = A05(r5);
        goto L5
    L12:
        throw new RuntimeException();
    }

    public static void A0L(XT r5, SparseArray<CV> r6, int r7, byte[] r8) throws C31699v {
        int r4 = r5.A01.size();
        int r3 = 0;
    L3:
        if (r3 >= r4) goto L8;
        XT child = r5.A01.get(r3);
        int i = child.A00;
        int moofContainerChildrenSize = CJ.A1L;
        if (i != moofContainerChildrenSize) goto L7;
        A0M(child, r6, r7, r8);
    L7:
        r3 = r3 + 1;
        goto L3
    }

    public static void A0N(XT r13, CV r14, long r15, int totalSampleCount) {
        int r7 = 0;
        int r6 = 0;
        List<XS> r5 = r13.A02;
        int r4 = r5.size();
        int trunSampleCount = 0;
    L3:
        if (trunSampleCount >= r4) goto L10;
        XS r2 = r5.get(trunSampleCount);
        if (r2.A00 != CJ.A1O) goto L9;
        C3361Hz trunData = r2.A00;
        trunData.A0Y(12);
        int r0 = trunData.A0H();
        if (r0 <= 0) goto L9;
        r6 = r6 + r0;
        r7 = r7 + 1;
    L9:
        trunSampleCount = trunSampleCount + 1;
        goto L3
    L10:
        r14.A02 = 0;
        r14.A00 = 0;
        r14.A01 = 0;
        r14.A07.A03(r7, r6);
        int r9 = 0;
        int i = 0;
        int r3 = 0;
    L11:
        if (r3 >= r4) goto L16;
        XS r8 = r5.get(r3);
        int trunIndex = r8.A00;
        if (trunIndex != CJ.A1O) goto L15;
        i = A00(r14, r9, r15, totalSampleCount, r8.A00, i);
        r9 = r9 + 1;
    L15:
        r3 = r3 + 1;
        goto L11
    }

    private void A0O(XS r4, long r5) throws C31699v {
        if (this.A0T.isEmpty() == true) goto L7;
        this.A0T.peek().A09(r4);
        return;
    L7:
        if (r4.A00 != CJ.A13) goto L10;
        Pair<Long, C3755Xo> r2 = A04(r4.A00, r5);
        this.A0B = ((Long) r2.first).longValue();
        this.A0C.AFi((C1) r2.second);
        this.A0F = true;
        return;
    L10:
        if (r4.A00 != CJ.A0Q) goto L13;
        A0Q(r4.A00);
        return;
    }

    private void A0Q(C3361Hz r18) {
        C4[] r0 = this.A0I;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.length == 0) goto L22;
        r18.A0Y(12);
        int sampleSize = r18.A04();
        r18.A0Q();
        r18.A0Q();
        long r15 = r18.A0M();
        long timescale = r18.A0M();
        long r2 = IF.A0F(timescale, 1000000, r15);
        C4[] r6 = this.A0I;
        int r5 = r6.length;
        int r1 = 0;
    L8:
        if (r1 >= r5) goto L10;
        C4 r3 = r6[r1];
        r18.A0Y(12);
        r3.AFR(r18, sampleSize);
        r1 = r1 + 1;
        goto L8
    L10:
        long r7 = this.A0B;
        if (r7 == (-9223372036854775807L)) goto L18;
        long r8 = r7 + r2;
        IB r4 = this.A0S;
        if (r4 == null) goto L15;
        r8 = r4.A06(r8);
    L15:
        C4[] r9 = this.A0I;
        int r10 = r9.length;
        int r11 = 0;
    L16:
        if (r11 >= r10) goto L23;
        r9[r11].AFS(r8, 1, sampleSize, 0, null);
        r11 = r11 + 1;
        goto L16
    L23:
        return;
    L18:
        this.A0U.addLast(new CU(r2, sampleSize));
        this.A03 += sampleSize;
        return;
    }

    public static void A0R(C3361Hz r3, int r4, C3229Cg r5) throws C31699v {
        r3.A0Y(r4 + 8);
        int fullAtom = r3.A08();
        int flags = CJ.A00(fullAtom);
        int fullAtom2 = flags & 1;
        if (fullAtom2 != 0) goto L15;
        int fullAtom3 = flags & 2;
        if (fullAtom3 == 0) goto L11;
        boolean r1 = true;
    L7:
        int sampleCount = r3.A0H();
        int fullAtom4 = r5.A00;
        if (sampleCount != fullAtom4) goto L12;
        Arrays.fill(r5.A0H, 0, sampleCount, r1);
        int fullAtom5 = r3.A04();
        r5.A02(fullAtom5);
        r5.A05(r3);
        return;
    L12:
        StringBuilder r2 = new StringBuilder().append(A0A(290, 17, 20)).append(sampleCount).append(A0A(0, 2, 62));
        int fullAtom6 = r5.A00;
        throw new C31699v(r2.append(fullAtom6).toString());
    L11:
        r1 = false;
        goto L7
    L15:
        throw new C31699v(A0A(381, 56, 66));
    }

    public static void A0S(C3361Hz r5, C3229Cg r6) throws C31699v {
        r5.A0Y(8);
        int flags = r5.A08();
        int fullAtom = CJ.A00(flags) & 1;
        if (fullAtom != 1) goto L5;
        r5.A0Z(8);
    L5:
        int r4 = r5.A0H();
        if (r4 != 1) goto L14;
        int entryCount = CJ.A01(flags);
        long r2 = r6.A04;
        if (entryCount != 0) goto L12;
        long r0 = r5.A0M();
    L10:
        r6.A04 = r2 + r0;
        return;
    L12:
        r0 = r5.A0N();
        goto L10
    L14:
        throw new C31699v(A0A(552, 29, 63) + r4);
    }

    public static void A0T(C3361Hz r1, C3229Cg r2) throws C31699v {
        A0R(r1, 0, r2);
    }

    public static void A0U(C3361Hz r2, C3229Cg r3, byte[] r4) throws C31699v {
        r2.A0Y(8);
        r2.A0c(r4, 0, 16);
        if (Arrays.equals(r4, A0c) == true) goto L5;
        return;
    L5:
        A0R(r2, 16, r3);
    }

    public static boolean A0W(int r1) {
        if (r1 != CJ.A0k) goto L5;
    L20:
        return true;
    L5:
        if (r1 == CJ.A1M) goto L20;
        if (r1 == CJ.A0e) goto L20;
        if (r1 == CJ.A0i) goto L20;
        if (r1 == CJ.A17) goto L20;
        if (r1 == CJ.A0j) goto L20;
        if (r1 == CJ.A1L) goto L20;
        if (r1 == CJ.A0n) goto L20;
        if (r1 == CJ.A0O) goto L20;
        return false;
    }

    public static boolean A0X(int r4) {
        if (r4 != CJ.A0W) goto L5;
    L50:
        return true;
    L5:
        if (r4 == CJ.A0d) goto L50;
        if (r4 == CJ.A0o) goto L50;
        if (r4 == CJ.A13) goto L50;
        if (r4 == CJ.A1B) goto L50;
        int r3 = CJ.A1I;
        if (A0Y[6].length() == 17) goto L45;
        A0Y[0] = "0bfDB";
        if (r4 == r3) goto L50;
        if (r4 == CJ.A1J) goto L50;
        if (r4 == CJ.A1K) goto L50;
        if (r4 == CJ.A1N) goto L50;
        if (r4 == CJ.A1O) goto L50;
        if (r4 == CJ.A0s) goto L50;
        if (r4 == CJ.A0v) goto L50;
        int r5 = CJ.A0u;
        if (A0Y[1].length() == 5) goto L45;
        A0Y[5] = "GM1eDi9JpLsxcWxFcWWsCjSZthCJdr4f";
        if (r4 == r5) goto L50;
        if (r4 == CJ.A11) goto L50;
        if (r4 == CJ.A1R) goto L50;
        if (r4 == CJ.A0y) goto L50;
        if (r4 == CJ.A12) goto L50;
        if (r4 == CJ.A0P) goto L50;
        int r6 = CJ.A0g;
        if (A0Y[3].length() != 6) goto L45;
        A0Y[7] = "Eu3";
        if (r4 == r6) goto L50;
        if (r4 == CJ.A0Q) goto L50;
        return false;
    L45:
        throw new RuntimeException();
    }

    private boolean A0Y(InterfaceC3219Bt r11) throws IOException, InterruptedException {
        if (this.A00 == 0) goto L5;
    L8:
        long r0 = this.A07;
        if (r0 != 1) goto L29;
        r11.readFully(this.A0O.A00, 8, 8);
        int headerBytesRemaining = this.A00;
        this.A00 = headerBytesRemaining + 8;
        if (A0Y[5].charAt(2) == 'C') goto L61;
        A0Y[6] = "6cAY2NAyMtL9j2hMAwiIzwyy";
        this.A07 = this.A0O.A0N();
    L13:
        long r2 = this.A07;
        int r8 = this.A00;
        if (A0Y[1].length() == 5) goto L25;
        String[] r7 = A0Y;
        r7[2] = "YhN2vmsMCgc";
        r7[4] = "GXPkMa8ctqb";
        if (r2 < r8) goto L55;
    L17:
        long r1 = r11.A7i() - ((long) this.A00);
        if (this.A01 != CJ.A0j) goto L42;
        int r9 = this.A0K.size();
        int r10 = 0;
    L20:
        if (r10 >= r9) goto L42;
        C3229Cg r3 = this.A0K.valueAt(r10).A07;
        r3.A03 = r1;
        r3.A04 = r1;
        r3.A05 = r1;
        if (A0Y[3].length() != 6) goto L23;
        A0Y[0] = "GrBVN";
        r10 = r10 + 1;
        goto L20
    L23:
        String[] r12 = A0Y;
        r12[2] = "tKeeSnEBB5V";
        r12[4] = "1ppH9MP2kpM";
        r10 = r10 + 0;
    L42:
        if (this.A01 != CJ.A0c) goto L49;
        this.A0D = null;
        this.A09 = this.A07 + r1;
        if (this.A0F == true) goto L46;
        this.A0C.AFi(new C3750Xj(this.A08, r1));
        this.A0F = true;
    L46:
        this.A02 = 2;
        return true;
    L49:
        if (A0W(this.A01) == false) goto L57;
        long r5 = (r11.A7i() + this.A07) - 8;
        this.A0T.push(new XT(this.A01, r5));
        if (this.A07 != this.A00) goto L53;
        A0F(r5);
    L70:
        return true;
    L53:
        A0B();
        goto L70
    L57:
        if (A0X(this.A01) == false) goto L63;
        int r4 = this.A00;
        String[] r6 = A0Y;
        if (r6[2].length() != r6[4].length()) goto L61;
        A0Y[7] = "6Yw";
        if (r4 != 8) goto L74;
        long r13 = this.A07;
        if (r13 > 2147483647L) goto L72;
        this.A0E = new C3361Hz((int) r13);
        System.arraycopy(this.A0O.A00, 0, this.A0E.A00, 0, 8);
        this.A02 = 1;
        goto L70
    L72:
        throw new C31699v(A0A(241, 49, 53));
    L74:
        throw new C31699v(A0A(190, 51, 24));
    L63:
        if (this.A07 > 2147483647L) goto L76;
        this.A0E = null;
        this.A02 = 1;
        goto L70
    L76:
        throw new C31699v(A0A(479, 53, 2));
    L55:
        throw new C31699v(A0A(2, 48, 114));
    L25:
        A0Y[7] = "I3p";
        if (r2 < r8) goto L55;
    L61:
        throw new RuntimeException();
    L29:
        if (r0 != 0) goto L13;
        long r14 = r11.A7I();
        if (r14 != (-1)) goto L38;
        if (this.A0T.isEmpty() == true) goto L38;
        ArrayDeque<XT> r15 = this.A0T;
        if (A0Y[6].length() == 17) goto L40;
        A0Y[0] = "9SBPW";
        r14 = r15.peek().A00;
        goto L38
    L40:
        r14 = r15.peek().A00;
    L38:
        if (r14 == (-1)) goto L13;
        long r16 = r14 - r11.A7i();
        int trackCount = this.A00;
        this.A07 = r16 + ((long) trackCount);
        goto L13
    L5:
        if (r11.AEM(this.A0O.A00, 0, 8, true) == true) goto L7;
        return false;
    L7:
        this.A00 = 8;
        this.A0O.A0Y(0);
        this.A07 = this.A0O.A0M();
        this.A01 = this.A0O.A08();
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private boolean A0Z(InterfaceC3219Bt r19) throws IOException, InterruptedException {
        int r14 = 4;
        int r13 = 1;
        int r12 = 0;
        if (this.A02 == 3) goto L5;
    L33:
        C3229Cg r10 = this.A0D.A07;
        CV r3 = this.A0D;
        String[] r2 = A0Y;
        if (r2[2].length() == r2[4].length()) goto L61;
        A0Y[7] = "Pqi";
        C3227Ce r6 = r3.A05;
        C4 r5 = this.A0D.A06;
        int r4 = this.A0D.A01;
        long r1 = r10.A00(r4) * 1000;
        IB r0 = this.A0S;
        if (r0 == null) goto L39;
    L37:
        r1 = r0.A06(r1);
    L39:
        if (r6.A01 == 0) goto L64;
        byte[] r9 = this.A0Q.A00;
        r9[0] = 0;
        r9[1] = 0;
        r9[2] = 0;
        int r8 = r6.A01 + 1;
        int r17 = 4 - r6.A01;
    L42:
        if (this.A04 >= this.A06) goto L67;
        int r15 = this.A05;
        if (A0Y[1].length() == 5) goto L54;
        String[] r16 = A0Y;
        r16[2] = "oY9Cfc6NZLH";
        r16[4] = "IHvoiGll8tT";
        if (r15 == 0) goto L47;
    L57:
        if (this.A0G == false) goto L60;
        this.A0P.A0W(r15);
        r19.readFully(this.A0P.A00, r12, this.A05);
        r5.AFR(this.A0P, this.A05);
        int r7 = this.A05;
        int r18 = AbstractC3357Hv.A02(this.A0P.A00, this.A0P.A07());
        this.A0P.A0Y(A0A(686, 10, 6).equals(r6.A07.A0O) ? 1 : 0);
        this.A0P.A0X(r18);
        AbstractC3310Fy.A03(r1, this.A0P, this.A0H);
    L59:
        this.A04 += r7;
        this.A05 -= r7;
        r14 = 4;
        r13 = 1;
        r12 = 0;
        goto L42
    L60:
        r7 = r5.AFQ(r19, r15, false);
    L47:
        r19.readFully(r9, r17, r8);
        this.A0Q.A0Y(r12);
        this.A05 = this.A0Q.A0H() - r13;
        this.A0R.A0Y(r12);
        r5.AFR(this.A0R, r14);
        r5.AFR(this.A0Q, r13);
        if (this.A0H.length > 0) goto L50;
    L53:
        boolean r11 = false;
    L52:
        this.A0G = r11;
        this.A04 += 5;
        this.A06 += r17;
        goto L42
    L50:
        if (AbstractC3357Hv.A0C(r6.A07.A0O, r9[r14]) == false) goto L53;
        r11 = true;
        goto L52
    L54:
        if (r15 != 0) goto L57;
    L67:
        boolean r110 = r10.A0I[r4];
        C3 r20 = null;
        int r111 = r110;
        if (r10.A0A == false) goto L73;
        int r112 = (r110 ? 1 : 0) | 1073741824;
        if (r10.A08 == null) goto L78;
        C3228Cf r21 = r10.A08;
    L72:
        r20 = r21.A01;
        r111 = r112;
        goto L73
    L78:
        r21 = r6.A00(r10.A07.A02);
    L73:
        C3 r113 = r20;
        C4 r22 = r5;
        r22.AFS(r1, r111, this.A06, 0, r113);
        A0E(r1);
        if (this.A0D.A08() == true) goto L76;
        this.A0D = null;
    L76:
        this.A02 = 3;
        return true;
    L64:
        int r23 = this.A04;
        int r24 = this.A06;
        if (r23 >= r24) goto L67;
        this.A04 += r5.AFQ(r19, r24 - r23, false);
        goto L64
    L61:
        A0Y[0] = "M6XHB";
        r6 = r3.A05;
        r5 = this.A0D.A06;
        r4 = this.A0D.A01;
        r1 = r10.A00(r4) * 1000;
        r0 = this.A0S;
        if (r0 == null) goto L39;
    L5:
        if (this.A0D != null) goto L20;
        CV r25 = A07(this.A0K);
        if (r25 != null) goto L14;
        int r26 = (int) (this.A09 - r19.A7i());
        if (r26 < 0) goto L13;
        r19.AGP(r26);
        A0B();
        return false;
    L13:
        throw new C31699v(A0A(346, 35, 56));
    L14:
        int r27 = (int) (r25.A07.A0G[r25.A02] - r19.A7i());
        if (r27 >= 0) goto L17;
        Log.w(A0A(org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3, 22, 24), A0A(150, 40, 46));
        r27 = 0;
    L17:
        r19.AGP(r27);
        if (A0Y[6].length() == 17) goto L28;
        A0Y[3] = "TF0FBE";
        this.A0D = r25;
        goto L20
    L28:
        throw new RuntimeException();
    L20:
        this.A06 = this.A0D.A07.A0D[this.A0D.A01];
        if (this.A0D.A01 >= this.A0D.A03) goto L30;
        r19.AGP(this.A06);
        CV.A02(this.A0D);
        if (this.A0D.A08() == true) goto L25;
        this.A0D = null;
    L25:
        this.A02 = 3;
        return true;
    L30:
        if (this.A0D.A05.A02 != 1) goto L32;
        this.A06 -= 8;
        r19.AGP(8);
    L32:
        int r28 = this.A0D.A03();
        this.A04 = r28;
        this.A06 += r28;
        this.A02 = 4;
        this.A05 = 0;
        goto L33
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final void A8o(InterfaceC3220Bu r5) {
        this.A0C = r5;
        C3227Ce r0 = this.A0N;
        if (r0 == null) goto L6;
        CV r2 = new CV(r5.AGi(0, r0.A03));
        r2.A07(this.A0N, new CP(0, 0, 0, 0));
        this.A0K.put(0, r2);
        A0C();
        this.A0C.A5Y();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final int AEH(InterfaceC3219Bt r5, C3223Bz r6) throws IOException, InterruptedException {
    L2:
        int r3 = this.A02;
        if (A0Y[6].length() == 17) goto L17;
        A0Y[6] = "Adcvl3OLLWBEEjCvRjB7l1tHvWvuGk";
        switch(r3) {
            case 0: goto L13;
            case 1: goto L11;
            case 2: goto L10;
            default: goto L7;
        };
    L10:
        A0H(r5);
        goto L2
    L11:
        A0G(r5);
        goto L2
    L13:
        if (A0Y(r5) == true) goto L2;
        return -1;
    L7:
        if (A0Z(r5) == false) goto L2;
        return 0;
    L17:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final void AFh(long r4, long r6) {
        int r2 = this.A0K.size();
        int i = 0;
    L3:
        if (i >= r2) goto L5;
        this.A0K.valueAt(i).A04();
        i = i + 1;
        goto L3
    L5:
        this.A0U.clear();
        this.A03 = 0;
        this.A0A = r6;
        this.A0T.clear();
        A0B();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final boolean AGR(InterfaceC3219Bt r2) throws IOException, InterruptedException {
        return AbstractC3226Cc.A03(r2);
    }
}
