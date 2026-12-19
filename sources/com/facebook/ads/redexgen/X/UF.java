package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class UF implements L8 {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ UD A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 68);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{-32, -8, -22, -24, -8, -30};
    }

    static {
        A02 = new String[]{"XQ6pDaA1rZEM", "XoeGOYiSv0w2M1U1qXC2kK0WxpTFbq6C", "goNPtYs5sZFfNSJyOgs171oDuCl7t69H", "IBRmsKraW8ihcuaNuynFKjmRlH", "udOMyB", "k9bLdXox5SSCuqwZoRmzAy5kJm", "rLCACxpviKCtWgunDsmekf59Ef0kXw8R", "IiDilnQTvcIperbA6lCpmy3utrrmGEhT"};
        A01();
    }

    public UF(UD r1) {
        this.A00 = r1;
    }

    public /* synthetic */ UF(UD r1, UK r2) {
        this(r1);
    }

    @Override // com.facebook.ads.redexgen.X.L8
    public final void ABA() {
        this.A00.A0W.setToolbarActionMessage(A00(0, 0, 7));
        UD.A0P(this.A00);
        if (UD.A0a(this.A00) == true) goto L5;
    L8:
        this.A00.A0W.setToolbarActionMode(0);
        return;
    L5:
        if (UD.A0e(this.A00) == false) goto L8;
        this.A00.A0W.setToolbarActionMode(1);
    }

    @Override // com.facebook.ads.redexgen.X.L8
    public final void ACm(float r10) {
        UD.A0S(this.A00, (int) r10);
        if (UD.A0b(this.A00) == false) goto L25;
        boolean r5 = false;
        if (UD.A0c(this.A00) == false) goto L24;
        float r8 = 1.0f - (r10 / UD.A00(this.A00).A0x().A0D().A02());
        if (UD.A0d(this.A00) == false) goto L9;
    L19:
        UD.A0g(this.A00, false);
        String r7 = UD.A00(this.A00).A11().A02();
        String[] r2 = A02;
        if (r2[1].charAt(20) != r2[6].charAt(20)) goto L22;
        String[] r3 = A02;
        r3[0] = "16sMGD3KF8iI";
        r3[5] = "yItCOMUcMHVXea4ql8lykvs7qx";
        this.A00.A0W.setToolbarActionMessage(r7.replace(A00(0, 6, 65), String.valueOf((int) r10)));
    L11:
        this.A00.A0W.setProgress(100.0f * r8);
        float r1 = UD.A00(this.A00).A0x().A0D().A02() - r10;
        float percentageOfReward = UD.A00(this.A00).A0x().A0D().A03();
        if (r1 < percentageOfReward) goto L15;
        r5 = true;
    L15:
        if (UD.A0d(this.A00) == true) goto L26;
        if (r5 == false) goto L27;
        this.A00.A0W.setToolbarActionMode(1);
        return;
    L27:
        return;
    L26:
        return;
    L22:
        throw new RuntimeException();
    L9:
        if (r8 < 1.0f) goto L19;
        UD.A0g(this.A00, true);
        this.A00.A0W.setToolbarActionMessage(A00(0, 0, 7));
        goto L11
    L24:
        r8 = 1.0f - (r10 / UD.A00(this.A00).A0x().A0D().A03());
        goto L11
    L25:
        this.A00.A0W.setProgress(100.0f * (1.0f - (r10 / UD.A01(this.A00).A07())));
    }
}
