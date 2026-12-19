package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import okio.Segment;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3913bZ extends AbstractC29370h {
    public static String A03;
    public static String A04;
    public static String A05;
    public static byte[] A06;
    public static String[] A07;
    public final boolean A00;
    public final C29430o A01;
    public final boolean A02;

    public static String A0A(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A06, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L11;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 30);
        if (A07[3].charAt(0) != '7') goto L8;
        A07[5] = "PWjD";
        r7 = r7 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r6);
    }

    public static void A0B() {
        A06 = new byte[]{93, 114, 119, 125, 117, 62, 114, 113, 121, 121, 123, 122, 68, 75, 65, 87, 74, 76, 65, 11, 76, 75, 81, 64, 75, 81, 11, 68, 70, 81, 76, 74, 75, 11, 115, 108, 96, 114, 24, 27, 25, 17, 37, 14, 19, 23, 31, 46, 39, 35, 52, 39, 29, 54, 43, 47, 39, 11, 17, 16, 7, 11, 9, 1, 37, 35, 53, 53, 51, 37, 37, 76, 87, 80, 79, 92, 75, 74, 88, 85, 102, 85, 80, 87, 82, 89, 95, 73, 94, 115, 88, 94, 77, 79, 71, 73, 94, 115, 69, 95, 115, 66, 67, 88, 115, 66, 89, 64, 64, 75, 93, 72, 95, 84, 99, 93, 82, 88, 99, 94, 78, 83, 75, 79, 89};
    }

    public abstract EnumC29360g A0D();

    static {
        A07 = new String[]{"1", "OJ2IOsbUnCKybSqk53zM3JXcifahO", "e4RldewFXKwYCBzcZ5CwWZ5XjhlRHNiJ", "729G42gqUNiz5ZAUAxRhvFZ2YWMhTd0L", "J1Ql0tv9onNfDvsMKNTgjNyaDa6Pnzub", "9fBm", "mbPUpspz4Nj5AFGqwEe2w9x9WWs", "2uSYGuFAJgr"};
        A0B();
        A03 = A0A(64, 7, 72);
        A04 = A0A(85, 24, 50);
        A05 = A0A(109, 16, 34);
    }

    public AbstractC3913bZ(C3780Yn r8, J2 r9, String r10, C29430o r11, boolean r12) {
        this(r8, r9, r10, r11, r12, false);
    }

    public AbstractC3913bZ(C3780Yn r1, J2 r2, String r3, C29430o r4, boolean r5, boolean r6) {
        super(r1, r2, r3);
        this.A01 = r4;
        this.A02 = r5;
        this.A00 = r6;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29370h
    public final EnumC29360g A0C() {
        C29430o r1 = this.A01;
        if (r1 == null) goto L6;
        r1.A07(this.A02);
    L6:
        if (C3502Nr.A03(this.A00) == false) goto L10;
        return EnumC29360g.A05;
    L10:
        return A0D();
    }

    public final void A0E(Map<String, String> extraData, EnumC29360g r9) {
        if (TextUtils.isEmpty(this.A02) == false) goto L5;
    L24:
        L4.A02(this.A00, A0A(0, 12, 0));
        return;
    L5:
        if ((this instanceof C3294Fg) == false) goto L32;
        this.A01.AA8(this.A02, extraData);
    L7:
        boolean r4 = EnumC29360g.A02(r9);
        if (A07[1].length() == 32) goto L37;
        A07[0] = "X";
        if (this.A01 == null) goto L31;
        boolean r3 = true;
    L12:
        boolean isError = C3369Ih.A20(this.A00);
        if (isError == false) goto L15;
        Map<String, String> navigationDataMap = new HashMap();
        boolean isError2 = !r4;
        navigationDataMap.put(A03, Boolean.toString(isError2));
        navigationDataMap.put(A04, Boolean.toString(r3));
        String r1 = A05;
        boolean isError3 = this.A00;
        navigationDataMap.put(r1, Boolean.toString(isError3));
        this.A01.A9s(this.A02, navigationDataMap);
    L15:
        C29430o r0 = this.A01;
        if (r0 == null) goto L30;
        r0.A06(r9);
        if (A07[6].length() == 8) goto L27;
        A07[6] = "4hYdj7INWre5bef3R1byHGHBMmQCX";
        if (r4 == false) goto L24;
    L21:
        C29430o r5 = this.A01;
        if (A07[6].length() == 8) goto L26;
        String[] r2 = A07;
        r2[2] = "42brCgECckKxVuTsLxKp6fXlInYi7mUj";
        r2[4] = "SJ7s8Rg0tKhfkKPQamVQVBa2w2xrx0QV";
        r5.A05();
        goto L24
    L26:
        r5.A05();
        goto L24
    L27:
        A07[5] = "IMSq";
        if (r4 == false) goto L24;
    L30:
        HashMap r6 = new HashMap();
        r6.put(A0A(47, 10, 92), Long.toString(-1));
        r6.put(A0A(38, 9, 100), Long.toString(-1));
        r6.put(A0A(57, 7, 122), EnumC29360g.A04.name());
        this.A01.AA9(this.A02, r6);
        goto L24
    L31:
        r3 = false;
        goto L12
    L37:
        throw new RuntimeException();
    L32:
        J2 r7 = this.A01;
        String r8 = this.A02;
        if (A07[6].length() == 8) goto L35;
        A07[5] = "D2ZF";
        r7.A9j(r8, extraData);
        goto L7
    L35:
        r7.A9j(r8, extraData);
        goto L7
    }

    public final boolean A0F(Uri r5) {
        String r3 = r5.getQueryParameter(A0A(71, 14, 39));     // Catch: C3416Kh -> L9
        boolean redirectedToApp = TextUtils.isEmpty(r3);     // Catch: C3416Kh -> L9
        if (redirectedToApp == true) goto L13;
        Intent r1 = new Intent(A0A(12, 26, 59), AbstractC3431Ky.A00(r3));     // Catch: C3416Kh -> L9
        r1.addFlags(268435456);     // Catch: C3416Kh -> L9
        if (Build.VERSION.SDK_INT < 30) goto L8;
        r1.addFlags(Segment.SHARE_MINIMUM);     // Catch: C3416Kh -> L9
    L8:
        return C3418Kj.A0C(this.A00, r1);
    L13:
        return false;
    L9:
        return false;
    }
}
