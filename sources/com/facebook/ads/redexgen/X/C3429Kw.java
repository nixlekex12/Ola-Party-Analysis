package com.facebook.ads.redexgen.X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.ImageView;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3429Kw extends ImageView implements QN {
    public static byte[] A05;
    public static String[] A06;
    public static final int A07 = 0;
    public SA A00;
    public final Paint A01;
    public final C3780Yn A02;
    public final JA A03;
    public final MV A04;

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 19);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A06() {
        A05 = new byte[]{101, 93, 92, 77, 8, 105, 76};
    }

    static {
        A06 = new String[]{"CZ6R6baQKTb1E5sAmpDqVkfMXF7zVnG4", "nQZGX73N3q5NRRZlZyP90gUTrDeeLYBu", "LfCM6PYFJNbwOvLH4thVDQon3h1Zk2zk", "bpUakkTElIOqaP65ISNG9oh", "gJtMODfbj2e7z8MJG7ZRKfD", "8rYwk9o7IGDDsMQbyUTj4ra1LUt9E6qX", "3WiLQHXTUUJ8WctEatoRQ", "Xo7nIXQ5hsw2R0tzDjIU8fyfjH4jtFIR"};
        A06();
        A07 = (int) (LD.A02 * 4.0f);
    }

    public C3429Kw(C3780Yn r4, JA r5) {
        super(r4);
        this.A04 = new C7S(this);
        this.A03 = r5;
        this.A02 = r4;
        Paint r1 = new Paint();
        this.A01 = r1;
        r1.setColor(-1728053248);
        setColorFilter(-1);
        int r0 = A07;
        setPadding(r0, r0, r0, r0);
        setContentDescription(A03(0, 7, 59));
        A05();
        setOnClickListener(new ViewOnClickListenerC3564Qb(this));
    }

    public static /* synthetic */ C3780Yn A00(C3429Kw r0) {
        return r0.A02;
    }

    public static /* synthetic */ JA A01(C3429Kw r0) {
        return r0.A03;
    }

    public static /* synthetic */ SA A02(C3429Kw r0) {
        return r0.A00;
    }

    private void A04() {
        setImageBitmap(AbstractC3456Lx.A01(EnumC3455Lw.A0X));
    }

    private void A05() {
        setImageBitmap(AbstractC3456Lx.A01(EnumC3455Lw.A0Y));
    }

    private boolean A07() {
        SA r0 = this.A00;
        if (r0 == null) goto L10;
        float r4 = r0.getVolume();
        String[] r2 = A06;
        String r1 = r2[5];
        String r3 = r2[1];
        if (r1.charAt(12) == r3.charAt(12)) goto L12;
        String[] r5 = A06;
        r5[3] = "7LwdJMyLjSlNEKSwxkcw7Q3";
        r5[6] = "d5nTRpYYugpReKnwSxkEX";
        if (r4 != 0.0f) goto L10;
        return true;
    L12:
        throw new RuntimeException();
    L10:
        return false;
    }

    public static /* synthetic */ boolean A08(C3429Kw r0) {
        return r0.A07();
    }

    public final void A09() {
        if (this.A00 != null) goto L6;
        return;
    L6:
        if (A07() == false) goto L9;
        A04();
        return;
    L9:
        A05();
    }

    @Override // com.facebook.ads.redexgen.X.QN
    public final void A9R(SA r3) {
        this.A00 = r3;
        if (r3 == null) goto L6;
        r3.getEventBus().A05(this.A04);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.QN
    public final void AGl(SA r3) {
        SA r0 = this.A00;
        if (r0 == null) goto L5;
        r0.getEventBus().A06(this.A04);
    L5:
        this.A00 = null;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas r5) {
        int y = getWidth() / 2;
        int x = getHeight() / 2;
        r5.drawCircle(y, x, Math.min(y, x), this.A01);
        super.onDraw(r5);
    }
}
