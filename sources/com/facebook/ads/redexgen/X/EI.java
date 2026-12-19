package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class EI implements Handler.Callback, WQ, InterfaceC3319Gi, InterfaceC3277Ep, C9Z, A6 {
    public static byte[] A0V;
    public static String[] A0W;
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public C31609l A04;
    public C31709w A05;
    public AD A06;
    public InterfaceC3278Eq A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public Y5[] A0C;
    public final long A0D;
    public final Handler A0E;
    public final HandlerThread A0F;
    public final Y8 A0G;
    public final Y6 A0H;
    public final C31599k A0I;
    public final InterfaceC31659r A0J;
    public final C31689u A0K;
    public final AF A0L;
    public final AG A0M;
    public final AbstractC3320Gj A0N;
    public final C3321Gk A0O;
    public final InterfaceC3339Hd A0P;
    public final InterfaceC3349Hn A0Q;
    public final ArrayList<C31589j> A0R;
    public final boolean A0S;
    public final Y5[] A0T;
    public final AA[] A0U;

    public static String A06(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0V, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 42);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A07() throws C31519c, IOException {
        long r3 = this.A0P.AGs();
        A0I();
        if (this.A0K.A0P() == true) goto L6;
        A0B();
        A0R(r3, 10);
        return;
    L6:
        C31669s r2 = this.A0K.A0G();
        IC.A02(A06(150, 10, 20));
        A0J();
        long r5 = SystemClock.elapsedRealtime() * 1000;
        r2.A08.A5A(this.A05.A0A - this.A0D, this.A0S);
        boolean r13 = true;
        boolean r11 = true;
        Y5[] r12 = this.A0C;
        int r9 = r12.length;
        int r8 = 0;
    L7:
        if (r8 >= r9) goto L28;
        Y5 r7 = r12[r8];
        r7.AFB(this.A03, r5);
        boolean r1 = true;
        if (r13 == true) goto L11;
    L27:
        r13 = false;
    L14:
        if (r7.A9C() == false) goto L16;
    L19:
        boolean r0 = true;
    L20:
        if (r0 == true) goto L22;
        r7.AAP();
    L22:
        if (r11 == false) goto L25;
        if (r0 == false) goto L25;
    L24:
        r11 = r1;
        r8 = r8 + 1;
    L25:
        r1 = false;
        goto L24
    L16:
        if (r7.A91() == true) goto L19;
        if (A0s(r7) == true) goto L19;
        r0 = false;
        goto L20
    L11:
        if (r7.A91() == false) goto L27;
        r13 = true;
        goto L14
    L28:
        if (r11 == true) goto L30;
        A0B();
    L30:
        long r10 = r2.A02.A01;
        if (r13 == false) goto L45;
        if (r10 == (-9223372036854775807L)) goto L37;
        if (r10 > this.A05.A0A) goto L45;
    L37:
        if (r2.A02.A05 == false) goto L45;
        A0N(4);
        A0H();
    L40:
        if (this.A05.A00 != 2) goto L62;
        Y5[] r14 = this.A0C;
        int r4 = r14.length;
        int r6 = 0;
    L42:
        if (r6 >= r4) goto L62;
        r14[r6].AAP();
        r6 = r6 + 1;
    L62:
        boolean r15 = this.A08;
        if (A0W[7].charAt(9) != '8') goto L65;
        A0W[5] = "rTELFOhgZqImPwKgVJI0nXuoysvpkaxO";
        if (r15 == false) goto L71;
        if (this.A05.A00 != 3) goto L71;
    L72:
        A0R(r3, 10);
    L73:
        IC.A00();
        return;
    L71:
        if (this.A05.A00 == 2) goto L72;
        if (this.A0C.length != 0) goto L78;
    L80:
        this.A0Q.AF8(2);
        goto L73
    L78:
        if (this.A05.A00 == 4) goto L80;
        A0R(r3, 1000);
        goto L73
    L65:
        throw new RuntimeException();
    L45:
        if (this.A05.A00 != 2) goto L52;
        if (A0u(r11) == false) goto L52;
        A0N(3);
        if (this.A08 == false) goto L40;
        A0G();
    L52:
        if (this.A05.A00 != 3) goto L40;
        int r16 = this.A0C.length;
        String[] r17 = A0W;
        String r18 = r17[4];
        String r19 = r17[3];
        if (r18.length() == r19.length()) goto L82;
        String[] r20 = A0W;
        r20[4] = "Eggx5Ft4Lgnx6HVrotcHBkscR";
        r20[3] = "Urp4oA4mdP1paz0o5Y10JqXrCe";
        if (r16 == 0) goto L58;
        if (r11 == true) goto L40;
    L61:
        this.A09 = this.A08;
        A0N(2);
        A0H();
        goto L40
    L58:
        if (A0q() == false) goto L61;
    L82:
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 15
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A0E() throws C31519c {
        if (this.A0K.A0P() == true) goto L5;
        return;
    L5:
        float r7 = this.A0G.A7h().A01;
        C31669s r5 = this.A0K.A0G();
        C31669s r4 = this.A0K.A0H();
        if (A0W[6].length() != 17) goto L8;
        String[] r2 = A0W;
        r2[1] = "D9etX6yGBrwjRzOUEpEFU5ER5XUfrbIh";
        r2[0] = "v3YP09X53VrDeZJkDNiGeietvmwAimn0";
        boolean r6 = true;
    L10:
        if (r5 == null) goto L13;
        if (r5.A06 == false) goto L83;
        if (r5.A0I(r7) == true) goto L17;
        if (r5 != r4) goto L54;
        r6 = false;
    L54:
        r5 = r5.A01;
        goto L10
    L17:
        if (A0W[2].charAt(12) == 'N') goto L49;
        A0W[2] = "qdzsaLeT6GVLLZLLIHWPE1kBVsafqqMr";
        if (r6 == false) goto L56;
    L20:
        C31669s r8 = this.A0K.A0G();
        boolean r3 = this.A0K.A0S(r8);
        boolean[] r9 = new boolean[this.A0T.length];
        long r10 = r8.A0B(this.A05.A0A, r3, r9);
        A0i(r8.A03, r8.A04);
        if (this.A05.A00 != 4) goto L23;
    L25:
        int r11 = 0;
        if (A0W[2].charAt(12) == 'N') goto L48;
        String[] r12 = A0W;
        r12[1] = "v6rigB8My08mC5ZvZtTcxONYTtnHkhiY";
        r12[0] = "jJJ7EyTzSHhVUQBMBNjuu6IlWzfsi9o6";
        boolean[] r13 = new boolean[this.A0T.length];
        int r14 = 0;
    L28:
        Y5[] r1 = this.A0T;
        if (r14 >= r1.length) goto L55;
        Y5 r15 = r1[r14];
        if (r15.A81() == 0) goto L47;
        boolean r0 = true;
    L33:
        r13[r14] = r0;
        FB r16 = r8.A0A[r14];
        if (r16 == null) goto L37;
        r11 = r11 + 1;
    L37:
        if (r13[r14] == false) goto L41;
        if (r16 == r15.A84()) goto L43;
        A0b(r15);
        goto L41
    L43:
        if (r9[r14] == false) goto L41;
        long r17 = this.A03;
        if (A0W[5].charAt(1) == 'w') goto L68;
        A0W[7] = "kUW5tsmcM8CZIAjkj84TOGdyZAx2gWc6";
        r15.AFN(r17);
        goto L41
    L68:
        throw new RuntimeException();
    L41:
        r14 = r14 + 1;
        goto L28
    L47:
        r0 = false;
        goto L33
    L55:
        this.A05 = this.A05.A05(r8.A03, r8.A04);
        A0p(r13, r11);
    L59:
        int r18 = this.A05.A00;
        if (A0W[6].length() != 17) goto L8;
        String[] r19 = A0W;
        r19[4] = "GCKjwcvTJfMpQgG8NpKVbaI1H";
        r19[3] = "kOcbaoLdOMGBVdRezVYeBIh2yM";
        if (r18 == 4) goto L84;
        A09();
        A0J();
        InterfaceC3349Hn r20 = this.A0Q;
        if (A0W[6].length() != 17) goto L8;
        A0W[5] = "0v8QL5oJXgBRdj6LoWxDDzyaCLbuPlQC";
        r20.AFn(2);
        return;
    L84:
        return;
    L48:
        A0W[7] = "5RhHFxqKf8KludlSzI9zDK8m295dvAFV";
        r13 = new boolean[this.A0T.length];
        r14 = 0;
        goto L28
    L23:
        if (r10 == this.A05.A0A) goto L25;
        C31709w r21 = this.A05;
        this.A05 = r21.A04(r21.A04, r10, this.A05.A01);
        this.A0I.A04(4);
        A0P(r10);
    L56:
        this.A0K.A0S(r5);
        if (r5.A06 == false) goto L59;
        r5.A0A(Math.max(r5.A02.A03, r5.A08(this.A03)), false);
        A0i(r5.A03, r5.A04);
        goto L59
    L49:
        A0W[5] = "7WrBcNkU6uNk4nx5t1RXmqyIgKSjjx3l";
        if (r6 == false) goto L56;
    L83:
        return;
    L13:
        return;
    L8:
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 16 out of bounds for length 13
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A0I() throws C31519c, IOException {
        EI r3 = this;
        InterfaceC3278Eq r1 = r3.A07;
        if (r1 != null) goto L6;
        return;
    L6:
        if (r3.A01 <= 0) goto L9;
        r1.AAO();
        return;
    L9:
        A0C();
        C31669s r0 = r3.A0K.A0F();
        if (r0 != null) goto L12;
    L13:
        r3.A0k(false);
    L15:
        if (r3.A0K.A0P() == true) goto L20;
        return;
    L20:
        C31669s r5 = r3.A0K.A0G();
        C31669s r4 = r3.A0K.A0H();
        boolean r8 = false;
    L21:
        boolean r6 = r3.A08;
        if (A0W[6].length() != 17) goto L24;
        String[] r2 = A0W;
        r2[4] = "7VXwhx8w334qXwwhe6EPuoxrs";
        r2[3] = "i8G0S3EG91lb4Tbi5TJ2bFfoM2";
        if (r6 == false) goto L43;
        if (r5 == r4) goto L43;
        if (r3.A03 < r5.A01.A00) goto L43;
        if (r8 == false) goto L32;
        A0A();
    L32:
        boolean r7 = r5.A02.A06;
        String[] r9 = A0W;
        String r10 = r9[1];
        String r11 = r9[0];
        if (r10.charAt(10) == r11.charAt(10)) goto L38;
        A0W[7] = "JHuaS3X828K0z1yeMtavkm7JkVnfol1Z";
        if (r7 == false) goto L41;
    L36:
        int r12 = 0;
    L37:
        C31669s r13 = r5;
        r5 = r3.A0K.A0C();
        r3.A0V(r13);
        r3.A05 = r3.A05.A04(r5.A02.A04, r5.A02.A03, r5.A02.A00);
        r3.A0I.A04(r12);
        A0J();
        r8 = true;
    L41:
        r12 = 3;
        goto L37
    L38:
        A0W[5] = "wtrsjVL1JaCAi24uhunV07R35PJNTCvI";
        if (r7 == false) goto L41;
    L43:
        if (r4.A02.A05 == false) goto L57;
        int r14 = 0;
    L45:
        Y5[] r15 = r3.A0T;
        if (r14 >= r15.length) goto L55;
        Y5 r16 = r15[r14];
        FB r17 = r4.A0A[r14];
        if (r17 == null) goto L54;
        if (r16.A84() != r17) goto L54;
        if (r16.A8a() == false) goto L54;
        r16.AFy();
    L54:
        r14 = r14 + 1;
        goto L45
    L55:
        return;
    L57:
        if (r4.A01 != null) goto L59;
        return;
    L59:
        if (r4.A01.A06 == false) goto L131;
        int r18 = 0;
    L62:
        Y5[] r19 = r3.A0T;
        if (r18 >= r19.length) goto L76;
        Y5 r20 = r19[r18];
        FB r21 = r4.A0A[r18];
        FB r22 = r20.A84();
        String[] r23 = A0W;
        String r24 = r23[1];
        String r25 = r23[0];
        if (r24.charAt(10) == r25.charAt(10)) goto L73;
        A0W[2] = "GzZd6F7lJVp08TeGQitpN19OrvCnG4PK";
        if (r22 != r21) goto L71;
    L68:
        if (r21 == null) goto L72;
        if (r20.A8a() == true) goto L72;
        return;
    L72:
        r18 = r18 + 1;
        goto L62
    L71:
        return;
    L73:
        A0W[5] = "G5Kl7lcZBM87T4fNUwO1IYVdGnNcsgpo";
        if (r22 == r21) goto L68;
        return;
    L76:
        C3321Gk r26 = r4.A04;
        C31669s r27 = r3.A0K.A0D();
        C3321Gk r28 = r27.A04;
        if (r27.A08.AEL() == (-9223372036854775807L)) goto L105;
        boolean r110 = true;
    L79:
        int r29 = 0;
    L80:
        Y5[] r30 = r3.A0T;
        String[] r31 = A0W;
        String r32 = r31[1];
        String r33 = r31[0];
        if (r32.charAt(10) == r33.charAt(10)) goto L103;
        A0W[5] = "zgqvIFw9hHXttypZtkJx3efsgqUZ32NO";
        if (r29 >= r30.length) goto L134;
    L84:
        Y5 r34 = r30[r29];
        if (r26.A00(r29) == false) goto L86;
        if (r110 == false) goto L90;
        r34.AFy();
        goto L86
    L90:
        if (r34.A8y() == true) goto L86;
        InterfaceC3317Gg r111 = r28.A01.A00(r29);
        boolean r35 = r28.A00(r29);
        if (r3.A0U[r29].A8C() != 5) goto L100;
        boolean r36 = true;
    L94:
        AB r37 = r26.A03[r29];
        AB r38 = r28.A03[r29];
        if (r35 == true) goto L97;
    L101:
        r34.AFy();
        goto L86
    L97:
        if (r38.equals(r37) == false) goto L101;
        if (r36 == true) goto L101;
        r34.AFD(A0v(r111), r27.A0A[r29], r27.A07());
        goto L86
    L100:
        r36 = false;
    L86:
        r29 = r29 + 1;
        r3 = this;
        goto L80
    L134:
        return;
    L103:
        if (r29 < r30.length) goto L84;
        return;
    L105:
        r110 = false;
        goto L79
    L131:
        return;
    L24:
        throw new RuntimeException();
    L12:
        if (r0.A0H() == true) goto L13;
        if (r3.A05.A08 == true) goto L15;
        A09();
        goto L15
    }

    public static void A0K() {
        byte[] r3 = {68, 121, 110, 81, 109, 96, 120, 100, 115, 72, 108, 113, 109, 72, 111, 117, 100, 115, 111, 96, 109, 111, 82, 69, 122, 70, 75, 83, 79, 88, 99, 71, 90, 70, 99, 68, 94, 79, 88, 68, 75, 70, 16, 98, 75, 68, 78, 70, 79, 88, 66, 108, 101, 100, 121, 98, 101, 108, 43, 102, 110, 120, 120, 106, 108, 110, 120, 43, 120, 110, 101, 127, 43, 106, 109, 127, 110, 121, 43, 121, 110, 103, 110, 106, 120, 110, 37, 69, 98, 120, 105, 126, 98, 109, 96, 44, 126, 121, 98, 120, 101, 97, 105, 44, 105, 126, 126, 99, 126, 34, 24, 36, 41, 49, 42, 41, 43, 35, 104, 45, 58, 58, 39, 58, 102, 74, 118, 108, 107, 122, 124, 57, 124, 107, 107, 118, 107, 55, 72, 111, 116, 107, 59, 125, 122, 114, 119, 126, 127, 53, 90, 81, 109, 81, 83, 91, 105, 81, 76, 85};
        String[] r2 = A0W;
        String r1 = r2[1];
        String r4 = r2[0];
        if (r1.charAt(10) == r4.charAt(10)) goto L7;
        A0W[7] = "OuUcfGxYs8HKuxzYIQS3N8YCcqwYwO9D";
        A0V = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A0S(C31579i r15) throws C31519c {
        if (r15.A01 == this.A07) goto L5;
        return;
    L5:
        AH r10 = this.A05.A03;
        AH r7 = r15.A00;
        Object r2 = r15.A02;
        this.A0K.A0N(r7);
        this.A05 = this.A05.A03(r7, r2);
        A0F();
        int r3 = this.A01;
        if (r3 <= 0) goto L28;
        this.A0I.A03(r3);
        this.A01 = 0;
        C31609l r1 = this.A04;
        if (r1 == null) goto L19;
        Pair<Integer, Long> r4 = A04(r1, true);
        this.A04 = null;
        if (r4 != null) goto L13;
        A08();
        return;
    L13:
        int r5 = ((Integer) r4.first).intValue();
        long r6 = ((Long) r4.second).longValue();
        C3276Eo r8 = this.A0K.A0L(r5, r6);
        C31709w r9 = this.A05;
        if (r8.A01() == false) goto L17;
        long r11 = 0;
    L16:
        this.A05 = r9.A04(r8, r11, r6);
        return;
    L17:
        r11 = r6;
        goto L16
    L19:
        if (this.A05.A02 == (-9223372036854775807L)) goto L21;
        return;
    L21:
        if (r7.A0E() == false) goto L23;
        A08();
        return;
    L23:
        Pair<Integer, Long> r12 = A05(r7, r7.A05(this.A0B), -9223372036854775807L);
        int r13 = ((Integer) r12.first).intValue();
        long r14 = ((Long) r12.second).longValue();
        C3276Eo r16 = this.A0K.A0L(r13, r14);
        C31709w r17 = this.A05;
        if (r16.A01() == false) goto L27;
        long r18 = 0;
    L26:
        this.A05 = r17.A04(r16, r18, r14);
        return;
    L27:
        r18 = r14;
        goto L26
    L28:
        int r19 = this.A05.A04.A02;
        long r110 = this.A05.A01;
        if (r10.A0E() == true) goto L31;
        C31669s r20 = this.A0K.A0E();
        if (r20 != null) goto L49;
        Object r21 = r10.A0A(r19, this.A0L, true).A03;
    L41:
        int r22 = r7.A04(r21);
        if (r22 != (-1)) goto L75;
        int r111 = A01(r19, r10, r7);
        if (A0W[2].charAt(12) == 'N') goto L74;
        String[] r23 = A0W;
        r23[4] = "W6zkXP9eIZkyJx4uPbHf9NTX6";
        r23[3] = "m3yrwIeXeqUIkhQgLJp1WNCsrl";
        if (r111 != (-1)) goto L50;
        A08();
        return;
    L50:
        Pair<Integer, Long> r24 = A05(r7, r7.A09(r111, this.A0L).A00, -9223372036854775807L);
        int r25 = ((Integer) r24.first).intValue();
        long r112 = ((Long) r24.second).longValue();
        C3276Eo r26 = this.A0K.A0L(r25, r112);
        r7.A0A(r25, this.A0L, true);
        if (r20 == null) goto L63;
        Object r27 = this.A0L.A03;
        r20.A02 = r20.A02.A00(-1);
    L54:
        if (r20.A01 == null) goto L63;
        r20 = r20.A01;
        if (r20.A09.equals(r27) == true) goto L57;
        r20.A02 = r20.A02.A00(-1);
        goto L54
    L57:
        C31689u r28 = this.A0K;
        C31679t r29 = r20.A02;
        if (A0W[2].charAt(12) == 'N') goto L62;
        A0W[5] = "ODoCru5Men7rnsumvsVlRJsOWyiHNrdt";
        r20.A02 = r28.A0J(r29, r25);
        goto L54
    L62:
        throw new RuntimeException();
    L63:
        boolean r30 = r26.A01();
        if (A0W[6].length() != 17) goto L66;
        A0W[7] = "hRbRvIJE18IQkSZp4h0fxN12mLMfZDhd";
        if (r30 == false) goto L72;
        long r31 = 0;
    L70:
        long r113 = A02(r26, r31);
        this.A05 = this.A05.A04(r26, r113, r112);
        return;
    L72:
        r31 = r112;
        goto L70
    L66:
        throw new RuntimeException();
    L74:
        throw new RuntimeException();
    L75:
        if (r22 == r19) goto L77;
        this.A05 = this.A05.A01(r22);
    L77:
        C3276Eo r32 = this.A05.A04;
        if (r32.A01() == false) goto L88;
        C3276Eo r33 = this.A0K.A0L(r22, r110);
        if (r33.equals(r32) == true) goto L88;
        if (r33.A01() == false) goto L86;
        long r34 = 0;
    L84:
        long r114 = A02(r33, r34);
        this.A05 = this.A05.A04(r33, r114, r110);
        return;
    L86:
        r34 = r110;
    L88:
        if (this.A0K.A0U(r32, this.A03) == true) goto L103;
        A0j(false);
        return;
    L103:
        return;
    L49:
        r21 = r20.A09;
        goto L41
    L31:
        if (r7.A0E() == true) goto L102;
        C3276Eo r35 = this.A0K.A0L(r19, r110);
        C31709w r36 = this.A05;
        if (r35.A01() == false) goto L37;
        long r115 = 0;
    L35:
        this.A05 = r36.A04(r35, r115, r110);
        return;
    L37:
        r115 = r110;
        goto L35
    }

    static {
        A0W = new String[]{"TSIQGmaqgvrUxo0yYDewkVNDuuioOpPV", "LhstooR1wZsH8RVMZSyyF7FJZ5wrHutR", "WZmkRBn8iXpnqDBIN644YOqcruHieEQJ", "OBm1ApV8rqkCiyt7FxArHXpNA0", "RSLtmQKc5IgtmDXEpea3qKBmF", "cT5hSyxhu4oYAFMn61C1ja3cHbuAf9wl", "QQz6Qig88n9IGtqyO", "pBG4ezF2k8D44jdvacVEPM0q7VNUtk0G"};
        A0K();
    }

    public EI(Y5[] r11, AbstractC3320Gj r12, C3321Gk r13, InterfaceC31659r r14, boolean r15, int r16, boolean r17, Handler r18, Y6 r19, InterfaceC3339Hd r20) {
        this.A0T = r11;
        this.A0N = r12;
        this.A0O = r13;
        this.A0J = r14;
        this.A08 = r15;
        this.A02 = r16;
        this.A0B = r17;
        this.A0E = r18;
        this.A0H = r19;
        this.A0P = r20;
        this.A0K = new C31689u();
        this.A0D = r14.A65();
        this.A0S = r14.AFO();
        this.A06 = AD.A03;
        this.A05 = new C31709w(AH.A01, -9223372036854775807L, TrackGroupArray.A04, r13);
        this.A0I = new C31599k(null);
        this.A0U = new AA[r11.length];
        int i = 0;
    L4:
        if (i >= r11.length) goto L6;
        r11[i].AG2(i);
        this.A0U[i] = r11[i].A6I();
        i = i + 1;
        goto L4
    L6:
        this.A0G = new Y8(this, r20);
        this.A0R = new ArrayList();
        this.A0C = new Y5[0];
        this.A0M = new AG();
        this.A0L = new AF();
        r12.A00(this);
        HandlerThread r0 = new HandlerThread(A06(21, 29, 0), -16);
        this.A0F = r0;
        r0.start();
        this.A0Q = r20.A4c(r0.getLooper(), this);
    }

    private int A00() {
        AH r2 = this.A05.A03;
        if (r2.A0E() == false) goto L7;
        return 0;
    L7:
        return r2.A0B(r2.A05(this.A0B), this.A0M).A00;
    }

    private int A01(int r11, AH r12, AH r13) {
        int r5 = r11;
        int maxIterations = -1;
        int r3 = r12.A00();
        int i = 0;
    L3:
        if (i >= r3) goto L8;
        if (maxIterations != (-1)) goto L8;
        r5 = r12.A03(r5, this.A0L, this.A0M, this.A02, this.A0B);
        if (r5 == (-1)) goto L8;
        maxIterations = r13.A04(r12.A0A(r5, this.A0L, true).A03);
        i = i + 1;
    L8:
        return maxIterations;
    }

    private long A02(C3276Eo r3, long r4) throws C31519c {
        if (this.A0K.A0G() == this.A0K.A0H()) goto L7;
        boolean r0 = true;
    L6:
        return A03(r3, r4, r0);
    L7:
        r0 = false;
        goto L6
    }

    private long A03(C3276Eo r9, long r10, boolean r12) throws C31519c {
        A0H();
        this.A09 = false;
        A0N(2);
        C31669s r4 = this.A0K.A0G();
        C31669s newPlayingPeriodHolder = r4;
    L3:
        if (newPlayingPeriodHolder == null) goto L9;
        boolean r7 = A0t(r9, r10, newPlayingPeriodHolder);
        String[] r2 = A0W;
        String r1 = r2[1];
        String r3 = r2[0];
        if (r1.charAt(10) == r3.charAt(10)) goto L24;
        A0W[7] = "3g90ZjAQy8gphAPE4L2ghHg16cmQ019E";
        if (r7 == true) goto L8;
        newPlayingPeriodHolder = this.A0K.A0C();
        goto L3
    L8:
        this.A0K.A0S(newPlayingPeriodHolder);
    L24:
        throw new RuntimeException();
    L9:
        if (r4 != newPlayingPeriodHolder) goto L11;
        if (r12 == true) goto L11;
    L16:
        if (newPlayingPeriodHolder == null) goto L28;
        A0V(r4);
        String[] r5 = A0W;
        String r6 = r5[1];
        String r8 = r5[0];
        if (r6.charAt(10) == r8.charAt(10)) goto L26;
        String[] r11 = A0W;
        r11[4] = "JYav744H3005gGdd3wHQ67gij";
        r11[3] = "FVGbgJ3f5rxs8oy2Mt1O3WpPvx";
        if (newPlayingPeriodHolder.A05 == false) goto L30;
    L21:
        r10 = newPlayingPeriodHolder.A08.AFl(r10);
        WP r13 = newPlayingPeriodHolder.A08;
        long r14 = r10 - this.A0D;
        boolean r15 = this.A0S;
        if (A0W[7].charAt(9) != '8') goto L24;
        A0W[7] = "LvYFslBjN8wEk55S4mS5Jlrj4VNptxmz";
        r13.A5A(r14, r15);
    L30:
        A0P(r10);
        A09();
    L31:
        this.A0Q.AFn(2);
        if (A0W[2].charAt(12) == 'N') goto L24;
        A0W[2] = "qbdkiXSPlbFYutVyIKxCWSr3uDHCS3n2";
        return r10;
    L26:
        if (newPlayingPeriodHolder.A05 == false) goto L30;
    L28:
        this.A0K.A0O(true);
        A0P(r10);
    L11:
        Y5[] r16 = this.A0C;
        int r17 = r16.length;
        int r18 = 0;
    L12:
        if (r18 >= r17) goto L15;
        A0b(r16[r18]);
        r18 = r18 + 1;
        goto L12
    L15:
        this.A0C = new Y5[0];
        r4 = null;
        goto L16
    }

    private Pair<Integer, Long> A04(C31609l r13, boolean r14) {
        AH r4 = this.A05.A03;
        AH r6 = r13.A02;
        if (r4.A0E() == false) goto L6;
        return null;
    L6:
        if (r6.A0E() == false) goto L27;
        r6 = r4;
    L27:
        Pair<Integer, Long> r3 = r6.A07(this.A0M, this.A0L, r13.A00, r13.A01);     // Catch: IndexOutOfBoundsException -> L25
        if (r4 != r6) goto L11;
        return r3;
    L11:
        int r0 = r4.A04(r6.A0A(((Integer) r3.first).intValue(), this.A0L, true).A03);
        if (r0 != (-1)) goto L14;
        if (r14 == false) goto L24;
        int r1 = A01(((Integer) r3.first).intValue(), r6, r4);
        if (r1 == (-1)) goto L24;
        Pair<Integer, Long> r5 = A05(r4, r4.A09(r1, this.A0L).A00, -9223372036854775807L);
        String[] r2 = A0W;
        String r7 = r2[4];
        String r8 = r2[3];
        if (r7.length() == r8.length()) goto L23;
        String[] r9 = A0W;
        r9[1] = "LZRu6qU1d7MAJxELkyp6D6bqJ9pCtQWv";
        r9[0] = "5OOlDtGsHYXmvjCA2lYHypc4I8JTMes9";
        return r5;
    L23:
        throw new RuntimeException();
    L24:
        return null;
    L14:
        return Pair.create(Integer.valueOf(r0), (Long) r3.second);
    L26:
        throw new C31649q(r4, r13.A00, r13.A01);
    }

    private Pair<Integer, Long> A05(AH r7, int r8, long r9) {
        return r7.A07(this.A0M, this.A0L, r8, r9);
    }

    private void A08() {
        A0N(4);
        A0o(false, true, false);
    }

    private void A09() {
        C31669s r5 = this.A0K.A0F();
        long nextLoadPositionUs = r5.A06();
        if (nextLoadPositionUs != Long.MIN_VALUE) goto L6;
        A0k(false);
        return;
    L6:
        long nextLoadPositionUs2 = nextLoadPositionUs - r5.A08(this.A03);
        boolean r0 = this.A0J.AGI(nextLoadPositionUs2, this.A0G.A7h().A01);
        A0k(r0);
        if (r0 == false) goto L10;
        r5.A0F(this.A03);
        return;
    }

    private void A0A() {
        if (this.A0I.A06(this.A05) == false) goto L10;
        Handler r4 = this.A0E;
        int r3 = C31599k.A00(this.A0I);
        if (C31599k.A02(this.A0I) == false) goto L9;
        int r2 = C31599k.A01(this.A0I);
    L7:
        r4.obtainMessage(0, r3, r2, this.A05).sendToTarget();
        this.A0I.A05(this.A05);
        return;
    L9:
        r2 = -1;
        goto L7
    }

    private void A0B() throws IOException {
        C31669s r5 = this.A0K.A0F();
        C31669s readingPeriodHolder = this.A0K.A0H();
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.A06 == true) goto L24;
        if (readingPeriodHolder == null) goto L9;
        C31669s loadingPeriodHolder = readingPeriodHolder.A01;
        if (loadingPeriodHolder == r5) goto L9;
        return;
    L9:
        Y5[] r4 = this.A0C;
        int r3 = r4.length;
        if (A0W[2].charAt(12) == 'N') goto L18;
        String[] r2 = A0W;
        r2[4] = "M2PhxJTgTMxoek0nGdRGZ8ED7";
        r2[3] = "JhH24KrsERDOvzAX41swXn1Uhz";
        int r0 = 0;
    L12:
        if (r0 >= r3) goto L19;
        if (r4[r0].A8a() == false) goto L15;
        r0 = r0 + 1;
        goto L12
    L15:
        return;
    L19:
        r5.A08.AAN();
        return;
    L18:
        throw new RuntimeException();
    }

    private void A0C() throws IOException {
        this.A0K.A0M(this.A03);
        if (this.A0K.A0Q() == false) goto L9;
        C31679t r10 = this.A0K.A0I(this.A03, this.A05);
        if (r10 != null) goto L8;
        this.A07.AAO();
        return;
    L8:
        Object r9 = this.A05.A03.A0A(r10.A04.A02, this.A0L, true).A03;
        WP mediaPeriod = this.A0K.A0K(this.A0U, this.A0N, this.A0J.A60(), this.A07, r9, r10);
        mediaPeriod.AE4(this, r10.A03);
        A0k(true);
        return;
    }

    private void A0D() {
        A0o(true, true, true);
        this.A0J.ACr();
        A0N(1);
        this.A0F.quit();
        monitor-enter(this);
        this.A0A = true;     // Catch: Throwable -> L7
        notifyAll();     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private void A0F() {
        int r2 = this.A0R.size() - 1;
    L3:
        if (r2 < 0) goto L8;
        if (A0r(this.A0R.get(r2)) == true) goto L7;
        this.A0R.get(r2).A03.A0A(false);
        this.A0R.remove(r2);
    L7:
        r2 = r2 - 1;
        goto L3
    L8:
        Collections.sort(this.A0R);
    }

    private void A0G() throws C31519c {
        int r3 = 0;
        this.A09 = false;
        this.A0G.A05();
        Y5[] r2 = this.A0C;
        int r1 = r2.length;
    L3:
        if (r3 >= r1) goto L5;
        r2[r3].start();
        r3 = r3 + 1;
        goto L3
    }

    private void A0H() throws C31519c {
        this.A0G.A06();
        Y5[] r3 = this.A0C;
        int r2 = r3.length;
        int r1 = 0;
    L3:
        if (r1 >= r2) goto L5;
        A0c(r3[r1]);
        r1 = r1 + 1;
        goto L3
    }

    private void A0J() throws C31519c {
        if (this.A0K.A0P() == true) goto L5;
        return;
    L5:
        C31669s r3 = this.A0K.A0G();
        WP r4 = r3.A08;
        if (A0W[6].length() != 17) goto L8;
        A0W[7] = "e9etinPRA8BQH2CZknXr4yAbSJ3blA39";
        long r6 = r4.AEL();
        if (r6 == (-9223372036854775807L)) goto L20;
        A0P(r6);
        if (r6 == this.A05.A0A) goto L14;
        C31709w r5 = this.A05;
        C3276Eo r7 = r5.A04;
        long periodPositionUs = this.A05.A01;
        this.A05 = r5.A04(r7, r6, periodPositionUs);
        this.A0I.A04(4);
    L14:
        C31709w r2 = this.A05;
        if (this.A0C.length != 0) goto L19;
        long r0 = r3.A02.A01;
    L17:
        r2.A09 = r0;
        return;
    L19:
        r0 = r3.A0C(true);
        goto L17
    L20:
        long r1 = this.A0G.A04();
        this.A03 = r1;
        long r8 = r3.A08(r1);
        A0Q(this.A05.A0A, r8);
        this.A05.A0A = r8;
        goto L14
    L8:
        throw new RuntimeException();
    }

    private void A0L(float r6) {
        C31669s r4 = this.A0K.A0E();
    L3:
        if (r4 == null) goto L17;
        C3321Gk r3 = r4.A04;
        if (A0W[7].charAt(9) != '8') goto L7;
        A0W[5] = "TmHCYSIZuHNmxK6kBnR58JopztOBcNrn";
        if (r3 == null) goto L16;
        InterfaceC3317Gg[] r5 = r4.A04.A01.A01();
        int r2 = r5.length;
        int r1 = 0;
    L11:
        if (r1 >= r2) goto L16;
        InterfaceC3317Gg r0 = r5[r1];
        if (r0 == null) goto L15;
        r0.ACc(r6);
    L15:
        r1 = r1 + 1;
    L16:
        r4 = r4.A01;
        goto L3
    L7:
        throw new RuntimeException();
    }

    private void A0M(int r2) throws C31519c {
        this.A02 = r2;
        if (this.A0K.A0R(r2) == true) goto L6;
        A0j(true);
        return;
    }

    private void A0N(int r5) {
        if (this.A05.A00 == r5) goto L10;
        C31709w r3 = this.A05.A02(r5);
        if (A0W[7].charAt(9) != '8') goto L7;
        A0W[2] = "kM2qExU4ybhQ7HWfawBquzR2zjX0F4jA";
        this.A05 = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    private void A0O(int r15, boolean playing, int r17) throws C31519c {
        C31669s playingPeriodHolder = this.A0K.A0G();
        Y5 r5 = this.A0T[r15];
        this.A0C[r17] = r5;
        if (r5.A81() != 0) goto L22;
        AB r6 = playingPeriodHolder.A04.A03[r15];
        String[] r4 = A0W;
        String r3 = r4[1];
        String r7 = r4[0];
        if (r3.charAt(10) == r7.charAt(10)) goto L21;
        A0W[2] = "NYdCxyfB4qBB5fQElsuicf6C6huVudSr";
        Format[] r8 = A0v(playingPeriodHolder.A04.A01.A00(r15));
        if (this.A08 == true) goto L9;
    L19:
        boolean r9 = false;
    L11:
        if (playing == true) goto L18;
        if (r9 == false) goto L18;
        boolean r11 = true;
    L14:
        r5.A5V(r6, r8, playingPeriodHolder.A0A[r15], this.A03, r11, playingPeriodHolder.A07());
        this.A0G.A09(r5);
        if (r9 == false) goto L23;
        r5.start();
        return;
    L23:
        return;
    L18:
        r11 = false;
        goto L14
    L9:
        if (this.A05.A00 != 3) goto L19;
        r9 = true;
        goto L11
    L21:
        throw new RuntimeException();
    }

    private void A0P(long r7) throws C31519c {
        if (this.A0K.A0P() == true) goto L7;
    L4:
        this.A03 = r7;
        this.A0G.A07(r7);
        Y5[] r5 = this.A0C;
        int r4 = r5.length;
        int r3 = 0;
    L5:
        if (r3 >= r4) goto L8;
        r5[r3].AFN(this.A03);
        r3 = r3 + 1;
        goto L5
    L8:
        return;
    L7:
        r7 = this.A0K.A0G().A09(r7);
        goto L4
    }

    private void A0Q(long r8, long r10) throws C31519c {
        if (this.A0R.isEmpty() == false) goto L5;
        return;
    L5:
        if (this.A05.A04.A01() == false) goto L8;
        return;
    L8:
        if (this.A05.A02 != r8) goto L10;
        r8 = r8 - 1;
    L10:
        C31709w r3 = this.A05;
        if (A0W[2].charAt(12) == 'N') goto L73;
        A0W[2] = "iI9novLuZIFAEfCO4qiE3Y1J9OFTcxg5";
        int r4 = r3.A04.A02;
        int currentPeriodIndex = this.A00;
        if (currentPeriodIndex <= 0) goto L30;
        C31589j r5 = this.A0R.get(currentPeriodIndex - 1);
    L15:
        if (r5 == null) goto L32;
        if (r5.A00 > r4) goto L26;
        int r6 = r5.A00;
        if (A0W[7].charAt(9) != '8') goto L21;
        A0W[2] = "hDlIvL5rLgyE5VG4VUIth4YrdDyvlxxs";
        if (r6 != r4) goto L32;
        if (r5.A01 <= r8) goto L32;
    L21:
        throw new RuntimeException();
    L26:
        int currentPeriodIndex2 = this.A00 - 1;
        this.A00 = currentPeriodIndex2;
        if (currentPeriodIndex2 > 0) goto L28;
        r5 = null;
        goto L15
    L28:
        r5 = this.A0R.get(currentPeriodIndex2 - 1);
    L32:
        if (this.A00 >= this.A0R.size()) goto L47;
        C31589j r2 = this.A0R.get(this.A00);
    L34:
        if (r2 == null) goto L48;
        if (r2.A02 == null) goto L48;
        if (r2.A00 >= r4) goto L40;
    L43:
        int r1 = this.A00 + 1;
        this.A00 = r1;
        if (r1 < this.A0R.size()) goto L45;
        r2 = null;
        goto L34
    L45:
        r2 = this.A0R.get(this.A00);
        goto L34
    L40:
        if (r2.A00 != r4) goto L48;
        if (r2.A01 <= r8) goto L43;
    L48:
        if (r2 == null) goto L71;
        if (r2.A02 == null) goto L107;
        if (r2.A00 != r4) goto L108;
        if (r2.A01 <= r8) goto L109;
        if (r2.A01 > r10) goto L110;
        A0Z(r2.A03);
        if (r2.A03.A0B() == false) goto L60;
    L61:
        this.A0R.remove(this.A00);
    L63:
        if (this.A00 < this.A0R.size()) goto L64;
        r2 = null;
        goto L48
    L64:
        ArrayList<C31589j> r7 = this.A0R;
        int r9 = this.A00;
        if (A0W[5].charAt(1) == 'w') goto L70;
        A0W[6] = "2inRqgHKNmW90mXz8";
        r2 = r7.get(r9);
        goto L48
    L70:
        throw new RuntimeException();
    L60:
        if (r2.A03.A0D() == true) goto L61;
        this.A00++;
        goto L63
    L110:
        return;
    L109:
        return;
    L108:
        return;
    L107:
        return;
    L71:
        return;
    L47:
        r2 = null;
        goto L34
    L30:
        r5 = null;
        goto L15
    L73:
        throw new RuntimeException();
    }

    private void A0R(long r3, long r5) {
        this.A0Q.AF8(2);
        this.A0Q.AFo(2, r3 + r5);
    }

    private void A0T(C31609l r20) throws C31519c {
        this.A0I.A03(1);
        Pair<Integer, Long> resolvedSeekPosition = A04(r20, true);
        if (resolvedSeekPosition != null) goto L6;
        C3276Eo r14 = new C3276Eo(A00());
        long r15 = -9223372036854775807L;
        long r0 = -9223372036854775807L;
        boolean seekPositionAdjusted = true;
    L67:
    L59:
        th = th;
    L62:
        this.A05 = this.A05.A04(r14, r15, r0);
        if (seekPositionAdjusted == false) goto L65;
        this.A0I.A04(2);
    L65:
        throw th;
    L69:
        if (this.A07 != null) goto L16;
    L50:
        this.A04 = r20;     // Catch: Throwable -> L61
    L52:
        this.A05 = this.A05.A04(r14, r15, r0);
        if (seekPositionAdjusted == false) goto L71;
        C31599k r3 = this.A0I;
        String[] r2 = A0W;
        String r1 = r2[4];
        String r4 = r2[3];
        if (r1.length() == r4.length()) goto L58;
        A0W[6] = "NnvGpWmx2ly54VvtA";
        r3.A04(2);
        return;
    L58:
        r3.A04(2);
        return;
    L71:
        return;
    L16:
        if (this.A01 > 0) goto L50;
        if (A0W[5].charAt(1) == 'w') goto L49;
        A0W[5] = "YfoxJXVxtggAgJ3C0qUN5WGXkfVCteCk";
        if (r15 == (-9223372036854775807L)) goto L23;
        long r5 = r15;
        if (r14.equals(this.A05.A04) == false) goto L42;
        C31669s r6 = this.A0K.A0G();     // Catch: Throwable -> L59
        if (r6 != null) goto L30;
    L34:
        long contentPositionUs = C9W.A01(r5);     // Catch: Throwable -> L59
        long newPeriodPositionUs = this.A05.A0A;     // Catch: Throwable -> L61
        if (contentPositionUs != C9W.A01(newPeriodPositionUs)) goto L42;
        long r16 = this.A05.A0A;     // Catch: Throwable -> L61
        this.A05 = this.A05.A04(r14, r16, r0);
        if (seekPositionAdjusted == false) goto L70;
        this.A0I.A04(2);
        return;
    L70:
        return;
    L30:
        if (r5 == 0) goto L34;
        r5 = r6.A08.A5x(r5, this.A06);     // Catch: Throwable -> L32
    L42:
        long r8 = A02(r14, r5);     // Catch: Throwable -> L61
        if (r15 == r8) goto L45;
        boolean r7 = true;
    L46:
        seekPositionAdjusted = seekPositionAdjusted | r7;
        if (A0W[6].length() != 17) goto L49;
        A0W[7] = "LtwUHLpv08wEzos7LWvR75PA6MqqEvuh";
        r15 = r8;
        goto L52
    L45:
        r7 = false;
        goto L46
    L23:
        A0N(4);     // Catch: Throwable -> L32
        A0o(false, true, false);     // Catch: Throwable -> L32
    L32:
        th = th;
    L49:
        throw new RuntimeException();
    L61:
        th = th;
        goto L62
    L6:
        int r9 = ((Integer) resolvedSeekPosition.first).intValue();
        r0 = ((Long) resolvedSeekPosition.second).longValue();
        r14 = this.A0K.A0L(r9, r0);
        if (r14.A01() == false) goto L9;
        r15 = 0;
        seekPositionAdjusted = true;
        goto L67
    L9:
        r15 = ((Long) resolvedSeekPosition.second).longValue();
        if (r20.A01 != (-9223372036854775807L)) goto L12;
        seekPositionAdjusted = true;
        goto L67
    L12:
        seekPositionAdjusted = false;
        goto L67
    }

    public static /* synthetic */ void A0U(EI r0, A8 r1) throws C31519c {
        r0.A0X(r1);
    }

    private void A0V(C31669s r8) throws C31519c {
        C31669s r5 = this.A0K.A0G();
        if (r5 == null) goto L5;
        if (r8 == r5) goto L33;
        int r4 = 0;
        boolean[] r3 = new boolean[this.A0T.length];
        int r6 = 0;
    L7:
        Y5[] r1 = this.A0T;
        if (r6 >= r1.length) goto L26;
        Y5 r2 = r1[r6];
        if (r2.A81() == 0) goto L25;
        boolean r0 = true;
    L12:
        r3[r6] = r0;
        if (r5.A04.A00(r6) == false) goto L16;
        r4 = r4 + 1;
    L16:
        if (r3[r6] == false) goto L24;
        if (r5.A04.A00(r6) == true) goto L20;
    L23:
        A0b(r2);
        goto L24
    L20:
        if (r2.A8y() == false) goto L24;
        if (r2.A84() == r8.A0A[r6]) goto L23;
    L24:
        r6 = r6 + 1;
        goto L7
    L25:
        r0 = false;
        goto L12
    L26:
        this.A05 = this.A05.A05(r5.A03, r5.A04);
        A0p(r3, r4);
        return;
    L33:
        return;
    }

    private void A0W(C31719x r2) {
        this.A0G.AGA(r2);
    }

    private void A0X(A8 r5) throws C31519c {
        if (r5.A0D() == false) goto L16;
        return;
    L16:
        r5.A04().A8V(r5.A00(), r5.A09());     // Catch: Throwable -> L13
        r5.A0A(true);
        String[] r2 = A0W;
        String r1 = r2[1];
        String r3 = r2[0];
        if (r1.charAt(10) == r3.charAt(10)) goto L12;
        String[] r4 = A0W;
        r4[4] = "j7cBoz179DrNpy3qD7RptXNd9";
        r4[3] = "0iwSWX3dM4PAnuiRq1LulMUFPW";
        return;
    L12:
        throw new RuntimeException();
    L13:
        th = move-exception;
        r5.A0A(true);
        throw th;
    }

    private void A0Y(A8 r6) throws C31519c {
        if (r6.A02() != (-9223372036854775807L)) goto L7;
        A0Z(r6);
        return;
    L7:
        if (this.A07 != null) goto L9;
    L10:
        this.A0R.add(new C31589j(r6));
        return;
    L9:
        if (this.A01 > 0) goto L10;
        C31589j r1 = new C31589j(r6);
        if (A0r(r1) == false) goto L14;
        this.A0R.add(r1);
        Collections.sort(this.A0R);
        return;
    L14:
        r6.A0A(false);
    }

    private void A0Z(A8 r5) throws C31519c {
        if (r5.A03().getLooper() != this.A0Q.A7L()) goto L8;
        A0X(r5);
        C31709w r3 = this.A05;
        if (A0W[6].length() != 17) goto L7;
        A0W[5] = "cBEQE15IFXZqMCE104UHZMDgeC8qTiqN";
        if (r3.A00 != 3) goto L12;
    L13:
        this.A0Q.AFn(2);
        return;
    L12:
        if (this.A05.A00 == 2) goto L13;
        return;
    L7:
        throw new RuntimeException();
    L8:
        this.A0Q.AAb(15, r5).sendToTarget();
    }

    private void A0a(final A8 r3) {
        r3.A03().post(new RunnableC31569h(this, r3));
    }

    private void A0b(Y5 r2) throws C31519c {
        this.A0G.A08(r2);
        A0c(r2);
        r2.A58();
    }

    private void A0c(Y5 r3) throws C31519c {
        if (r3.A81() != 2) goto L6;
        r3.stop();
        return;
    }

    private void A0d(AD r1) {
        this.A06 = r1;
    }

    private void A0e(WP r4) {
        if (this.A0K.A0T(r4) == true) goto L5;
        return;
    L5:
        this.A0K.A0M(this.A03);
        A09();
    }

    private void A0f(WP r4) throws C31519c {
        if (this.A0K.A0T(r4) == true) goto L5;
        return;
    L5:
        C31669s r2 = this.A0K.A0F();
        r2.A0E(this.A0G.A7h().A01);
        A0i(r2.A03, r2.A04);
        if (this.A0K.A0P() == true) goto L8;
        C31669s loadingPeriodHolder = this.A0K.A0C();
        A0P(loadingPeriodHolder.A02.A03);
        A0V(null);
    L8:
        A09();
    }

    private final void A0g(WP r3) {
        this.A0Q.AAb(10, r3).sendToTarget();
    }

    private void A0h(InterfaceC3278Eq r4, boolean r5, boolean r6) {
        this.A01++;
        A0o(true, r5, r6);
        this.A0J.onPrepared();
        this.A07 = r4;
        A0N(2);
        r4.AE7(this.A0H, true, this);
        this.A0Q.AFn(2);
    }

    private void A0i(TrackGroupArray r4, C3321Gk r5) {
        this.A0J.ADN(this.A0T, r4, r5.A01);
    }

    private void A0j(boolean r9) throws C31519c {
        C3276Eo r3 = this.A0K.A0G().A02.A04;
        long r4 = A03(r3, this.A05.A0A, true);
        if (r4 == this.A05.A0A) goto L8;
        C31709w r2 = this.A05;
        this.A05 = r2.A04(r3, r4, r2.A01);
        if (r9 == false) goto L9;
        this.A0I.A04(4);
        return;
    L9:
        return;
    }

    private void A0k(boolean r2) {
        if (this.A05.A08 == r2) goto L6;
        this.A05 = this.A05.A06(r2);
        return;
    }

    private void A0l(boolean r4) throws C31519c {
        this.A09 = false;
        this.A08 = r4;
        if (r4 == true) goto L7;
        A0H();
        A0J();
        return;
    L7:
        if (this.A05.A00 != 3) goto L10;
        A0G();
        this.A0Q.AFn(2);
        return;
    L10:
        if (this.A05.A00 != 2) goto L13;
        this.A0Q.AFn(2);
        return;
    }

    private void A0m(boolean r2) throws C31519c {
        this.A0B = r2;
        if (this.A0K.A0V(r2) == true) goto L6;
        A0j(true);
        return;
    }

    private void A0n(boolean r4, boolean r5) {
        A0o(true, r4, r4);
        this.A0I.A03(this.A01 + (r5 ? 1 : 0));
        this.A01 = 0;
        this.A0J.ADF();
        A0N(1);
    }

    private void A0o(boolean r16, boolean r17, boolean r18) {
        this.A0Q.AF8(2);
        this.A09 = false;
        this.A0G.A06();
        this.A03 = 0;
        Y5[] r9 = this.A0C;
        int r8 = r9.length;
        int r7 = 0;
    L3:
        if (r7 >= r8) goto L11;
        A0b(r9[r7]);     // Catch: Throwable -> L6 C31519c -> L8
    L10:
        r7 = r7 + 1;
    L6:
        e = move-exception;
        Log.e(A06(0, 21, 43), A06(138, 12, 49), e);
        goto L10
    L11:
        this.A0C = new Y5[0];
        this.A0K.A0O(!r17);
        A0k(false);
        if (r17 == false) goto L14;
        this.A04 = null;
    L14:
        if (r18 == false) goto L21;
        this.A0K.A0N(AH.A01);
        Iterator<C31589j> r3 = this.A0R.iterator();
    L17:
        if (r3.hasNext() == false) goto L19;
        r3.next().A03.A0A(false);
        goto L17
    L19:
        this.A0R.clear();
        this.A00 = 0;
    L21:
        if (r18 == false) goto L48;
        AH r4 = AH.A01;
    L23:
        if (r18 == false) goto L47;
        Object r5 = null;
    L25:
        if (r17 == false) goto L46;
        C3276Eo r6 = new C3276Eo(A00());
    L27:
        long r10 = -9223372036854775807L;
        if (r17 == false) goto L45;
        long r11 = -9223372036854775807L;
    L30:
        if (r17 == false) goto L44;
    L31:
        int r12 = this.A05.A00;
        if (r18 == false) goto L43;
        TrackGroupArray r13 = TrackGroupArray.A04;
    L34:
        if (r18 == false) goto L42;
        C3321Gk r14 = this.A0O;
    L36:
        this.A05 = new C31709w(r4, r5, r6, r11, r10, r12, false, r13, r14);
        if (r16 == false) goto L55;
        InterfaceC3278Eq r2 = this.A07;
        if (r2 == null) goto L56;
        r2.AEb(this);
        this.A07 = null;
        return;
    L56:
        return;
    L55:
        return;
    L42:
        r14 = this.A05.A06;
        goto L36
    L43:
        r13 = this.A05.A05;
        goto L34
    L44:
        r10 = this.A05.A01;
        goto L31
    L45:
        r11 = this.A05.A0A;
        goto L30
    L46:
        r6 = this.A05.A04;
        goto L27
    L47:
        r5 = this.A05.A07;
        goto L25
    L48:
        r4 = this.A05.A03;
        goto L23
    }

    private void A0p(boolean[] r6, int r7) throws C31519c {
        this.A0C = new Y5[r7];
        int enabledRendererCount = 0;
        C31669s r3 = this.A0K.A0G();
        int i = 0;
    L3:
        int enabledRendererCount2 = this.A0T.length;
        if (i >= enabledRendererCount2) goto L9;
        if (r3.A04.A00(i) == false) goto L8;
        A0O(i, r6[i], enabledRendererCount);
        enabledRendererCount = enabledRendererCount + 1;
    L8:
        i = i + 1;
        goto L3
    }

    private boolean A0q() {
        C31669s r4 = this.A0K.A0G();
        long r5 = r4.A02.A01;
        if (r5 == (-9223372036854775807L)) goto L16;
        long playingPeriodDurationUs = this.A05.A0A;
        if (playingPeriodDurationUs < r5) goto L16;
        C31669s r3 = r4.A01;
        if (A0W[7].charAt(9) != '8') goto L9;
        String[] r2 = A0W;
        r2[1] = "YaIhV2LltIG4HuclCS5WOO9hjwkCXeMt";
        r2[0] = "X0pypN8zwLPsNLuJVHuHfetSc0yM8k9B";
        if (r3 == null) goto L18;
        C31669s playingPeriodHolder = r4.A01;
        if (playingPeriodHolder.A06 == true) goto L16;
        C31669s playingPeriodHolder2 = r4.A01;
        if (playingPeriodHolder2.A02.A04.A01() == true) goto L16;
    L18:
        return false;
    L9:
        throw new RuntimeException();
    L16:
        return true;
    }

    private boolean A0r(C31589j r10) {
        if (r10.A02 != null) goto L12;
        Pair<Integer, Long> r3 = A04(new C31609l(r10.A03.A08(), r10.A03.A01(), C9W.A00(r10.A03.A02())), false);
        if (r3 != null) goto L7;
        return false;
    L7:
        int r6 = ((Integer) r3.first).intValue();
        long r1 = ((Long) r3.second).longValue();
        AH r7 = this.A05.A03;
        Integer r8 = (Integer) r3.first;
        String[] r4 = A0W;
        String r5 = r4[1];
        String r9 = r4[0];
        if (r5.charAt(10) == r9.charAt(10)) goto L11;
        A0W[6] = "Qe4SjxIsSBa3x6HAW";
        r10.A01(r6, r1, r7.A0A(r8.intValue(), this.A0L, true).A03);
    L16:
        return true;
    L11:
        throw new RuntimeException();
    L12:
        int r2 = this.A05.A03.A04(r10.A02);
        if (r2 != (-1)) goto L15;
        return false;
    L15:
        r10.A00 = r2;
        goto L16
    }

    private boolean A0s(Y5 r3) {
        C31669s r1 = this.A0K.A0H();
        C31669s readingPeriodHolder = r1.A01;
        if (readingPeriodHolder == null) goto L10;
        C31669s readingPeriodHolder2 = r1.A01;
        if (readingPeriodHolder2.A06 == false) goto L10;
        if (r3.A8a() == false) goto L10;
        return true;
    L10:
        return false;
    }

    private boolean A0t(C3276Eo r6, long r7, C31669s r9) {
        if (r6.equals(r9.A02.A04) == true) goto L5;
        return false;
    L5:
        if (r9.A06 == false) goto L15;
        this.A05.A03.A09(r9.A02.A04.A02, this.A0L);
        int r1 = this.A0L.A04(r7);
        if (r1 != (-1)) goto L9;
        return true;
    L9:
        if (this.A0L.A09(r1) != r9.A02.A02) goto L16;
        return true;
    L16:
        return false;
    L15:
        return false;
    }

    private boolean A0u(boolean r9) {
        if (this.A0C.length != 0) goto L7;
        return A0q();
    L7:
        if (r9 == true) goto L10;
        return false;
    L10:
        if (this.A05.A08 == true) goto L12;
        return true;
    L12:
        C31669s r6 = this.A0K.A0F();
        long r2 = r6.A0C(!r6.A02.A05);
        if (r2 != Long.MIN_VALUE) goto L15;
    L16:
        return true;
    L15:
        if (this.A0J.AGL(r2 - r6.A08(this.A03), this.A0G.A7h().A01, this.A09) == true) goto L16;
        return false;
    }

    public static Format[] A0v(InterfaceC3317Gg r5) {
        if (r5 == null) goto L9;
        int r4 = r5.length();
    L4:
        Format[] r3 = new Format[r4];
        String[] r2 = A0W;
        String r1 = r2[1];
        String r6 = r2[0];
        int r7 = r1.charAt(10);
        int length = r6.charAt(10);
        if (r7 == length) goto L12;
        String[] r8 = A0W;
        r8[4] = "X04sVE4WijYjotgv6w3bASzS6";
        r8[3] = "U1jCIvxI6fY8JZE6Ili1DHAvIg";
        int length2 = 0;
    L7:
        if (length2 >= r4) goto L10;
        r3[length2] = r5.A76(length2);
        length2 = length2 + 1;
        goto L7
    L10:
        return r3;
    L12:
        throw new RuntimeException();
    L9:
        r4 = 0;
        goto L4
    }

    public final Looper A0w() {
        return this.A0F.getLooper();
    }

    public final synchronized void A0x() {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.A0A == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        this.A0Q.AFn(7);     // Catch: Throwable -> L16
        boolean r1 = false;
    L8:
        boolean wasInterrupted = this.A0A;     // Catch: Throwable -> L16
        if (wasInterrupted == true) goto L12;
        wait();     // Catch: InterruptedException -> L11 Throwable -> L16
    L11:
        r1 = true;
        goto L8
    L12:
        if (r1 == false) goto L14;
        Thread.currentThread().interrupt();     // Catch: Throwable -> L16
    L14:
        monitor-exit(this);
    }

    public final void A0y(AH r4, int r5, long r6) {
        this.A0Q.AAb(3, new C31609l(r4, r5, r6)).sendToTarget();
    }

    public final void A0z(InterfaceC3278Eq r3, boolean r4, boolean r5) {
        this.A0Q.AAa(0, r4 ? 1 : 0, r5 ? 1 : 0, r3).sendToTarget();
    }

    public final void A10(boolean r4) {
        this.A0Q.AAZ(1, r4 ? 1 : 0, 0).sendToTarget();
    }

    public final void A11(boolean r4) {
        this.A0Q.AAZ(6, r4 ? 1 : 0, 0).sendToTarget();
    }

    @Override // com.facebook.ads.redexgen.X.FC
    public final /* bridge */ /* synthetic */ void ABC(FD r1) {
        A0g((WP) r1);
    }

    @Override // com.facebook.ads.redexgen.X.C9Z
    public final void ACb(C31719x r3) {
        this.A0E.obtainMessage(1, r3).sendToTarget();
        A0L(r3.A01);
    }

    @Override // com.facebook.ads.redexgen.X.WQ
    public final void ACj(WP r3) {
        this.A0Q.AAb(9, r3).sendToTarget();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3277Ep
    public final void ADA(InterfaceC3278Eq r4, AH r5, Object r6) {
        this.A0Q.AAb(8, new C31579i(r4, r5, r6)).sendToTarget();
    }

    @Override // com.facebook.ads.redexgen.X.A6
    public final synchronized void AFp(A8 r5) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.A0A == false) goto L8;
        Log.w(A06(0, 21, 43), A06(50, 37, 33));     // Catch: Throwable -> L11
        r5.A0A(false);     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L8:
        this.A0Q.AAb(14, r5).sendToTarget();     // Catch: Throwable -> L11
        monitor-exit(this);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message r9) {
        String r7 = A06(0, 21, 43);
    L46:
        e = move-exception;
        Log.e(r7, A06(110, 15, 98), e);
        A0n(false, false);
        this.A0E.obtainMessage(2, e).sendToTarget();
        A0A();
    L50:
        return true;
    L48:
        e = move-exception;
        Log.e(r7, A06(125, 13, 51), e);
        A0n(false, false);
        this.A0E.obtainMessage(2, C31519c.A00(e)).sendToTarget();
        A0A();
    L44:
        e = move-exception;
        Log.e(r7, A06(87, 23, 38), e);
        A0n(false, false);
        this.A0E.obtainMessage(2, C31519c.A02(e)).sendToTarget();
        A0A();
        goto L50
    L4:
        switch(r9.what) {
            case 0: goto L34;
            case 1: goto L30;
            case 2: goto L28;
            case 3: goto L27;
            case 4: goto L26;
            case 5: goto L25;
            case 6: goto L21;
            case 7: goto L18;
            case 8: goto L17;
            case 9: goto L16;
            case 10: goto L15;
            case 11: goto L14;
            case 12: goto L13;
            case 13: goto L9;
            case 14: goto L7;
            case 15: goto L6;
            default: goto L5;
        };     // Catch: RuntimeException -> L44 C31519c -> L46 IOException -> L48
    L5:
        return false;
    L6:
        A0a((A8) r9.obj);     // Catch: RuntimeException -> L44 C31519c -> L46 IOException -> L48
    L43:
        A0A();     // Catch: RuntimeException -> L44 C31519c -> L46 IOException -> L48
        goto L50
    L7:
        A0Y((A8) r9.obj);     // Catch: RuntimeException -> L44 C31519c -> L46 IOException -> L48
        goto L43
    L13:
        A0M(r9.arg1);     // Catch: RuntimeException -> L44 C31519c -> L46 IOException -> L48
        goto L43
    L14:
        A0E();     // Catch: RuntimeException -> L44 C31519c -> L46 IOException -> L48
        goto L43
    L15:
        A0e((WP) r9.obj);     // Catch: RuntimeException -> L44 C31519c -> L46 IOException -> L48
        goto L43
    L16:
        A0f((WP) r9.obj);     // Catch: RuntimeException -> L44 C31519c -> L46 IOException -> L48
        goto L43
    L17:
        A0S((C31579i) r9.obj);     // Catch: RuntimeException -> L44 C31519c -> L46 IOException -> L48
        goto L43
    L18:
        A0D();     // Catch: RuntimeException -> L44 C31519c -> L46 IOException -> L48
        return true;
    L25:
        A0d((AD) r9.obj);     // Catch: RuntimeException -> L44 C31519c -> L46 IOException -> L48
        goto L43
    L26:
        A0W((C31719x) r9.obj);     // Catch: RuntimeException -> L44 C31519c -> L46 IOException -> L48
        goto L43
    L27:
        A0T((C31609l) r9.obj);     // Catch: RuntimeException -> L44 C31519c -> L46 IOException -> L48
        goto L43
    L28:
        A07();     // Catch: RuntimeException -> L44 C31519c -> L46 IOException -> L48
        goto L43
    L34:
        InterfaceC3278Eq r2 = (InterfaceC3278Eq) r9.obj;     // Catch: RuntimeException -> L44 C31519c -> L46 IOException -> L48
        if (r9.arg1 == 0) goto L37;
        boolean r1 = true;
    L39:
        if (r9.arg2 == 0) goto L41;
        boolean r0 = true;
    L42:
        A0h(r2, r1, r0);     // Catch: RuntimeException -> L44 C31519c -> L46 IOException -> L48
        goto L43
    L41:
        r0 = false;
        goto L42
    L37:
        r1 = false;
        goto L39
    L9:
        if (r9.arg1 == 0) goto L11;
        boolean r3 = true;
    L12:
        A0m(r3);     // Catch: RuntimeException -> L44 C31519c -> L46 IOException -> L48
        goto L43
    L11:
        r3 = false;
        goto L12
    L21:
        if (r9.arg1 == 0) goto L23;
        boolean r4 = true;
    L24:
        A0n(r4, true);     // Catch: RuntimeException -> L44 C31519c -> L46 IOException -> L48
        goto L43
    L23:
        r4 = false;
        goto L24
    L30:
        if (r9.arg1 == 0) goto L32;
        boolean r5 = true;
    L33:
        A0l(r5);     // Catch: RuntimeException -> L44 C31519c -> L46 IOException -> L48
        goto L43
    L32:
        r5 = false;
        goto L33
    }
}
