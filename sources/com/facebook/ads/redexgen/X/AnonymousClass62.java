package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.62, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass62 {
    public static byte[] A07;
    public static String[] A08;
    public final Handler A00;
    public final AnonymousClass61 A01;
    public final C30856c A02;
    public final String A03;
    public final String A04;
    public final JSONObject A05;
    public final boolean A06;

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 52);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A07() {
        A07 = new byte[]{72, 90, 90, 76, 93, 90, 78, 65, 68, 77, 105, 109, 97, 103, 101, 0, 31, 18, 19, 25};
    }

    static {
        A08 = new String[]{"QC6ROF3GbFPL6U2BchtfuOIlWA", "mAXyphBg0ZoA2", "nmk1i7vNQUMlLTVPnMJLcVhB6M", "xf2dPS9SncVtV17kxTxgHOfrSuJpis3", "Y24xgR3", "pU5dMF2zEzzc2yzou8JPWDE5BQxzeO1x", "dnQEZ1usH0f6s5VsA3sVBX2XHmBfQenJ", "5qnsTvKOcggfe9NlhRnI8aAzom1PIzJ"};
        A07();
    }

    public AnonymousClass62(C30856c r3, JSONObject r4, String r5, String r6, boolean r7, AnonymousClass61 r8) {
        this.A02 = r3;
        this.A05 = r4;
        this.A03 = r5;
        this.A04 = r6;
        if (r7 == true) goto L5;
    L9:
        boolean r0 = false;
    L7:
        this.A06 = r0;
        this.A01 = r8;
        this.A00 = new Handler(Looper.getMainLooper());
        return;
    L5:
        if (A0A(r4) == false) goto L9;
        r0 = true;
        goto L7
    }

    public static /* synthetic */ Handler A00(AnonymousClass62 r0) {
        return r0.A00;
    }

    public static /* synthetic */ AnonymousClass61 A01(AnonymousClass62 r0) {
        return r0.A01;
    }

    public static /* synthetic */ C30856c A02(AnonymousClass62 r0) {
        return r0.A02;
    }

    public static /* synthetic */ String A04(AnonymousClass62 r0) {
        return r0.A04;
    }

    public static /* synthetic */ String A05(AnonymousClass62 r0) {
        return r0.A03;
    }

    public static /* synthetic */ JSONObject A06(AnonymousClass62 r0) {
        return r0.A05;
    }

    public static /* synthetic */ void A08(AnonymousClass62 r0, boolean r1, AnonymousClass60 r2) {
        r0.A09(r1, r2);
    }

    private void A09(boolean r8, AnonymousClass60 r9) {
        String r3 = A03(6, 4, 28);
        String r4 = A03(15, 5, 66);
        String r1 = A03(10, 5, 52);
        if (r8 == false) goto L17;
        boolean r5 = r1.equals(r9.A02);
        if (A08[6].charAt(22) == 'q') goto L26;
        String[] r2 = A08;
        r2[3] = "Ngd5gA2SMQ4Pqx2mjoy1oHjbJUKCicI";
        r2[7] = "LorLYeRbgteEMpgZiQ82pTGbH7n24yI";
        if (r5 == false) goto L11;
        this.A02.A0c(new C30836a(r9.A03, -1, -1, this.A04, this.A03));
        return;
    L11:
        if (r4.equals(r9.A02) == false) goto L14;
        this.A02.A0Z(new C6Y(r9.A03, this.A04, this.A03));
        return;
    L14:
        if (r3.equals(r9.A02) == false) goto L28;
        this.A02.A0Y(new C6Y(r9.A03, this.A04, this.A03));
        return;
    L28:
        return;
    L26:
        throw new RuntimeException();
    L17:
        if (r1.equals(r9.A02) == false) goto L20;
        this.A02.A0b(new C30836a(r9.A03, -1, -1, this.A04, this.A03));
        return;
    L20:
        if (r4.equals(r9.A02) == false) goto L23;
        this.A02.A0a(new C6Y(r9.A03, this.A04, this.A03));
        return;
    L23:
        if (r3.equals(r9.A02) == false) goto L32;
        this.A02.A0X(new C6Y(r9.A03, this.A04, this.A03));
        return;
    }

    public static boolean A0A(JSONObject r3) {
        if (r3 != null) goto L4;
    L7:
        return false;
    L4:
        if (r3.has(A03(0, 6, 29)) == false) goto L7;
        return true;
    }

    public final void A0B() {
        if (this.A06 == true) goto L5;
        this.A01.AAm();
    L5:
        ExecutorC3452Lt.A06.execute(new Z5(this));
    }
}
