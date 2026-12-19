package com.facebook.ads.redexgen.X;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3307Fv {
    public static byte[] A0M;
    public static String[] A0N;
    public static final int A0O = 0;
    public static final int A0P = 0;
    public static final int A0Q = 0;
    public static final int[] A0R = null;
    public static final int[] A0S = null;
    public static final int[] A0T = null;
    public static final int[] A0U = null;
    public static final int[] A0V = null;
    public static final int[] A0W = null;
    public static final int[] A0X = null;
    public static final boolean[] A0Y = null;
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
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public final SpannableStringBuilder A0K;
    public final List<SpannableString> A0L;

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0M, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 93);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A0M = new byte[]{81, 106, 97, 124, 116, 97, 103, 112, 97, 96, 36, 110, 113, 119, 112, 109, 98, 109, 103, 101, 112, 109, 107, 106, 36, 114, 101, 104, 113, 97, 62, 36};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 17 out of bounds for length 17
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final WJ A05() {
        if (A0H() == true) goto L5;
        SpannableStringBuilder r5 = new SpannableStringBuilder();
        int r1 = 0;
    L12:
        if (r1 >= this.A0L.size()) goto L14;
        r5.append(this.A0L.get(r1));
        r5.append('\n');
        r1 = r1 + 1;
        goto L12
    L14:
        r5.append(A02());
        switch(this.A07) {
            case 0: goto L23;
            case 1: goto L19;
            case 2: goto L18;
            case 3: goto L23;
            default: goto L17;
        };
    L18:
        Layout.Alignment r6 = Layout.Alignment.ALIGN_CENTER;
    L25:
        if (this.A0H == false) goto L47;
        float r10 = this.A05 / 99.0f;
        float r2 = this.A0D / 99.0f;
    L27:
        float r11 = (r10 * 0.9f) + 0.05f;
        float r7 = (0.9f * r2) + 0.05f;
        int r3 = this.A00;
        if ((r3 % 3) != 0) goto L44;
        int r9 = 0;
    L31:
        if ((r3 / 3) != 0) goto L40;
        int r12 = 0;
    L33:
        int r14 = this.A0E;
        if (r14 == A0O) goto L38;
        boolean r13 = true;
    L37:
        return new WJ(r5, r6, r7, 0, r9, r11, r12, Float.MIN_VALUE, r13, r14, this.A09);
    L38:
        r13 = false;
        goto L37
    L40:
        if ((r3 / 3) != 1) goto L42;
        r12 = 1;
        goto L33
    L42:
        r12 = 2;
        goto L33
    L44:
        if ((r3 % 3) != 1) goto L46;
        r9 = 1;
        goto L31
    L46:
        r9 = 2;
        goto L31
    L47:
        r10 = this.A05 / 209.0f;
        r2 = this.A0D / 74.0f;
        goto L27
    L19:
        r6 = Layout.Alignment.ALIGN_OPPOSITE;
        if (A0N[3].charAt(10) == 'W') goto L22;
        A0N[1] = "GUzkX8UKOS2SBWNLmpbuPvYZfRUrk3bC";
        goto L25
    L22:
        A0N[1] = "qTQORRfF62rpJvlAVACWybIcEIDyrroZ";
        goto L25
    L23:
        r6 = Layout.Alignment.ALIGN_NORMAL;
        goto L25
    L17:
        throw new IllegalArgumentException(A03(0, 32, 89) + this.A07);
    L5:
        if (A0N[3].charAt(10) != 'W') goto L7;
        A0N[6] = "XXMrNDw86HMhGPknailYt8C4YmEezPlD";
        return null;
    L7:
        throw new RuntimeException();
    }

    static {
        A0N = new String[]{"bEAjJCvVtkePzUcw9rvynCWhWZ7YtTC", "sFv5If9m5Sphdt63zNjPhUbGsirLMRkb", "dm26J1OSzusJji0dpgrnr09k5LC689lq", "Nx5OZNPL7zWyatFSZAWV1dERcLRuFkfb", "8nXEVS4hfg5ng3YQnnC7NT8u0hAmIJYk", "i1gAYPXKkwHe1sE5BOr5igG8IxAvgiYs", "Y1prefJax7dGS9GUqUH50jWlMMgJtsPr", "K9Y4TfEKpnP3QqzXtNTgN9rOyJLVMPLw"};
        A04();
        A0P = A01(2, 2, 2, 0);
        int r10 = A01(0, 0, 0, 0);
        A0O = r10;
        int r9 = A01(0, 0, 0, 3);
        A0Q = r9;
        A0V = new int[]{0, 0, 0, 0, 0, 2, 0};
        A0W = new int[]{0, 0, 0, 0, 0, 0, 2};
        A0X = new int[]{3, 3, 3, 3, 3, 3, 1};
        A0Y = new boolean[]{false, false, false, true, true, true, false};
        A0U = new int[]{r10, r9, r10, r10, r9, r10, r10};
        A0T = new int[]{0, 1, 2, 3, 4, 3, 4};
        A0S = new int[]{0, 0, 0, 0, 0, 3, 3};
        A0R = new int[]{r10, r10, r10, r10, r10, r9, r9};
    }

    public C3307Fv() {
        this.A0L = new ArrayList();
        this.A0K = new SpannableStringBuilder();
        A08();
    }

    public static int A00(int r1, int r2, int r3) {
        return A01(r1, r2, r3, 0);
    }

    public static int A01(int r5, int r6, int r7, int r8) {
        int r4 = 0;
        AbstractC3336Ha.A00(r5, 0, 4);
        AbstractC3336Ha.A00(r6, 0, 4);
        AbstractC3336Ha.A00(r7, 0, 4);
        AbstractC3336Ha.A00(r8, 0, 4);
        switch(r8) {
            case 0: goto L18;
            case 1: goto L18;
            case 2: goto L17;
            case 3: goto L16;
            default: goto L4;
        };
    L4:
        int r3 = 255;
    L6:
        if (r5 <= 1) goto L15;
        int alpha = 255;
    L8:
        if (r6 <= 1) goto L14;
        int r0 = 255;
    L10:
        if (r7 <= 1) goto L13;
        r4 = 255;
    L13:
        return Color.argb(r3, alpha, r0, r4);
    L14:
        r0 = 0;
        goto L10
    L15:
        alpha = 0;
        goto L8
    L16:
        r3 = 0;
        goto L6
    L17:
        r3 = 127;
        goto L6
    L18:
        r3 = 255;
        goto L6
    }

    private final SpannableString A02() {
        SpannableStringBuilder r4 = new SpannableStringBuilder(this.A0K);
        int r5 = r4.length();
        if (r5 <= 0) goto L21;
        if (this.A06 == (-1)) goto L8;
        r4.setSpan(new StyleSpan(2), this.A06, r5, 33);
    L8:
        if (this.A0C == (-1)) goto L10;
        r4.setSpan(new UnderlineSpan(), this.A0C, r5, 33);
    L10:
        int r7 = this.A04;
        int length = A0N[0].length();
        if (length != 31) goto L13;
        A0N[4] = "UcnYu1PwHAGC3vbuX83YmC5zO9IPxpwr";
        if (r7 == (-1)) goto L18;
        r4.setSpan(new ForegroundColorSpan(this.A03), this.A04, r5, 33);
    L18:
        if (this.A02 == (-1)) goto L21;
        r4.setSpan(new BackgroundColorSpan(this.A01), this.A02, r5, 33);
        goto L21
    L13:
        throw new RuntimeException();
    L21:
        return new SpannableString(r4);
    }

    public final void A06() {
        int r2 = this.A0K.length();
        if (r2 <= 0) goto L6;
        int length = r2 - 1;
        this.A0K.delete(length, r2);
        return;
    }

    public final void A07() {
        this.A0L.clear();
        this.A0K.clear();
        this.A06 = -1;
        this.A0C = -1;
        this.A04 = -1;
        this.A02 = -1;
        this.A0A = 0;
    }

    public final void A08() {
        A07();
        this.A0G = false;
        this.A0J = false;
        this.A09 = 4;
        this.A0H = false;
        this.A0D = 0;
        this.A05 = 0;
        this.A00 = 0;
        this.A0B = 15;
        this.A0I = true;
        this.A07 = 0;
        this.A0F = 0;
        this.A08 = 0;
        int r1 = A0O;
        this.A0E = r1;
        this.A03 = A0P;
        this.A01 = r1;
    }

    public final void A09(char r7) {
        if (r7 != '\n') goto L27;
        this.A0L.add(A02());
        this.A0K.clear();
        if (this.A06 == (-1)) goto L8;
        this.A06 = 0;
    L8:
        if (this.A0C == (-1)) goto L11;
        this.A0C = 0;
    L11:
        if (this.A04 == (-1)) goto L14;
        this.A04 = 0;
    L14:
        if (this.A02 == (-1)) goto L17;
        this.A02 = 0;
    L17:
        if (this.A0I == false) goto L25;
        int r5 = this.A0L.size();
        int r3 = this.A0B;
        if (A0N[3].charAt(10) != 'W') goto L21;
        A0N[0] = "z94yFfaTy8Odmt8n2fLZMjDbCxUThPz";
        if (r5 < r3) goto L25;
    L26:
        this.A0L.remove(0);
        goto L17
    L21:
        throw new RuntimeException();
    L25:
        if (this.A0L.size() >= 15) goto L26;
        return;
    L27:
        this.A0K.append(r7);
    }

    public final void A0A(int r2, int r3) {
        if (this.A0A == r2) goto L5;
        A09('\n');
    L5:
        this.A0A = r2;
    }

    public final void A0B(int r7, int r8, int r9) {
        if (this.A04 == (-1)) goto L8;
        if (this.A03 == r7) goto L8;
        this.A0K.setSpan(new ForegroundColorSpan(this.A03), this.A04, this.A0K.length(), 33);
    L8:
        if (r7 == A0P) goto L11;
        this.A04 = this.A0K.length();
        this.A03 = r7;
    L11:
        if (this.A02 == (-1)) goto L16;
        if (this.A01 == r8) goto L16;
        this.A0K.setSpan(new BackgroundColorSpan(this.A01), this.A02, this.A0K.length(), 33);
    L16:
        if (r8 == A0O) goto L19;
        this.A02 = this.A0K.length();
        this.A01 = r8;
        return;
    }

    public final void A0C(int r7, int r8, int r9, boolean r10, boolean r11, int r12, int r13) {
        if (this.A06 == (-1)) goto L10;
        if (r10 == true) goto L6;
        this.A0K.setSpan(new StyleSpan(2), this.A06, this.A0K.length(), 33);
        this.A06 = -1;
    L6:
        int r3 = this.A0C;
        if (A0N[3].charAt(10) != 'W') goto L9;
        A0N[3] = "GaQXCBjIxpWixMOvnA1JS7CVs7IBjZSt";
        if (r3 == (-1)) goto L17;
        if (r11 == true) goto L19;
        this.A0K.setSpan(new UnderlineSpan(), this.A0C, this.A0K.length(), 33);
        this.A0C = -1;
        return;
    L19:
        return;
    L17:
        if (r11 == false) goto L20;
        this.A0C = this.A0K.length();
        return;
    L20:
        return;
    L9:
        throw new RuntimeException();
    L10:
        if (r10 == false) goto L6;
        this.A06 = this.A0K.length();
        goto L6
    }

    public final void A0D(int r1, int r2, boolean r3, int r4, int r5, int r6, int r7) {
        this.A0E = r1;
        this.A07 = r7;
    }

    public final void A0E(boolean r1) {
        this.A0J = r1;
    }

    public final void A0F(boolean r12, boolean r13, boolean r14, int r15, boolean r16, int r17, int r18, int r19, int r20, int r21, int r22, int r23) {
        this.A0G = true;
        this.A0J = r12;
        this.A0I = r13;
        this.A09 = r15;
        this.A0H = r16;
        this.A0D = r17;
        this.A05 = r18;
        this.A00 = r21;
        if (this.A0B == (r19 + 1)) goto L16;
        int r4 = r19 + 1;
        if (A0N[1].charAt(10) == 's') goto L14;
        A0N[5] = "GL1AptVbsbHBPnQiC9PDsuTMTdKpKMZ4";
        this.A0B = r4;
    L7:
        if (r13 == false) goto L11;
        if (this.A0L.size() < this.A0B) goto L11;
    L12:
        this.A0L.remove(0);
    L11:
        if (this.A0L.size() < 15) goto L16;
    L14:
        throw new RuntimeException();
    L16:
        if (r22 == 0) goto L21;
        if (this.A0F == r22) goto L21;
        this.A0F = r22;
        int r2 = r22 - 1;
        A0D(A0U[r2], A0Q, A0Y[r2], 0, A0W[r2], A0X[r2], A0V[r2]);
    L21:
        if (r23 != 0) goto L23;
        return;
    L23:
        if (this.A08 == r23) goto L30;
        this.A08 = r23;
        int r3 = r23 - 1;
        A0C(0, 1, 1, false, false, A0S[r3], A0T[r3]);
        A0B(A0P, A0R[r3], A0O);
        return;
    }

    public final boolean A0G() {
        return this.A0G;
    }

    public final boolean A0H() {
        if (A0G() == true) goto L5;
    L8:
        return true;
    L5:
        if (this.A0L.isEmpty() == true) goto L7;
    L10:
        return false;
    L7:
        if (this.A0K.length() != 0) goto L10;
        goto L8
    }

    public final boolean A0I() {
        return this.A0J;
    }
}
