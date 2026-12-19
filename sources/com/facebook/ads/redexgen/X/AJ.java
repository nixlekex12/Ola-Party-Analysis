package com.facebook.ads.redexgen.X;

import java.util.ArrayList;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AJ {
    public static String[] A06;
    public AH A00;
    public AK A01;
    public AK A02;
    public boolean A03;
    public final AF A04;
    public final ArrayList<AK> A05;

    static {
        A06 = new String[]{"rmgpPCWB7BYHQ3azE8yCiRChgWLX4K1O", "ESYL8WQp59BjyyK9DI9xkUBJ1yOk4QLd", "YweXfGig2PVNilG2mJZlv3ovQAOkP8UY", "CAftEyLXQvcAYYqOnK17yfwScyM6Y9GQ", "5ZUx", "CHSAxwc6W9B6bhcUywJKjVUar2kzl0Sb", "G9dVYOs473", "8VVZpCzafohaQpJb3SOOvVZNRfYg5osa"};
    }

    public AJ() {
        this.A05 = new ArrayList();
        this.A04 = new AF();
        this.A00 = AH.A01;
    }

    private AK A00(AK r6, AH r7) {
        if (r7.A0E() == false) goto L5;
    L6:
        return r6;
    L5:
        if (this.A00.A0E() == true) goto L6;
        AH r4 = this.A00;
        int r3 = r6.A01.A02;
        if (A06[5].charAt(2) == 'm') goto L15;
        A06[3] = "6Z7kXvoTE0GMRlV8X7ahHWF28Ir1JA8U";
        Object uid = r4.A0A(r3, this.A04, true).A03;
        int newPeriodIndex = r7.A04(uid);
        if (newPeriodIndex != (-1)) goto L12;
        return r6;
    L12:
        int newWindowIndex = r7.A09(newPeriodIndex, this.A04).A00;
        return new AK(newWindowIndex, r6.A01.A00(newPeriodIndex));
    L15:
        throw new RuntimeException();
    }

    public static /* synthetic */ ArrayList A01(AJ r0) {
        return r0.A05;
    }

    private void A02() {
        if (this.A05.isEmpty() == true) goto L6;
        this.A01 = this.A05.get(0);
        return;
    }

    public final AK A03() {
        return this.A01;
    }

    public final AK A04() {
        if (this.A05.isEmpty() == false) goto L6;
        return null;
    L6:
        ArrayList<AK> r4 = this.A05;
        int r3 = r4.size() - 1;
        if (A06[3].charAt(28) == 'b') goto L10;
        String[] r2 = A06;
        r2[6] = "IuVtQJyFuB";
        r2[7] = "VEjGs0KHAo6Qkjlg0Fq6YAYYmbb9RMII";
        return r4.get(r3);
    L10:
        throw new RuntimeException();
    }

    public final AK A05() {
        if (this.A05.isEmpty() == false) goto L5;
    L8:
        return null;
    L5:
        if (this.A00.A0E() == true) goto L8;
        if (this.A03 == true) goto L8;
        return this.A05.get(0);
    }

    public final AK A06() {
        return this.A02;
    }

    public final C3276Eo A07(int r8) {
        C3276Eo r6 = null;
        AH r0 = this.A00;
        if (r0 == null) goto L16;
        int r5 = r0.A00();
        int periodIndex = 0;
    L6:
        if (periodIndex >= this.A05.size()) goto L16;
        AK mediaPeriod = this.A05.get(periodIndex);
        C3276Eo match = mediaPeriod.A01;
        int i = match.A02;
        if (i >= r5) goto L15;
        if (this.A00.A09(i, this.A04).A00 != r8) goto L15;
        if (r6 != null) goto L12;
        r6 = mediaPeriod.A01;
        goto L15
    L12:
        return null;
    L15:
        periodIndex = periodIndex + 1;
    L16:
        return r6;
    }

    public final void A08() {
        this.A03 = false;
        A02();
    }

    public final void A09() {
        this.A03 = true;
    }

    public final void A0A(int r1) {
        A02();
    }

    public final void A0B(int r3, C3276Eo r4) {
        this.A05.add(new AK(r3, r4));
        if (this.A05.size() == 1) goto L5;
        return;
    L5:
        if (this.A00.A0E() == true) goto L9;
        A02();
        return;
    }

    public final void A0C(int r3, C3276Eo r4) {
        AK r1 = new AK(r3, r4);
        this.A05.remove(r1);
        AK mediaPeriod = this.A02;
        if (r1.equals(mediaPeriod) == true) goto L5;
        return;
    L5:
        if (this.A05.isEmpty() == false) goto L9;
        AK mediaPeriod2 = null;
    L7:
        this.A02 = mediaPeriod2;
        return;
    L9:
        AK mediaPeriod3 = this.A05.get(0);
        mediaPeriod2 = mediaPeriod3;
        goto L7
    }

    public final void A0D(int r2, C3276Eo r3) {
        this.A02 = new AK(r2, r3);
    }

    public final void A0E(AH r4) {
        int r2 = 0;
    L3:
        int i = this.A05.size();
        if (r2 >= i) goto L6;
        ArrayList<AK> r1 = this.A05;
        r1.set(r2, A00(r1.get(r2), r4));
        r2 = r2 + 1;
        goto L3
    L6:
        AK r0 = this.A02;
        if (r0 == null) goto L9;
        this.A02 = A00(r0, r4);
    L9:
        this.A00 = r4;
        A02();
    }

    public final boolean A0F() {
        return this.A03;
    }
}
