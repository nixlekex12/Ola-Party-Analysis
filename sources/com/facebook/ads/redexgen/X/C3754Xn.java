package com.facebook.ads.redexgen.X;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3754Xn implements InterfaceC3219Bt {
    public static String[] A07;
    public int A00;
    public int A01;
    public long A02;
    public byte[] A03;
    public final long A04;
    public final InterfaceC3331Gu A05;
    public final byte[] A06;

    static {
        A07 = new String[]{"WXHfHzHth2Al5uPNAeAj07mTCizYfL", "Ea4PVszhPWUkUOAzwMvLCDFSUaducjj7", "YmMP3hbiPsyrKpNosY6PcrNT297v1Qrn", "DJcyMwta", "hLB8mG9dKKyMH1LM5ESzC", "Vr0ZnTk4fnCFSbIFCLxfH748g1DMsTn2", "7kDa6eDxYJ9kj6HJXeCECzm6I99XwLPU", "QseCjdkBkHi9C8DCiNRIrV91qCtwuZnL"};
    }

    public C3754Xn(InterfaceC3331Gu r2, long r3, long r5) {
        this.A05 = r2;
        this.A02 = r3;
        this.A04 = r5;
        this.A03 = new byte[65536];
        this.A06 = new byte[4096];
    }

    private int A00(int r2) {
        int bytesSkipped = Math.min(this.A00, r2);
        A05(bytesSkipped);
        return bytesSkipped;
    }

    private int A01(byte[] r4, int r5, int r6) {
        int r0 = this.A00;
        if (r0 != 0) goto L5;
        return 0;
    L5:
        int r1 = Math.min(r0, r6);
        System.arraycopy(this.A03, 0, r4, r5, r1);
        A05(r1);
        return r1;
    }

    private int A02(byte[] r3, int r4, int r5, int r6, boolean r7) throws InterruptedException, IOException {
        if (Thread.interrupted() == true) goto L14;
        int r1 = this.A05.read(r3, r4 + r6, r5 - r6);
        if (r1 != (-1)) goto L12;
        if (r6 != 0) goto L10;
        if (r7 == false) goto L10;
        return -1;
    L10:
        throw new EOFException();
    L12:
        return r6 + r1;
    L14:
        throw new InterruptedException();
    }

    private void A03(int r5) {
        if (r5 == (-1)) goto L6;
        this.A02 += (long) r5;
        return;
    }

    private void A04(int r5) {
        int r3 = this.A01 + r5;
        byte[] r1 = this.A03;
        int requiredLength = r1.length;
        if (r3 <= requiredLength) goto L6;
        int requiredLength2 = r1.length;
        int requiredLength3 = 524288 + r3;
        int newPeekCapacity = IF.A06(requiredLength2 * 2, 65536 + r3, requiredLength3);
        this.A03 = Arrays.copyOf(this.A03, newPeekCapacity);
        return;
    }

    private void A05(int r7) {
        int r5 = this.A00 - r7;
        this.A00 = r5;
        this.A01 = 0;
        byte[] r3 = this.A03;
        byte[] newPeekBuffer = this.A03;
        if (r5 >= (newPeekBuffer.length - 524288)) goto L5;
        r3 = new byte[65536 + r5];
    L5:
        System.arraycopy(newPeekBuffer, r7, r3, 0, r5);
        this.A03 = r3;
    }

    public final boolean A06(int r7, boolean r8) throws IOException, InterruptedException {
        A04(r7);
        int r4 = Math.min(this.A00 - this.A01, r7);
    L3:
        if (r4 >= r7) goto L8;
        r4 = A02(this.A03, this.A01, r7, r4, r8);
        if (r4 != (-1)) goto L3;
        return false;
    L8:
        int r1 = this.A01 + r7;
        this.A01 = r1;
        int bytesPeeked = this.A00;
        this.A00 = Math.max(bytesPeeked, r1);
        return true;
    }

    public final boolean A07(int r7, boolean r8) throws IOException, InterruptedException {
        int r4 = A00(r7);
    L4:
        if (r4 >= r7) goto L7;
        if (r4 == (-1)) goto L7;
        int bytesSkipped = this.A06.length;
        int r3 = Math.min(r7, bytesSkipped + r4);
        r4 = A02(this.A06, -r4, r3, r4, r8);
    L7:
        A03(r4);
        if (r4 == (-1)) goto L11;
        return true;
    L11:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3219Bt
    public final void A3W(int r2) throws IOException, InterruptedException {
        A06(r2, false);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3219Bt
    public final long A7I() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3219Bt
    public final long A7d() {
        return this.A02 + ((long) this.A01);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3219Bt
    public final long A7i() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3219Bt
    public final void ADv(byte[] r2, int r3, int r4) throws IOException, InterruptedException {
        ADw(r2, r3, r4, false);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3219Bt
    public final boolean ADw(byte[] r3, int r4, int r5, boolean r6) throws IOException, InterruptedException {
        if (A06(r5, r6) == true) goto L6;
        return false;
    L6:
        System.arraycopy(this.A03, this.A01 - r5, r3, r4, r5);
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3219Bt
    public final boolean AEM(byte[] r10, int r11, int r12, boolean r13) throws IOException, InterruptedException {
        int r7 = A01(r10, r11, r12);
    L3:
        String[] r2 = A07;
        String r1 = r2[5];
        String r3 = r2[7];
        int r4 = r1.charAt(6);
        int bytesRead = r3.charAt(6);
        if (r4 != bytesRead) goto L6;
        String[] r5 = A07;
        r5[5] = "Jrnjt2kK808bOfAL2dwi4gGQEivMT1gd";
        r5[7] = "BeMd7gkFpNMGNNjn1C0ltMDP7X04qF1j";
        if (r7 >= r12) goto L11;
        if (r7 == (-1)) goto L11;
        r7 = A02(r10, r11, r12, r7, r13);
    L11:
        A03(r7);
        if (A07[3].length() == 12) goto L17;
        A07[6] = "kVyK5NlwbVR8i9TPL7EEmQ28yX1F3goU";
        if (r7 == (-1)) goto L19;
    L15:
        return true;
    L19:
        return false;
    L17:
        if (r7 == (-1)) goto L19;
    L6:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3219Bt
    public final void AFM() {
        this.A01 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3219Bt
    public final int AGM(int r7) throws IOException, InterruptedException {
        int bytesSkipped = A00(r7);
        if (bytesSkipped != 0) goto L5;
        byte[] r1 = this.A06;
        bytesSkipped = A02(r1, 0, Math.min(r7, r1.length), 0, true);
    L5:
        A03(bytesSkipped);
        return bytesSkipped;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3219Bt
    public final void AGP(int r2) throws IOException, InterruptedException {
        A07(r2, false);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3219Bt
    public final int read(byte[] r7, int r8, int r9) throws IOException, InterruptedException {
        int bytesRead = A01(r7, r8, r9);
        if (bytesRead != 0) goto L5;
        bytesRead = A02(r7, r8, r9, 0, true);
    L5:
        A03(bytesRead);
        return bytesRead;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3219Bt
    public final void readFully(byte[] r2, int r3, int r4) throws IOException, InterruptedException {
        AEM(r2, r3, r4, false);
    }
}
