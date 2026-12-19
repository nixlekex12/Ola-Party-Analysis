package com.facebook.ads.redexgen.X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3760Xt implements InterfaceC3175Ab {
    public static String[] A0D;
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public long A06;
    public long A07;
    public B6 A08;
    public ByteBuffer A09;
    public ByteBuffer A0A;
    public ShortBuffer A0B;
    public boolean A0C;

    static {
        A0D = new String[]{"pWxjFsNDaGkCJOJIXf3nBpXapJRDFAns", "UkLwcPvzhTn0p2HYHg4j6N15VQJC2l4J", "YJRY7F74jhCJ9GxMtbKfeDIDzZlQRHvd", "", "", "sMHZoQnzt9jO1PxekMXjLs1IjEAfMk8v", "KagcOA94TBJJAh6RgnCdHwb09FdTTp2T", "s5OQD0o5JvIPNjQnPDHHdNmWUeQWTVLd"};
    }

    public C3760Xt() {
        this.A01 = 1.0f;
        this.A00 = 1.0f;
        this.A02 = -1;
        this.A05 = -1;
        this.A03 = -1;
        ByteBuffer r0 = InterfaceC3175Ab.A00;
        this.A09 = r0;
        this.A0B = r0.asShortBuffer();
        this.A0A = InterfaceC3175Ab.A00;
        this.A04 = -1;
    }

    public final float A00(float r3) {
        float r1 = IF.A00(r3, 0.1f, 8.0f);
        if (this.A00 == r1) goto L5;
        this.A00 = r1;
        this.A08 = null;
    L5:
        flush();
        return r1;
    }

    public final float A01(float r3) {
        float r1 = IF.A00(r3, 0.1f, 8.0f);
        if (this.A01 == r1) goto L5;
        this.A01 = r1;
        this.A08 = null;
    L5:
        flush();
        return r1;
    }

    public final long A02(long r13) {
        long r10 = this.A07;
        if (r10 < 1024) goto L14;
        int r4 = this.A03;
        int r3 = this.A05;
        if (A0D[5].charAt(5) != 'Q') goto L7;
        A0D[1] = "wo8T89BmhgCv6RPfRPDSoWflpmmFSmBw";
        if (r4 != r3) goto L15;
        return IF.A0F(r13, this.A06, r10);
    L15:
        return IF.A0F(r13, this.A06 * ((long) r4), r10 * ((long) r3));
    L7:
        throw new RuntimeException();
    L14:
        return (long) (((double) this.A01) * r13);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final boolean A4Q(int r3, int r4, int r5) throws C3174Aa {
        if (r5 != 2) goto L18;
        int r1 = this.A04;
        if (r1 != (-1)) goto L7;
        r1 = r3;
    L7:
        int outputSampleRateHz = this.A05;
        if (outputSampleRateHz != r3) goto L15;
        int outputSampleRateHz2 = this.A02;
        if (outputSampleRateHz2 != r4) goto L15;
        int outputSampleRateHz3 = this.A03;
        if (outputSampleRateHz3 != r1) goto L15;
        return false;
    L15:
        this.A05 = r3;
        this.A02 = r4;
        this.A03 = r1;
        this.A08 = null;
        return true;
    L18:
        throw new C3174Aa(r3, r4, r5);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final ByteBuffer A7W() {
        ByteBuffer r1 = this.A0A;
        ByteBuffer outputBuffer = InterfaceC3175Ab.A00;
        this.A0A = outputBuffer;
        return r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final int A7X() {
        return this.A02;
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
        if (this.A05 != (-1)) goto L5;
    L12:
        return false;
    L5:
        if (Math.abs(this.A01 - 1.0f) < 0.01f) goto L7;
    L10:
        return true;
    L7:
        if (Math.abs(this.A00 - 1.0f) >= 0.01f) goto L10;
        if (this.A03 == this.A05) goto L12;
        goto L10
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final boolean A91() {
        if (this.A0C == false) goto L10;
        B6 r0 = this.A08;
        if (r0 != null) goto L7;
    L8:
        return true;
    L7:
        if (r0.A0H() == 0) goto L8;
    L10:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final void AEE() {
        if (this.A08 == null) goto L7;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        this.A08.A0J();
        this.A0C = true;
        return;
    L7:
        r0 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final void AEF(ByteBuffer r7) {
        if (this.A08 == null) goto L9;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        boolean r3 = r7.hasRemaining();
        if (A0D[1].charAt(8) != 'h') goto L8;
        A0D[0] = "CgSP7s2gOF1CWMy2qVo8ASfS0wZJy2y3";
        if (r3 == false) goto L13;
        ShortBuffer r5 = r7.asShortBuffer();
        int r4 = r7.remaining();
        this.A06 += (long) r4;
        this.A08.A0L(r5);
        r7.position(r7.position() + r4);
    L13:
        int r6 = (this.A08.A0H() * this.A02) * 2;
        if (r6 <= 0) goto L21;
        int outputSize = this.A09.capacity();
        if (outputSize >= r6) goto L20;
        ByteBuffer r1 = ByteBuffer.allocateDirect(r6).order(ByteOrder.nativeOrder());
        this.A09 = r1;
        this.A0B = r1.asShortBuffer();
    L18:
        this.A08.A0K(this.A0B);
        this.A07 += (long) r6;
        this.A09.limit(r6);
        this.A0A = this.A09;
        return;
    L20:
        this.A09.clear();
        this.A0B.clear();
        goto L18
    L21:
        return;
    L8:
        throw new RuntimeException();
    L9:
        r0 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final void flush() {
        if (A8w() == false) goto L7;
        B6 r0 = this.A08;
        if (r0 != null) goto L9;
        this.A08 = new B6(this.A05, this.A02, this.A01, this.A00, this.A03);
        goto L7
    L9:
        r0.A0I();
    L7:
        this.A0A = InterfaceC3175Ab.A00;
        this.A06 = 0;
        this.A07 = 0;
        this.A0C = false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final void reset() {
        this.A01 = 1.0f;
        this.A00 = 1.0f;
        this.A02 = -1;
        this.A05 = -1;
        this.A03 = -1;
        ByteBuffer r0 = InterfaceC3175Ab.A00;
        this.A09 = r0;
        this.A0B = r0.asShortBuffer();
        this.A0A = InterfaceC3175Ab.A00;
        this.A04 = -1;
        this.A08 = null;
        this.A06 = 0;
        this.A07 = 0;
        this.A0C = false;
    }
}
