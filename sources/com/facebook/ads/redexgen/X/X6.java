package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.util.Pair;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;
import java.util.Collections;
import okio.Segment;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class X6 implements InterfaceC3244Cy {
    public static byte[] A0H;
    public static String[] A0I;
    public static final byte[] A0J = null;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public long A06;
    public C4 A07;
    public C4 A08;
    public C4 A09;
    public String A0A;
    public boolean A0B;
    public boolean A0C;
    public final C3360Hy A0D;
    public final C3361Hz A0E;
    public final String A0F;
    public final boolean A0G;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0H, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 124);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A06() {
        A0H = new byte[]{-31, -43, 23, 42, 41, -43, 22, 40, 40, 42, 34, 30, 35, 28, -43, -10, -10, -8, -43, 1, -8, -29, -8, 27, 43, 42, 9, 28, 24, 27, 28, 41, -39, -6, 9, -6, -8, 9, -6, -7, -75, -10, 10, -7, -2, 4, -75, 4, -9, -1, -6, -8, 9, -75, 9, 14, 5, -6, -49, -75, 34, 49, 49, 45, 42, 36, 34, 53, 42, 48, 47, -16, 42, 37, -12, 0, 20, 3, 8, 14, -50, 12, 15, -45, 0, -52, 11, 0, 19, 12};
    }

    static {
        A0I = new String[]{"aRSbhnMLIcOzj", "ArMoJofeV0W2c5eK3C8YvO0k1qJSW4Bu", "08qFCQPWLGI3uv5FT5gA6GEjfGrW3Yqx", "08xirDFjjs8oqtTIfBkr", "oUVAEbDN9zve", "EoNb", "rtTHy9LVM9SlY", "UaKoPz55Hu2hTR949azFeJYsN1lXPKTw"};
        A06();
        A0J = new byte[]{73, 68, 51};
    }

    public X6(boolean r2) {
        this(r2, null);
    }

    public X6(boolean r3, String r4) {
        this.A0D = new C3360Hy(new byte[7]);
        this.A0E = new C3361Hz(Arrays.copyOf(A0J, 10));
        A03();
        this.A0G = r3;
        this.A0F = r4;
    }

    private void A01() throws C31699v {
        this.A0D.A07(0);
        if (this.A0C == true) goto L13;
        int r7 = this.A0D.A04(2) + 1;
        if (r7 == 2) goto L7;
        Log.w(A00(22, 10, 59), A00(32, 28, 25) + r7 + A00(0, 22, 57));
        r7 = 2;
    L7:
        int channelConfig = this.A0D.A04(4);
        this.A0D.A08(1);
        int audioObjectType = this.A0D.A04(3);
        byte[] audioSpecificConfig = AbstractC3340He.A07(r7, channelConfig, audioObjectType);
        Pair<Integer, Integer> r6 = AbstractC3340He.A03(audioSpecificConfig);
        Format r8 = Format.A07(this.A0A, A00(75, 15, 35), null, -1, -1, ((Integer) r6.second).intValue(), ((Integer) r6.first).intValue(), Collections.singletonList(audioSpecificConfig), null, 0, this.A0F);
        int audioObjectType2 = r8.A0C;
        this.A05 = 1024000000 / ((long) audioObjectType2);
        this.A09.A5n(r8);
        this.A0C = true;
    L8:
        this.A0D.A08(4);
        int r5 = (this.A0D.A04(13) - 2) - 5;
        if (this.A0B == false) goto L11;
        r5 = r5 - 2;
    L11:
        A07(this.A09, this.A05, 0, r5);
        return;
    L13:
        this.A0D.A08(10);
        goto L8
    }

    private void A02() {
        this.A08.AFR(this.A0E, 10);
        this.A0E.A0Y(6);
        A07(this.A08, 0, 10, this.A0E.A0D() + 10);
    }

    private void A03() {
        this.A03 = 0;
        this.A00 = 0;
        this.A01 = 256;
    }

    private void A04() {
        this.A03 = 2;
        this.A00 = 0;
    }

    private void A05() {
        this.A03 = 1;
        this.A00 = A0J.length;
        this.A02 = 0;
        this.A0E.A0Y(0);
    }

    private void A07(C4 r2, long r3, int r5, int r6) {
        this.A03 = 3;
        this.A00 = r5;
        this.A07 = r2;
        this.A04 = r3;
        this.A02 = r6;
    }

    private void A08(C3361Hz r9) {
        byte[] r7 = r9.A00;
        int r0 = r9.A06();
        int r6 = r9.A07();
    L3:
        if (r0 >= r6) goto L26;
        int r5 = r0 + 1;
        int r4 = r7[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int endOffset = this.A01;
        if (endOffset != 512) goto L16;
        if (r4 < 240) goto L16;
        if (r4 == 255) goto L16;
        if ((r4 & 1) != 0) goto L14;
        boolean r1 = true;
    L12:
        this.A0B = r1;
        A04();
        r9.A0Y(r5);
        return;
    L14:
        r1 = false;
    L16:
        switch((endOffset | r4)) {
            case 329: goto L22;
            case 511: goto L21;
            case 836: goto L20;
            case 1075: goto L24;
            default: goto L18;
        };
    L18:
        if (endOffset != 256) goto L19;
    L23:
        r0 = r5;
        goto L3
    L19:
        this.A01 = 256;
        r0 = r5 - 1;
        goto L3
    L20:
        this.A01 = Segment.SHARE_MINIMUM;
        goto L23
    L21:
        this.A01 = 512;
        goto L23
    L22:
        this.A01 = 768;
        goto L23
    L24:
        A05();
        r9.A0Y(r5);
        return;
    L26:
        r9.A0Y(r0);
    }

    private void A09(C3361Hz r8) {
        int r1 = Math.min(r8.A04(), this.A02 - this.A00);
        this.A07.AFR(r8, r1);
        int bytesToRead = this.A00 + r1;
        this.A00 = bytesToRead;
        int r4 = this.A02;
        if (bytesToRead != r4) goto L6;
        this.A07.AFS(this.A06, 1, r4, 0, null);
        this.A06 += this.A04;
        A03();
        return;
    }

    private boolean A0A(C3361Hz r3, byte[] r4, int r5) {
        int r1 = Math.min(r3.A04(), r5 - this.A00);
        int bytesToRead = this.A00;
        r3.A0c(r4, bytesToRead, r1);
        int bytesToRead2 = this.A00;
        int bytesToRead3 = bytesToRead2 + r1;
        this.A00 = bytesToRead3;
        if (bytesToRead3 != r5) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void A4R(C3361Hz r3) throws C31699v {
    L3:
        if (r3.A04() <= 0) goto L19;
        switch(this.A03) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L9;
            case 3: goto L7;
            default: goto L3;
        };
    L7:
        A09(r3);
        goto L3
    L9:
        if (this.A0B == false) goto L14;
        int r1 = 7;
    L12:
        if (A0A(r3, this.A0D.A00, r1) == false) goto L3;
        A01();
        goto L3
    L14:
        r1 = 5;
        goto L12
    L16:
        if (A0A(r3, this.A0E.A00, 10) == false) goto L3;
        A02();
        goto L3
    L18:
        A08(r3);
        goto L3
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void A4p(InterfaceC3220Bu r6, DC r7) {
        r7.A05();
        this.A0A = r7.A04();
        this.A09 = r6.AGi(r7.A03(), 1);
        if (this.A0G == false) goto L8;
        r7.A05();
        C4 r4 = r6.AGi(r7.A03(), 4);
        this.A08 = r4;
        if (A0I[4].length() != 12) goto L7;
        A0I[5] = "GBp";
        r4.A5n(Format.A0B(r7.A04(), A00(60, 15, 69), null, -1, null));
        return;
    L7:
        throw new RuntimeException();
    L8:
        this.A08 = new C3752Xl();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void ADs() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void ADt(long r1, boolean r3) {
        this.A06 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void AFg() {
        A03();
    }
}
