package com.facebook.ads.redexgen.X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Y1 implements InterfaceC3175Ab {
    public int A00;
    public int A01;
    public ByteBuffer A02;
    public ByteBuffer A03;
    public boolean A04;
    public boolean A05;
    public int[] A06;
    public int[] A07;

    public Y1() {
        this.A02 = InterfaceC3175Ab.A00;
        this.A03 = InterfaceC3175Ab.A00;
        this.A00 = -1;
        this.A01 = -1;
    }

    public final void A00(int[] r1) {
        this.A07 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final boolean A4Q(int r6, int r7, int r8) throws C3174Aa {
        boolean r4 = !Arrays.equals(this.A07, this.A06);
        int[] r2 = this.A07;
        this.A06 = r2;
        if (r2 != null) goto L7;
        this.A04 = false;
        return r4;
    L7:
        if (r8 != 2) goto L32;
        if (r4 == false) goto L10;
    L14:
        this.A01 = r6;
        this.A00 = r7;
        if (r7 == r2.length) goto L27;
        boolean outputChannelsChanged = true;
    L17:
        this.A04 = outputChannelsChanged;
        int i = 0;
    L18:
        int[] r1 = this.A06;
        if (i >= r1.length) goto L30;
        int r0 = r1[i];
        if (r0 >= r7) goto L29;
        boolean r3 = this.A04;
        if (r0 == i) goto L26;
        boolean outputChannelsChanged2 = true;
    L25:
        this.A04 = r3 | outputChannelsChanged2;
        i = i + 1;
        goto L18
    L26:
        outputChannelsChanged2 = false;
        goto L25
    L29:
        throw new C3174Aa(r6, r7, r8);
    L30:
        return true;
    L27:
        outputChannelsChanged = false;
        goto L17
    L10:
        if (this.A01 != r6) goto L14;
        if (this.A00 != r7) goto L14;
        return false;
    L32:
        throw new C3174Aa(r6, r7, r8);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final ByteBuffer A7W() {
        ByteBuffer r1 = this.A03;
        ByteBuffer outputBuffer = InterfaceC3175Ab.A00;
        this.A03 = outputBuffer;
        return r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final int A7X() {
        int[] r0 = this.A06;
        if (r0 != null) goto L7;
        return this.A00;
    L7:
        return r0.length;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final int A7Y() {
        return 2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final int A7Z() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final boolean A8w() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final boolean A91() {
        if (this.A05 == true) goto L5;
    L8:
        return false;
    L5:
        if (this.A03 != InterfaceC3175Ab.A00) goto L8;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final void AEE() {
        this.A05 = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final void AEF(ByteBuffer r8) {
        if (this.A06 == null) goto L14;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        int r6 = r8.position();
        int r5 = r8.limit();
        int position = this.A00;
        int r1 = (r5 - r6) / (position * 2);
        int position2 = this.A06.length;
        int r2 = (position2 * r1) * 2;
        int position3 = this.A02.capacity();
        if (position3 >= r2) goto L13;
        this.A02 = ByteBuffer.allocateDirect(r2).order(ByteOrder.nativeOrder());
    L8:
        if (r6 >= r5) goto L15;
        int[] r4 = this.A06;
        int frameCount = r4.length;
        int limit = 0;
    L10:
        if (limit >= frameCount) goto L12;
        int position4 = r4[limit];
        this.A02.putShort(r8.getShort((position4 * 2) + r6));
        limit = limit + 1;
        goto L10
    L12:
        int position5 = this.A00;
        r6 = r6 + (position5 * 2);
        goto L8
    L15:
        r8.position(r5);
        this.A02.flip();
        this.A03 = this.A02;
        return;
    L13:
        this.A02.clear();
        goto L8
    L14:
        r0 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final void flush() {
        this.A03 = InterfaceC3175Ab.A00;
        this.A05 = false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final void reset() {
        flush();
        this.A02 = InterfaceC3175Ab.A00;
        this.A00 = -1;
        this.A01 = -1;
        this.A06 = null;
        this.A07 = null;
        this.A04 = false;
    }
}
