package com.facebook.ads.redexgen.X;

import android.animation.AnimatorListenerAdapter;
import android.os.Handler;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class L7 implements QN {
    public static String[] A0B;
    public View A00;
    public SA A01;
    public QZ A02;
    public boolean A03;
    public final Handler A04;
    public final AbstractC3557Pu A05;
    public final AbstractC3524On A06;
    public final O7 A07;
    public final MX A08;
    public final boolean A09;
    public final boolean A0A;

    static {
        A0B = new String[]{"82Zz8oCZg8zkkbzw8opl2Yz4CtrF2SDp", "9Qv", "sj5N5SmrmBRQmWue5o8rJw6ys3alFtJa", "lBA7odrZYL425", "CSSBUKaIJSWMhqfJuWGnuyX4cipoTk5I", "IDQP5gLMbSSnC18VVbdsGZXvkzghwpNg", "Yf1MSxzKxHs57zUlY7hI2xykX4pHUq1P", "T3bn0lMwtbok5v0PvXD6574OGDOrX6LS"};
    }

    public L7(View r2, QZ r3, boolean r4) {
        this(r2, r3, r4, false);
    }

    public L7(View r2, QZ r3, boolean r4, boolean r5) {
        this.A06 = new C7Z(this);
        this.A07 = new C7W(this);
        this.A05 = new C7U(this);
        this.A08 = new C7T(this);
        this.A03 = true;
        this.A04 = new Handler();
        this.A09 = r4;
        this.A0A = r5;
        A08(r2, r3);
    }

    public static /* synthetic */ Handler A00(L7 r0) {
        return r0.A04;
    }

    public static /* synthetic */ View A01(L7 r0) {
        return r0.A00;
    }

    public static /* synthetic */ SA A02(L7 r0) {
        return r0.A01;
    }

    public static /* synthetic */ QZ A03(L7 r0) {
        return r0.A02;
    }

    public static /* synthetic */ QZ A04(L7 r0, QZ r1) {
        r0.A02 = r1;
        return r1;
    }

    private void A05() {
        this.A00.animate().alpha(0.0f).setDuration(500).setListener(new QY(this));
    }

    private void A06(int r3, int r4) {
        this.A04.removeCallbacksAndMessages(null);
        this.A00.clearAnimation();
        this.A00.setAlpha(r3);
        this.A00.setVisibility(r4);
    }

    private void A07(AnimatorListenerAdapter r4) {
        this.A00.setVisibility(0);
        this.A00.animate().alpha(1.0f).setDuration(500).setListener(r4);
    }

    private final void A08(View r4, QZ r5) {
        this.A02 = r5;
        this.A00 = r4;
        r4.clearAnimation();
        if (r5 != QZ.A04) goto L8;
        this.A00.setAlpha(0.0f);
        String[] r2 = A0B;
        String r1 = r2[5];
        String r3 = r2[0];
        if (r1.charAt(26) == r3.charAt(26)) goto L10;
        String[] r6 = A0B;
        r6[5] = "3OWa54Sl5zOXBo6RskK22JrE4LW5JWKj";
        r6[0] = "lt7hksMEFpJVhV2333OBcIopOVPW9bfy";
        this.A00.setVisibility(8);
        return;
    L10:
        throw new RuntimeException();
    L8:
        this.A00.setAlpha(1.0f);
        this.A00.setVisibility(0);
    }

    public static /* synthetic */ void A09(L7 r0) {
        r0.A05();
    }

    public static /* synthetic */ void A0A(L7 r0, int r1, int r2) {
        r0.A06(r1, r2);
    }

    public static /* synthetic */ void A0B(L7 r0, AnimatorListenerAdapter r1) {
        r0.A07(r1);
    }

    public static /* synthetic */ boolean A0C(L7 r0) {
        return r0.A03;
    }

    public static /* synthetic */ boolean A0D(L7 r0) {
        return r0.A09;
    }

    public static /* synthetic */ boolean A0E(L7 r0) {
        return r0.A0A;
    }

    @Override // com.facebook.ads.redexgen.X.QN
    public final void A9R(SA r5) {
        this.A01 = r5;
        r5.getEventBus().A03(new AbstractC31428s[]{this.A06, this.A07, this.A08, this.A05});
    }

    @Override // com.facebook.ads.redexgen.X.QN
    public final void AGl(SA r6) {
        A06(1, 0);
        r6.getEventBus().A04(new AbstractC31428s[]{this.A05, this.A08, this.A07, this.A06});
        this.A01 = null;
    }
}
