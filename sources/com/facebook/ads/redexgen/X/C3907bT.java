package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.json.JSONException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3907bT extends KT {
    public static byte[] A02;
    public static String[] A03;
    public final /* synthetic */ C29510w A00;
    public final /* synthetic */ String A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 67);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        byte[] r3 = {29, 41, 28, 40, 44, 28, 37, 26, 48, 22, 26, 24, 39, 39, 32, 37, 30};
        String[] r2 = A03;
        String r1 = r2[2];
        String r4 = r2[7];
        if (r1.charAt(10) != r4.charAt(10)) goto L5;
        A03[5] = "QkfkB";
        A02 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A03 = new String[]{"oskFp91e5pmXbfqncEKHUOJlooKh56jY", "lReJ4EGI0ZfzcS4beAfFSCPJefxJWm51", "X9zy5AMUM8AKtatrcfePQZWL0uWUICrn", "wxwSRA3odXIdIsY7f5yZfv3v7", "O6Pxh8VVn00f1EJnP312TgPdEktEk3X8", "2QJh3yF6", "0YwPA87fpumxZ406JTpoKHsZ368w", "aJIZZEX98MAeULDgBorQq277OQTM9IaN"};
        A02();
    }

    public C3907bT(C29510w r1, String r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        String r4 = A00(0, 17, 116);
        C29510w.A06(this.A00).await();     // Catch: JSONException -> L6 InterruptedException -> L8
        if (C29510w.A0I(this.A00, this.A01) == false) goto L13;
        ((C1T) C29510w.A00(this.A00).A05().get(this.A01)).A04((int) (System.currentTimeMillis() / 1000));     // Catch: JSONException -> L6 InterruptedException -> L8
        C29510w.A00(this.A00).A07(this.A01);     // Catch: JSONException -> L6 InterruptedException -> L8
        C29510w.A00(this.A00).A06();     // Catch: JSONException -> L6 InterruptedException -> L8
        C29510w.A0C(this.A00);     // Catch: JSONException -> L6 InterruptedException -> L8
    L14:
        return;
    L13:
        return;
    L8:
        e = move-exception;
        C29510w.A02(this.A00).A07().A9a(r4, C8A.A1B, new C8B(e));
        return;
    L6:
        e = move-exception;
        this.A00.A0M();
        C29510w.A02(this.A00).A07().A9a(r4, C8A.A1A, new C8B(e));
    }
}
