package com.facebook.ads.redexgen.X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3759Xs implements InterfaceC3175Ab {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public ByteBuffer A06;
    public ByteBuffer A07;
    public boolean A08;
    public boolean A09;
    public byte[] A0A;

    public C3759Xs() {
        this.A06 = InterfaceC3175Ab.A00;
        this.A07 = InterfaceC3175Ab.A00;
        this.A00 = -1;
        this.A03 = -1;
        this.A0A = new byte[0];
    }

    public final void A00(int r1, int r2) {
        this.A05 = r1;
        this.A04 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final boolean A4Q(int r6, int r7, int r8) throws C3174Aa {
        if (r8 != 2) goto L14;
        this.A00 = r7;
        this.A03 = r6;
        int r4 = this.A04;
        this.A0A = new byte[(r4 * r7) * 2];
        this.A01 = 0;
        int r2 = this.A05;
        this.A02 = (r2 * r7) * 2;
        boolean r1 = this.A09;
        if (r2 != 0) goto L7;
        if (r4 != 0) goto L7;
        boolean wasActive = false;
    L8:
        this.A09 = wasActive;
        if (r1 == wasActive) goto L15;
        return true;
    L15:
        return false;
    L7:
        wasActive = true;
        goto L8
    L14:
        throw new C3174Aa(r6, r7, r8);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final ByteBuffer A7W() {
        ByteBuffer r1 = this.A07;
        ByteBuffer outputBuffer = InterfaceC3175Ab.A00;
        this.A07 = outputBuffer;
        return r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final int A7X() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final int A7Y() {
        return 2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final int A7Z() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final boolean A8w() {
        return this.A09;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final boolean A91() {
        if (this.A08 == true) goto L5;
    L8:
        return false;
    L5:
        if (this.A07 != InterfaceC3175Ab.A00) goto L8;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final void AEE() {
        this.A08 = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final void AEF(ByteBuffer r8) {
        int remaining = r8.position();
        int endBufferBytesToOutput = r8.limit();
        int r4 = endBufferBytesToOutput - remaining;
        int position = this.A02;
        int limit = Math.min(r4, position);
        int position2 = this.A02;
        this.A02 = position2 - limit;
        r8.position(remaining + limit);
        int position3 = this.A02;
        if (position3 <= 0) goto L5;
        return;
    L5:
        int remainingBytesToOutput = r4 - limit;
        int r6 = this.A01 + remainingBytesToOutput;
        int position4 = this.A0A.length;
        int r7 = r6 - position4;
        int position5 = this.A06.capacity();
        if (position5 >= r7) goto L10;
        this.A06 = ByteBuffer.allocateDirect(r7).order(ByteOrder.nativeOrder());
    L8:
        int position6 = this.A01;
        int remaining2 = IF.A06(r7, 0, position6);
        this.A06.put(this.A0A, 0, remaining2);
        int limit2 = IF.A06(r7 - remaining2, 0, remainingBytesToOutput);
        int position7 = r8.position();
        r8.limit(position7 + limit2);
        this.A06.put(r8);
        r8.limit(endBufferBytesToOutput);
        int remainingBytesToOutput2 = remainingBytesToOutput - limit2;
        int limit3 = this.A01 - remaining2;
        this.A01 = limit3;
        byte[] r0 = this.A0A;
        System.arraycopy(r0, remaining2, r0, 0, limit3);
        byte[] r1 = this.A0A;
        int position8 = this.A01;
        r8.get(r1, position8, remainingBytesToOutput2);
        int position9 = this.A01;
        this.A01 = position9 + remainingBytesToOutput2;
        this.A06.flip();
        this.A07 = this.A06;
        return;
    L10:
        this.A06.clear();
        goto L8
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final void flush() {
        this.A07 = InterfaceC3175Ab.A00;
        this.A08 = false;
        this.A02 = 0;
        this.A01 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final void reset() {
        flush();
        this.A06 = InterfaceC3175Ab.A00;
        this.A00 = -1;
        this.A03 = -1;
        this.A0A = new byte[0];
    }
}
