package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX WARN: Unexpected interfaces in signature: [com.facebook.ads.internal.util.common.Stateful<android.os.Bundle>] */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class QS {
    public static byte[] A0E;
    public static String[] A0F;
    public int A00;
    public int A01;
    public QF A02;
    public String A03;
    public boolean A04;
    public final C3831aF A05;
    public final C3780Yn A06;
    public final J2 A07;
    public final QE A08;
    public final QK A09;
    public final QL A0A;
    public final Object A0B;
    public final String A0C;
    public final Map<String, String> A0D;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 26 out of bounds for length 21
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public QS(C3780Yn r12, J2 r13, QE r14, List<C2P> r15, String r16, boolean r17, Bundle r18, Map<String, String> r19, QK r20) {
        this.A0B = new Object();
        this.A01 = 0;
        this.A00 = 0;
        this.A03 = null;
        this.A06 = r12;
        this.A07 = r13;
        this.A08 = r14;
        this.A0C = r16;
        this.A0D = r19;
        this.A04 = r17;
        this.A09 = r20;
        r15.add(new QU(this, 0.5d, -1.0d, 2.0d, true));
        r15.add(new QT(this, 1.0E-7d, -1.0d, 0.001d, false));
        if (r18 == null) goto L7;
        this.A05 = new C3831aF(r15, r18.getBundle(A0F(6, 16, 29)), r20);
        this.A01 = r18.getInt(A0F(57, 18, 2));
        this.A00 = r18.getInt(A0F(39, 18, 44));
    L5:
        this.A0A = new QL(new Handler(), this);
        return;
    L7:
        this.A05 = new C3831aF(r15, r20);
        goto L5
    }

    public static String A0F(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0E, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 48);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0N() {
        A0E = new byte[]{11, 13, 30, 19, 25, 24, -82, -79, -98, -62, -82, -71, -74, -63, -58, -102, -82, -69, -82, -76, -78, -65, -18, 1, -10, -6, -14, -20, -6, 0, -96, -77, -86, -85, -89, -100, -76, -96, -83, -56, -67, -49, -48, -98, -53, -47, -54, -64, -67, -50, -43, -80, -59, -55, -63, -87, -81, -98, -109, -91, -90, -126, -92, -95, -103, -92, -105, -91, -91, -122, -101, -97, -105, 127, -123, -21, -31, -33, -14, -35, -21, -15, -23, -33, -14, -16, -37, -23, -17, 20, 12, -33, -37, -45, -43, -56, -45, 26, 30, 13, 17, 6, 10, 2, 27, 34, -87, -98, -94, -102, 37, 27, 16, -16, -26, -25, 19, 9, 10, -2, 21, -64, -70, -78, 10, 4, 11, 5, 3, -8, -4, -12, -18, -4, 2, -64, -63, -87, -68, -67, -72, 0, 1, -21, -9, -8, -18, 5, 6, -4, -16, 7, -73, -87, -82, -92, -81, -73};
    }

    static {
        A0F = new String[]{"nkjKj1MvUJoP2SJPYcgbaBjYPy4EsWOF", "UEaFlSlVJfgDxU2HAGuUlGjRHCZL3UC5", "HKOtxcgqDUvcB7Zt0rEFxuoEqCvYEtNO", "rowCAjgGiKT2zEBSq3xmGSL0Kf3UrlyG", "EJAz0i2eNdRPLBpGYGjYpv17GQTuD6uU", "hVbT72qq2pp8XHiEw", "RwROuq5e2nKVw7hJaeybV0hHAIDx5UQQ", "neuOh54FNoDLqHEFUxNtW4G7fWRiy4GW"};
        A0N();
    }

    public QS(C3780Yn r11, J2 r12, QE r13, List<C2P> r14, String r15, boolean r16, Bundle r17, QK r18) {
        this(r11, r12, r13, r14, r15, r16, r17, null, r18);
    }

    public QS(C3780Yn r10, J2 r11, QE r12, List<C2P> r13, String r14, boolean r15, QK r16) {
        this(r10, r11, r12, r13, r14, r15, null, r16);
    }

    private final float A0E() {
        return AbstractC3444Ll.A00(this.A06) * this.A08.getVolume();
    }

    public static /* synthetic */ String A0G(QS r0) {
        return r0.A0C;
    }

    private Map<String, String> A0H(int r5) {
        HashMap<String, String> r3 = new HashMap();
        if (this.A08.getVideoStartReason() != QM.A02) goto L7;
        boolean r1 = true;
    L5:
        AbstractC3444Ll.A03(r3, r1, !this.A08.A95());
        A0T(r3);
        A0S(r3);
        A0V(r3, r5);
        A0U(r3);
        A0R(r3);
        return r3;
    L7:
        r1 = false;
        goto L5
    }

    private Map<String, String> A0I(QG r2) {
        return A0J(r2, this.A08.getCurrentPositionInMillis());
    }

    private Map<String, String> A0J(QG r6, int r7) {
        Map<String, String> r4 = A0H(r7);
        String r3 = String.valueOf(r6.A00);
        r4.put(A0F(0, 6, 122), r3);
        return r4;
    }

    public static /* synthetic */ Map A0K(QS r0, QG r1) {
        return r0.A0I(r1);
    }

    private void A0L() {
        A0Q(this.A0C, A0I(QG.A04));
    }

    private void A0M() {
        A0Q(this.A0C, A0I(QG.A0A));
    }

    private final void A0O(int r6, boolean r7, boolean r8) {
        if (r6 <= 0.0d) goto L6;
        int r0 = this.A01;
        if (r6 < r0) goto L21;
        if (r6 <= r0) goto L18;
        this.A05.A06((r6 - r0) / 1000.0f, A0E());
        this.A01 = r6;
        if (r8 == false) goto L11;
    L12:
        A0Q(this.A0C, A0J(QG.A09, r6));
        if (A0F[5].length() == 0) goto L17;
        String[] r2 = A0F;
        r2[1] = "IXDsMs8MiMzYVjpFmNZXbOdNx8hS7U1p";
        r2[6] = "KaqaEYbZ8TBX2kyM8fVmd1OK78kemUif";
        this.A00 = this.A01;
        this.A05.A05();
        return;
    L17:
        throw new RuntimeException();
    L11:
        if ((r6 - this.A00) >= 5000) goto L12;
    L18:
        if (r7 == false) goto L22;
        A0Q(this.A0C, A0J(QG.A09, r6));
        return;
    L22:
        return;
    L21:
        return;
    }

    public static /* synthetic */ void A0P(QS r0, String r1, Map r2) {
        r0.A0Q(r1, r2);
    }

    private void A0Q(String r2, Map<String, String> data) {
        this.A07.AAB(r2, data);
        QF r0 = this.A02;
        if (r0 == null) goto L6;
        r0.AC8();
        return;
    }

    private void A0R(HashMap<String, String> params) {
        Map<String, String> r0 = this.A0D;
        if (r0 == null) goto L6;
        params.putAll(r0);
        return;
    }

    private void A0S(Map<String, String> params) {
        C2R r7 = this.A05.A03();
        C2Q r4 = r7.A00();
        String r3 = String.valueOf(r4.A00());
        params.put(A0F(141, 3, 90), r3);
        String r5 = String.valueOf(r4.A05());
        params.put(A0F(144, 3, 81), r5);
        String r6 = String.valueOf(r4.A02());
        params.put(A0F(147, 5, 95), r6);
        String r8 = String.valueOf(r4.A01() * 1000.0d);
        params.put(A0F(127, 8, 95), r8);
        String r9 = String.valueOf(r4.A03() * 1000.0d);
        params.put(A0F(82, 7, 76), r9);
        String r10 = this.A03;
        if (r10 == null) goto L5;
        params.put(A0F(135, 6, 26), r10);
    L5:
        C2Q r11 = r7.A01();
        String r12 = String.valueOf(r11.A00());
        params.put(A0F(110, 3, 127), r12);
        String r13 = String.valueOf(r11.A05());
        params.put(A0F(113, 3, 74), r13);
        String r14 = String.valueOf(r11.A02());
        params.put(A0F(116, 5, 109), r14);
        String r15 = String.valueOf(r11.A01() * 1000.0d);
        params.put(A0F(22, 8, 93), r15);
        String r16 = String.valueOf(r11.A03() * 1000.0d);
        params.put(A0F(75, 7, 78), r16);
    }

    private void A0T(Map<String, String> r5) {
        String r3 = String.valueOf(this.A08.A92());
        r5.put(A0F(30, 9, 11), r3);
        String r4 = Long.toString(this.A08.getInitialBufferTime());
        r5.put(A0F(93, 4, 51), r4);
    }

    private void A0U(Map<String, String> params) {
        Rect r4 = new Rect();
        this.A08.getGlobalVisibleRect(r4);
        String r3 = String.valueOf(r4.top);
        params.put(A0F(97, 2, 122), r3);
        String r5 = String.valueOf(r4.left);
        params.put(A0F(91, 2, 63), r5);
        String r6 = String.valueOf(this.A08.getMeasuredHeight());
        params.put(A0F(89, 2, 116), r6);
        String r7 = String.valueOf(this.A08.getMeasuredWidth());
        params.put(A0F(LocationRequest.PRIORITY_LOW_POWER, 2, 123), r7);
        WindowManager r0 = (WindowManager) this.A06.getSystemService(A0F(152, 6, 16));
        DisplayMetrics r8 = new DisplayMetrics();
        r0.getDefaultDisplay().getMetrics(r8);
        String r9 = String.valueOf(r8.heightPixels);
        params.put(A0F(121, 3, 26), r9);
        String r10 = String.valueOf(r8.widthPixels);
        params.put(A0F(124, 3, 100), r10);
    }

    private void A0V(Map<String, String> r6, int r7) {
        r6.put(A0F(99, 5, 109), String.valueOf(this.A00 / 1000.0f));
        r6.put(A0F(106, 4, 5), String.valueOf(r7 / 1000.0f));
    }

    public final int A0W() {
        return this.A01;
    }

    public final Bundle A0X() {
        A0g(A0W(), A0W());
        Bundle r4 = new Bundle();
        r4.putInt(A0F(57, 18, 2), this.A01);
        r4.putInt(A0F(39, 18, 44), this.A00);
        Bundle r3 = this.A05.A02();
        r4.putBundle(A0F(6, 16, 29), r3);
        return r4;
    }

    public final void A0Y() {
        A0Q(this.A0C, A0I(QG.A07));
    }

    public final void A0Z() {
        A0Q(this.A0C, A0I(QG.A08));
    }

    public final void A0a() {
        if (A0E() >= 0.05d) goto L14;
        Object r1 = this.A0B;
        monitor-enter(r1);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.A04 == false) goto L9;
        A0L();     // Catch: Throwable -> L11
        this.A04 = false;     // Catch: Throwable -> L11
    L9:
        monitor-exit(r1);     // Catch: Throwable -> L11
        return;
    L14:
        Object r2 = this.A0B;
        monitor-enter(r2);
    L21:
        th = move-exception;
        throw th;
    L17:
        if (this.A04 == true) goto L19;
        A0M();     // Catch: Throwable -> L21
        this.A04 = true;     // Catch: Throwable -> L21
    L19:
        monitor-exit(r2);     // Catch: Throwable -> L21
    }

    public final void A0b() {
        this.A06.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this.A0A);
    }

    public final void A0c() {
        this.A06.getContentResolver().unregisterContentObserver(this.A0A);
    }

    public final void A0d(int r7) {
        this.A05.A04();
        A0Q(this.A0C, A0I(QG.A05));
        if (r7 >= 2000.0d) goto L7;
        boolean r0 = true;
    L5:
        A0O(r7, false, r0);
        return;
    L7:
        r0 = false;
        goto L5
    }

    public final void A0e(int r3) {
        A0O(r3, true, false);
        this.A00 = 0;
        this.A01 = 0;
        this.A05.A05();
        this.A05.A04();
    }

    public final void A0f(int r2) {
        A0O(r2, false, false);
    }

    public final void A0g(int r3, int r4) {
        A0O(r3, true, false);
        this.A00 = r4;
        this.A01 = r4;
        this.A05.A05();
        this.A05.A04();
    }

    public final void A0h(QF r1) {
        this.A02 = r1;
    }
}
