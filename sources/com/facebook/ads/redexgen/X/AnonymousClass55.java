package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import com.facebook.ads.AdError;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.55, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class AnonymousClass55 implements Runnable {
    public static byte[] A07;
    public static String[] A08;
    public Interpolator A00;
    public OverScroller A01;
    public int A02;
    public int A03;
    public boolean A04;
    public boolean A05;
    public final /* synthetic */ C3263Eb A06;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 32);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A07 = new byte[]{-46, -42, -96, -45, -29, -14, -17, -20, -20};
    }

    static {
        A08 = new String[]{"c4xSVVt4fNiIZ9aJ0ftrOCVpKy2EJW", "bj77oS7wYHzhrY124YppwtIfPTuDoAHL", "mRmZUQV2DMpprRsDQaH8Mtbq5JuQtR14", "UXM5", "qfxFRQLCBxpF20va4RNO9ygLlTXV5cTV", "Bw29gSSAA0erG37CQVEqOkFPeCj6ZZr8", "KVIri1u0fbW7r5jnncTGzAnirlJcKx", "TA0EOfT3Z02jNldii3VIEnkki3"};
        A03();
    }

    public AnonymousClass55(C3263Eb r4) {
        this.A06 = r4;
        this.A00 = C3263Eb.A1A;
        this.A04 = false;
        this.A05 = false;
        this.A01 = new OverScroller(r4.getContext(), C3263Eb.A1A);
    }

    private float A00(float r4) {
        return (float) Math.sin((r4 - 0.5f) * 0.47123894f);
    }

    private int A01(int r11, int r12, int r13, int r14) {
        int containerSize = Math.abs(r11);
        int delta = Math.abs(r12);
        if (containerSize <= delta) goto L17;
        int duration = 1;
    L5:
        int halfContainerSize = (int) Math.sqrt((r13 * r13) + (r14 * r14));
        int absDx = (int) Math.sqrt((r11 * r11) + (r12 * r12));
        C3263Eb r0 = this.A06;
        if (duration == 0) goto L16;
        int r8 = r0.getWidth();
    L8:
        int velocity = r8 / 2;
        float r2 = velocity + (velocity * A00(Math.min(1.0f, (absDx * 1.0f) / r8)));
        if (halfContainerSize <= 0) goto L13;
        int absDx2 = Math.round(Math.abs(r2 / halfContainerSize) * 1000.0f) * 4;
    L12:
        return Math.min(absDx2, AdError.SERVER_ERROR_CODE);
    L13:
        if (duration == 0) goto L15;
    L14:
        absDx2 = (int) (((containerSize / r8) + 1.0f) * 300.0f);
        goto L12
    L15:
        containerSize = delta;
        goto L14
    L16:
        r8 = r0.getHeight();
        goto L8
    L17:
        duration = 0;
        goto L5
    }

    private final void A04() {
        this.A05 = false;
        this.A04 = true;
    }

    private final void A05() {
        this.A04 = false;
        if (this.A05 == false) goto L6;
        A07();
        return;
    }

    private final void A06(int r2, int r3, int r4, int r5) {
        A0B(r2, r3, A01(r2, r3, r4, r5));
    }

    public final void A07() {
        if (this.A04 == false) goto L6;
        this.A05 = true;
        return;
    L6:
        this.A06.removeCallbacks(this);
        if (A08[4].charAt(10) == 'o') goto L10;
        A08[2] = "DBTzn4opHB64KJUt1kyQdTPFEm6jko5S";
        C3T.A0D(this.A06, this);
        return;
    L10:
        throw new RuntimeException();
    }

    public final void A08() {
        this.A06.removeCallbacks(this);
        this.A01.abortAnimation();
    }

    public final void A09(int r10, int r11) {
        this.A06.setScrollState(2);
        this.A03 = 0;
        this.A02 = 0;
        this.A01.fling(0, 0, r10, r11, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        A07();
    }

    public final void A0A(int r2, int r3) {
        A06(r2, r3, 0, 0);
    }

    public final void A0B(int r2, int r3, int r4) {
        A0C(r2, r3, r4, C3263Eb.A1A);
    }

    public final void A0C(int r7, int r8, int r9, Interpolator r10) {
        if (this.A00 == r10) goto L5;
        this.A00 = r10;
        this.A01 = new OverScroller(this.A06.getContext(), r10);
    L5:
        this.A06.setScrollState(2);
        this.A03 = 0;
        this.A02 = 0;
        this.A01.startScroll(0, 0, r7, r8, r9);
        if (Build.VERSION.SDK_INT >= 23) goto L12;
        OverScroller r3 = this.A01;
        if (A08[7].length() != 26) goto L10;
        A08[2] = "UeYo97OquvC2FnZv3LivDSVIricXCoYT";
        r3.computeScrollOffset();
        goto L12
    L10:
        throw new RuntimeException();
    L12:
        A07();
    }

    public final void A0D(int r2, int r3, Interpolator r4) {
        int r0 = A01(r2, r3, 0, 0);
        if (r4 != null) goto L5;
        r4 = C3263Eb.A1A;
    L5:
        A0C(r2, r3, r0, r4);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.A06.A06 != null) goto L8;
        A08();
        if (A08[2].charAt(8) == 'G') goto L135;
        A08[3] = "wyRlewweBEsEMs9L1doa5ZD019uED4";
        return;
    L135:
        throw new RuntimeException();
    L8:
        A04();
        this.A06.A1I();
        OverScroller r0 = this.A01;
        AnonymousClass51 r8 = this.A06.A06.A02;
        if (r0.computeScrollOffset() == false) goto L100;
        int[] r15 = C3263Eb.A1A(this.A06);
        int overscrollX = r0.getCurrX();
        int velY = r0.getCurrY();
        int vresult = overscrollX - this.A02;
        int velX = velY - this.A03;
        int r3 = 0;
        int dy = 0;
        this.A02 = overscrollX;
        this.A03 = velY;
        int r1 = 0;
        int r2 = 0;
        if (this.A06.A1u(vresult, velX, r15, null, 1) == false) goto L14;
        vresult = vresult - r15[0];
        velX = velX - r15[1];
    L14:
        if (this.A06.A04 == null) goto L35;
        this.A06.A1J();
        this.A06.A1K();
        AbstractC29972q.A01(A02(0, 9, 96));
        C3263Eb r12 = this.A06;
        r12.A1h(r12.A0s);
        if (vresult == 0) goto L18;
        r3 = this.A06.A06.A1d(vresult, this.A06.A0r, this.A06.A0s);
        r1 = vresult - r3;
    L18:
        if (velX == 0) goto L20;
        dy = this.A06.A06.A1e(velX, this.A06.A0r, this.A06.A0s);
        r2 = velX - dy;
    L20:
        AbstractC29972q.A00();
        if (A08[4].charAt(10) == 111) goto L131;
        A08[7] = "AEnMZuqp98GVRFTkSbmwbA51QL";
        this.A06.A1O();
        this.A06.A1L();
        this.A06.A1n(false);
        if (r8 == null) goto L32;
    L25:
        if (r8.A0E() == true) goto L32;
        if (r8.A0F() == false) goto L32;
        int x = this.A06.A0s.A03();
        if (x != 0) goto L128;
        r8.A09();
        goto L32
    L128:
        if (r8.A07() < x) goto L130;
        r8.A0A(x - 1);
        AnonymousClass51.A05(r8, vresult - r1, velX - r2);
        goto L32
    L130:
        AnonymousClass51.A05(r8, vresult - r1, velX - r2);
    L32:
        if (A08[4].charAt(10) == 111) goto L139;
        A08[3] = "TGS8taa2nLIFayhr7f7v";
        goto L35
    L139:
        throw new RuntimeException();
    L131:
        this.A06.A1O();
        this.A06.A1L();
        this.A06.A1n(false);
        if (r8 == null) goto L32;
    L35:
        if (this.A06.A0v.isEmpty() == true) goto L38;
        this.A06.invalidate();
    L38:
        if (this.A06.getOverScrollMode() == 2) goto L40;
        this.A06.A1Z(vresult, velX);
    L40:
        int dx = r3;
        int hresult = r1;
        if (this.A06.A1t(dx, dy, hresult, r2, null, 1) == true) goto L66;
        if (r1 != 0) goto L44;
        if (r2 == 0) goto L66;
    L44:
        int dy2 = (int) r0.getCurrVelocity();
        int dx2 = 0;
        if (r1 == overscrollX) goto L49;
        if (r1 >= 0) goto L124;
        dx2 = -dy2;
        goto L49
    L124:
        if (r1 <= 0) goto L126;
        dx2 = dy2;
        goto L49
    L126:
        dx2 = 0;
    L49:
        if (r2 == velY) goto L123;
        if (r2 >= 0) goto L120;
        dy2 = -dy2;
    L52:
        int y = this.A06.getOverScrollMode();
        String[] r16 = A08;
        String r10 = r16[5];
        String r17 = r16[1];
        int r18 = r10.charAt(12);
        int hresult2 = r17.charAt(12);
        if (r18 == hresult2) goto L118;
        A08[7] = "VAPByUbSVbCRl876Iw5SK7wrPn";
        if (y == 2) goto L57;
    L56:
        this.A06.A1Y(dx2, dy2);
    L57:
        if (dx2 != 0) goto L61;
        if (r1 == overscrollX) goto L61;
        if (r0.getFinalX() != 0) goto L66;
    L61:
        if (dy2 != 0) goto L65;
        if (r2 == velY) goto L65;
        if (r0.getFinalY() != 0) goto L66;
    L65:
        r0.abortAnimation();
        goto L66
    L118:
        if (y == 2) goto L57;
    L120:
        if (r2 > 0) goto L52;
        dy2 = 0;
        goto L52
    L123:
        dy2 = 0;
    L66:
        if (r3 != 0) goto L68;
        if (dy != 0) goto L68;
    L72:
        if (C3263Eb.A19(this.A06) == true) goto L74;
        this.A06.invalidate();
    L74:
        if (velX != 0) goto L76;
    L116:
        boolean r4 = false;
    L79:
        if (vresult != 0) goto L81;
    L115:
        boolean r5 = false;
    L84:
        if (vresult != 0) goto L86;
        if (velX != 0) goto L86;
    L88:
        int velY2 = 1;
    L89:
        boolean fullyConsumedVertical = r0.isFinished();
        if (A08[4].charAt(10) == 'o') goto L137;
        A08[2] = "98aPJs2vUpcbHQSYyxrV3zG03CSHn11I";
        if (fullyConsumedVertical == true) goto L96;
        if (velY2 == 0) goto L95;
    L111:
        A07();
        if (this.A06.A03 == null) goto L100;
        this.A06.A03.A0B(this.A06, vresult, velX);
        goto L100
    L95:
        if (this.A06.A1r(1) == true) goto L111;
    L96:
        this.A06.setScrollState(0);
        if (C3263Eb.A10() == false) goto L99;
        this.A06.A02.A02();
    L99:
        this.A06.A1X(1);
        goto L100
    L137:
        throw new RuntimeException();
    L86:
        if (r5 == true) goto L88;
        if (r4 == true) goto L88;
        velY2 = 0;
        goto L89
    L81:
        if (this.A06.A06.A20() == false) goto L115;
        if (r3 != vresult) goto L115;
        r5 = true;
        goto L84
    L76:
        if (this.A06.A06.A21() == false) goto L116;
        if (dy != velX) goto L116;
        r4 = true;
    L68:
        C3263Eb r7 = this.A06;
        String[] r6 = A08;
        if (r6[6].length() == r6[0].length()) goto L117;
        r7.A1b(r3, dy);
        goto L72
    L117:
        String[] r9 = A08;
        r9[6] = "bSHjdsVkhDQdmG1cm4T37Ejfm8kVFC";
        r9[0] = "uWlM2d1CCrIfar3HOPPYeFU5881RH0";
        r7.A1b(r3, dy);
    L100:
        if (r8 == null) goto L109;
        boolean r11 = r8.A0E();
        String[] r13 = A08;
        if (r13[5].charAt(12) == r13[1].charAt(12)) goto L135;
        String[] r14 = A08;
        r14[6] = "1QtdEsEbLTCaQSWKyl1hJXPObs6yvI";
        r14[0] = "gIBnLdKBfiMzk6Ug2irxti7V3sW67K";
        if (r11 == false) goto L107;
        AnonymousClass51.A05(r8, 0, 0);
    L107:
        if (this.A05 == true) goto L109;
        r8.A09();
    L109:
        A05();
    }
}
