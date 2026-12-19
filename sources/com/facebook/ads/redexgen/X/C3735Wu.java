package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3735Wu implements InterfaceC3218Bs {
    public static String[] A08;
    public static final InterfaceC3221Bv A09 = null;
    public long A00;
    public InterfaceC3220Bu A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final SparseArray<D5> A05;
    public final C3361Hz A06;
    public final IB A07;

    static {
        A08 = new String[]{"pV6afMZIVEGTOqSkK4PJAxqV3cRTXe0d", "IAHwWl6p9dkO64XBfZ0QYdoG1FARrH3l", "8O8qDLmpQAmlCV9yXa4a4pqjSYQFT4zH", "zdF1gQZIlZar6BQddk1LhfG9pE3e2nBq", "3CFwU8lFm", "v9T9Lg78nTaSAiVLG9Jw7rJGA2UCfL0z", "6lAaLpwrnWkg", "Pzi"};
        A09 = new C3736Wv();
    }

    public C3735Wu() {
        this(new IB(0));
    }

    public C3735Wu(IB r3) {
        this.A07 = r3;
        this.A06 = new C3361Hz(4096);
        this.A05 = new SparseArray();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final void A8o(InterfaceC3220Bu r4) {
        this.A01 = r4;
        r4.AFi(new C3750Xj(-9223372036854775807L));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final int AEH(InterfaceC3219Bt r10, C3223Bz r11) throws IOException, InterruptedException {
        if (r10.ADw(this.A06.A00, 0, 4, true) == true) goto L5;
        return -1;
    L5:
        this.A06.A0Y(0);
        int r1 = this.A06.A08();
        if (r1 != 441) goto L9;
        return -1;
    L9:
        if (r1 != 442) goto L13;
        r10.ADv(this.A06.A00, 0, 10);
        this.A06.A0Y(9);
        int nextStartCode = this.A06.A0E();
        r10.AGP((nextStartCode & 7) + 14);
        return 0;
    L13:
        if (r1 != 443) goto L18;
        r10.ADv(this.A06.A00, 0, 2);
        this.A06.A0Y(0);
        int nextStartCode2 = this.A06.A0I();
        int r4 = nextStartCode2 + 6;
        if (A08[7].length() == 22) goto L53;
        String[] r2 = A08;
        r2[5] = "HKquBkRqV5bg6e7zOk5qC1bF2o25gd0c";
        r2[0] = "faW9VDigV6ilhrF8PW3drZ4wwMfODA0N";
        r10.AGP(r4);
        return 0;
    L53:
        throw new RuntimeException();
    L18:
        int nextStartCode3 = r1 & (-256);
        if ((nextStartCode3 >> 8) == 1) goto L22;
        r10.AGP(1);
        return 0;
    L22:
        int r7 = r1 & 255;
        D5 r5 = this.A05.get(r7);
        if (this.A02 == true) goto L40;
        if (r5 != null) goto L31;
        InterfaceC3244Cy elementaryStreamReader = null;
        if (r7 != 189) goto L47;
        elementaryStreamReader = new X9();
        this.A03 = true;
        this.A00 = r10.A7i();
    L28:
        if (elementaryStreamReader == null) goto L31;
        DC r3 = new DC(r7, 256);
        elementaryStreamReader.A4p(this.A01, r3);
        r5 = new D5(elementaryStreamReader, this.A07);
        this.A05.put(r7, r5);
        goto L31
    L47:
        if ((r7 & 224) != 192) goto L50;
        elementaryStreamReader = new C3738Wx();
        this.A03 = true;
        this.A00 = r10.A7i();
        goto L28
    L50:
        if ((r7 & 240) != 224) goto L28;
        elementaryStreamReader = new X2();
        this.A04 = true;
        this.A00 = r10.A7i();
    L31:
        if (this.A03 == true) goto L33;
    L45:
        long r0 = 1048576;
    L36:
        if (r10.A7i() <= r0) goto L40;
        this.A02 = true;
        InterfaceC3220Bu r6 = this.A01;
        if (A08[6].length() == 7) goto L53;
        A08[4] = "xdmI1xGjCkbROfx6HlMFi8Q1HtnAUXbK";
        r6.A5Y();
        goto L40
    L33:
        if (this.A04 == false) goto L45;
        r0 = this.A00 + 8192;
    L40:
        r10.ADv(this.A06.A00, 0, 2);
        this.A06.A0Y(0);
        int nextStartCode4 = this.A06.A0I();
        int r8 = nextStartCode4 + 6;
        if (r5 != null) goto L44;
        r10.AGP(r8);
    L43:
        return 0;
    L44:
        this.A06.A0W(r8);
        r10.readFully(this.A06.A00, 0, r8);
        this.A06.A0Y(6);
        r5.A03(this.A06);
        C3361Hz r9 = this.A06;
        int nextStartCode5 = r9.A05();
        r9.A0X(nextStartCode5);
        goto L43
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final void AFh(long r3, long r5) {
        this.A07.A08();
        int r1 = 0;
    L3:
        int i = this.A05.size();
        if (r1 >= i) goto L6;
        this.A05.valueAt(r1).A02();
        r1 = r1 + 1;
        goto L3
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final boolean AGR(InterfaceC3219Bt r11) throws IOException, InterruptedException {
        byte[] r5 = new byte[14];
        r11.ADv(r5, 0, 14);
        if (442 == (((((r5[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((r5[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r5[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | (r5[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED))) goto L6;
        return false;
    L6:
        if ((r5[4] & 196) == 68) goto L9;
        return false;
    L9:
        if ((r5[6] & 4) == 4) goto L11;
        return false;
    L11:
        int r7 = r5[8] & 4;
        if (A08[4].length() == 31) goto L19;
        A08[6] = "Yb1F33WkxQfWiaSVh137";
        if (r7 == 4) goto L16;
        return false;
    L16:
        String[] r2 = A08;
        String r1 = r2[5];
        String r3 = r2[0];
        if (r1.charAt(30) != r3.charAt(30)) goto L19;
        String[] r4 = A08;
        r4[2] = "0jRSG84WTzZndWahG37MGXBabYk0DmjV";
        r4[3] = "QaZZpRdUVGXpS1N3yC2DPVE3W204sMee";
        if ((r5[9] & 1) == 1) goto L24;
        return false;
    L24:
        if ((r5[12] & 3) == 3) goto L26;
        return false;
    L26:
        int packStuffingLength = r5[13] & 7;
        r11.A3W(packStuffingLength);
        r11.ADv(r5, 0, 3);
        int packStuffingLength2 = r5[0];
        int r6 = (packStuffingLength2 & 255) << 16;
        int packStuffingLength3 = r5[1];
        int r8 = r6 | ((packStuffingLength3 & 255) << 8);
        int packStuffingLength4 = r5[2];
        if (1 != ((packStuffingLength4 & 255) | r8)) goto L30;
        return true;
    L30:
        return false;
    L19:
        throw new RuntimeException();
    }
}
