package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.huawei.hms.android.HwBuildEx;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class XE extends AbstractC3237Co {
    public static byte[] A01;
    public static String[] A02;
    public static final int A03 = 0;
    public static final byte[] A04 = null;
    public boolean A00;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 10);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A01 = new byte[]{42, 21, 16, 22, 79, 91, 74, 71, 65, 1, 65, 94, 91, 93};
    }

    static {
        A02 = new String[]{"sf1snlIsJ6W0T2FnClxHrZdECoWprGfm", "N", "", "r2HEyqcTBk5ynLpIwHNeKGT5pvsr0hUz", "VJBF4MChRorpvGWaO0TH3IkbIinT6ci", "gVX", "V2gxFGplaBAwDTpDKBzIrO8nmlXbG3Ru", "XRqJkaMKHgiwUJro7qWKl9bCL3sckU6K"};
        A02();
        A03 = IF.A08(A01(0, 4, 111));
        A04 = new byte[]{79, 112, 117, 115, 72, 101, 97, 100};
    }

    public XE() {
    }

    private long A00(byte[] r8) {
        int frames = r8[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int toc = frames & 3;
        switch(toc) {
            case 0: goto L12;
            case 1: goto L11;
            case 2: goto L11;
            default: goto L4;
        };
    L4:
        int toc2 = r8[1];
        int r5 = toc2 & 63;
    L5:
        int frames2 = frames >> 3;
        int r6 = frames2 & 3;
        if (frames2 < 16) goto L14;
        if (A02[5].length() != 3) goto L10;
        A02[5] = "Fg3";
        int r4 = 2500 << r6;
    L24:
        return ((long) r5) * ((long) r4);
    L10:
        throw new RuntimeException();
    L14:
        if (frames2 < 12) goto L17;
        int toc3 = r6 & 1;
        r4 = HwBuildEx.VersionCodes.CUR_DEVELOPMENT << toc3;
        goto L24
    L17:
        if (A02[2].length() == 12) goto L26;
        A02[2] = "pnsJXiCpejNcXc3iNsNdzofu9hZ";
        if (r6 != 3) goto L21;
        r4 = 60000;
        goto L24
    L21:
        r4 = HwBuildEx.VersionCodes.CUR_DEVELOPMENT << r6;
        goto L24
    L26:
        throw new RuntimeException();
    L11:
        r5 = 2;
        goto L5
    L12:
        r5 = 1;
        goto L5
    }

    private void A03(List<byte[]> initializationData, int r6) {
        ByteBuffer r0 = ByteBuffer.allocate(8).order(ByteOrder.nativeOrder());
        initializationData.add(r0.putLong((((long) r6) * 1000000000) / 48000).array());
    }

    public static boolean A04(C3361Hz r4) {
        int r1 = r4.A04();
        byte[] r3 = A04;
        if (r1 >= r3.length) goto L5;
        return false;
    L5:
        byte[] r2 = new byte[r3.length];
        r4.A0c(r2, 0, r3.length);
        return Arrays.equals(r2, r3);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3237Co
    public final long A07(C3361Hz r3) {
        return A04(A00(r3.A00));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3237Co
    public final void A09(boolean r2) {
        super.A09(r2);
        if (r2 == false) goto L6;
        this.A00 = false;
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3237Co
    public final boolean A0A(C3361Hz r17, long r18, C3236Cn r20) throws IOException, InterruptedException {
        boolean r3 = true;
        if (this.A00 == true) goto L7;
        byte[] r4 = Arrays.copyOf(r17.A00, r17.A07());
        int r10 = r4[9] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r1 = ((r4[11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (r4[10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        ArrayList r12 = new ArrayList(3);
        r12.add(r4);
        A03(r12, r1);
        A03(r12, 3840);
        r20.A00 = Format.A07(null, A01(4, 10, 36), null, -1, -1, r10, 48000, r12, null, 0, null);
        this.A00 = true;
        return true;
    L7:
        if (r17.A08() != A03) goto L10;
    L8:
        r17.A0Y(0);
        return r3;
    L10:
        r3 = false;
        goto L8
    }
}
