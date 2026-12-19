package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;
import java.util.Map;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3861aj extends KT {
    public static byte[] A05;
    public static String[] A06;
    public final /* synthetic */ long A00;
    public final /* synthetic */ C3898bK A01;
    public final /* synthetic */ C29761v A02;
    public final /* synthetic */ FO A03;
    public final /* synthetic */ C8Q A04;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A05, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A06;
        String r1 = r2[1];
        String r0 = r2[7];
        if (r1.length() == r0.length()) goto L11;
        A06[2] = "zvIoaGxek6NRisBEUIKkM8UdU9N5bmYn";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 50);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A02() {
        A05 = new byte[]{33, 61, 19, 54, 51, 34, 38, 55, 32, 114, 38, 59, Utf8.REPLACEMENT_BYTE, 55, 61, 39, 38, 124, 90, 77, 77, 80, 77, 36, 58, 46, 119, 106, 110, 102, 108, 118, 119};
        if (A06[4].charAt(21) == 'x') goto L7;
        A06[2] = "OuAVUMSSWbttlxL4z5HkeS5T535dgvDy";
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A06 = new String[]{"Gpv8eHHTEOtePQmo1OD6muRo415gTvmp", "m8VLVbL9uinkegCEMoYL3DBV4Qd", "9DesmfPYImwpHbFMCkN8D4N2A0eEtTnA", "p6qK7niiHhY9MGJ6cPP69YBKuDETC8Y4", "5iURk91XNbuPvrJWt8OL2zSUhjl2Moa0", "44pBDqZwGccZEwpE1ClPCXXxeIB", "3LUdHIp1lrC6CN8jsqyi77AXm4NZ0z", "iLxtTrJV"};
        A02();
    }

    public C3861aj(FO r1, C29761v r2, C3898bK r3, long r4, C8Q r6) {
        this.A03 = r1;
        this.A02 = r2;
        this.A01 = r3;
        this.A00 = r4;
        this.A04 = r6;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        this.A03.A0Q(this.A02);
        this.A03.A0N(this.A01);
        Map r4 = FO.A02(this.A03, this.A00);
        r4.put(A00(18, 5, 13), A00(0, 2, 62));
        r4.put(A00(23, 3, 123), A00(26, 7, 49));
        FO.A04(this.A03, this.A04.A03(C8U.A05), r4);
        this.A03.ABR(new C3386Jb(AdErrorType.NETWORK_ERROR, A00(2, 16, 96)));
    }
}
