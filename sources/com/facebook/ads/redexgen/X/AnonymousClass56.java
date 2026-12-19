package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import okio.Segment;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.56, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AnonymousClass56 {
    public static byte[] A0I;
    public static String[] A0J;
    public static final List<Object> A0K = null;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public AnonymousClass56 A06;
    public AnonymousClass56 A07;
    public C3263Eb A08;
    public WeakReference<C3263Eb> A09;
    public List<Object> A0A;
    public List<Object> A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public C30534w A0F;
    public boolean A0G;
    public final View A0H;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0I, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 42);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A0I = new byte[]{120, 49, 60, 101, 89, 16, 30, 23, 22, 11, 28, 29, 107, 34, 37, 61, 42, 39, 34, 47, 9, 71, 70, 9, 89, 72, 91, 76, 71, 93, 20, 90, 91, 64, 20, 70, 81, 87, 77, 87, 88, 85, 86, 88, 81, 28, 123, 43, 52, 40, 50, 47, 50, 52, 53, 102, 114, 32, 55, Utf8.REPLACEMENT_BYTE, 61, 36, 55, 54, 18, 65, 81, 64, 83, 66, 18, 25, 77, 84, 73, 125, 92, 77, 88, 90, 81, 92, 93, 58, 111, 116, 120, 117, 111, 116, 126, 100, 49, 42, 32, 33, 34, 45, 42, 33, 32, 100, 37, 32, 37, 52, 48, 33, 54, 100, 52, 43, 55, 45, 48, 45, 43, 42, 41, 124, 121, 109, 104, 125, 108, 81, 22, 26, 85, 86, 94, 106, 85, 73, 7, 76, 64, 16, 44, 16, 15, 19, 90, 96, 95, 83, 65, 69, 122, 118, 100, 91, 124, 127, 119, 118, 97, 104, 118, 76, 89, 89, 76, 78, 69, 72, 73, 126, 78, 95, 76, 93, 112, 95, 103, 108, 101, 106, 99, 97, 87, 103, 118, 101, 116, 89, 48, 42, 11, 60, 58, 32, 58, 53, 56, 59, 53, 60, 121, 61, 60, 58, 43, 60, 52, 60, 55, 45, 60, 61, 121, 59, 60, 53, 54, 46, 121, 105, 99, 121, 44, 55, 52, 56, 45, 58, 49, 60, 61, 121, 41, 56, 48, 43, 121, 54, Utf8.REPLACEMENT_BYTE, 121, 42, 60, 45, 16, 42, 11, 60, 58, 32, 56, 59, 53, 60, 113, 112, 121, 58, 56, 53, 53, 42, 121, Utf8.REPLACEMENT_BYTE, 54, 43, 121, 31, 2, 19, 27, 32, 31, 19, 1, 86, 27, 23, 15, 86, 24, 25, 2, 86, 20, 19, 86, 24, 3, 26, 26, 19};
        String[] r2 = A0J;
        String r1 = r2[5];
        String r3 = r2[1];
        if (r1.charAt(21) != r3.charAt(21)) goto L5;
        String[] r4 = A0J;
        r4[5] = "ATZarWDBMn8zDwozKxOA19Yjdj8cqMYP";
        r4[1] = "9Y2h7opSRjFz5DGljetO79QOLWaAi3pM";
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A0J = new String[]{"RjjM", "koSvj4DxhDjUOCe4EMKks9dnOG3CuiGu", "aGHSBrQSfGZtxcbyILmCKrnGyIhpjEzu", "3xCBACovNHKuv2JvT7we0utPzpikn", "cVLYlYPRz01pIgpGABaAmbt5GOW22sRw", "rNQ6SroUNOr34Wm88sisB9VlrwVLSnji", "gjKr", "5vAD1AgEgb1ZXBUPAvYh"};
        A04();
        A0K = Collections.EMPTY_LIST;
    }

    public AnonymousClass56(View r4) {
        this.A03 = -1;
        this.A01 = -1;
        this.A05 = -1;
        this.A00 = -1;
        this.A04 = -1;
        this.A06 = null;
        this.A07 = null;
        this.A0A = null;
        this.A0B = null;
        this.A0D = 0;
        this.A0F = null;
        this.A0G = false;
        this.A0E = 0;
        this.A02 = -1;
        if (r4 == null) goto L7;
        this.A0H = r4;
        return;
    L7:
        throw new IllegalArgumentException(A02(264, 24, 92));
    }

    public static /* synthetic */ int A00(AnonymousClass56 r0) {
        return r0.A0C;
    }

    public static /* synthetic */ C30534w A01(AnonymousClass56 r0, C30534w r1) {
        r0.A0F = r1;
        return r1;
    }

    private void A03() {
        if (this.A0A != null) goto L6;
        ArrayList r0 = new ArrayList();
        this.A0A = r0;
        this.A0B = Collections.unmodifiableList(r0);
        return;
    }

    public static /* synthetic */ void A05(AnonymousClass56 r0, C3263Eb r1) {
        r0.A07(r1);
    }

    public static /* synthetic */ void A06(AnonymousClass56 r0, C3263Eb r1) {
        r0.A08(r1);
    }

    private void A07(C3263Eb r2) {
        this.A0E = C3T.A00(this.A0H);
        r2.A1x(this, 4);
    }

    private void A08(C3263Eb r2) {
        r2.A1x(this, this.A0E);
        this.A0E = 0;
    }

    private boolean A09() {
        if ((this.A0C & 16) == 0) goto L5;
    L8:
        return false;
    L5:
        if (C3T.A0G(this.A0H) == false) goto L8;
        return true;
    }

    private boolean A0A() {
        if ((this.A0C & 16) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    private final boolean A0B() {
        if ((this.A0C & 512) == 0) goto L5;
    L6:
        return true;
    L5:
        if (A0Z() == true) goto L6;
        return false;
    }

    public static /* synthetic */ boolean A0C(AnonymousClass56 r0) {
        return r0.A0G;
    }

    public static /* synthetic */ boolean A0D(AnonymousClass56 r0) {
        return r0.A0A();
    }

    public static /* synthetic */ boolean A0E(AnonymousClass56 r0) {
        return r0.A09();
    }

    public static /* synthetic */ boolean A0F(AnonymousClass56 r0, boolean r1) {
        r0.A0G = r1;
        return r1;
    }

    public final int A0G() {
        C3263Eb r0 = this.A08;
        if (r0 != null) goto L7;
        return -1;
    L7:
        return r0.A1C(this);
    }

    public final int A0H() {
        return this.A00;
    }

    public final int A0I() {
        int r1 = this.A04;
        if (r1 == (-1)) goto L5;
        return r1;
    L5:
        return this.A03;
    }

    public final int A0J() {
        return this.A01;
    }

    public final long A0K() {
        return this.A05;
    }

    public final List<Object> A0L() {
        if ((this.A0C & Segment.SHARE_MINIMUM) != 0) goto L17;
        List<Object> r0 = this.A0A;
        if (r0 == null) goto L11;
        int r3 = r0.size();
        if (A0J[2].charAt(8) == 'd') goto L15;
        String[] r2 = A0J;
        r2[5] = "2DcmVbWbN7IXAuYZB7QLz9ixHDr4nD2H";
        r2[1] = "B34awafHihlIJm5KsMjOG9HfWfhHTq0p";
        if (r3 == 0) goto L11;
        return this.A0B;
    L15:
        throw new RuntimeException();
    L11:
        return A0K;
    L17:
        return A0K;
    }

    public final void A0M() {
        this.A01 = -1;
        this.A04 = -1;
    }

    public final void A0N() {
        List<Object> r0 = this.A0A;
        if (r0 == null) goto L5;
        r0.clear();
    L5:
        this.A0C &= -1025;
    }

    public final void A0O() {
        this.A0C &= -33;
    }

    public final void A0P() {
        this.A0C &= -257;
    }

    public final void A0Q() {
        this.A0C = 0;
        this.A03 = -1;
        this.A01 = -1;
        this.A05 = -1;
        this.A04 = -1;
        this.A0D = 0;
        this.A06 = null;
        this.A07 = null;
        A0N();
        this.A0E = 0;
        this.A02 = -1;
        C3263Eb.A0s(this);
    }

    public final void A0R() {
        if (this.A01 != (-1)) goto L6;
        this.A01 = this.A03;
        return;
    }

    public final void A0S() {
        this.A0F.A0Y(this);
    }

    public final void A0T(int r2) {
        this.A0C |= r2;
    }

    public final void A0U(int r3, int r4) {
        this.A0C = (this.A0C & (r4 ^ (-1))) | (r3 & r4);
    }

    public final void A0V(C30534w r1, boolean r2) {
        this.A0F = r1;
        this.A0G = r2;
    }

    public final void A0W(Object r3) {
        if (r3 != null) goto L7;
        A0T(Segment.SHARE_MINIMUM);
        return;
    L7:
        if ((1024 & this.A0C) != 0) goto L9;
        A03();
        this.A0A.add(r3);
        return;
    }

    public final void A0X(boolean r6) {
        int r3 = this.A0D;
        if (r6 == false) goto L9;
        int r4 = r3 - 1;
    L5:
        this.A0D = r4;
        if (A0J[4].charAt(7) != 'R') goto L8;
        A0J[7] = "l8mjsSEKM";
        if (r4 >= 0) goto L14;
        this.A0D = 0;
        Log.e(A02(143, 4, 28), A02(186, 78, 115) + this);
        return;
    L14:
        if (r6 == true) goto L21;
        if (r4 != 1) goto L21;
        int r5 = this.A0C | 16;
        String[] r2 = A0J;
        if (r2[5].charAt(21) != r2[1].charAt(21)) goto L19;
        A0J[2] = "drml3nLoX5pQWQBc32bzozsnTExNEnJK";
        this.A0C = r5;
        return;
    L19:
        throw new RuntimeException();
    L21:
        if (r6 == false) goto L25;
        if (r4 != 0) goto L26;
        this.A0C &= -17;
        return;
    L26:
        return;
    L25:
        return;
    L8:
        throw new RuntimeException();
    L9:
        r4 = r3 + 1;
        goto L5
    }

    public final boolean A0Y() {
        if ((this.A0C & 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean A0Z() {
        if ((this.A0C & 4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0a() {
        if ((this.A0C & 8) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0b() {
        if (this.A0F == null) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0c() {
        if ((this.A0C & 256) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0d() {
        if ((this.A0C & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0e() {
        if ((this.A0C & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0f() {
        if ((this.A0C & org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0g() {
        if ((this.A0C & 32) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0h() {
        if ((this.A0C & 16) == 0) goto L5;
    L8:
        return false;
    L5:
        if (C3T.A0G(this.A0H) == true) goto L8;
        return true;
    }

    public final boolean A0i(int r2) {
        if ((this.A0C & r2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final String toString() {
        StringBuilder r3 = new StringBuilder(A02(147, 11, 57) + Integer.toHexString(hashCode()) + A02(46, 10, 113) + this.A03 + A02(0, 4, 114) + this.A05 + A02(126, 9, 16) + this.A01 + A02(135, 8, 74) + this.A04);
        if (A0b() == false) goto L14;
        StringBuilder r4 = r3.append(A02(64, 7, 24));
        if (this.A0G == false) goto L10;
        String[] r2 = A0J;
        if (r2[0].length() != r2[6].length()) goto L9;
        A0J[4] = "j0Vj1oVRIqCq1XZaWhj1lvw8KAw9tpFK";
        String r0 = A02(173, 13, 46);
    L12:
        r4.append(r0);
        goto L14
    L9:
        throw new RuntimeException();
    L10:
        r0 = A02(158, 15, 7);
    L14:
        if (A0Z() == false) goto L17;
        r3.append(A02(12, 8, 97));
    L17:
        if (A0Y() == true) goto L20;
        r3.append(A02(83, 8, 48));
    L20:
        if (A0e() == false) goto L27;
        if (A0J[4].charAt(7) != 'R') goto L24;
        A0J[3] = "foGMuj5MEatDallcaM1f2EXlxkDRS";
        r3.append(A02(118, 7, 35));
        goto L27
    L24:
        throw new RuntimeException();
    L27:
        if (A0a() == false) goto L30;
        r3.append(A02(56, 8, 120));
    L30:
        if (A0f() == false) goto L33;
        r3.append(A02(4, 8, 83));
    L33:
        if (A0c() == false) goto L36;
        r3.append(A02(71, 12, 19));
    L36:
        if (A0h() == true) goto L39;
        StringBuilder sb = new StringBuilder().append(A02(30, 16, 30)).append(this.A0D).append(A02(125, 1, 82));
        r3.append(sb.toString());
    L39:
        if (A0B() == false) goto L41;
        r3.append(A02(91, 27, 110));
    L41:
        View r5 = this.A0H;
        String[] r6 = A0J;
        if (r6[0].length() == r6[6].length()) goto L48;
        A0J[3] = "v49slmZH3G5n79cGGvxOHO9vt1V64";
        if (r5.getParent() != null) goto L46;
    L45:
        r3.append(A02(20, 10, 3));
    L46:
        r3.append(A02(288, 1, 68));
        return r3.toString();
    L48:
        String[] r7 = A0J;
        r7[5] = "W0NVeHZD2y4aXmdfyR2eL940vqkefCMI";
        r7[1] = "YJ6uhs8dg1u1qe09RVpCk9ETEVw4FjVT";
        if (r5.getParent() != null) goto L46;
        goto L46
    }
}
