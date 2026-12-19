package com.facebook.ads.redexgen.X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3761Xu implements InterfaceC3175Ab {
    public static String[] A0E;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public long A06;
    public ByteBuffer A07;
    public ByteBuffer A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public byte[] A0C;
    public byte[] A0D;

    static {
        A0E = new String[]{"fmVPqkFD1cgVEf5yEceID3qk2mv0y9jV", "b0qKN8vCZijgotAYoetPmKMmgBOh17e", "g7TZXYRzX5Z2yGc3Q7ZfgtgqT", "qnhKgbP1LxOTukF1AVGitzUWI170z7Sc", "gLdsa9A", "GaZA", "7VW9", "auyYkXCiGRTQJpd2YduJgHCR"};
    }

    public C3761Xu() {
        this.A07 = InterfaceC3175Ab.A00;
        this.A08 = InterfaceC3175Ab.A00;
        this.A01 = -1;
        this.A04 = -1;
        this.A0C = new byte[0];
        this.A0D = new byte[0];
    }

    private int A00(long r5) {
        return (int) ((((long) this.A04) * r5) / 1000000);
    }

    private int A01(ByteBuffer r5) {
        int r3 = r5.limit() - 1;
    L3:
        int i = r5.position();
        if (r3 < i) goto L14;
        int i2 = r5.get(r3);
        if (Math.abs(i2) > 4) goto L7;
        r3 = r3 - 2;
        goto L3
    L7:
        int i3 = this.A00;
        int r4 = ((r3 / i3) * i3) + i3;
        String[] r2 = A0E;
        String r1 = r2[4];
        String r0 = r2[1];
        int r6 = r1.length();
        int i4 = r0.length();
        if (r6 == i4) goto L13;
        String[] r7 = A0E;
        r7[4] = "SOTn58r";
        r7[1] = "mEuLJiBevsWuJD71nrz4KbfWqLj7leU";
        return r4;
    L13:
        throw new RuntimeException();
    L14:
        int i5 = r5.position();
        return i5;
    }

    private int A02(ByteBuffer r4) {
        int r2 = r4.position() + 1;
    L3:
        int i = r4.limit();
        if (r2 >= i) goto L10;
        int i2 = r4.get(r2);
        if (Math.abs(i2) > 4) goto L7;
        r2 = r2 + 2;
        goto L3
    L7:
        int i3 = this.A00;
        return i3 * (r2 / i3);
    L10:
        int i4 = r4.limit();
        return i4;
    }

    private void A03(int r3) {
        if (this.A07.capacity() >= r3) goto L8;
        this.A07 = ByteBuffer.allocateDirect(r3).order(ByteOrder.nativeOrder());
    L5:
        if (r3 <= 0) goto L9;
        this.A0A = true;
        return;
    L9:
        return;
    L8:
        this.A07.clear();
        goto L5
    }

    private void A04(ByteBuffer r2) {
        A03(r2.remaining());
        this.A07.put(r2);
        this.A07.flip();
        this.A08 = this.A07;
    }

    private void A05(ByteBuffer r9) {
        int r6 = r9.limit();
        int r5 = A02(r9);
        int r3 = r5 - r9.position();
        byte[] r2 = this.A0C;
        int noisePosition = r2.length;
        int limit = this.A02;
        int noisePosition2 = noisePosition - limit;
        if (r5 >= r6) goto L9;
        if (r3 >= noisePosition2) goto L9;
        A09(r2, limit);
        this.A02 = 0;
        String[] r4 = A0E;
        String r1 = r4[7];
        String r0 = r4[2];
        int noisePosition3 = r1.length();
        if (noisePosition3 == r0.length()) goto L18;
        String[] r7 = A0E;
        r7[7] = "O6VD7siumNrk7CVoottqf9Wd";
        r7[2] = "eko4kK9cp1fEhg6H4c3WRP0k0";
        this.A05 = 0;
        return;
    L18:
        throw new RuntimeException();
    L9:
        int maybeSilenceInputSize = Math.min(r3, noisePosition2);
        r9.limit(r9.position() + maybeSilenceInputSize);
        r9.get(this.A0C, this.A02, maybeSilenceInputSize);
        int r8 = this.A02 + maybeSilenceInputSize;
        this.A02 = r8;
        byte[] r10 = this.A0C;
        if (r8 == r10.length) goto L12;
    L15:
        r9.limit(r6);
        return;
    L12:
        if (this.A0A == false) goto L16;
        A09(r10, this.A03);
        long r11 = this.A06;
        int noisePosition4 = this.A02;
        this.A06 = r11 + ((long) ((noisePosition4 - (this.A03 * 2)) / this.A00));
    L14:
        A08(r9, this.A0C, this.A02);
        this.A02 = 0;
        this.A05 = 2;
        goto L15
    L16:
        this.A06 += (long) ((r8 - this.A03) / this.A00);
        goto L14
    }

    private void A06(ByteBuffer r4) {
        int r2 = r4.limit();
        int r1 = r4.position();
        int limit = this.A0C.length;
        int limit2 = Math.min(r2, r1 + limit);
        r4.limit(limit2);
        int noiseLimit = A01(r4);
        int limit3 = r4.position();
        if (noiseLimit != limit3) goto L7;
        this.A05 = 1;
    L5:
        r4.limit(r2);
        return;
    L7:
        r4.limit(noiseLimit);
        A04(r4);
        goto L5
    }

    private void A07(ByteBuffer r7) {
        int r5 = r7.limit();
        int r4 = A02(r7);
        r7.limit(r4);
        long r2 = this.A06;
        int noisyPosition = r7.remaining();
        int limit = this.A00;
        this.A06 = r2 + ((long) (noisyPosition / limit));
        byte[] r1 = this.A0D;
        int limit2 = this.A03;
        A08(r7, r1, limit2);
        if (r4 >= r5) goto L6;
        byte[] r3 = this.A0D;
        int limit3 = this.A03;
        A09(r3, limit3);
        this.A05 = 0;
        r7.limit(r5);
        return;
    }

    private void A08(ByteBuffer r5, byte[] r6, int r7) {
        int r3 = Math.min(r5.remaining(), this.A03);
        int r2 = this.A03 - r3;
        System.arraycopy(r6, r7 - r2, this.A0D, 0, r2);
        int fromInputSize = r5.limit();
        r5.position(fromInputSize - r3);
        r5.get(this.A0D, r2, r3);
    }

    private void A09(byte[] r3, int r4) {
        A03(r4);
        this.A07.put(r3, 0, r4);
        this.A07.flip();
        this.A08 = this.A07;
    }

    public final long A0A() {
        return this.A06;
    }

    public final void A0B(boolean r1) {
        this.A09 = r1;
        flush();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final boolean A4Q(int r2, int r3, int r4) throws C3174Aa {
        if (r4 != 2) goto L13;
        if (this.A04 == r2) goto L7;
    L10:
        this.A04 = r2;
        this.A01 = r3;
        this.A00 = r3 * 2;
        return true;
    L7:
        if (this.A01 != r3) goto L10;
        return false;
    L13:
        throw new C3174Aa(r2, r3, r4);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final ByteBuffer A7W() {
        ByteBuffer r1 = this.A08;
        ByteBuffer outputBuffer = InterfaceC3175Ab.A00;
        this.A08 = outputBuffer;
        return r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final int A7X() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final int A7Y() {
        return 2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final int A7Z() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final boolean A8w() {
        if (this.A04 != (-1)) goto L5;
    L8:
        return false;
    L5:
        if (this.A09 == false) goto L8;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final boolean A91() {
        if (this.A0B == true) goto L5;
    L8:
        return false;
    L5:
        if (this.A08 != InterfaceC3175Ab.A00) goto L8;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final void AEE() {
        this.A0B = true;
        int r1 = this.A02;
        if (r1 <= 0) goto L6;
        A09(this.A0C, r1);
    L6:
        if (this.A0A == true) goto L13;
        long r2 = this.A06;
        int r5 = this.A03 / this.A00;
        String[] r4 = A0E;
        String r3 = r4[5];
        String r0 = r4[6];
        if (r3.length() != r0.length()) goto L10;
        String[] r6 = A0E;
        r6[0] = "We9PvBsbdasK7tn9VyyhVUkeOk007ymd";
        r6[3] = "bdBvwmZlOtVUMyUHuHiUMKijb9L0xmkD";
        this.A06 = r2 + ((long) r5);
        return;
    L10:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final void AEF(ByteBuffer r2) {
    L3:
        if (r2.hasRemaining() == false) goto L13;
        if (this.A08.hasRemaining() == true) goto L24;
        switch(this.A05) {
            case 0: goto L12;
            case 1: goto L11;
            case 2: goto L10;
            default: goto L9;
        };
    L9:
        throw new IllegalStateException();
    L11:
        A05(r2);
        goto L3
    L12:
        A06(r2);
        goto L3
    L10:
        A07(r2);
        goto L3
    L24:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final void flush() {
        if (A8w() == false) goto L10;
        int r1 = A00(150000) * this.A00;
        int maybeSilenceBufferSize = this.A0C.length;
        if (maybeSilenceBufferSize == r1) goto L7;
        this.A0C = new byte[r1];
    L7:
        int r2 = A00(20000);
        int maybeSilenceBufferSize2 = this.A00;
        int r3 = r2 * maybeSilenceBufferSize2;
        this.A03 = r3;
        int maybeSilenceBufferSize3 = this.A0D.length;
        if (maybeSilenceBufferSize3 == r3) goto L10;
        this.A0D = new byte[r3];
    L10:
        this.A05 = 0;
        this.A08 = InterfaceC3175Ab.A00;
        this.A0B = false;
        this.A06 = 0;
        this.A02 = 0;
        this.A0A = false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3175Ab
    public final void reset() {
        this.A09 = false;
        flush();
        this.A07 = InterfaceC3175Ab.A00;
        this.A01 = -1;
        this.A04 = -1;
        this.A03 = 0;
        this.A0C = new byte[0];
        this.A0D = new byte[0];
    }
}
