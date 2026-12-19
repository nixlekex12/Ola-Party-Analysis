package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.location.LocationRequest;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import okio.Segment;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4w, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C30534w {
    public static byte[] A09;
    public static String[] A0A;
    public int A00;
    public C4v A01;
    public ArrayList<AnonymousClass56> A02;
    public int A03;
    public AnonymousClass54 A04;
    public final ArrayList<AnonymousClass56> A05;
    public final ArrayList<AnonymousClass56> A06;
    public final List<AnonymousClass56> A07;
    public final /* synthetic */ C3263Eb A08;

    public static String A04(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A09, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 58);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A05() {
        A09 = new byte[]{-91, -18, -8, -58, -7, -7, -26, -24, -19, -22, -23, -65, -59, -32, 39, 30, 30, 43, 29, 44, -14, -53, -48, -62, -21, 22, 7, 15, -62, 5, 17, 23, 16, 22, -36, -38, -33, 36, 37, 18, 37, 22, -21, -99, -69, -58, -58, -65, -66, 122, -51, -67, -52, -69, -54, 122, -48, -61, -65, -47, 122, -47, -61, -50, -62, 122, -69, -56, 122, -61, -56, -48, -69, -58, -61, -66, 122, -48, -61, -65, -47, -120, 122, -93, -56, -48, -69, -58, -61, -66, 122, -48, -61, -65, -47, -51, 122, -67, -69, -56, -56, -55, -50, 122, -68, -65, 122, -52, -65, -49, -51, -65, -66, 122, -64, -52, -55, -57, 122, -51, -67, -52, -69, -54, -122, 122, -50, -62, -65, -45, 122, -51, -62, -55, -49, -58, -66, 122, -52, -65, -68, -55, -49, -56, -66, 122, -64, -52, -55, -57, 122, -52, -65, -67, -45, -67, -58, -65, -52, 122, -54, -55, -55, -58, -120, -7, 30, 19, 31, 30, 35, 25, 35, 36, 21, 30, 19, 41, -48, 20, 21, 36, 21, 19, 36, 21, 20, -34, -48, -7, 30, 38, 17, 28, 25, 20, -48, 25, 36, 21, 29, -48, 32, 31, 35, 25, 36, 25, 31, 30, -48, -13, 24, 13, 25, 24, 29, 19, 29, 30, 15, 24, 13, 35, -54, 14, 15, 30, 15, 13, 30, 15, 14, -40, -54, -13, 24, 32, 11, 22, 19, 14, -54, 32, 19, 15, 33, -54, 18, 25, 22, 14, 15, 28, -54, 11, 14, 11, 26, 30, 15, 28, -54, 26, 25, 29, 19, 30, 19, 25, 24, -125, -88, -80, -101, -90, -93, -98, 90, -93, -82, -97, -89, 90, -86, -87, -83, -93, -82, -93, -87, -88, 90, -63, -47, -32, -49, -34, -34, -45, -46, -114, -35, -32, -114, -49, -30, -30, -49, -47, -42, -45, -46, -114, -28, -41, -45, -27, -31, -114, -37, -49, -25, -114, -36, -35, -30, -114, -48, -45, -114, -32, -45, -47, -25, -47, -38, -45, -46, -100, -114, -41, -31, -63, -47, -32, -49, -34, -88, -35, -10, -7, -87, -19, -18, -3, -22, -20, -15, -18, -19, -87, -1, -14, -18, 0, -87, -4, -15, -8, -2, -11, -19, -87, -21, -18, -87, -5, -18, -10, -8, -1, -18, -19, -87, -17, -5, -8, -10, -87, -37, -18, -20, 2, -20, -11, -18, -5, -33, -14, -18, 0, -87, -21, -18, -17, -8, -5, -18, -87, -14, -3, -87, -20, -22, -9, -87, -21, -18, -87, -5, -18, -20, 2, -20, -11, -18, -19, -61, -87, -102, -72, -65, -81, -76, -83, 102, -70, -75, 102, -72, -85, -87, -65, -87, -78, -85, 102, -89, -76, 102, -81, -83, -76, -75, -72, -85, -86, 102, -68, -81, -85, -67, 102, -82, -75, -78, -86, -85, -72, 116, 102, -97, -75, -69, 102, -71, -82, -75, -69, -78, -86, 102, -84, -81, -72, -71, -70, 102, -87, -89, -78, -78, 102, -71, -70, -75, -74, -113, -83, -76, -75, -72, -81, -76, -83, -100, -81, -85, -67, 110, -68, -81, -85, -67, 111, 102, -88, -85, -84, -75, -72, -85, 102, -87, -89, -78, -78, -81, -76, -83, 102, -72, -85, -87, -65, -87, -78, -85, 116, -19, -21, -6, -36, -17, -21, -3, -52, -11, -8, -42, -11, -7, -17, -6, -17, -11, -12, -57, -12, -22, -38, -1, -10, -21, -73, -84, -60, -70, -64, -65, 107, -76, -71, -81, -80, -61, 107, -66, -77, -70, -64, -73, -81, 107, -71, -70, -65, 107, -83, -80, 107, 120, 124, 107, -84, -79, -65, -80, -67, 107, -64, -71, -77, -76, -81, -76, -71, -78, 107, -84, 107, -63, -76, -80, -62, -123, -60, -61, -85, -66, -70, -52, -89, -70, -72, -50, -72, -63, -70, -71};
    }

    static {
        A0A = new String[]{"ulA9tMpXJ0Fgz3L6", "kmBp6JcSqPlb9eogqvbvj6g5ppHVaWSS", "klPqAM4BpBJNr6xIOjiQhoS6UO4TrOHS", "7VyM9GgXJuu8YzSYQI3HrMroeBYRJajD", "jF2bnw6E6wYHKm8plX11kYiLrSAbSJmD", "6pBnRch9VxXRPJwtqH0gd323b09mKXXU", "Clk2oRExhn8z5HC1wWkAqM8aEwWEfAA8", "Myq33IQdIYqIzBMhSJhfspyke76FBM0c"};
        A05();
    }

    public C30534w(C3263Eb r3) {
        this.A08 = r3;
        ArrayList<AnonymousClass56> r1 = new ArrayList();
        this.A05 = r1;
        this.A02 = null;
        this.A06 = new ArrayList();
        this.A07 = Collections.unmodifiableList(r1);
        this.A03 = 2;
        this.A00 = 2;
    }

    private final View A00(int r3, boolean r4) {
        return A0I(r3, r4, Long.MAX_VALUE).A0H;
    }

    private final AnonymousClass56 A01(int r11) {
        ArrayList<AnonymousClass56> r0 = this.A02;
        if (r0 == null) goto L6;
        int r8 = r0.size();
        if (r8 == 0) goto L6;
        int r2 = 0;
    L9:
        if (r2 >= r8) goto L18;
        AnonymousClass56 r1 = this.A02.get(r2);
        if (r1.A0g() == true) goto L16;
        int i = r1.A0I();
        if (i != r11) goto L16;
        r1.A0T(32);
        return r1;
    L16:
        r2 = r2 + 1;
        goto L9
    L18:
        if (this.A08.A04.A0A() == false) goto L32;
        int r3 = this.A08.A00.A04(r11);
        if (r3 <= 0) goto L32;
        int offsetPosition = this.A08.A04.A0E();
        if (r3 >= offsetPosition) goto L32;
        long r5 = this.A08.A04.A04(r3);
        int r4 = 0;
    L24:
        if (r4 >= r8) goto L32;
        AnonymousClass56 r6 = this.A02.get(r4);
        if (r6.A0g() == true) goto L31;
        if (r6.A0K() != r5) goto L31;
        r6.A0T(32);
        return r6;
    L31:
        r4 = r4 + 1;
    L32:
        return null;
    L6:
        return null;
    }

    private final AnonymousClass56 A02(int r6, boolean r7) {
        int r3 = this.A05.size();
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L17;
        AnonymousClass56 r1 = this.A05.get(r2);
        if (r1.A0g() == true) goto L16;
        int scrapCount = r1.A0I();
        if (scrapCount != r6) goto L16;
        if (r1.A0Z() == true) goto L16;
        if (this.A08.A0s.A09 == true) goto L14;
        if (r1.A0a() == true) goto L16;
    L14:
        r1.A0T(32);
        return r1;
    L16:
        r2 = r2 + 1;
        goto L3
    L17:
        if (r7 == true) goto L26;
        View r4 = this.A08.A01.A08(r6);
        if (r4 == null) goto L26;
        AnonymousClass56 r5 = C3263Eb.A0F(r4);
        this.A08.A01.A0G(r4);
        int r8 = this.A08.A01.A07(r4);
        if (r8 == (-1)) goto L25;
        this.A08.A01.A0C(r8);
        A0S(r4);
        r5.A0T(8224);
        return r5;
    L25:
        throw new IllegalStateException(A04(565, 52, 17) + r5 + this.A08.A1H());
    L26:
        int r9 = this.A06.size();
        int i = 0;
    L27:
        if (i >= r9) goto L36;
        AnonymousClass56 r10 = this.A06.get(i);
        if (r10.A0Z() == true) goto L35;
        int scrapCount2 = r10.A0I();
        if (scrapCount2 != r6) goto L35;
        if (r7 == true) goto L34;
        this.A06.remove(i);
    L34:
        return r10;
    L35:
        i = i + 1;
        goto L27
    L36:
        return null;
    }

    private final AnonymousClass56 A03(long r8, int r10, boolean r11) {
        int count = this.A05.size();
        int r4 = count - 1;
    L3:
        if (r4 < 0) goto L19;
        AnonymousClass56 r3 = this.A05.get(r4);
        if (r3.A0K() != r8) goto L18;
        if (r3.A0g() == true) goto L18;
        int count2 = r3.A0H();
        if (r10 == count2) goto L10;
        if (r11 == true) goto L18;
        this.A05.remove(r4);
        this.A08.removeDetachedView(r3.A0H, false);
        A0R(r3.A0H);
        goto L18
    L10:
        r3.A0T(32);
        if (r3.A0a() == false) goto L47;
        C3263Eb r5 = this.A08;
        int i = A0A[4].charAt(3);
        if (i != 98) goto L15;
        A0A[0] = "q3aWXTgT7NsVf007";
        if (r5.A0s.A07() == true) goto L47;
        String[] r2 = A0A;
        String r1 = r2[2];
        String r6 = r2[1];
        int cacheSize = r1.charAt(0);
        int count3 = r6.charAt(0);
        if (cacheSize == count3) goto L48;
        A0A[4] = "NC6bFXUosLdTEwJsXrsHGkbXBsQUMG7q";
        r3.A0U(2, 14);
        goto L47
    L48:
        String[] r7 = A0A;
        r7[2] = "kBSMDIkt47Rx4hHhTamY1xnSrMWRxYxp";
        r7[1] = "kToZLwND7zKVFlbtf8XZb6UwHA5zPLAu";
        r3.A0U(2, 14);
    L15:
        throw new RuntimeException();
    L47:
        return r3;
    L18:
        r4 = r4 - 1;
        goto L3
    L19:
        int count4 = this.A06.size();
        int r9 = count4 - 1;
    L21:
        if (r9 < 0) goto L51;
        AnonymousClass56 r12 = this.A06.get(r9);
        if (r12.A0K() != r8) goto L41;
        int r13 = r12.A0H();
        int cacheSize2 = A0A[0].length();
        if (cacheSize2 == 16) goto L34;
        String[] r14 = A0A;
        r14[7] = "lrD7iCy3KBiO8gA6PsFToJiVZrW1xMAl";
        r14[6] = "amz9CZtibeJcU8bEqG7a4ZYgRNeZgxWk";
        if (r10 == r13) goto L28;
    L37:
        if (r11 == true) goto L41;
        A07(r9);
        String[] r15 = A0A;
        String r16 = r15[2];
        String r17 = r15[1];
        int cacheSize3 = r16.charAt(0);
        int count5 = r17.charAt(0);
        if (cacheSize3 != count5) goto L15;
        A0A[4] = "2lrbY7WLbUziAPe6QkcwvBQ2VEr9QFta";
        return null;
    L28:
        if (r11 == true) goto L32;
        ArrayList<AnonymousClass56> r18 = this.A06;
        String[] r19 = A0A;
        String r20 = r19[5];
        String r21 = r19[3];
        int cacheSize4 = r20.charAt(0);
        int count6 = r21.charAt(0);
        if (cacheSize4 == count6) goto L33;
        String[] r22 = A0A;
        r22[5] = "or4YmCu0ppqzW1VFAnuQtpcwvOCNSyKL";
        r22[3] = "x7G8xrEgau2heO3LEdjWfX9qC3RDyC0d";
        r18.remove(r9);
        goto L32
    L33:
        r18.remove(r9);
    L32:
        return r12;
    L34:
        String[] r23 = A0A;
        r23[2] = "kYzWBiiTSiU3KogqfJ4EJctPAodLTQqF";
        r23[1] = "kIBKgO4naDZyukeXVXxcwMENrZxoY36q";
        if (r10 != r13) goto L37;
    L41:
        r9 = r9 - 1;
        goto L21
    L51:
        return null;
    }

    private final void A06() {
        int count = this.A06.size();
        int count2 = count - 1;
    L3:
        if (count2 < 0) goto L5;
        A07(count2);
        count2 = count2 - 1;
        goto L3
    L5:
        this.A06.clear();
        if (C3263Eb.A10() == false) goto L10;
        this.A08.A02.A02();
        return;
    }

    private final void A07(int r3) {
        A0Z(this.A06.get(r3), true);
        this.A06.remove(r3);
    }

    private void A08(ViewGroup r7, boolean r8) {
        int r5 = r7.getChildCount() - 1;
    L3:
        if (r5 < 0) goto L12;
        View r3 = r7.getChildAt(r5);
        if ((r3 instanceof ViewGroup) == false) goto L9;
        String[] r2 = A0A;
        String r1 = r2[7];
        String r4 = r2[6];
        int r6 = r1.charAt(8);
        int i = r4.charAt(8);
        if (r6 == i) goto L11;
        A0A[4] = "0ZJbYELQTNKw4GYvMFOIJ2JFgvUoupt2";
        A08((ViewGroup) r3, true);
        goto L9
    L11:
        throw new RuntimeException();
    L9:
        r5 = r5 - 1;
        goto L3
    L12:
        if (r8 == true) goto L15;
        return;
    L15:
        if (r7.getVisibility() != 4) goto L18;
        r7.setVisibility(0);
        r7.setVisibility(4);
        return;
    L18:
        int visibility = r7.getVisibility();
        r7.setVisibility(4);
        r7.setVisibility(visibility);
    }

    private void A09(AnonymousClass56 r3) {
        if (this.A08.A1o() == false) goto L11;
        View r1 = r3.A0H;
        if (C3T.A00(r1) != 0) goto L8;
        C3T.A09(r1, 1);
    L8:
        if (C3T.A0F(r1) == true) goto L12;
        r3.A0T(16384);
        C3T.A0B(r1, this.A08.A09.A0A());
        return;
    L12:
        return;
    }

    private void A0A(AnonymousClass56 r3) {
        if ((r3.A0H instanceof ViewGroup) == false) goto L6;
        A08((ViewGroup) r3.A0H, false);
        return;
    }

    private final void A0B(AnonymousClass56 r4) {
        if (0 == 0) goto L7;
        throw new NullPointerException(A04(617, 14, 27));
    L7:
        if (this.A08.A0s == null) goto L10;
        this.A08.A0t.A0B(r4);
        return;
    }

    private final boolean A0C(AnonymousClass56 r7) {
        if (r7.A0a() == false) goto L7;
        return this.A08.A0s.A07();
    L7:
        if (r7.A03 < 0) goto L23;
        if (r7.A03 >= this.A08.A04.A0E()) goto L23;
        if (this.A08.A0s.A07() == true) goto L16;
        int r1 = this.A08.A04.A03(r7.A03);
        int type = r7.A0H();
        if (r1 == type) goto L16;
        return false;
    L16:
        if (this.A08.A04.A0A() == true) goto L18;
        return true;
    L18:
        if (r7.A0K() != this.A08.A04.A04(r7.A03)) goto L24;
        return true;
    L24:
        return false;
    L23:
        throw new IndexOutOfBoundsException(A04(211, 60, 112) + r7 + this.A08.A1H());
    }

    private boolean A0D(AnonymousClass56 r10, int r11, int r12, long startBindNs) {
        r10.A08 = this.A08;
        int r4 = r10.A0H();
        long r5 = this.A08.getNanoTime();
        if (startBindNs == Long.MAX_VALUE) goto L12;
        C4v r3 = this.A01;
        String[] r2 = A0A;
        String r1 = r2[5];
        String r6 = r2[3];
        int r7 = r1.charAt(0);
        int viewType = r6.charAt(0);
        if (r7 == viewType) goto L11;
        A0A[0] = "We3abAYlnqMpJzTP";
        if (r3.A0A(r4, r5, startBindNs) == true) goto L12;
        return false;
    L11:
        throw new RuntimeException();
    L12:
        this.A08.A04.A09(r10, r11);
        long r0 = this.A08.getNanoTime();
        this.A01.A05(r10.A0H(), r0 - r5);
        A09(r10);
        if (this.A08.A0s.A07() == false) goto L17;
        r10.A04 = r12;
        return true;
    L17:
        return true;
    }

    public final int A0E() {
        return this.A05.size();
    }

    public final View A0F(int r2) {
        return this.A05.get(r2).A0H;
    }

    public final View A0G(int r2) {
        return A00(r2, false);
    }

    public final C4v A0H() {
        if (this.A01 != null) goto L6;
        this.A01 = new C4v();
    L6:
        return this.A01;
    }

    public final AnonymousClass56 A0I(int r21, boolean r22, long r23) {
        if (r21 < 0) goto L114;
        if (r21 >= this.A08.A0s.A03()) goto L114;
        boolean r7 = false;
        AnonymousClass56 r9 = null;
        boolean fromScrapOrHiddenOrCache = this.A08.A0s.A07();
        boolean r2 = true;
        if (fromScrapOrHiddenOrCache == false) goto L12;
        r9 = A01(r21);
        if (r9 == null) goto L43;
        r7 = true;
        goto L12
    L43:
        r7 = false;
    L12:
        if (r9 != null) goto L24;
        r9 = A02(r21, r22);
        if (r9 == null) goto L24;
        boolean fromScrapOrHiddenOrCache2 = A0C(r9);
        if (fromScrapOrHiddenOrCache2 == true) goto L42;
        if (r22 == true) goto L22;
        r9.A0T(4);
        boolean fromScrapOrHiddenOrCache3 = r9.A0b();
        if (fromScrapOrHiddenOrCache3 == false) goto L39;
        this.A08.removeDetachedView(r9.A0H, false);
        r9.A0S();
    L21:
        A0X(r9);
        goto L22
    L39:
        boolean fromScrapOrHiddenOrCache4 = r9.A0g();
        if (fromScrapOrHiddenOrCache4 == false) goto L21;
        r9.A0O();
    L22:
        r9 = null;
        goto L24
    L42:
        r7 = true;
    L24:
        if (r9 != null) goto L67;
        int r5 = this.A08.A00.A04(r21);
        if (r5 < 0) goto L60;
        if (r5 >= this.A08.A04.A0E()) goto L60;
        int r15 = this.A08.A04.A03(r5);
        boolean fromScrapOrHiddenOrCache5 = this.A08.A04.A0A();
        if (fromScrapOrHiddenOrCache5 == false) goto L34;
        r9 = A03(this.A08.A04.A04(r5), r15, r22);
        if (r9 == null) goto L34;
        r9.A03 = r5;
        r7 = true;
    L34:
        if (r9 == null) goto L36;
    L44:
        if (r9 != null) goto L50;
        r9 = A0H().A03(r15);
        if (r9 == null) goto L50;
        r9.A0Q();
        boolean fromScrapOrHiddenOrCache6 = C3263Eb.A1C;
        if (fromScrapOrHiddenOrCache6 == false) goto L50;
        A0A(r9);
    L50:
        if (r9 != null) goto L67;
        long r16 = this.A08.getNanoTime();
        if (r23 == Long.MAX_VALUE) goto L61;
        boolean fromScrapOrHiddenOrCache7 = this.A01.A0B(r15, r16, r23);
        if (fromScrapOrHiddenOrCache7 == true) goto L61;
        String[] r3 = A0A;
        if (r3[7].charAt(8) == r3[6].charAt(8)) goto L83;
        A0A[4] = "fdYbLns5cH4Uqi6qZhk44zURNmgZymnf";
        return null;
    L83:
        throw new RuntimeException();
    L61:
        r9 = this.A08.A04.A05(this.A08, r15);
        boolean fromScrapOrHiddenOrCache8 = C3263Eb.A10();
        if (fromScrapOrHiddenOrCache8 == false) goto L66;
        C3263Eb r1 = C3263Eb.A0H(r9.A0H);
        if (r1 == null) goto L66;
        r9.A09 = new WeakReference(r1);
    L66:
        this.A01.A06(r15, this.A08.getNanoTime() - r16);
        goto L67
    L36:
        if (0 == 0) goto L44;
        throw new NullPointerException(A04(540, 25, 76));
    L60:
        throw new IndexOutOfBoundsException(A04(165, 46, 118) + r21 + A04(13, 8, 126) + r5 + A04(35, 8, 119) + this.A08.A0s.A03() + this.A08.A1H());
    L67:
        if (r7 == true) goto L69;
    L75:
        boolean r6 = false;
        if (this.A08.A0s.A07() == false) goto L101;
        if (r9.A0Y() == false) goto L101;
        r9.A04 = r21;
    L80:
        View r8 = r9.A0H;
        if (A0A[4].charAt(3) != 'b') goto L83;
        String[] r4 = A0A;
        r4[5] = "ymmTOXtQojU6rRVoJMbBfUBDtyf096Lh";
        r4[3] = "VCdUEMmmzbvfUZbBbNepcELfQrdDFyYX";
        ViewGroup.LayoutParams r10 = r8.getLayoutParams();
        if (r10 != null) goto L94;
        C30474p r11 = (C30474p) this.A08.generateDefaultLayoutParams();
        r9.A0H.setLayoutParams(r11);
    L87:
        r11.A00 = r9;
        if (r7 == false) goto L92;
        if (r6 == false) goto L92;
    L90:
        r11.A02 = r2;
        return r9;
    L92:
        r2 = false;
        goto L90
    L94:
        if (this.A08.checkLayoutParams(r10) == true) goto L99;
        ViewGroup.LayoutParams r12 = this.A08.generateLayoutParams(r10);
        String[] r13 = A0A;
        if (r13[2].charAt(0) != r13[1].charAt(0)) goto L83;
        String[] r14 = A0A;
        r14[2] = "kqh2PWeHxAL2DpvJL4iRMn0O7hIhaGbv";
        r14[1] = "kmhB7ilmrFE2abkLd0sKBmmWm2mWDiPj";
        r11 = (C30474p) r12;
        r9.A0H.setLayoutParams(r11);
        goto L87
    L99:
        r11 = (C30474p) r10;
    L101:
        if (r9.A0Y() == false) goto L108;
        boolean r17 = r9.A0e();
        String[] r18 = A0A;
        if (r18[7].charAt(8) == r18[6].charAt(8)) goto L111;
        A0A[0] = "CFgmPUuP3iY97c6j";
        if (r17 == true) goto L108;
    L107:
        if (r9.A0Z() == false) goto L80;
    L111:
        if (r17 == false) goto L107;
    L108:
        int r19 = this.A08.A00.A04(r21);
        String[] r20 = A0A;
        if (r20[5].charAt(0) == r20[3].charAt(0)) goto L83;
        String[] r24 = A0A;
        r24[7] = "X7QTRdk7uAM61axx4OEln6Aqdeva9JgC";
        r24[6] = "2m6xaCXVB1m17nX7qirmFmeuDGGSO6lD";
        r6 = A0D(r9, r19, r21, r23);
        goto L80
    L69:
        if (this.A08.A0s.A07() == true) goto L75;
        if (r9.A0i(Segment.SIZE) == false) goto L75;
        r9.A0U(0, Segment.SIZE);
        if (this.A08.A0s.A0C == false) goto L75;
        int changeFlags = AbstractC30424k.A00(r9);
        C30414j info = this.A08.A05.A09(this.A08.A0s, r9, changeFlags | 4096, r9.A0L());
        this.A08.A1i(r9, info);
    L114:
        throw new IndexOutOfBoundsException(A04(271, 22, 0) + r21 + A04(12, 1, 99) + r21 + A04(21, 14, LocationRequest.PRIORITY_LOW_POWER) + this.A08.A0s.A03() + this.A08.A1H());
    }

    public final List<AnonymousClass56> A0J() {
        return this.A07;
    }

    public final void A0K() {
        int r2 = this.A06.size();
        int i = 0;
    L3:
        if (i >= r2) goto L5;
        this.A06.get(i).A0M();
        i = i + 1;
        goto L3
    L5:
        int i2 = this.A05.size();
        int scrapCount = 0;
    L6:
        if (scrapCount >= i2) goto L8;
        this.A05.get(scrapCount).A0M();
        scrapCount = scrapCount + 1;
        goto L6
    L8:
        ArrayList<AnonymousClass56> r3 = this.A02;
        String[] r4 = A0A;
        String r1 = r4[2];
        String r5 = r4[1];
        int scrapCount2 = r1.charAt(0);
        int cachedCount = r5.charAt(0);
        if (scrapCount2 != cachedCount) goto L11;
        String[] r6 = A0A;
        r6[7] = "w7WcMXH384MQxArKBWq9tfOfmOANhXYh";
        r6[6] = "ji6HgViVTGyvfONq8Vqt8Uaju4D1iJHU";
        if (r3 == null) goto L17;
        int changedScrapCount = r3.size();
        int scrapCount3 = 0;
    L15:
        if (scrapCount3 >= changedScrapCount) goto L21;
        this.A02.get(scrapCount3).A0M();
        scrapCount3 = scrapCount3 + 1;
        goto L15
    L21:
        return;
    L17:
        return;
    L11:
        throw new RuntimeException();
    }

    public final void A0L() {
        this.A05.clear();
        ArrayList<AnonymousClass56> r0 = this.A02;
        if (r0 == null) goto L6;
        r0.clear();
        return;
    }

    public final void A0M() {
        int r3 = this.A06.size();
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L8;
        C30474p r1 = (C30474p) this.A06.get(r2).A0H.getLayoutParams();
        if (r1 == null) goto L7;
        r1.A01 = true;
    L7:
        r2 = r2 + 1;
        goto L3
    }

    public final void A0N() {
        if (this.A08.A04 != null) goto L5;
    L16:
        A06();
        return;
    L5:
        if (this.A08.A04.A0A() == false) goto L16;
        int r5 = this.A06.size();
        int r4 = 0;
    L7:
        if (r4 >= r5) goto L22;
        AnonymousClass56 r3 = this.A06.get(r4);
        int i = A0A[0].length();
        if (i != 16) goto L11;
        String[] r2 = A0A;
        r2[2] = "kx9etu5Uswf3mlSSd54JM5SDJxoMGNTv";
        r2[1] = "kxxNK4Rys8aPJuu822sP3fs8sDM7v1G0";
        if (r3 == null) goto L15;
        r3.A0T(6);
        r3.A0W(null);
    L15:
        r4 = r4 + 1;
        goto L7
    L11:
        throw new RuntimeException();
    }

    public final void A0O() {
        if (this.A08.A06 == null) goto L8;
        AbstractC30464o r3 = this.A08.A06;
        if (A0A[0].length() != 16) goto L7;
        String[] r2 = A0A;
        r2[2] = "kSelswvDf1EbxUzrii1mBr6dHJR0d4zj";
        r2[1] = "kcuGN1lunmBh6z5P1vsNJWvgiUTpOK0Q";
        int extraCache = r3.A00;
    L10:
        this.A00 = this.A03 + extraCache;
        int extraCache2 = this.A06.size();
        int r4 = extraCache2 - 1;
    L11:
        if (r4 < 0) goto L22;
        int r5 = this.A06.size();
        String[] r6 = A0A;
        String r1 = r6[2];
        String r7 = r6[1];
        int i = r1.charAt(0);
        int extraCache3 = r7.charAt(0);
        if (i != extraCache3) goto L7;
        String[] r8 = A0A;
        r8[2] = "kpxxdOz3cEfo3MLV8RPQuR2Jasv2n6jF";
        r8[1] = "kgO1H2GjmHeLX2ZusVi9gFRUJKE1zGI0";
        int extraCache4 = this.A00;
        if (r5 <= extraCache4) goto L18;
        A07(r4);
        r4 = r4 - 1;
        goto L11
    L18:
        return;
    L22:
        return;
    L7:
        throw new RuntimeException();
    L8:
        extraCache = 0;
        goto L10
    }

    public final void A0P() {
        this.A05.clear();
        A06();
    }

    public final void A0Q(int r1) {
        this.A03 = r1;
        A0O();
    }

    public final void A0R(View r3) {
        AnonymousClass56 r1 = C3263Eb.A0F(r3);
        AnonymousClass56.A01(r1, null);
        AnonymousClass56.A0F(r1, false);
        r1.A0O();
        A0X(r1);
    }

    public final void A0S(View r6) {
        AnonymousClass56 r3 = C3263Eb.A0F(r6);
        if (r3.A0i(12) == false) goto L5;
    L8:
        boolean r4 = r3.A0Z();
        if (A0A[0].length() != 16) goto L11;
        String[] r2 = A0A;
        r2[5] = "cscHAR4ImnAFzAxZJ9yqjMNa91RcN8Vb";
        r2[3] = "pspTzLDNU823NSI2ymIgIumCpfqVQlal";
        if (r4 == true) goto L19;
    L22:
        r3.A0V(this, false);
        this.A05.add(r3);
        return;
    L19:
        if (r3.A0a() == true) goto L22;
        if (this.A08.A04.A0A() == true) goto L22;
        throw new IllegalArgumentException(A04(43, 122, 32) + this.A08.A1H());
    L11:
        throw new RuntimeException();
    L5:
        if (r3.A0d() == false) goto L8;
        if (this.A08.A1w(r3) == true) goto L8;
        if (this.A02 != null) goto L15;
        this.A02 = new ArrayList();
    L15:
        r3.A0V(this, true);
        this.A02.add(r3);
    }

    public final void A0T(View r4) {
        AnonymousClass56 r2 = C3263Eb.A0F(r4);
        if (r2.A0c() == false) goto L6;
        this.A08.removeDetachedView(r4, false);
    L6:
        if (r2.A0b() == false) goto L11;
        r2.A0S();
    L8:
        A0X(r2);
        return;
    L11:
        if (r2.A0g() == false) goto L8;
        r2.A0O();
        goto L8
    }

    public final void A0U(AbstractC30344c r2, AbstractC30344c r3, boolean r4) {
        A0P();
        A0H().A08(r2, r3, r4);
    }

    public final void A0V(C4v r2) {
        C4v r0 = this.A01;
        if (r0 == null) goto L5;
        r0.A04();
    L5:
        this.A01 = r2;
        if (r2 == null) goto L9;
        r2.A07(this.A08.getAdapter());
        return;
    }

    public final void A0W(AnonymousClass54 r1) {
        this.A04 = r1;
    }

    public final void A0X(AnonymousClass56 r10) {
        boolean r4 = false;
        if (r10.A0b() == false) goto L5;
    L6:
        StringBuilder r1 = new StringBuilder().append(A04(293, 56, 52)).append(r10.A0b()).append(A04(0, 12, 75));
        if (r10.A0H.getParent() == null) goto L10;
        r4 = true;
    L10:
        throw new IllegalArgumentException(r1.append(r4).append(this.A08.A1H()).toString());
    L5:
        if (r10.A0H.getParent() != null) goto L6;
        boolean r5 = r10.A0c();
        String[] r2 = A0A;
        if (r2[2].charAt(0) != r2[1].charAt(0)) goto L14;
        A0A[4] = "QZZbfikyhDCMiV1imXgamooHNWBI4VfH";
        if (r5 == true) goto L66;
        if (r10.A0f() == true) goto L64;
        boolean r8 = AnonymousClass56.A0E(r10);
        if (this.A08.A04 == null) goto L62;
        if (r8 == false) goto L62;
        boolean transientStatePreventsRecycling = this.A08.A04.A0B(r10);
        if (transientStatePreventsRecycling == false) goto L62;
        boolean transientStatePreventsRecycling2 = true;
    L25:
        boolean r7 = false;
        boolean r6 = false;
        if (transientStatePreventsRecycling2 == true) goto L29;
        boolean transientStatePreventsRecycling3 = r10.A0h();
        if (transientStatePreventsRecycling3 == true) goto L29;
    L52:
        this.A08.A0t.A0B(r10);
        if (r7 == true) goto L69;
        if (r6 == true) goto L70;
        if (r8 == false) goto L71;
        r10.A08 = null;
        return;
    L71:
        return;
    L70:
        return;
    L69:
        return;
    L29:
        int r9 = this.A00;
        String[] r3 = A0A;
        if (r3[2].charAt(0) == r3[1].charAt(0)) goto L59;
        A0A[4] = "JXkbPmQXP2BcwiEI3FqqjfiGok6rwhAB";
        if (r9 <= 0) goto L50;
    L33:
        boolean transientStatePreventsRecycling4 = r10.A0i(526);
        if (transientStatePreventsRecycling4 == true) goto L50;
        int r11 = this.A06.size();
        if (r11 < this.A00) goto L39;
        if (r11 <= 0) goto L39;
        A07(0);
        r11 = r11 - 1;
    L39:
        boolean transientStatePreventsRecycling5 = C3263Eb.A10();
        if (transientStatePreventsRecycling5 == false) goto L49;
        if (r11 <= 0) goto L49;
        boolean transientStatePreventsRecycling6 = this.A08.A02.A05(r10.A03);
        if (transientStatePreventsRecycling6 == true) goto L49;
        int r12 = r11 - 1;
    L45:
        if (r12 < 0) goto L48;
        int targetCacheIndex = this.A06.get(r12).A03;
        boolean transientStatePreventsRecycling7 = this.A08.A02.A05(targetCacheIndex);
        if (transientStatePreventsRecycling7 == false) goto L48;
        r12 = r12 - 1;
    L48:
        r11 = r12 + 1;
    L49:
        this.A06.add(r11, r10);
        r7 = true;
    L50:
        if (r7 == true) goto L52;
        A0Z(r10, true);
        r6 = true;
        goto L52
    L59:
        A0A[4] = "iMRb6lH7bzEtCSJD4TfZYArDATXy6kqw";
        if (r9 <= 0) goto L50;
    L62:
        transientStatePreventsRecycling2 = false;
        goto L25
    L64:
        throw new IllegalArgumentException(A04(430, 110, 12) + this.A08.A1H());
    L66:
        throw new IllegalArgumentException(A04(349, 81, 79) + r10 + this.A08.A1H());
    L14:
        throw new RuntimeException();
    }

    public final void A0Y(AnonymousClass56 r2) {
        if (AnonymousClass56.A0C(r2) == false) goto L7;
        this.A02.remove(r2);
    L5:
        AnonymousClass56.A01(r2, null);
        AnonymousClass56.A0F(r2, false);
        r2.A0O();
        return;
    L7:
        this.A05.remove(r2);
        goto L5
    }

    public final void A0Z(AnonymousClass56 r4, boolean r5) {
        C3263Eb.A0s(r4);
        if (r4.A0i(16384) == false) goto L5;
        r4.A0U(0, 16384);
        C3T.A0B(r4.A0H, null);
    L5:
        if (r5 == false) goto L7;
        A0B(r4);
    L7:
        r4.A08 = null;
        A0H().A09(r4);
    }
}
