package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class V4 implements View.OnClickListener, View.OnLongClickListener, View.OnTouchListener, InterfaceC31047b {
    public static byte[] A02;
    public final C3780Yn A00;
    public final /* synthetic */ V2 A01;

    static {
        A02();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 59);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A02 = new byte[]{43, 14, 74, 9, 11, 4, 4, 5, 30, 74, 8, 15, 74, 9, 6, 3, 9, 1, 15, 14, 74, 8, 15, 12, 5, 24, 15, 74, 3, 30, 74, 3, 25, 74, 28, 3, 15, 29, 15, 14, 68, 66, 109, 104, 98, 106, 114, 33, 105, 96, 113, 113, 100, 111, 100, 101, 33, 117, 110, 110, 33, 103, 96, 114, 117, 47, 20, 16, 19, 39, 54, 59, 55, 60, 49, 55, 28, 55, 38, 37, 61, 32, 57, 56, 25, 86, 2, 25, 3, 21, 30, 86, 18, 23, 2, 23, 86, 4, 19, 21, 25, 4, 18, 19, 18, 90, 86, 6, 26, 19, 23, 5, 19, 86, 19, 24, 5, 3, 4, 19, 86, 2, 25, 3, 21, 30, 86, 19, 0, 19, 24, 2, 5, 86, 4, 19, 23, 21, 30, 86, 2, 30, 19, 86, 23, 18, 86, 32, 31, 19, 1, 86, 20, 15, 86, 4, 19, 2, 3, 4, 24, 31, 24, 17, 86, 16, 23, 26, 5, 19, 86, 31, 16, 86, 15, 25, 3, 86, 31, 24, 2, 19, 4, 21, 19, 6, 2, 86, 2, 30, 19, 86, 19, 0, 19, 24, 2, 88, 33, 39, 60, 94, 68, 89};
    }

    public V4(V2 r1, C3780Yn r2) {
        this.A01 = r1;
        this.A00 = r2;
    }

    public /* synthetic */ V4(V2 r1, C3780Yn r2, VD r3) {
        this(r1, r2);
    }

    private Map<String, String> A01() {
        Map<String, String> r4 = new C3493Ni().A03(V2.A0V(this.A01)).A02(V2.A0S(this.A01)).A05();
        if (V2.A0P(this.A01) == null) goto L6;
        String r3 = String.valueOf(V2.A0P(this.A01).A04());
        r4.put(A00(201, 3, 11), r3);
    L6:
        if (V2.A0r(this.A01) == false) goto L8;
        String r5 = String.valueOf(V2.A0r(this.A01));
        r4.put(A00(198, 3, 116), r5);
    L8:
        return r4;
    }

    private void A03(Map<String, String> extraData) {
        if (this.A01.A0a == null) goto L6;
        this.A01.A0a.A0M(extraData);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31047b
    public final C3780Yn A5t() {
        return this.A00;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r10) {
        if (KL.A02(this) == false) goto L30;
        return;
    L30:
        boolean r5 = V2.A0S(this.A01).A08();     // Catch: Throwable -> L27
        String r4 = A00(66, 17, LocationRequest.PRIORITY_NO_POWER);
        if (r5 == true) goto L10;
        Log.e(r4, A00(83, 115, 77));     // Catch: Throwable -> L27
    L10:
        int minimumElapsedTime = C3369Ih.A0G(V2.A0I(this.A01));     // Catch: Throwable -> L27
        if (minimumElapsedTime < 0) goto L20;
        if (V2.A0S(this.A01).A03() >= minimumElapsedTime) goto L20;
        if (V2.A0S(this.A01).A07() == true) goto L17;
        Log.e(r4, A00(0, 41, 81));     // Catch: Throwable -> L27
        return;
    L17:
        Log.e(r4, A00(41, 25, 58));     // Catch: Throwable -> L27
        return;
    L20:
        if (V2.A0S(this.A01).A09(V2.A0I(this.A01)) == true) goto L22;
        A03(A01());     // Catch: Throwable -> L27
        return;
    L22:
        if (this.A01.A0a == null) goto L32;
        this.A01.A0a.A0N(A01());     // Catch: Throwable -> L27
        return;
    L32:
        return;
    L27:
        th = move-exception;
        KL.A00(th, this);
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View r5) {
        if (V2.A08(this.A01) != null) goto L5;
    L6:
        return false;
    L5:
        if (V2.A0T(this.A01) == null) goto L6;
        V2.A0T(this.A01).setBounds(0, 0, V2.A08(this.A01).getWidth(), V2.A08(this.A01).getHeight());
        V2.A0T(this.A01).A0D(!V2.A0T(this.A01).A0E());
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View r4, MotionEvent r5) {
        V2.A0S(this.A01).A06(V2.A0I(this.A01), r5, V2.A08(this.A01), r4);
        if (V2.A07(this.A01) != null) goto L5;
    L8:
        return false;
    L5:
        if (V2.A07(this.A01).onTouch(r4, r5) == false) goto L8;
        return true;
    }
}
