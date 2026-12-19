package com.facebook.ads.redexgen.X;

import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.13, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum AnonymousClass13 extends Enum<AnonymousClass13> {
    public static byte[] A01;
    public static String[] A02;
    public static final /* synthetic */ AnonymousClass13[] A03 = null;
    public static final AnonymousClass13 A04 = null;
    public static final AnonymousClass13 A05 = null;
    public static final AnonymousClass13 A06 = null;
    public final String A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 54);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{99, 116, 99, 107, 110, 99, 96, 110, 103, 125, 124, 108, 125, 114, 103, 122, 101, 118, 108, 114, 119, 108, 127, 114, 106, 124, 102, 103, 105, 114, 114, 98, 110, 112, 124, 113, 113, 0, 23, 0, 8, 13, 0, 3, 13, 4, 44, 45, 29, 44, 35, 54, 43, 52, 39, 29, 35, 38, 29, 46, 35, 59, 45, 55, 54, 43, 48, 48, 0, 44, 50, 62, 51, 51};
        if (A02[3].charAt(28) != 'L') goto L5;
        A02[6] = "yw";
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A02 = new String[]{"YotGzB", "vsIS7NXYgiAbF4rLaahac", "Gskj2bStDtfNdzDdRe0hP24NDR2IpNEh", "oK8ItqR6UoxvIOFM7x85SOaiyNHULhPY", "o1G33SUpx5mnfpgWjDd1nYNG2RlEgzpj", "XWwbNlOGXItiEE2sGKxxfB9q5lH48KSv", "87nuLIKIZqBBcXVSFSOV", "vURZxB8V7SUFjdRy9aiCBcJV1"};
        A01();
        AnonymousClass13 r6 = new AnonymousClass13(A00(0, 9, 20), 0, A00(37, 9, 87));
        A04 = r6;
        AnonymousClass13 r4 = new AnonymousClass13(A00(28, 9, 11), 1, A00(65, 9, LocationRequest.PRIORITY_NO_POWER));
        A06 = r4;
        AnonymousClass13 r1 = new AnonymousClass13(A00(9, 19, 5), 2, A00(46, 19, 116));
        A05 = r1;
        A03 = new AnonymousClass13[]{r6, r4, r1};
    }

    public AnonymousClass13(String r1, int r2, String r3) {
        super(r1, r2);
        this.A00 = r3;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.A00;
    }

    public static AnonymousClass13 valueOf(String r1) {
        return (AnonymousClass13) Enum.valueOf(AnonymousClass13.class, r1);
    }

    public static AnonymousClass13[] values() {
        return (AnonymousClass13[]) A03.clone();
    }
}
