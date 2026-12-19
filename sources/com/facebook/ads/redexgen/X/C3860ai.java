package com.facebook.ads.redexgen.X;

import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ai, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3860ai implements AnonymousClass15 {
    public static byte[] A07;
    public static String[] A08;
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ FO A04;
    public final /* synthetic */ C8Q A05;
    public final /* synthetic */ Runnable A06;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A07 = new byte[]{57, 46, 46, 51, 46, 67, 93, 73};
    }

    static {
        A08 = new String[]{"NdU3dTBV9vpPy6YybD2Qky8Xp9oiymUK", "iGXlqhzjj4re98AW13mRmUxQt0ip7heY", "i4JUsV98mtHDxTx4GI", "uX4rqc35PVKyGMlab4Ievks4AeXTKuCR", "rLO13ppjW7wMy", "YX8F9O1K3gbo5OniWABn3Un2bmHHQded", "vQnjhTu4uDmsPPd6tCmWM2PRV3nZ7tVA", "6doRqStA7fW6oocsKlayDSgQ6jqa5ScM"};
        A01();
    }

    public C3860ai(FO r2, Runnable r3, long r4, C8Q r6) {
        this.A04 = r2;
        this.A06 = r3;
        this.A03 = r4;
        this.A05 = r6;
        this.A02 = false;
        this.A01 = false;
        this.A00 = false;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass15
    public final void ACM(C3898bK r4) {
        if (this.A00 == true) goto L6;
        this.A00 = true;
        FO.A04(this.A04, this.A05.A03(C8U.A03), null);
    L6:
        if (this.A04.A06 == null) goto L9;
        this.A04.A06.A0C();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass15
    public final void ACN(C3898bK r5) {
        if (r5 == this.A04.A00) goto L5;
        return;
    L5:
        this.A04.A0F().removeCallbacks(this.A06);
        this.A04.A01 = r5;
        this.A04.A06.A0F(r5);
        if (this.A02 == true) goto L9;
        this.A02 = true;
        Map r3 = FO.A02(this.A04, this.A03);
        FO.A04(this.A04, this.A05.A03(C8U.A05), r3);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass15
    public final void ACO(C3898bK r7) {
        if (this.A01 == true) goto L9;
        this.A01 = true;
        FO r3 = this.A04;
        C8Q r5 = this.A05;
        C8U r4 = C8U.A04;
        String[] r2 = A08;
        String r1 = r2[3];
        String r6 = r2[0];
        if (r1.charAt(16) != r6.charAt(16)) goto L7;
        String[] r8 = A08;
        r8[3] = "w5hMaJohNUScvyTMb6YchiksjKW7iU2S";
        r8[0] = "lwejxTPFHVjkcDrib15s3w6szJ9sWeR6";
        FO.A04(r3, r5.A03(r4), null);
        goto L9
    L7:
        throw new RuntimeException();
    L9:
        this.A04.A0L();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass15
    public final void ACQ(C3898bK r6, C3386Jb r7) {
        if (r6 == this.A04.A00) goto L5;
        return;
    L5:
        this.A04.A0F().removeCallbacks(this.A06);
        this.A04.A0N(r6);
        if (this.A02 == true) goto L8;
        this.A02 = true;
        Map r4 = FO.A02(this.A04, this.A03);
        String r3 = String.valueOf(r7.A03().getErrorCode());
        r4.put(A00(0, 5, 58), r3);
        String r5 = String.valueOf(r7.A04());
        r4.put(A00(5, 3, 72), r5);
        FO.A04(this.A04, this.A05.A03(C8U.A05), r4);
    L8:
        this.A04.ABR(r7);
    }
}
