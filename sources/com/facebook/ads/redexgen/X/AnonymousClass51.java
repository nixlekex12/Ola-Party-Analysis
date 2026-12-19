package com.facebook.ads.redexgen.X;

import android.graphics.PointF;
import android.util.Log;
import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.51, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AnonymousClass51 {
    public static byte[] A07;
    public static String[] A08;
    public int A00;
    public View A01;
    public AbstractC30464o A02;
    public C3263Eb A03;
    public boolean A04;
    public boolean A05;
    public final C30564z A06;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 28);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        byte[] r3 = {78, 105, 113, 102, 107, 110, 99, 39, 115, 102, 117, 96, 98, 115, 39, 119, 104, 116, 110, 115, 110, 104, 105, 22, 39, 53, 53, 35, 34, 102, 41, 48, 35, 52, 102, 50, 39, 52, 33, 35, 50, 102, 54, 41, 53, 47, 50, 47, 41, 40, 102, 49, 46, 47, 42, 35, 102, 53, 43, 41, 41, 50, 46, 102, 53, 37, 52, 41, 42, 42, 47, 40, 33, 104, 78, 121, 127, 101, 127, 112, 121, 110, 74, 117, 121, 107};
        String[] r2 = A08;
        String r1 = r2[4];
        String r0 = r2[1];
        if (r1.length() != r0.length()) goto L5;
        A08[7] = "8BqCBekg5p6xdwXQXpIxknueaPhzjw";
        A07 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    public abstract void A0G();

    public abstract void A0H(int r1, int r2, AnonymousClass53 r3, C30564z r4);

    public abstract void A0I(View r1, AnonymousClass53 r2, C30564z r3);

    static {
        A08 = new String[]{"ffTcX10Z9", "veDPHJ", "R", "iWatF5LLo", "0slLts", "p92m", "9", "eFvKPH9TFpfstHyCObyNN72zUjBGeH"};
        A03();
    }

    public AnonymousClass51() {
        this.A00 = -1;
        this.A06 = new C30564z(0, 0);
    }

    private final int A00(View r2) {
        return this.A03.A1B(r2);
    }

    private final View A01(int r2) {
        return this.A03.A06.A1m(r2);
    }

    private void A04(int r7, int r8) {
        C3263Eb r3 = this.A03;
        if (this.A05 == true) goto L5;
    L7:
        A09();
    L8:
        this.A04 = false;
        View r0 = this.A01;
        if (r0 == null) goto L20;
        int r5 = A00(r0);
        int r4 = this.A00;
        String[] r2 = A08;
        String r1 = r2[4];
        String r6 = r2[1];
        if (r1.length() != r6.length()) goto L13;
        String[] r9 = A08;
        r9[3] = "1zDtC4ICw";
        r9[0] = "WYaFIbeKL";
        if (r5 != r4) goto L29;
        A0I(this.A01, r3.A0s, this.A06);
        C30564z r10 = this.A06;
        if (A08[5].length() == 9) goto L28;
        String[] r11 = A08;
        r11[6] = "M";
        r11[2] = "Q";
        r10.A05(r3);
        A09();
        goto L20
    L28:
        A08[5] = "sldJFA0K947j";
        r10.A05(r3);
        A09();
        goto L20
    L29:
        Log.e(A02(74, 12, 0), A02(23, 51, 90));
        this.A01 = null;
        goto L20
    L13:
        throw new RuntimeException();
    L20:
        if (this.A05 == false) goto L30;
        A0H(r7, r8, r3.A0s, this.A06);
        boolean hadJumpTarget = this.A06.A06();
        this.A06.A05(r3);
        if (hadJumpTarget == true) goto L24;
        return;
    L24:
        if (this.A05 == false) goto L27;
        this.A04 = true;
        r3.A08.A07();
        return;
    L27:
        A09();
        return;
    L30:
        return;
    L5:
        if (this.A00 == (-1)) goto L7;
        if (r3 != null) goto L8;
        goto L7
    }

    public static /* synthetic */ void A05(AnonymousClass51 r0, int r1, int r2) {
        r0.A04(r1, r2);
    }

    public final int A06() {
        return this.A03.A06.A0W();
    }

    public final int A07() {
        return this.A00;
    }

    public final AbstractC30464o A08() {
        return this.A02;
    }

    public final void A09() {
        if (this.A05 == true) goto L5;
        return;
    L5:
        A0G();
        AnonymousClass53.A00(this.A03.A0s, -1);
        this.A01 = null;
        this.A00 = -1;
        this.A04 = false;
        this.A05 = false;
        AbstractC30464o.A0I(this.A02, this);
        this.A02 = null;
        this.A03 = null;
    }

    public final void A0A(int r1) {
        this.A00 = r1;
    }

    public final void A0B(PointF r5) {
        float r1 = (float) Math.sqrt((r5.x * r5.x) + (r5.y * r5.y));
        float magnitude = r5.x;
        r5.x = magnitude / r1;
        float magnitude2 = r5.y;
        r5.y = magnitude2 / r1;
    }

    public final void A0C(View r3) {
        if (A00(r3) != A07()) goto L6;
        this.A01 = r3;
        return;
    }

    public final void A0D(C3263Eb r4, AbstractC30464o r5) {
        this.A03 = r4;
        this.A02 = r5;
        if (this.A00 == (-1)) goto L7;
        AnonymousClass53.A00(r4.A0s, this.A00);
        this.A05 = true;
        this.A04 = true;
        this.A01 = A01(A07());
        this.A03.A08.A07();
        return;
    L7:
        throw new IllegalArgumentException(A02(0, 23, 27));
    }

    public final boolean A0E() {
        return this.A04;
    }

    public final boolean A0F() {
        return this.A05;
    }
}
