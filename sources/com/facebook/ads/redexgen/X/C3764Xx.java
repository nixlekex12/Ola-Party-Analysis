package com.facebook.ads.redexgen.X;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3764Xx implements InterfaceC3175Ab {
    public static String[] A06;
    public static final int A07 = 0;
    public int A00;
    public int A01;
    public int A02;
    public ByteBuffer A03;
    public ByteBuffer A04;
    public boolean A05;

    static {
        A06 = new String[]{"ah04u6Q1dWL1egRXsMbkKPPKVNg3n80Y", "1r3Xl", "QdGXgsTRn6hV21sTZ0R1NqLOMYSBKtb", "W5J07OSQmEt2BpZCmOH8LkruncIVNrBM", "eos", "Srtad58bv8C1EQlDg1Sg05LzKtWehsxy", "6l07m1yopJeFlxaeyKeGX2bioVISysWk", "EvvDtS6FF2cIgMDn1y2HucXqTtg4jIlT"};
        A07 = Float.floatToIntBits(Float.NaN);
    }

    public C3764Xx() {
        this.A01 = -1;
        this.A00 = -1;
        this.A02 = 0;
        this.A03 = InterfaceC3175Ab.A00;
        this.A04 = InterfaceC3175Ab.A00;
    }

    public static void A00(int r5, ByteBuffer r6) {
        float pcm32BitFloat = (float) (((double) r5) * 4.656612875245797E-10d);
        int floatBits = Float.floatToIntBits(pcm32BitFloat);
        if (floatBits != A07) goto L7;
        String[] r2 = A06;
        String r1 = r2[3];
        String r3 = r2[0];
        if (r1.charAt(25) == r3.charAt(25)) goto L10;
        String[] r4 = A06;
        r4[3] = "4Wp1fSxBSz27MSPaqgAWdYVJBUm2UDMg";
        r4[0] = "ROimvzAXRxuGV4aswmxntShxO5JnpSBy";
        floatBits = Float.floatToIntBits(0.0f);
        goto L7
    L10:
        throw new RuntimeException();
    L7:
        r6.putInt(floatBits);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final boolean A4Q(int r2, int r3, int r4) throws C3174Aa {
        if (IF.A0b(r4) == false) goto L15;
        if (this.A01 == r2) goto L7;
    L12:
        this.A01 = r2;
        this.A00 = r3;
        this.A02 = r4;
        return true;
    L7:
        if (this.A00 != r3) goto L12;
        if (this.A02 != r4) goto L12;
        return false;
    L15:
        throw new C3174Aa(r2, r3, r4);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final ByteBuffer A7W() {
        ByteBuffer r1 = this.A04;
        ByteBuffer outputBuffer = InterfaceC3175Ab.A00;
        this.A04 = outputBuffer;
        return r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final int A7X() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final int A7Y() {
        return 4;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final int A7Z() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final boolean A8w() {
        return IF.A0b(this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final boolean A91() {
        if (this.A05 == false) goto L10;
        ByteBuffer r3 = this.A04;
        String[] r2 = A06;
        String r1 = r2[5];
        String r4 = r2[7];
        if (r1.charAt(19) == r4.charAt(19)) goto L12;
        A06[6] = "qfZMyeN6d8pBtgFrDPBavvok2D4WqpK2";
        if (r3 != InterfaceC3175Ab.A00) goto L10;
        return true;
    L12:
        throw new RuntimeException();
    L10:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final void AEE() {
        this.A05 = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final void AEF(ByteBuffer r7) {
        if (this.A02 != 1073741824) goto L17;
        int resampledSize = 1;
    L5:
        int size = r7.position();
        int limit = r7.limit();
        int position = limit - size;
        if (resampledSize != 0) goto L8;
        position = (position / 3) * 4;
    L8:
        if (this.A03.capacity() >= position) goto L15;
        this.A03 = ByteBuffer.allocateDirect(position).order(ByteOrder.nativeOrder());
    L10:
        if (resampledSize == 0) goto L20;
    L11:
        if (size >= limit) goto L22;
        int position2 = r7.get(size) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int resampledSize2 = A06[6].charAt(28);
        if (resampledSize2 == 102) goto L19;
        String[] r5 = A06;
        r5[5] = "tg0osbUMfAK2L8b7LXggWdc0GJyIN6RO";
        r5[7] = "LN5IASfbHFxc5GOwRpJRg3zlfXbH1jQ8";
        A00(((position2 | ((r7.get(size + 1) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((r7.get(size + 2) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r7.get(size + 3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24), this.A03);
        size = size + 4;
        goto L11
    L19:
        throw new RuntimeException();
    L22:
        r7.position(r7.limit());
        this.A03.flip();
        this.A04 = this.A03;
        return;
    L20:
        if (size >= limit) goto L22;
        A00((((r7.get(size) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((r7.get(size + 1) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r7.get(size + 2) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24), this.A03);
        size = size + 3;
        goto L20
    L15:
        this.A03.clear();
        goto L10
    L17:
        resampledSize = 0;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final void flush() {
        this.A04 = InterfaceC3175Ab.A00;
        this.A05 = false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final void reset() {
        flush();
        this.A01 = -1;
        this.A00 = -1;
        this.A02 = 0;
        this.A03 = InterfaceC3175Ab.A00;
    }
}
