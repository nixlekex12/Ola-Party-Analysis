package com.facebook.ads.redexgen.X;

import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3238Cp {
    public static String[] A04;
    public int A00;
    public int A01;
    public final int A02;
    public final byte[] A03;

    static {
        A04 = new String[]{"1Xip6MK3UX39SbdrhQxDlLsVDK2jyOlR", "AU2BHKQnn2fYqPG5g1tvrnNHtccLtsvW", "5fujN1flEc5Me9dyDOpwJW6OKLh1geLG", "d2hyRAFooTRyki1bdAaACMGjhokH1kbm", "1id0n4LmWumjAHQEVAwGAQFe8ZjykTcE", "nyz5FVBYTM1P8JU78hecVl8rttPnaVCa", "YJ", "Rq"};
    }

    public C3238Cp(byte[] r2) {
        this.A03 = r2;
        this.A02 = r2.length;
    }

    private void A00() {
        int r1 = this.A01;
        if (r1 < 0) goto L12;
        int r0 = this.A02;
        if (r1 < r0) goto L9;
        if (r1 != r0) goto L12;
        if (this.A00 != 0) goto L12;
    L9:
        boolean r2 = true;
    L10:
        AbstractC3336Ha.A04(r2);
        return;
    L12:
        r2 = false;
        goto L10
    }

    public final int A01() {
        return (this.A01 * 8) + this.A00;
    }

    public final int A02(int r7) {
        int bitsRead = this.A01;
        int tempByteOffset = this.A00;
        int tempByteOffset2 = Math.min(r7, 8 - tempByteOffset);
        int r4 = bitsRead + 1;
        int tempByteOffset3 = this.A03[bitsRead];
        int tempByteOffset4 = ((tempByteOffset3 & 255) >> this.A00) & (255 >> (8 - tempByteOffset2));
    L3:
        if (tempByteOffset2 >= r7) goto L5;
        int returnValue = this.A03[r4];
        tempByteOffset4 = tempByteOffset4 | ((returnValue & 255) << tempByteOffset2);
        tempByteOffset2 = tempByteOffset2 + 8;
        r4 = r4 + 1;
        goto L3
    L5:
        int returnValue2 = (-1) >>> (32 - r7);
        int tempByteOffset5 = tempByteOffset4 & returnValue2;
        A03(r7);
        return tempByteOffset5;
    }

    public final void A03(int r4) {
        int numBytes = r4 / 8;
        int r2 = this.A01 + numBytes;
        this.A01 = r2;
        int r1 = this.A00 + (r4 - (numBytes * 8));
        this.A00 = r1;
        if (r1 <= 7) goto L5;
        this.A01 = r2 + 1;
        this.A00 = r1 - 8;
    L5:
        A00();
        String[] r3 = A04;
        if (r3[6].length() != r3[7].length()) goto L8;
        A04[2] = "0KTU32mldvOu3DR9Ufqh7FWixRDNtvi7";
        return;
    L8:
        throw new RuntimeException();
    }

    public final boolean A04() {
        if ((((this.A03[this.A01] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> this.A00) & 1) != 1) goto L7;
        boolean returnValue = true;
    L5:
        A03(1);
        return returnValue;
    L7:
        returnValue = false;
        goto L5
    }
}
