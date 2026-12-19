package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.view.Surface;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3585Qw {
    public static byte[] A02;
    public static String[] A03;
    public final EH A00;
    public final W1 A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 10);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A02 = new byte[]{-114, -104, -116, -114, -49, -51, -31, -33, -47, -114, -116, -90, -116, -114, -96, -86, -98, -96, -16, -29, -20, -30, -29, -16, -29, -16, -57, -20, -30, -29, -10, -96, -98, -72, -98, -96, -114, -23, 111, 114, -127, -68, 99, -75, -70, -79, -90, 99, 97, 123, 97, 99};
    }

    static {
        A03 = new String[]{"WzijvlAd9RP1HJzMxCKzeYHnMs2QP54v", "kfrqpsiELz0FvZTPYg", "hAwPDz", "OryCsPOoCbEZ1Kjw18", "JoqBI6chV", "rfkFyJ13DXugB3RLj6H", "rQvj", "kthZXjW83"};
        A02();
    }

    public C3585Qw(C3780Yn r4) {
        W1 r1 = new W1();
        this.A01 = r1;
        InterfaceC3316Gf trackSelectionFactory = new W8(r1);
        C3214Bo r2 = new C3214Bo(trackSelectionFactory);
        Y9 r3 = new Y9();
        this.A00 = AbstractC31539e.A00(new Y7(r4), r2, r3);
    }

    public static String A01(C31519c r4) {
        return A00(41, 11, 55) + r4.A01 + A00(14, 22, 116) + r4.A00 + A00(0, 14, 98) + r4.getCause() + A00(36, 2, 98);
    }

    public static boolean A03() {
        if (A03[0].charAt(3) == 'z') goto L7;
        A03[6] = "p35x";
        return true;
    L7:
        throw new RuntimeException();
    }

    public final int A04() {
        return this.A00.A0J();
    }

    public final int A05() {
        return this.A00.A6B();
    }

    public final long A06() {
        return this.A00.A6d();
    }

    public final long A07() {
        return this.A00.A6q();
    }

    public final C3583Qu A08() {
        Format vf = this.A00.A0L();
        if (vf != null) goto L7;
        return null;
    L7:
        return new C3583Qu(vf.A0F, vf.A08);
    }

    public final void A09() {
        this.A00.AEV();
    }

    public final void A0A() {
        this.A00.AFk();
    }

    public final void A0B() {
        this.A00.A0M();
    }

    public final void A0C(float r2) {
        this.A00.A0N(r2);
    }

    public final void A0D(long r2) {
        this.A00.AFj(r2);
    }

    public final void A0E(Surface r2) {
        this.A00.A0O(r2);
    }

    public final void A0F(C3779Ym r4, Uri r5) {
        if (C3369Ih.A2Q(r4, A03()) == false) goto L9;
        R0 cacheManager = R0.A05(r4);
        WR r1 = new WR(cacheManager.A0F(r4));
        String r0 = R0.A08(r4, r5);
        if (r0 == null) goto L7;
        r1.A00(r0);
    L7:
        CB r2 = r1.A01(r5);
        this.A00.A0P(r2);
        return;
    L9:
        InterfaceC3278Eq mediaSource = new WR(new C3717Vz(r4, IF.A0K(r4, A00(38, 3, 4)), this.A01)).A01(r5);
        this.A00.A0P(mediaSource);
    }

    public final void A0G(InterfaceC3582Qt r3) {
        this.A00.A3Q(new C3407Jx(this, r3));
    }

    public final void A0H(InterfaceC3584Qv r3) {
        this.A00.A0Q(new C3408Jy(this, r3));
    }

    public final void A0I(boolean r2) {
        this.A00.AG9(r2);
    }

    public final boolean A0J() {
        return this.A00.A7g();
    }

    public final boolean A0K() {
        if (this.A00.A0K() == null) goto L6;
        return true;
    L6:
        return false;
    }
}
