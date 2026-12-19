package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.google.android.gms.location.LocationRequest;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Q0 extends FrameLayout {
    public static byte[] A0C;
    public static String[] A0D;
    public static final float A0E = 0.0f;
    public static final RelativeLayout.LayoutParams A0F = null;
    public int A00;
    public long A01;
    public Map<String, String> A02;
    public final AbstractC3883b5 A03;
    public final C29571c A04;
    public final C3780Yn A05;
    public final J2 A06;
    public final InterfaceC3486Nb A07;
    public final C3659Ts A08;
    public final InterfaceC3561Py A09;
    public final AtomicBoolean A0A;
    public final AtomicBoolean A0B;

    public static String A06(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A0C, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = r7[r8] ^ r6;
        if (A0D[5].length() != 25) goto L8;
        A0D[4] = "2xsSJQdmJTzWNKbVkLPVv70adF3crTtp";
        r7[r8] = (byte) (r3 ^ 37);
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A09() {
        A0C = new byte[]{11, 47, 29, 33, 44, 52, 44, 47, 33, 40, 12, 41, 52, 5, 22, 23, 13, 10, 3, 68, 1, 22, 22, 11, 22, 52, 8, 5, 29, 5, 6, 8, 1, 68, 0, 11, 39, 16, 5, 39, 8, 13, 7, 15, 68, 16, 22, 13, 3, 3, 1, 22, 1, 0, 68, 19, 13, 16, 12, 68, 20, 22, 1, 73, 1, 18, 1, 10, 16, 68, 7, 8, 13, 7, 15, 23, 68, 7, 11, 17, 10, 16, 68, 5, 10, 0, 68, 32, 1, 8, 5, 29, 106, 86, 91, 67, 91, 88, 86, 95, 123, 94, 73, 108, 83, 95, 77, 102, 97, 99, 109, 106, 36, 104, 107, 101, 96, 109, 106, 99, 36, 118, 97, 105, 107, 112, 97, 36, 116, 104, 101, 125, 101, 102, 104, 97, 61, 50, 55, 61, 53, 45, 112, 113, 120, 117, 109, 93, 65, 76, 84, 76, 79, 65, 72, 55, 43, 38, 62, 38, 37, 43, 34, 24, 53, 34, 42, 40, 51, 34, 21, 2, 10, 8, 19, 2, 56, 20, 2, 20, 20, 14, 8, 9, 56, 14, 3, 20, 15, 11, 5, 14, 107, 121, 126, 67, 106, 117, 121, 107};
    }

    static {
        A0D = new String[]{"2LrpfYyae0azpeRldXrTpIs5j5WolZYJ", "aTWFoH17M5HvBaS06GyoTMgY8LK09kB1", "ZT9jJV1ne", "vwbwskwEgIVHj6V8wHV", "a8UIfMhCahgZVDol7QIaAFMNjSR7v8Rm", "pauq9xVSe1TSbn6Nh8iDWIypG", "tig0s2h3zWgeN1kA13N6tuAlrnUP1dby", "gu60Pcp0oAdbO9RcUpkXMIBgrMh0CW0V"};
        A09();
        A0E = (int) (LD.A02 * 4.0f);
        A0F = new RelativeLayout.LayoutParams(-1, -1);
    }

    public Q0(C3780Yn r5, AbstractC3883b5 r6, C29571c r7, J2 r8, InterfaceC3561Py r9, Map<String, String> playableMetricsData) {
        super(r5);
        this.A0A = new AtomicBoolean(false);
        this.A0B = new AtomicBoolean(false);
        this.A01 = -1;
        this.A00 = 0;
        this.A07 = new C9O(this);
        this.A05 = r5;
        this.A03 = r6;
        this.A04 = r7;
        this.A06 = r8;
        this.A09 = r9;
        this.A02 = playableMetricsData;
        C3659Ts r2 = A04();
        this.A08 = r2;
        if (C3369Ih.A1W(r5) == false) goto L5;
        r5.A0A().AGv(r2, r6.A12(), false);
    L5:
        addView(r2, A0F);
    }

    public static /* synthetic */ int A00(Q0 r2) {
        int r1 = r2.A00;
        r2.A00 = r1 + 1;
        return r1;
    }

    public static /* synthetic */ long A01(Q0 r0, long r1) {
        r0.A01 = r1;
        return r1;
    }

    public static /* synthetic */ AbstractC3883b5 A02(Q0 r0) {
        return r0.A03;
    }

    public static /* synthetic */ J2 A03(Q0 r0) {
        return r0.A06;
    }

    private C3659Ts A04() {
        C3659Ts r3 = new C3659Ts(this.A05, new WeakReference(this.A07), 10, C3369Ih.A1f(this.A05));
        r3.setCornerRadius(A0E);
        r3.setLogMultipleImpressions(false);
        r3.setCheckAssetsByJavascriptBridge(false);
        r3.setWebViewTimeoutInMillis(this.A04.A08());
        r3.setRequestId(this.A03.A0S());
        r3.setOnTouchListener(new ViewOnTouchListenerC3562Pz(this, null));
        WebSettings r4 = r3.getSettings();
        r4.setLoadWithOverviewMode(true);
        r4.setUseWideViewPort(true);
        r4.setAllowFileAccess(true);
        if (Build.VERSION.SDK_INT < 16) goto L6;
        r4.setAllowFileAccessFromFileURLs(true);
    L6:
        if (Build.VERSION.SDK_INT <= 16) goto L8;
        r3.addJavascriptInterface(new Q1(this.A05, this, this.A06, this.A02, this.A03.A12()), A06(0, 12, LocationRequest.PRIORITY_LOW_POWER));
    L8:
        return r3;
    }

    public static /* synthetic */ InterfaceC3561Py A05(Q0 r0) {
        return r0.A09;
    }

    public static /* synthetic */ AtomicBoolean A07(Q0 r0) {
        return r0.A0B;
    }

    public static /* synthetic */ AtomicBoolean A08(Q0 r0) {
        return r0.A0A;
    }

    public final void A0A() {
        long r3 = System.currentTimeMillis() - this.A01;
        C8B r7 = new C8B(A06(25, 67, 65));
        JSONObject r6 = new JSONObject();
        r6.put(A06(136, 6, 123), this.A00);     // Catch: JSONException -> L4
        r6.put(A06(142, 5, 49), r3);     // Catch: JSONException -> L4
        r6.put(A06(187, 5, 69), this.A03.A12());     // Catch: JSONException -> L4
    L6:
        r7.A07(r6);
        r7.A05(1);
        C3780Yn r5 = this.A05;
        if (A0D[2].length() == 31) goto L25;
        String[] r2 = A0D;
        r2[0] = "lhJ8s2Q4sCds7IROMAxOWHrUi0xft2U2";
        r2[7] = "JiEJ4GJfM63VUjRSw5kXmgHmRai0omG0";
        AnonymousClass89 r8 = r5.A07();
        int r9 = C8A.A2D;
        String r10 = A06(147, 8, 8);
        r8.A9b(r10, r9, r7);
        this.A00 = 0;
        if (C3369Ih.A1S(this.A05) == false) goto L23;
        C3780Yn r11 = this.A05;
        if (A0D[6].charAt(9) != 'W') goto L13;
        A0D[3] = "";
        if (r3 <= C3369Ih.A0H(r11)) goto L14;
    L22:
        r7.A05(0);
        this.A05.A07().A9a(r10, C8A.A2E, r7);
        return;
    L14:
        InterfaceC3561Py r4 = this.A09;
        String[] r12 = A0D;
        if (r12[0].charAt(14) == r12[7].charAt(14)) goto L18;
        r4.ABD();
        return;
    L18:
        String[] r13 = A0D;
        r13[0] = "1qrV4xG42mjJ5wR1PYF4mguO0xYm8sMw";
        r13[7] = "To2gWJFbGkwQ4PRGYAw3BZd3UXo54AHv";
        r4.ABD();
        return;
    L13:
        if (r3 > C3369Ih.A0H(r11)) goto L22;
    L23:
        this.A09.ABD();
        return;
    L25:
        throw new RuntimeException();
    L4:
        e = move-exception;
        Log.e(A06(92, 15, 31), A06(12, 13, 65), e);
        goto L6
    }

    public final void A0B() {
        if (this.A04.A0J() == false) goto L28;
        C8B r4 = new C8B(A06(107, 29, 33));
        JSONObject r6 = new JSONObject();
        r6.put(A06(170, 17, 66), this.A04.A0F());     // Catch: JSONException -> L6
        r6.put(A06(187, 5, 69), this.A03.A12());     // Catch: JSONException -> L6
    L8:
        r4.A07(r6);
        r4.A05(1);
        AnonymousClass89 r5 = this.A05.A07();
        if (A0D[4].charAt(0) == 'P') goto L17;
        A0D[1] = "TEDpWyR4sKSlO4xRZxixfnQAFgDgpHMF";
        int r3 = C8A.A2G;
        String r1 = A06(155, 15, 98);
        r5.A9b(r1, r3, r4);
        if (C3369Ih.A0m(this.A05) == false) goto L28;
        if (AbstractC3436Ld.A00(this.A05) != EnumC3435Lc.A07) goto L28;
        this.A05.A07().A9b(r1, C8A.A2F, r4);
        this.A07.ABW(0, null);
        return;
    L17:
        throw new RuntimeException();
    L6:
        e = move-exception;
        Log.e(A06(92, 15, 31), A06(12, 13, 65), e);
    L28:
        C3659Ts r2 = this.A08;     // Catch: Exception -> L23
        if (TextUtils.isEmpty(this.A04.A0B()) == true) goto L22;
        String r0 = this.A04.A0B();     // Catch: Exception -> L23
    L21:
        r2.loadUrl(r0);     // Catch: Exception -> L23
        return;
    L22:
        r0 = this.A04.A0E();     // Catch: Exception -> L23
    L23:
        e = move-exception;
        AnonymousClass89 r7 = this.A05.A07();
        int r8 = C8A.A2d;
        C8B r9 = new C8B(e);
        r7.A9a(A06(192, 8, 57), r8, r9);
    }

    public final void A0C() {
        if (C3369Ih.A1W(this.A05) == false) goto L7;
        C3780Yn r3 = this.A05;
        if (A0D[2].length() == 31) goto L14;
        A0D[1] = "2a9geg5CZy9bcTekyOeVTlcxLNQduX9G";
        r3.A0A().AGk(this.A08);
        goto L7
    L14:
        throw new RuntimeException();
    L7:
        this.A08.removeJavascriptInterface(A06(0, 12, LocationRequest.PRIORITY_LOW_POWER));
        if (A0D[3].length() == 23) goto L11;
        A0D[6] = "33aduEcFLWt6pdjLdZ5sJJvVvr5WDkst";
        this.A08.destroy();
        return;
    L11:
        this.A08.destroy();
    }

    public C3439Lg getTouchDataRecorder() {
        return this.A08.getTouchDataRecorder();
    }

    public RE getViewabilityChecker() {
        return this.A08.getViewabilityChecker();
    }
}
