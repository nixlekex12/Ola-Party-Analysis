package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class XH extends AbstractC3237Co {
    public static byte[] A02;
    public static String[] A03;
    public XI A00;
    public C3348Hm A01;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 12);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A02 = new byte[]{-97, -77, -94, -89, -83, 109, -92, -86, -97, -95};
    }

    static {
        A03 = new String[]{"8dTWvXK8tch0WiEnFvHb8QUOTjgSOqY9", "GP5XsFGUIcP3F8wb7eo6", "CqCUMDrIKsNfOt03xA9INRdZ8", "ntm6pkiJXJn0b4vYMFRbAtYqalurqDmt", "MKNWZ4ceQqyXKZHhShlPBWdiS", "qmQfSGtBK4Bh2Swsb", "DS4", "jEA"};
        A03();
    }

    public XH() {
    }

    private int A00(C3361Hz r6) {
        int r4 = (r6.A00[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 4;
        switch(r4) {
            case 1: goto L24;
            case 2: goto L18;
            case 3: goto L18;
            case 4: goto L18;
            case 5: goto L18;
            case 6: goto L8;
            case 7: goto L8;
            case 8: goto L6;
            case 9: goto L6;
            case 10: goto L6;
            case 11: goto L6;
            case 12: goto L6;
            case 13: goto L6;
            case 14: goto L6;
            case 15: goto L6;
            default: goto L4;
        };
    L4:
        return -1;
    L6:
        int blockSizeCode = 256 << (r4 - 8);
        return blockSizeCode;
    L8:
        r6.A0Z(4);
        r6.A0O();
        String[] r2 = A03;
        String r1 = r2[3];
        String r3 = r2[0];
        int r5 = r1.charAt(11);
        int blockSizeCode2 = r3.charAt(11);
        if (r5 != blockSizeCode2) goto L11;
        String[] r7 = A03;
        r7[6] = "ycs";
        r7[7] = "AJV";
        if (r4 != 6) goto L17;
        int value = r6.A0E();
    L15:
        r6.A0Y(0);
        int blockSizeCode3 = value + 1;
        return blockSizeCode3;
    L17:
        value = r6.A0I();
        goto L15
    L11:
        throw new RuntimeException();
    L18:
        int r8 = r4 - 2;
        String[] r9 = A03;
        String r10 = r9[3];
        String r11 = r9[0];
        int r12 = r10.charAt(11);
        int blockSizeCode4 = r11.charAt(11);
        if (r12 == blockSizeCode4) goto L22;
        String[] r13 = A03;
        r13[6] = "ZGd";
        r13[7] = "V9k";
        return 576 << r8;
    L22:
        A03[1] = "m7WV3F64xJdvTLT";
        return 576 << r8;
    L24:
        return 192;
    }

    public static /* synthetic */ C3348Hm A01(XH r0) {
        return r0.A01;
    }

    public static boolean A04(C3361Hz r4) {
        if (r4.A04() >= 5) goto L5;
    L10:
        return false;
    L5:
        if (r4.A0E() != 127) goto L10;
        if (r4.A0M() != 1179402563) goto L10;
        return true;
    }

    public static boolean A05(byte[] r3) {
        if (r3[0] != (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3237Co
    public final long A07(C3361Hz r3) {
        if (A05(r3.A00) == true) goto L7;
        return -1;
    L7:
        return A00(r3);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3237Co
    public final void A09(boolean r2) {
        super.A09(r2);
        if (r2 == false) goto L6;
        this.A01 = null;
        this.A00 = null;
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3237Co
    public final boolean A0A(C3361Hz r17, long r18, C3236Cn r20) throws IOException, InterruptedException {
        byte[] r2 = r17.A00;
        if (this.A01 != null) goto L8;
        this.A01 = new C3348Hm(r2, 17);
        byte[] r3 = Arrays.copyOfRange(r2, 9, r17.A07());
        r3[4] = -128;
        List r12 = Collections.singletonList(r3);
        r20.A00 = Format.A07(null, A02(0, 10, 50), null, -1, this.A01.A00(), this.A01.A01, this.A01.A06, r12, null, 0, null);
        return true;
    L8:
        if ((r2[0] & 127) != 3) goto L11;
        XI r0 = new XI(this);
        this.A00 = r0;
        r0.A01(r17);
        return true;
    L11:
        if (A05(r2) == false) goto L21;
        XI r5 = this.A00;
        if (A03[5].length() != 17) goto L15;
        A03[1] = "qWJSCS9yuHod5mMI2FbA5J9U";
        if (r5 == null) goto L19;
        r5.A00(r18);
        r20.A01 = this.A00;
    L19:
        return false;
    L15:
        throw new RuntimeException();
    L21:
        return true;
    }
}
