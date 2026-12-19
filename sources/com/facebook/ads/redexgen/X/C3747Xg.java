package com.facebook.ads.redexgen.X;

import android.util.Pair;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3747Xg extends C6 {
    public static byte[] A03;
    public static String[] A04;
    public static final int[] A05 = null;
    public int A00;
    public boolean A01;
    public boolean A02;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A03, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A04[6].charAt(5) != 'f') goto L6;
        String[] r2 = A04;
        r2[0] = "nNsRewLEUEMjLhcIGLcqJY6DWywwxHcp";
        r2[3] = "fafmuFk897DEXRggqTinAcDDyPNFBZka";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) - 126);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A01() {
        A03 = new byte[]{39, 91, 74, 79, 85, 6, 76, 85, 88, 83, 71, 90, 6, 84, 85, 90, 6, 89, 91, 86, 86, 85, 88, 90, 75, 74, 32, 6, 48, 68, 51, 56, 62, -2, 54, 6, 0, 0, -4, 48, 59, 48, 70, -33, -13, -30, -25, -19, -83, -27, -75, -81, -81, -85, -21, -22, -33, -11, -24, -4, -21, -16, -10, -74, -12, -9, -69, -24, -76, -13, -24, -5, -12, 41, 61, 44, 49, 55, -9, 53, 56, 45, 47};
    }

    static {
        A04 = new String[]{"NGxGYCc4p5LcUzQMJWyw5DiDSRjOQe9F", "UCFVtk8FFiQwlTHXhlKlMorjx3xQRwUs", "gTYsvz0mqVjOzoMK", "3KonftsBU2Jf7i08alR6FL8DBvSTG56H", "D2cphfoCJeCyY12qt8LourkPjJ4neP20", "nKjfLlw2BnKut4cvipNa", "Z1RdCfwuszFRU44UcECPMtJ2BxVCI0wR", ""};
        A01();
        A05 = new int[]{5512, 11025, 22050, 44100};
    }

    public C3747Xg(C4 r1) {
        super(r1);
    }

    @Override // com.facebook.ads.redexgen.X.C6
    public final void A0B(C3361Hz r19, long r20) throws C31699v {
        if (this.A00 != 2) goto L6;
        int r10 = r19.A04();
        this.A00.AFR(r19, r10);
        this.A00.AFS(r20, 1, r10, 0, null);
        return;
    L6:
        int r6 = r19.A0E();
        if (A04[2].length() != 16) goto L9;
        A04[7] = "";
        if (r6 != 0) goto L16;
        if (this.A01 == true) goto L16;
        byte[] r7 = new byte[r19.A04()];
        r19.A0c(r7, 0, r7.length);
        Pair<Integer, Integer> audioParams = AbstractC3340He.A03(r7);
        Format r1 = Format.A07(null, A00(58, 15, 9), null, -1, -1, ((Integer) audioParams.second).intValue(), ((Integer) audioParams.first).intValue(), Collections.singletonList(r7), null, 0, null);
        this.A00.A5n(r1);
        this.A01 = true;
        return;
    L16:
        if (this.A00 != 10) goto L18;
        if (r6 == 1) goto L18;
        return;
    L18:
        int r11 = r19.A04();
        this.A00.AFR(r19, r11);
        this.A00.AFS(r20, 1, r11, 0, null);
        return;
    L9:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.C6
    public final boolean A0C(C3361Hz r18) throws C3743Xc {
        if (this.A02 == true) goto L32;
        int r5 = r18.A0E();
        if (A04[2].length() != 16) goto L7;
        A04[5] = "dXuDB62giJCeOUzZyzuh";
        int r4 = (r5 >> 4) & 15;
        this.A00 = r4;
        if (r4 != 2) goto L13;
        this.A00.A5n(Format.A07(null, A00(73, 10, 74), null, -1, -1, 1, A05[(r5 >> 2) & 3], null, null, 0, null));
        this.A01 = true;
    L11:
        this.A02 = true;
    L34:
        return true;
    L13:
        if (r4 != 7) goto L15;
    L16:
        if (r4 != 7) goto L27;
        String r6 = A00(28, 15, 81);
    L18:
        int r7 = r5 & 1;
        if (A04[1].charAt(9) == '8') goto L24;
        A04[2] = "aabLL8EV5C3yGzSa";
        if (r7 != 1) goto L26;
    L22:
        int r12 = 2;
    L23:
        Format format = Format.A06(null, r6, null, -1, -1, 1, JosStatusCodes.RTN_CODE_COMMON_ERROR, r12, null, null, 0, null);
        this.A00.A5n(format);
        this.A01 = true;
    L26:
        r12 = 3;
        goto L23
    L24:
        if (r7 != 1) goto L26;
    L27:
        r6 = A00(43, 15, 0);
        goto L18
    L15:
        if (r4 == 8) goto L16;
        if (r4 == 10) goto L11;
        throw new C3743Xc(A00(0, 28, LocationRequest.PRIORITY_LOW_POWER) + this.A00);
    L7:
        throw new RuntimeException();
    L32:
        if (A04[4].charAt(28) == 'G') goto L7;
        A04[1] = "XJizbdJnEvbAe8rCZCbZRYx6n8uD67e5";
        r18.A0Z(1);
        goto L34
    }
}
