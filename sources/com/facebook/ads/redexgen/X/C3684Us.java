package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;
import org.json.JSONException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Us, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3684Us implements RL {
    public static byte[] A03;
    public final /* synthetic */ long A00;
    public final /* synthetic */ K1 A01;
    public final /* synthetic */ K4 A02;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 10);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A03 = new byte[]{103, 54, 102, 103, 100, 53, 105, 101, 109, 116, 104, 105, 98, 95, 68, 66, 87, 83, 78, 72, 73, 29, 7, 24, 46, 57, 61, 46, 57, 107, 46, 57, 57, 36, 57, 107, 36, 40, 40, 62, 57, 57, 46, 47, 108, 90, 77, 73, 90, 77, 31, 77, 90, 79, 83, 86, 90, 91, 31, 76, 74, 92, 92, 90, 76, 76, 89, 74, 83, 83, 70, 122, 123, 32, 124, 123, 41, 47, 75, 74, 103, 75, 73, 84, 72, 65, 80, 65, 95, 94, 117, 66, 66, 95, 66};
    }

    public C3684Us(K4 r1, K1 r2, long r3) {
        this.A02 = r1;
        this.A01 = r2;
        this.A00 = r3;
    }

    private final void A02(RX r14) {
        K0.A06(this.A01);
        RJ response = r14.A00();     // Catch: JSONException -> L14
        if (response == null) goto L12;
        String r7 = response.A69();     // Catch: JSONException -> L14
        K7 serverResponse = K4.A03(this.A02).A06(K4.A01(this.A02), r7, this.A00);     // Catch: JSONException -> L14
        if (serverResponse.A01() != K6.A03) goto L12;
        C3681Uo r2 = (C3681Uo) serverResponse;     // Catch: JSONException -> L14
        String r3 = r2.A04();     // Catch: JSONException -> L14
        AdErrorType r4 = AdErrorType.adErrorTypeFromCode(r2.A03(), AdErrorType.ERROR_MESSAGE);     // Catch: JSONException -> L14
        if (r3 != null) goto L10;
    L9:
        K4.A01(this.A02).A0E().A2v(C3438Lf.A01(K4.A00(this.A02)), r4.getErrorCode(), r7, r4.isPublicError());     // Catch: JSONException -> L14
        K4.A0G(this.A02, C3386Jb.A01(r4, r7));     // Catch: JSONException -> L14
        return;
    L10:
        r7 = r3;
    L12:
        AdErrorType r5 = AdErrorType.NETWORK_ERROR;
        String errorMessage = r14.getMessage();
        K4.A01(this.A02).A0E().A2v(C3438Lf.A01(K4.A00(this.A02)), r5.getErrorCode(), errorMessage, r5.isPublicError());
        K4.A0G(this.A02, C3386Jb.A01(r5, errorMessage));
        return;
    L14:
        e = move-exception;
        AdErrorType r6 = AdErrorType.NETWORK_ERROR;
        String errorMessage2 = r14.getMessage();
        K4.A01(this.A02).A0E().A2v(C3438Lf.A01(K4.A00(this.A02)), r6.getErrorCode(), A00(8, 15, 45) + e.getMessage(), r6.isPublicError());
        K4.A0G(this.A02, C3386Jb.A01(r6, errorMessage2));
    }

    @Override // com.facebook.ads.redexgen.X.RL
    public final void AB9(RJ r6) {
        String r4 = A00(44, 27, 53);
        String r3 = A00(0, 8, 90);
        AbstractC3399Jp.A05(A00(78, 10, 46), r4, r3);
        if (r6 == null) goto L6;
        String r5 = r6.A69();
        K0.A06(this.A01);
        K4.A0J(this.A02, r5, this.A00, this.A01);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.RL
    public final void ABS(Exception r10) {
        String r4 = A00(23, 21, 65);
        String r3 = A00(71, 7, 18);
        AbstractC3399Jp.A05(A00(88, 7, 58), r4, r3);
        if (RX.class.equals(r10.getClass()) == false) goto L6;
        A02((RX) r10);
        return;
    L6:
        AdErrorType r2 = AdErrorType.NETWORK_ERROR;
        String errorMessage = r10.getMessage();
        K4.A01(this.A02).A0E().A2v(C3438Lf.A01(K4.A00(this.A02)), r2.getErrorCode(), errorMessage, r2.isPublicError());
        K4.A0G(this.A02, C3386Jb.A01(r2, errorMessage));
    }
}
