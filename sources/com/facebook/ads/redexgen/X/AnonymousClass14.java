package com.facebook.ads.redexgen.X;

import android.net.Uri;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.14, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass14 {
    public static byte[] A0j;
    public static String[] A0k;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final long A08;
    public final Uri A09;
    public final EnumC29390j A0A;
    public final AbstractC3883b5 A0B;
    public final JP A0C;
    public final JP A0D;
    public final JP A0E;
    public final JQ A0F;
    public final JU A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final String A0O;
    public final String A0P;
    public final String A0Q;
    public final String A0R;
    public final String A0S;
    public final String A0T;
    public final String A0U;
    public final String A0V;
    public final String A0W;
    public final String A0X;
    public final String A0Y;
    public final String A0Z;
    public final String A0a;
    public final String A0b;
    public final String A0c;
    public final Collection<String> A0d;
    public final List<AnonymousClass14> A0e;
    public final boolean A0f;
    public final boolean A0g;
    public final boolean A0h;
    public final boolean A0i;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 59 out of bounds for length 50
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public AnonymousClass14(String r5, String r6, String r7, String r8, String r9, String r10, String r11, String r12, String r13, String r14, String r15, String r16, String r17, String r18, String r19, JP r20, AbstractC3883b5 r21, JP r22, JP r23, JQ r24, String r25, String r26, long r27, JU r29, boolean r30, int r31, int r32, List<AnonymousClass14> r33, String r34, String r35, int r36, String r37, Uri r38, String r39, boolean r40, boolean r41, int r42, int r43, int r44, int r45, EnumC29390j r46, Collection<String> r47, int r48, boolean r49) {
        this.A0J = r5;
        this.A0H = r6;
        this.A0V = r7;
        this.A0W = r8;
        this.A0T = r9;
        this.A0S = r10;
        this.A0L = r11;
        this.A0Q = r12;
        this.A0M = r13;
        this.A0R = r14;
        this.A0U = r15;
        this.A0P = r16;
        this.A0O = r17;
        this.A0N = r18;
        this.A0I = r19;
        this.A0C = r20;
        this.A0B = r21;
        this.A0D = r22;
        this.A0E = r23;
        this.A0F = r24;
        this.A0c = r25;
        this.A0b = r26;
        this.A08 = r27;
        this.A0G = r29;
        this.A0g = r30;
        this.A0e = r33;
        this.A0X = r34;
        this.A0Z = r35;
        this.A0K = A00(0, 9, 103);
        this.A02 = r31;
        this.A01 = r32;
        this.A00 = r36;
        this.A0Y = r37;
        this.A09 = r38;
        this.A0a = r39;
        this.A0h = r40;
        this.A0i = r41;
        this.A04 = r42;
        this.A05 = r43;
        this.A06 = r44;
        this.A07 = r45;
        this.A0A = r46;
        this.A0d = r47;
        this.A03 = r48;
        this.A0f = r49;
    }

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A0j, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A0k;
        if (r2[3].charAt(24) != r2[5].charAt(24)) goto L6;
        A0k[1] = "BzWfTynEe4h";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) - 117);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A01() {
        A0j = new byte[]{29, 64, 31, 68, 75, 69, Utf8.REPLACEMENT_BYTE, 65, 79};
    }

    static {
        A0k = new String[]{"pffUOHFsbkYgBuiJu7ARpuvPQkGrNkhZ", "BvccWwTCpG", "0meA5FJVxX5DgE5", "YePtA2RMVHx7NgHbnrYgVwrzWSYEbQ1I", "Qf6n1YvjZeW9gtXSw37rMADjtsvw8iaw", "w1EV2p9YRD2VJ3m0eDY9mCLTW1AndQPj", "0h3FbVKspnC9Z104DCdxRPxcboLPUKem", "Fty6e8XTkdUF2BLp98LdpCa12aPx9Eax"};
        A01();
    }

    public AnonymousClass14() {
        this.A0J = null;
        this.A0H = null;
        this.A0V = null;
        this.A0W = null;
        this.A0T = null;
        this.A0S = null;
        this.A0L = null;
        this.A0Q = null;
        this.A0M = null;
        this.A0R = null;
        this.A0U = null;
        this.A0P = null;
        this.A0O = null;
        this.A0N = null;
        this.A0I = null;
        this.A0K = null;
        this.A0B = null;
        this.A0D = null;
        this.A0E = null;
        this.A0F = null;
        this.A0b = null;
        this.A0c = null;
        this.A0C = null;
        this.A08 = -1;
        this.A0G = JU.A03;
        this.A0g = false;
        this.A02 = -1;
        this.A01 = 0;
        this.A0f = false;
        String r0 = A00(0, 0, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        this.A0X = r0;
        this.A0Z = r0;
        this.A00 = 0;
        this.A0Y = null;
        this.A09 = null;
        this.A0a = null;
        this.A0h = false;
        this.A0i = false;
        this.A04 = 0;
        this.A05 = 0;
        this.A06 = 0;
        this.A07 = 0;
        this.A0A = null;
        this.A0d = null;
        this.A03 = 0;
        this.A0e = null;
    }

    public final int A02() {
        return this.A00;
    }

    public final int A03() {
        return this.A01;
    }

    public final int A04() {
        return this.A02;
    }

    public final int A05() {
        return this.A03;
    }

    public final int A06() {
        return this.A04;
    }

    public final int A07() {
        return this.A05;
    }

    public final int A08() {
        return this.A06;
    }

    public final int A09() {
        return this.A07;
    }

    public final long A0A() {
        return this.A08;
    }

    public final Uri A0B() {
        return this.A09;
    }

    public final EnumC29390j A0C() {
        return this.A0A;
    }

    public final AbstractC3883b5 A0D() {
        return this.A0B;
    }

    public final JP A0E() {
        return this.A0C;
    }

    public final JP A0F() {
        return this.A0E;
    }

    public final JP A0G() {
        return this.A0D;
    }

    public final JQ A0H() {
        return this.A0F;
    }

    public final JU A0I() {
        return this.A0G;
    }

    public final String A0J() {
        return this.A0H;
    }

    public final String A0K() {
        return this.A0J;
    }

    public final String A0L() {
        return this.A0K;
    }

    public final String A0M() {
        return this.A0L;
    }

    public final String A0N() {
        return this.A0M;
    }

    public final String A0O() {
        return this.A0N;
    }

    public final String A0P() {
        return this.A0O;
    }

    public final String A0Q() {
        return this.A0P;
    }

    public final String A0R() {
        return this.A0Q;
    }

    public final String A0S() {
        return this.A0R;
    }

    public final String A0T() {
        return this.A0T;
    }

    public final String A0U() {
        return this.A0U;
    }

    public final String A0V() {
        return this.A0V;
    }

    public final String A0W() {
        return this.A0W;
    }

    public final String A0X() {
        return this.A0I;
    }

    public final String A0Y() {
        return this.A0X;
    }

    public final String A0Z() {
        return this.A0Y;
    }

    public final String A0a() {
        return this.A0Z;
    }

    public final String A0b() {
        return this.A0a;
    }

    public final String A0c() {
        return this.A0b;
    }

    public final String A0d() {
        return this.A0c;
    }

    public final Collection<String> A0e() {
        return this.A0d;
    }

    public final List<AnonymousClass14> A0f() {
        return this.A0e;
    }

    public final boolean A0g() {
        return this.A0f;
    }

    public final boolean A0h() {
        return this.A0g;
    }

    public final boolean A0i() {
        return this.A0h;
    }

    public final boolean A0j() {
        return this.A0i;
    }
}
