package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.google.android.gms.location.LocationRequest;
import java.io.IOException;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class W0 implements InterfaceC3331Gu {
    public static byte[] A0A;
    public static String[] A0B;
    public InterfaceC3331Gu A00;
    public InterfaceC3331Gu A01;
    public InterfaceC3331Gu A02;
    public InterfaceC3331Gu A03;
    public InterfaceC3331Gu A04;
    public InterfaceC3331Gu A05;
    public InterfaceC3331Gu A06;
    public final Context A07;
    public final InterfaceC3331Gu A08;
    public final HG<? super InterfaceC3331Gu> A09;

    public static String A06(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0A, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 92);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A07() {
        A0A = new byte[]{22, 88, 87, 93, 75, 86, 80, 93, 102, 88, 74, 74, 92, 77, 22, 11, 62, 62, 47, 39, 58, 62, 35, 36, 45, 106, 62, 37, 106, 58, 38, 43, 51, 106, 24, 30, 7, 26, 106, 57, 62, 56, 47, 43, 39, 106, 61, 35, 62, 34, 37, Utf8.REPLACEMENT_BYTE, 62, 106, 46, 47, 58, 47, 36, 46, 35, 36, 45, 106, 37, 36, 106, 62, 34, 47, 106, 24, 30, 7, 26, 106, 47, 50, 62, 47, 36, 57, 35, 37, 36, 6, 39, 36, 35, 55, 46, 54, 6, 35, 54, 35, 17, 45, 55, 48, 33, 39, 15, 56, 56, 37, 56, 106, 35, 36, 57, 62, 43, 36, 62, 35, 43, 62, 35, 36, 45, 106, 24, 30, 7, 26, 106, 47, 50, 62, 47, 36, 57, 35, 37, 36, 60, 46, 46, 56, 41, 81, 93, 95, 28, 84, 83, 81, 87, 80, 93, 93, 89, 28, 83, 86, 65, 28, 91, 92, 70, 87, 64, 92, 83, 94, 28, 87, 74, 93, 66, 94, 83, 75, 87, 64, 0, 28, 87, 74, 70, 28, 64, 70, 95, 66, 28, 96, 70, 95, 66, 118, 83, 70, 83, 97, 93, 71, 64, 81, 87, 96, 108, 109, 119, 102, 109, 119, 115, 118, 99, 118, 89, 74, 92, 89, 78, 88, 68, 94, 89, 72, 78, 87, 81, 72, 85};
    }

    static {
        A0B = new String[]{"QvoqMDlujHZGkbfh87JugdjLyzIxT7Wh", "ZZchp3HeTsLmxg3WfZ3Y", "qhagKIv", "Y1FNp0MjJJUWN0FCWTznZ2J9LVjCbw0g", "qdDuvYrChXaUr4tN", "YWBrlCwfH1YxEEmdkJFSbaSmAQF4", "KXNImhaNyDm6MeVCqM70", "pGNt1qWL1myUumzYaBIGkqUD2WTNJwvO"};
        A07();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HG != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public W0(Context r2, HG<? super InterfaceC3331Gu> r3, InterfaceC3331Gu r4) {
        this.A07 = r2.getApplicationContext();
        this.A09 = r3;
        this.A08 = (InterfaceC3331Gu) AbstractC3336Ha.A01(r4);
    }

    private InterfaceC3331Gu A00() {
        if (this.A00 != null) goto L6;
        this.A00 = new W5(this.A07, this.A09);
    L6:
        return this.A00;
    }

    private InterfaceC3331Gu A01() {
        if (this.A01 != null) goto L6;
        this.A01 = new W4(this.A07, this.A09);
    L6:
        return this.A01;
    }

    private InterfaceC3331Gu A02() {
        if (this.A02 != null) goto L6;
        this.A02 = new W3();
    L6:
        return this.A02;
    }

    private InterfaceC3331Gu A03() {
        if (this.A04 != null) goto L6;
        this.A04 = new C3714Vw(this.A09);
    L6:
        return this.A04;
    }

    private InterfaceC3331Gu A04() {
        if (this.A05 != null) goto L6;
        this.A05 = new C3706Vo(this.A07, this.A09);
    L6:
        return this.A05;
    }

    private InterfaceC3331Gu A05() {
        if (this.A06 != null) goto L15;
        this.A06 = (InterfaceC3331Gu) Class.forName(A06(141, 60, 110)).getConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Exception -> L5 ClassNotFoundException -> L8
    L9:
        InterfaceC3331Gu r3 = this.A06;
        String[] r2 = A0B;
        String r1 = r2[1];
        String r0 = r2[2];
        if (r1.length() == r0.length()) goto L17;
        String[] r4 = A0B;
        r4[6] = "M1stUSKIngTBOPXJSAAv";
        r4[4] = "pJ0gFaSQQ06jpnK4";
        if (r3 != null) goto L15;
        this.A06 = this.A08;
        goto L15
    L17:
        throw new RuntimeException();
    L8:
        Log.w(A06(85, 17, 30), A06(15, 70, 22));
    L5:
        e = move-exception;
        throw new RuntimeException(A06(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, 34, 22), e);
    L15:
        return this.A06;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final Uri A8E() {
        InterfaceC3331Gu r0 = this.A03;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.A8E();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final long ADl(C3335Gy r5) throws IOException {
        if (this.A03 != null) goto L31;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        String r3 = r5.A04.getScheme();
        if (IF.A0e(r5.A04) == false) goto L15;
        String r4 = r5.A04.getPath();
        String scheme = A06(0, 15, 101);
        if (r4.startsWith(scheme) == false) goto L14;
        InterfaceC3331Gu r6 = A00();
        String[] r2 = A0B;
        String r1 = r2[1];
        String scheme2 = r2[2];
        if (r1.length() == scheme2.length()) goto L33;
        String[] r7 = A0B;
        r7[1] = "klcz1c4PkgrD18lWpLHv";
        r7[2] = "u5g7BFA";
        this.A03 = r6;
    L13:
        return this.A03.ADl(r5);
    L33:
        throw new RuntimeException();
    L14:
        this.A03 = A03();
        goto L13
    L15:
        String scheme3 = A06(136, 5, 1);
        if (scheme3.equals(r3) == false) goto L18;
        this.A03 = A00();
        goto L13
    L18:
        String scheme4 = A06(201, 7, 95);
        if (scheme4.equals(r3) == false) goto L21;
        this.A03 = A01();
        goto L13
    L21:
        String scheme5 = A06(223, 4, 121);
        if (scheme5.equals(r3) == false) goto L24;
        this.A03 = A05();
        goto L13
    L24:
        String scheme6 = A06(208, 4, 75);
        if (scheme6.equals(r3) == false) goto L27;
        this.A03 = A02();
        goto L13
    L27:
        String scheme7 = A06(212, 11, 119);
        if (scheme7.equals(r3) == false) goto L30;
        this.A03 = A04();
        goto L13
    L30:
        this.A03 = this.A08;
        goto L13
    L31:
        r0 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final void close() throws IOException {
        InterfaceC3331Gu r0 = this.A03;
        if (r0 != null) goto L11;
        return;
    L11:
        r0.close();     // Catch: Throwable -> L6
        this.A03 = null;
        return;
    L6:
        th = move-exception;
        this.A03 = null;
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final int read(byte[] r2, int r3, int r4) throws IOException {
        return this.A03.read(r2, r3, r4);
    }
}
