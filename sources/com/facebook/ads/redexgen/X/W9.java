package com.facebook.ads.redexgen.X;

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class W9 implements InterfaceC3300Fo {
    public static byte[] A04;
    public final int A00;
    public final List<WA> A01;
    public final long[] A02;
    public final long[] A03;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 44);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A04 = new byte[]{19};
    }

    public W9(List<WA> r8) {
        this.A01 = r8;
        int r0 = r8.size();
        this.A00 = r0;
        this.A02 = new long[r0 * 2];
        int r6 = 0;
    L3:
        int cueIndex = this.A00;
        if (r6 >= cueIndex) goto L6;
        WA r5 = r8.get(r6);
        int r4 = r6 * 2;
        this.A02[r4] = r5.A01;
        int arrayIndex = r4 + 1;
        this.A02[arrayIndex] = r5.A00;
        r6 = r6 + 1;
        goto L3
    L6:
        long[] r1 = this.A02;
        long[] r2 = Arrays.copyOf(r1, r1.length);
        this.A03 = r2;
        Arrays.sort(r2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final List<C3299Fn> A6Z(long r9) {
        ArrayList r3 = null;
        WA r5 = null;
        SpannableStringBuilder normalCueTextBuilder = null;
        int r4 = 0;
    L4:
        if (r4 >= this.A00) goto L21;
        long[] r1 = this.A02;
        if (r1[r4 * 2] > r9) goto L15;
        if (r9 >= r1[(r4 * 2) + 1]) goto L15;
        if (r3 != null) goto L11;
        r3 = new ArrayList();
    L11:
        WA r7 = this.A01.get(r4);
        if (r7.A00() == false) goto L20;
        if (r5 != null) goto L16;
        r5 = r7;
        goto L15
    L16:
        String r2 = A00(0, 1, 53);
        if (normalCueTextBuilder != null) goto L19;
        normalCueTextBuilder = new SpannableStringBuilder();
        normalCueTextBuilder.append(r5.A0C).append(r2).append(r7.A0C);
        goto L15
    L19:
        normalCueTextBuilder.append(r2).append(r7.A0C);
        goto L15
    L20:
        r3.add(r7);
    L15:
        r4 = r4 + 1;
        goto L4
    L21:
        if (normalCueTextBuilder == null) goto L25;
        r3.add(new WA(normalCueTextBuilder));
    L23:
        if (r3 == null) goto L28;
        return r3;
    L28:
        return Collections.emptyList();
    L25:
        if (r5 == null) goto L23;
        r3.add(r5);
        goto L23
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final long A70(int r3) {
        boolean r1 = true;
        if (r3 < 0) goto L10;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A03(r0);
        if (r3 >= this.A03.length) goto L9;
    L7:
        AbstractC3336Ha.A03(r1);
        return this.A03[r3];
    L9:
        r1 = false;
        goto L7
    L10:
        r0 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final int A71() {
        return this.A03.length;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final int A7T(long r3) {
        int r1 = IF.A0A(this.A03, r3, false, false);
        int index = this.A03.length;
        if (r1 >= index) goto L5;
        return r1;
    L5:
        return -1;
    }
}
