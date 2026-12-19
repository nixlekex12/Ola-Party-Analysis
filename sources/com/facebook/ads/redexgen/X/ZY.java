package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class ZY extends AbstractC30494r {
    public static byte[] A03;
    public static String[] A04;
    public C3263Eb A00;
    public Scroller A01;
    public final AbstractC30514t A02;

    public static String A06(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 53);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A09() {
        byte[] r3 = {-35, 10, -68, 5, 10, 15, 16, -3, 10, -1, 1, -68, 11, 2, -68, -21, 10, -30, 8, 5, 10, 3, -24, 5, 15, 16, 1, 10, 1, 14, -68, -3, 8, 14, 1, -3, 0, 21, -68, 15, 1, 16, -54};
        if (A04[2].length() != 32) goto L5;
        String[] r2 = A04;
        r2[3] = "Gfsvb5V6ZkZ1EjPhJmDEOg0wCX37AMGK";
        r2[5] = "BogmwpJuEiSgKohE6B9VLJKkNQC2pxlX";
        A03 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    public abstract int A0C(AbstractC30464o r1, int r2, int r3);

    public abstract View A0D(AbstractC30464o r1);

    @Deprecated
    public abstract C3805Zn A0E(AbstractC30464o r1);

    public abstract int[] A0H(AbstractC30464o r1, View r2);

    static {
        A04 = new String[]{"WP5CpU5dCfM1vj2iCgRczyLeS833jqA7", "f0t6mABNpir4NiI1IJBR", "VMSqLwjWc3fXvu7D9B7JwatTJSWiKmSt", "2kGOlvpEajHcc9JJ5BV7kSrV8Uhb9VDh", "BGGgbgkg4NpzKA2XjpG6Q8iHB2GG9zH0", "ziOTckvigWpUqNYWulExTvMWDfbzI1Sq", "WkLWBkQ13lLgYVln8HDaQ7gYbGPRUWfj", "hZJ2tRP2pGaevCKAXmW2Fr9GhnOGACBf"};
        A09();
    }

    public ZY() {
        this.A02 = new ZZ(this);
    }

    private final C3805Zn A05(AbstractC30464o r2) {
        return A0E(r2);
    }

    private void A07() {
        this.A00.A1g(this.A02);
        this.A00.setOnFlingListener(null);
    }

    private void A08() throws IllegalStateException {
        if (this.A00.getOnFlingListener() != null) goto L7;
        this.A00.A1f(this.A02);
        this.A00.setOnFlingListener(this);
        return;
    L7:
        throw new IllegalStateException(A06(0, 43, 103));
    }

    private boolean A0A(AbstractC30464o r8, int r9, int r10) {
        if ((r8 instanceof AnonymousClass50) == true) goto L5;
        return false;
    L5:
        C3805Zn r3 = A05(r8);
        if (r3 != null) goto L8;
        return false;
    L8:
        int r5 = A0C(r8, r9, r10);
        String[] r2 = A04;
        String r1 = r2[0];
        String r4 = r2[7];
        if (r1.charAt(25) == r4.charAt(25)) goto L16;
        String[] r6 = A04;
        r6[0] = "3QNQgzU1MIdfo8xP0zEWa1SfaSPVi8u7";
        r6[7] = "BhxrOivCOMjMD1hwED78TbVHZR3oyoMb";
        if (r5 != (-1)) goto L13;
        return false;
    L13:
        r3.A0A(r5);
        r8.A1L(r3);
        return true;
    L16:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30494r
    public final boolean A0B(int r5, int r6) {
        AbstractC30464o r3 = this.A00.getLayoutManager();
        if (r3 != null) goto L6;
        return false;
    L6:
        if (this.A00.getAdapter() != null) goto L8;
        return false;
    L8:
        int r1 = this.A00.getMinFlingVelocity();
        if (Math.abs(r6) > r1) goto L13;
        if (Math.abs(r5) > r1) goto L13;
        return false;
    L13:
        if (A0A(r3, r5, r6) == false) goto L17;
        return true;
    L17:
        return false;
    }

    public final void A0F() {
        C3263Eb r0 = this.A00;
        if (r0 != null) goto L5;
        return;
    L5:
        AbstractC30464o r1 = r0.getLayoutManager();
        if (r1 != null) goto L8;
        return;
    L8:
        View r2 = A0D(r1);
        if (r2 != null) goto L11;
        return;
    L11:
        int[] r4 = A0H(r1, r2);
        if (r4[0] == 0) goto L14;
    L15:
        this.A00.A1c(r4[0], r4[1]);
        return;
    L14:
        if (r4[1] != 0) goto L15;
    }

    public final void A0G(C3263Eb r4) throws IllegalStateException {
        C3263Eb r0 = this.A00;
        if (r0 != r4) goto L5;
        return;
    L5:
        if (r0 == null) goto L7;
        A07();
    L7:
        this.A00 = r4;
        if (r4 == null) goto L11;
        A08();
        this.A01 = new Scroller(this.A00.getContext(), new DecelerateInterpolator());
        A0F();
        return;
    }
}
