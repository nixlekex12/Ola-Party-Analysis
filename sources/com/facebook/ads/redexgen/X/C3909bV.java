package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3909bV extends KT {
    public static byte[] A02;
    public final /* synthetic */ C29510w A00;
    public final /* synthetic */ JSONObject A01;

    static {
        A02();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 21);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A02 = new byte[]{7, 19, 4, 16, 20, 4, 15, 2, 24, 62, 2, 0, 17, 17, 8, 15, 6};
    }

    public C3909bV(C29510w r1, JSONObject r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        C29510w.A05(this.A00).await();     // Catch: JSONException -> L10 InterruptedException -> L12
        C29500v r2 = C29510w.A00(this.A00);     // Catch: JSONException -> L10 InterruptedException -> L12
        monitor-enter(r2);     // Catch: JSONException -> L10 InterruptedException -> L12
        C29510w.A00(this.A00).A0B(this.A01);     // Catch: Throwable -> L7
        C29510w.A06(this.A00).countDown();     // Catch: Throwable -> L7
        monitor-exit(r2);     // Catch: Throwable -> L7
    L19:
        return;
    L7:
        th = move-exception;
        throw th;     // Catch: JSONException -> L10 InterruptedException -> L12
    L12:
        e = move-exception;
        C29510w.A02(this.A00).A07().A9a(A00(0, 17, 116), C8A.A1B, new C8B(e));
        return;
    L10:
        e = move-exception;
        this.A00.A0M();
        C29510w.A02(this.A00).A07().A9a(A00(0, 17, 116), C8A.A1A, new C8B(e));
    }
}
