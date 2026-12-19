package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import com.facebook.ads.RewardData;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2M, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C2M {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 22);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A00 = new byte[]{-76, -71, -65, -54, -67, -63, -54, -67, -80, -62, -84, -67, -81, -54, -81, -84, -65, -84, -54, -68, -64, -84, -71, -65, -76, -65, -60, -54, -74, -80, -60, -112, -111, -113, -100, -113, -109, -100, -113, -126, -108, 126, -113, -127, -100, -127, 126, -111, 126, -100, -128, -110, -113, -113, -126, -117, -128, -106, -100, -120, -126, -106, -49, -48, -50, -37, -50, -46, -37, -50, -63, -45, -67, -50, -64, -37, -64, -67, -48, -67, -37, -59, -64, -37, -57, -63, -43};
    }

    public static Bundle A00(Bundle r3, RewardData r4) {
        r3.putString(A02(62, 25, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY), r4.getUserID());
        r3.putString(A02(31, 31, 39), r4.getCurrency());
        r3.putInt(A02(0, 31, 85), r4.getQuantity());
        return r3;
    }

    public static RewardData A01(Bundle r6) {
        String r1 = A02(62, 25, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        if (r6.containsKey(r1) == true) goto L6;
        return null;
    L6:
        String r5 = r6.getString(r1);
        String id = A02(31, 31, 39);
        String r4 = r6.getString(id);
        int r3 = r6.getInt(A02(0, 31, 85), 0);
        String currency = A02(0, 0, 75);
        if (r5 == null) goto L12;
    L8:
        if (r4 == null) goto L11;
        currency = r4;
    L11:
        return new RewardData(r5, currency, r3);
    L12:
        r5 = currency;
        goto L8
    }
}
