package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3705Vn implements InterfaceC3331Gu {
    public static String[] A04;
    public long A00;
    public boolean A01;
    public final InterfaceC3329Gs A02;
    public final InterfaceC3331Gu A03;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final long ADl(C3335Gy r15) throws IOException {
        long r4 = this.A03.ADl(r15);
        this.A00 = r4;
        if (r4 != 0) goto L6;
        return 0;
    L6:
        if (r15.A02 == (-1)) goto L8;
    L10:
        this.A01 = true;
        this.A02.ADn(r15);
        return this.A00;
    L8:
        if (this.A00 == (-1)) goto L10;
        r15 = new C3335Gy(r15.A04, r15.A01, r15.A03, this.A00, r15.A05, r15.A00);
        goto L10
    }

    static {
        A04 = new String[]{"X6WlBdbGeBIUy9RcgyD1kPyvMH5gl65h", "mWixtdhRvEEOtO49Z6LrUITCnd", "19dVuEeyHaOsnSLi", "Fh0FDziHvuuc46M8RjDn", "TMNOdV", "BntQd7XboiQ5Pp5LCDj1cbVKSXS32D1x", "NrlP0Z8V9f9J6rKzzcCufZh8yiDjfbRh", "BOidXQkRBMfwkg7VYmAkrOpgeHcKVKv0"};
    }

    public C3705Vn(InterfaceC3331Gu r2, InterfaceC3329Gs r3) {
        this.A03 = (InterfaceC3331Gu) AbstractC3336Ha.A01(r2);
        this.A02 = (InterfaceC3329Gs) AbstractC3336Ha.A01(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final Uri A8E() {
        return this.A03.A8E();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final void close() throws IOException {
        this.A03.close();     // Catch: Throwable -> L8
        if (this.A01 == false) goto L21;
        this.A01 = false;
        this.A02.close();
        return;
    L21:
        return;
    L8:
        th = move-exception;
        boolean r3 = this.A01;
        if (A04[5].charAt(29) == 'a') goto L18;
        A04[1] = "CXpRjqYaQVmivrsYVOmY1oz";
        if (r3 == false) goto L16;
        this.A01 = false;
        InterfaceC3329Gs r4 = this.A02;
        if (A04[1].length() == 2) goto L18;
        A04[5] = "FmRI3fMemMJaQGBcEYhbAky7hUfnuUR1";
        r4.close();
    L16:
        throw th;
    L18:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final int read(byte[] r7, int r8, int r9) throws IOException {
        if (this.A00 != 0) goto L6;
        return -1;
    L6:
        int r5 = this.A03.read(r7, r8, r9);
        if (r5 <= 0) goto L11;
        this.A02.write(r7, r8, r5);
        long r3 = this.A00;
        if (r3 == (-1)) goto L11;
        this.A00 = r3 - ((long) r5);
    L11:
        return r5;
    }
}
