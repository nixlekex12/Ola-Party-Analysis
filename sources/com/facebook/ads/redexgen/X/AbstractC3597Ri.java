package com.facebook.ads.redexgen.X;

import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ri, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3597Ri {
    public static boolean A00(JSONArray r4, JSONArray r5) {
        if (r4.length() == r5.length()) goto L5;
        return false;
    L5:
        int r2 = 0;
    L6:
        int i = r4.length();
        if (r2 >= i) goto L15;
        EnumC3596Rh t1 = EnumC3596Rh.A00(r4, r2);
        if (t1 != EnumC3596Rh.A00(r5, r2)) goto L10;
        if (t1.A05(r4, r5, r2) == false) goto L13;
        r2 = r2 + 1;
        goto L6
    L13:
        return false;
    L10:
        return false;
    L15:
        return true;
    }

    public static /* synthetic */ boolean A01(JSONArray r0, JSONArray r1) {
        return A00(r0, r1);
    }

    public static boolean A02(JSONObject r5, JSONObject r6) {
        if (r5.length() == r6.length()) goto L5;
        return false;
    L5:
        Iterator<String> r3 = r5.keys();
    L7:
        if (r3.hasNext() == false) goto L17;
        String r2 = r3.next();
        if (r6.has(r2) == false) goto L10;
        EnumC3596Rh r1 = EnumC3596Rh.A01(r5, r2);
        if (r1 != EnumC3596Rh.A01(r6, r2)) goto L13;
        if (r1.A07(r5, r6, r2) == true) goto L7;
        return false;
    L13:
        return false;
    L10:
        return false;
    L17:
        return true;
    }
}
