package com.facebook.ads.redexgen.X;

import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3P, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C3P extends C3263Eb implements View.OnTouchListener {
    public static byte[] A07;
    public static String[] A08;
    public int A00;
    public C3806Zo A01;
    public InterfaceC3549Pm A02;
    public boolean A03;
    public boolean A04;
    public int A05;
    public final int A06;

    public static String A09(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 62);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0A() {
        A07 = new byte[]{-53, -26, -39, -24, -54, -35, -37, -15, -37, -28, -35, -22, -50, -31, -35, -17, -104, -25, -26, -28, -15, -104, -21, -19, -24, -24, -25, -22, -20, -21, -104, -60, -31, -26, -35, -39, -22, -60, -39, -15, -25, -19, -20, -59, -39, -26, -39, -33, -35, -22};
    }

    static {
        A08 = new String[]{"y4Urxqcv9RCHCbRsxOihNkmZ9cqKDFdZ", "LGqXjwU2H5uaBf0UptGCT7ZDInUwl5IV", "fkBbKznr2zH2OwfKJXQ1DdYWN1N", "HFNULQ3MobNCNeOVkX9dtbi8574Dr14V", "KPqvTm6ScHx6bbBibk9kuRT9nwj9YcDc", "WIY3Unb14PjE3ayNyWd6XWPIVw0Az9uS", "ZZL8YXP6wYj9", "tbuIO4j0iRDkkCNXzrivmX4Au5offJfR"};
        A0A();
    }

    public C3P(C3780Yn r3) {
        super(r3);
        this.A05 = 0;
        this.A00 = 0;
        this.A03 = true;
        this.A04 = false;
        this.A06 = A05();
        setOnTouchListener(this);
    }

    public C3P(C3780Yn r3, AttributeSet r4) {
        super(r3, r4);
        this.A05 = 0;
        this.A00 = 0;
        this.A03 = true;
        this.A04 = false;
        this.A06 = A05();
        setOnTouchListener(this);
    }

    public C3P(C3780Yn r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.A05 = 0;
        this.A00 = 0;
        this.A03 = true;
        this.A04 = false;
        this.A06 = A05();
        setOnTouchListener(this);
    }

    private int A05() {
        return ((int) getContext().getResources().getDisplayMetrics().density) * 10;
    }

    private int A06(int r4) {
        int r2 = this.A00 - r4;
        int delta = this.A02.A7j(r2);
        int scrollX = this.A06;
        if (r2 <= scrollX) goto L7;
        return A08(this.A05, delta);
    L7:
        if (r2 >= (-scrollX)) goto L11;
        return A07(this.A05, delta);
    L11:
        return this.A05;
    }

    private int A07(int r2, int r3) {
        return Math.max(r2 - r3, 0);
    }

    private int A08(int r2, int r3) {
        return Math.min(r2 + r3, getItemCount() - 1);
    }

    public void A1y(int r2, boolean r3) {
        if (getAdapter() != null) goto L5;
        return;
    L5:
        this.A05 = r2;
        if (r3 == false) goto L9;
        A1W(r2);
        return;
    L9:
        A1V(r2);
    }

    public int getCurrentPosition() {
        return this.A05;
    }

    private int getItemCount() {
        if (getAdapter() != null) goto L7;
        return 0;
    L7:
        return getAdapter().A0E();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View r6, MotionEvent r7) {
        int r2 = (int) r7.getRawX();
        int action = r7.getActionMasked();
        if (action == 1) goto L11;
        if (action == 6) goto L11;
        if (action == 3) goto L11;
        if (action == 4) goto L11;
        if (action != 0) goto L17;
    L22:
        this.A00 = r2;
        String[] r3 = A08;
        String r1 = r3[5];
        String r4 = r3[4];
        int action2 = r1.charAt(14);
        int rawX = r4.charAt(14);
        if (action2 == rawX) goto L30;
        String[] r5 = A08;
        r5[5] = "MxKeEan5PHYt2nmJnSz3xsZ38eI3mGgL";
        r5[4] = "utg9fSYK4sdWKYxBX5KGIJ2pCeKuK2tx";
        if (this.A03 == false) goto L27;
        this.A03 = false;
    L27:
        this.A04 = true;
    L28:
        return false;
    L30:
        throw new RuntimeException();
    L17:
        if (action == 5) goto L22;
        if (this.A03 == false) goto L28;
        if (action != 2) goto L28;
    L11:
        if (this.A04 == false) goto L13;
        int rawX2 = A06(r2);
        A1y(rawX2, true);
    L13:
        this.A03 = true;
        this.A04 = false;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.C3263Eb
    public void setLayoutManager(AbstractC30464o r4) {
        if ((r4 instanceof C3806Zo) == false) goto L7;
        super.setLayoutManager(r4);
        this.A01 = (C3806Zo) r4;
        return;
    L7:
        throw new IllegalArgumentException(A09(0, 50, 58));
    }

    public void setSnapDelegate(InterfaceC3549Pm r1) {
        this.A02 = r1;
    }
}
