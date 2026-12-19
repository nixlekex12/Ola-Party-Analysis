package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class V9 implements C6U {
    public static byte[] A03;
    public static String[] A04;
    public final /* synthetic */ C3898bK A00;
    public final /* synthetic */ V2 A01;
    public final /* synthetic */ boolean A02;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 60);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A03 = new byte[]{-16, 11, 19, 22, 15, 14, -54, 30, 25, -54, 14, 25, 33, 24, 22, 25, 11, 14, -54, 11, -54, 23, 15, 14, 19, 11, -40};
    }

    static {
        A04 = new String[]{"WE91vPqiHLcyJwrbQHRJcIvZwn5D9l", "3LK2x46Pp3Ld9onr8DyN9Ggm", "60IU9PqapOW3gkaytJRkZEg3", "UqNMzTGRyBNLAx", "QjYmXRpW4", "DeQ01HErfJf7NLfnuVX6corDAbYDzPur", "bhlqPTI7mETXQlgoFXHPJBBhjQPpzoup", "oYTMQ3SHL"};
        A01();
    }

    public V9(V2 r1, C3898bK r2, boolean r3) {
        this.A01 = r1;
        this.A00 = r2;
        this.A02 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.C6U
    public final void AB2() {
        if (this.A01.A0a == null) goto L5;
        this.A01.A0a.A0J();
        this.A01.A0a = null;
    L5:
        AdErrorType r5 = AdErrorType.CACHE_FAILURE_ERROR;
        String r4 = A00(0, 27, 110);
        V2.A0I(this.A01).A0E().A2m(C3438Lf.A01(V2.A04(this.A01)), r5.getErrorCode(), r4);
        if (V2.A0N(this.A01) == null) goto L13;
        V2 r3 = this.A01;
        String[] r2 = A04;
        String errorMessage = r2[4];
        String r0 = r2[7];
        if (errorMessage.length() != r0.length()) goto L10;
        A04[6] = "7cQ3648pyLFx7h83cxUuTBVDS0jRS450";
        V2.A0N(r3).ABR(C3386Jb.A01(r5, r4));
        return;
    L10:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.C6U
    public final void ABB() {
        V2 r1 = this.A01;
        r1.A0a = this.A00;
        if (this.A02 == false) goto L12;
        if (V2.A0H(this.A01) == null) goto L12;
        FO r3 = V2.A0H(this.A01);
        String[] r2 = A04;
        String r4 = r2[4];
        String r0 = r2[7];
        if (r4.length() != r0.length()) goto L9;
        String[] r5 = A04;
        r5[4] = "vb7V14ygc";
        r5[7] = "eJXYUqUMt";
        r3.A0I();
        goto L12
    L9:
        throw new RuntimeException();
    L12:
        if (V2.A0N(this.A01) != null) goto L14;
        return;
    L14:
        if (V2.A0J(this.A01).equals(JL.A04) == false) goto L19;
        if (V2.A0w(this.A01) == true) goto L19;
        V2.A0N(this.A01).ACF();
    L19:
        if (this.A02 == true) goto L21;
        return;
    L21:
        if (C3369Ih.A1Q(V2.A0I(this.A01)) == true) goto L23;
    L28:
        V2.A0N(this.A01).AAg();
        return;
    L23:
        if (this.A01.A0z() == null) goto L28;
        if (this.A01.A0z().A0m() == false) goto L28;
        V2 r6 = this.A01;
        V2.A0U(r6, PC.A01(V2.A0I(r6), this.A01.A0z(), 4, new VA(this)));
    }
}
