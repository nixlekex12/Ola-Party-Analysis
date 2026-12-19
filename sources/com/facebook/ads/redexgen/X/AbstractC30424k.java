package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.androidx.support.v7.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4k, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC30424k {
    public static byte[] A06;
    public static String[] A07;
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public InterfaceC30404i A04;
    public ArrayList<RecyclerView.ItemAnimator.ItemAnimatorFinishedListener> A05;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A06, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 42);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A06 = new byte[]{85, 84, 123, 84, 83, 87, 91, 78, 83, 85, 84, 73, 124, 83, 84, 83, 73, 82, 95, 94};
    }

    public abstract boolean A0D(AnonymousClass56 r1);

    public abstract boolean A0E(AnonymousClass56 r1, C30414j r2, C30414j r3);

    public abstract boolean A0F(AnonymousClass56 r1, C30414j r2, C30414j r3);

    public abstract boolean A0G(AnonymousClass56 r1, C30414j r2, C30414j r3);

    public abstract boolean A0H(AnonymousClass56 r1, AnonymousClass56 r2, C30414j r3, C30414j r4);

    public abstract void A0I();

    public abstract void A0J();

    public abstract void A0K(AnonymousClass56 r1);

    public abstract boolean A0L();

    static {
        A07 = new String[]{"wCFFy4v0UHolBGzubHhtaTK0KlaK5TU8", "WXL", "veTi", "n3", "rW28yUWMMTgiQlEcIz6smwE3e87Fn5Ax", "QU5acghFPGL2KQJts4swUt9W5A9MK8iM", "qIZlYUWuFA6tmX766BSANKSPkXlWbMWT", "RhPzJuizv3JTUr3AZhw4zLdz5ZpO"};
        A03();
    }

    public AbstractC30424k() {
        this.A04 = null;
        this.A05 = new ArrayList();
        this.A00 = 120;
        this.A03 = 120;
        this.A02 = 250;
        this.A01 = 250;
    }

    public static int A00(AnonymousClass56 r7) {
        int r6 = AnonymousClass56.A00(r7) & 14;
        if (r7.A0Z() == false) goto L6;
        return 4;
    L6:
        int flags = r6 & 4;
        if (flags != 0) goto L18;
        int r5 = r7.A0J();
        int r4 = r7.A0G();
        String[] r2 = A07;
        String r1 = r2[3];
        String r0 = r2[1];
        int oldPos = r1.length();
        int flags2 = r0.length();
        if (oldPos == flags2) goto L17;
        A07[0] = "z6mPnscAmNwlAliMzxZ9cFQDVALsWjfG";
        if (r5 == (-1)) goto L19;
        if (r4 == (-1)) goto L20;
        if (r5 != r4) goto L15;
        return r6;
    L15:
        return r6 | 2048;
    L20:
        return r6;
    L19:
        return r6;
    L17:
        throw new RuntimeException();
    L18:
        return r6;
    }

    private final C30414j A01() {
        return new C30414j();
    }

    public final long A04() {
        return this.A00;
    }

    public final long A05() {
        return this.A01;
    }

    public final long A06() {
        return this.A02;
    }

    public final long A07() {
        return this.A03;
    }

    public final C30414j A08(AnonymousClass53 r2, AnonymousClass56 r3) {
        return A01().A01(r3);
    }

    public final C30414j A09(AnonymousClass53 r2, AnonymousClass56 r3, int r4, List<Object> payloads) {
        return A01().A01(r3);
    }

    public final void A0A() {
        int count = this.A05.size();
        if (0 >= count) goto L6;
        this.A05.get(0);
        throw new NullPointerException(A02(0, 20, 16));
    L6:
        this.A05.clear();
    }

    public final void A0B(InterfaceC30404i r1) {
        this.A04 = r1;
    }

    public final void A0C(AnonymousClass56 r2) {
        InterfaceC30404i r0 = this.A04;
        if (r0 == null) goto L6;
        r0.AAj(r2);
        return;
    }

    public boolean A0M(AnonymousClass56 r2, List<Object> payloads) {
        return A0D(r2);
    }
}
