package com.facebook.ads.redexgen.X;

import com.facebook.ads.NativeAdBase;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum JL extends Enum<JL> {
    public static byte[] A02;
    public static final /* synthetic */ JL[] A03 = null;
    public static final JL A04 = null;
    public static final JL A05 = null;
    public final long A00;
    public final NativeAdBase.MediaCacheFlag A01;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 111);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A02 = new byte[]{70, 75, 75, 34, 35, 34, 41};
    }

    static {
        A02();
        JL r3 = new JL(A01(3, 4, 3), 0, 0, NativeAdBase.MediaCacheFlag.NONE);
        A05 = r3;
        JL r6 = new JL(A01(0, 3, LocationRequest.PRIORITY_LOW_POWER), 1, 1, NativeAdBase.MediaCacheFlag.ALL);
        A04 = r6;
        A03 = new JL[]{r3, r6};
    }

    public JL(String r1, int r2, long r3, NativeAdBase.MediaCacheFlag r5) {
        super(r1, r2);
        this.A00 = r3;
        this.A01 = r5;
    }

    public static JL A00(NativeAdBase.MediaCacheFlag r5) {
        JL[] r4 = values();
        int r3 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L8;
        JL r1 = r4[r2];
        if (r1.A01 == r5) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r1;
    L8:
        return null;
    }

    public static JL valueOf(String r1) {
        return (JL) Enum.valueOf(JL.class, r1);
    }

    public static JL[] values() {
        return (JL[]) A03.clone();
    }
}
