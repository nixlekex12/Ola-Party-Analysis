package com.facebook.ads.redexgen.X;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3703Vl implements InterfaceC3329Gs {
    public long A00;
    public long A01;
    public C3335Gy A02;
    public I6 A03;
    public File A04;
    public FileOutputStream A05;
    public OutputStream A06;
    public final int A07;
    public final long A08;
    public final HK A09;
    public final boolean A0A;

    public C3703Vl(HK r7, long r8) {
        this(r7, r8, 20480, true);
    }

    public C3703Vl(HK r2, long r3, int r5, boolean r6) {
        this.A09 = (HK) AbstractC3336Ha.A01(r2);
        this.A08 = r3;
        this.A07 = r5;
        this.A0A = r6;
    }

    private void A00() throws IOException {
        OutputStream r0 = this.A06;
        if (r0 != null) goto L20;
        return;
    L20:
        r0.flush();     // Catch: Throwable -> L14
        if (this.A0A == false) goto L9;
        this.A05.getFD().sync();     // Catch: Throwable -> L14
    L9:
        IF.A0X(this.A06);
        this.A06 = null;
        File fileToCommit = this.A04;
        this.A04 = null;
        if (1 == 0) goto L13;
        this.A09.A4N(fileToCommit);
        return;
    L13:
        fileToCommit.delete();
        return;
    L14:
        th = move-exception;
        IF.A0X(this.A06);
        this.A06 = null;
        File r1 = this.A04;
        this.A04 = null;
        if (0 == 0) goto L19;
        this.A09.A4N(r1);
    L18:
        throw th;
    L19:
        r1.delete();
        goto L18
    }

    private void A01() throws IOException {
        if (this.A02.A02 != (-1)) goto L15;
        long maxLength = this.A08;
    L5:
        HK r2 = this.A09;
        String r3 = this.A02.A05;
        long r0 = this.A02.A01;
        this.A04 = r2.AGT(r3, this.A00 + r0, maxLength);
        FileOutputStream r1 = new FileOutputStream(this.A04);
        this.A05 = r1;
        if (this.A07 <= 0) goto L14;
        I6 r4 = this.A03;
        if (r4 != null) goto L13;
        this.A03 = new I6(this.A05, this.A07);
    L10:
        this.A06 = this.A03;
    L11:
        this.A01 = 0;
        return;
    L13:
        r4.A00(r1);
        goto L10
    L14:
        this.A06 = r1;
        goto L11
    L15:
        maxLength = Math.min(this.A02.A02 - this.A00, this.A08);
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3329Gs
    public final void ADn(C3335Gy r6) throws C3704Vm {
        if (r6.A02 == (-1)) goto L5;
    L8:
        this.A02 = r6;
        this.A00 = 0;
        A01();     // Catch: IOException -> L10
        return;
    L10:
        e = move-exception;
        throw new C3704Vm(e);
    L5:
        if (r6.A02(2) == true) goto L8;
        this.A02 = null;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3329Gs
    public final void close() throws C3704Vm {
        if (this.A02 != null) goto L10;
        return;
    L10:
        A00();     // Catch: IOException -> L6
        return;
    L6:
        e = move-exception;
        throw new C3704Vm(e);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3329Gs
    public final void write(byte[] r8, int r9, int r10) throws C3704Vm {
        if (this.A02 != null) goto L5;
        return;
    L5:
        int r6 = 0;
    L6:
        if (r6 >= r10) goto L14;
        if (this.A01 != this.A08) goto L10;
        A00();     // Catch: IOException -> L11
        A01();     // Catch: IOException -> L11
    L10:
        int bytesWritten = r10 - r6;     // Catch: IOException -> L11
        int r4 = (int) Math.min(bytesWritten, this.A08 - this.A01);     // Catch: IOException -> L11
        int bytesWritten2 = r9 + r6;     // Catch: IOException -> L11
        this.A06.write(r8, bytesWritten2, r4);     // Catch: IOException -> L11
        r6 = r6 + r4;     // Catch: IOException -> L11
        this.A01 += (long) r4;     // Catch: IOException -> L11
        this.A00 += (long) r4;     // Catch: IOException -> L11
    L11:
        e = move-exception;
        throw new C3704Vm(e);
    }
}
