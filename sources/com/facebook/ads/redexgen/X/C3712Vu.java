package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3712Vu implements I1<String> {
    public static byte[] A00;
    public static String[] A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 78);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        String[] r2 = A01;
        String r1 = r2[7];
        String r3 = r2[3];
        if (r1.charAt(27) != r3.charAt(27)) goto L5;
        A01[6] = "DusCHERYjWvkKwCYEIDEH2";
        A00 = new byte[]{8, 20, 13, 12, 127, 110, 115, 127, 119, 102, 123, 119, 44, 117, 119, 119, 105, 124, 125};
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"", "vlIuDSzGbyZPSOo9NvS3Fgy2A3aK70Ro", "3dVIdsQUspyQ", "UTSvinwo0cRMStWYFPA8OYJwOxvnVwXs", "RE5EMThjSVpoLeDJX1cgkycsZ0xzbqtm", "RpzVhDU", "goToTGvZMCWAKhVB", "BfTI1em2yqq329uW9D4CSUzGh8lnadBe"};
        A01();
    }

    public C3712Vu() {
    }

    private final boolean A02(String r5) {
        String r3 = IF.A0M(r5);
        if (TextUtils.isEmpty(r3) == false) goto L5;
    L14:
        return false;
    L5:
        if (r3.contains(A00(4, 4, 69)) == false) goto L9;
        if (r3.contains(A00(8, 8, 77)) == false) goto L14;
    L9:
        if (r3.contains(A00(0, 4, 46)) == true) goto L14;
        if (r3.contains(A00(16, 3, 95)) == true) goto L14;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.I1
    public final /* bridge */ /* synthetic */ boolean A5b(String r2) {
        return A02(r2);
    }
}
