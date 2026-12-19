package com.facebook.ads.redexgen.X;

import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class RR {
    public static byte[] A07;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public RI A05;
    public Map<String, String> A06;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 68);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A07 = new byte[]{49, 29, 4, 21, 17, 9, 17, 92, 14, 25, 8, 14, 21, 25, 15, 92, 17, 9, 15, 8, 92, 30, 25, 92, 30, 25, 8, 11, 25, 25, 18, 92, 77, 92, 29, 18, 24, 92, 77, 68};
    }

    public RR() {
        this.A04 = 60000;
        this.A03 = 100;
        this.A00 = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
        this.A02 = JosStatusCodes.RTN_CODE_COMMON_ERROR;
        this.A01 = 3;
        this.A06 = new HashMap();
    }

    public final RR A02(int r1) {
        this.A00 = r1;
        return this;
    }

    public final RR A03(int r4) {
        if (r4 < 1) goto L9;
        if (r4 > 18) goto L9;
        this.A01 = r4;
        return this;
    L9:
        throw new IllegalArgumentException(A00(0, 40, 56));
    }

    public final RR A04(int r1) {
        this.A02 = r1;
        return this;
    }

    public final RR A05(int r1) {
        this.A03 = r1;
        return this;
    }

    public final RR A06(int r1) {
        this.A04 = r1;
        return this;
    }

    public final RR A07(RI r1) {
        this.A05 = r1;
        return this;
    }

    public final RR A08(Map<String, String> requestHeaders) {
        this.A06 = requestHeaders;
        return this;
    }

    public final RS A09() {
        return new RS(this.A04, this.A00, this.A02, this.A03, this.A01, this.A06, this.A05, null);
    }
}
