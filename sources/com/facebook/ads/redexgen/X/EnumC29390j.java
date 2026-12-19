package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Locale;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0j, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum EnumC29390j extends Enum<EnumC29390j> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC29390j[] A01 = null;
    public static final EnumC29390j A02 = null;
    public static final EnumC29390j A03 = null;
    public static final EnumC29390j A04 = null;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 43);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A00 = new byte[]{37, 34, Utf8.REPLACEMENT_BYTE, 56, 45, 32, 32, 41, 40, 37, 36, 37, 46, 101, 100, 127, 116, 98, 101, 120, 127, 106, 103, 103, 110, 111};
    }

    static {
        A02();
        EnumC29390j r5 = new EnumC29390j(A01(9, 4, 64), 0);
        A03 = r5;
        EnumC29390j r3 = new EnumC29390j(A01(0, 9, 71), 1);
        A02 = r3;
        EnumC29390j r1 = new EnumC29390j(A01(13, 13, 0), 2);
        A04 = r1;
        A01 = new EnumC29390j[]{r5, r3, r1};
    }

    public EnumC29390j(String r1, int r2) {
        super(r1, r2);
    }

    public static EnumC29390j A00(String r1) {
        if (TextUtils.isEmpty(r1) == true) goto L5;
        return valueOf(r1.toUpperCase(Locale.US));
    L9:
        return A03;
    L5:
        return A03;
    }

    public static EnumC29390j valueOf(String r1) {
        return (EnumC29390j) Enum.valueOf(EnumC29390j.class, r1);
    }

    public static EnumC29390j[] values() {
        return (EnumC29390j[]) A01.clone();
    }
}
