package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8Q, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8Q {
    public static byte[] A04;
    public static String[] A05;
    public final String A00;
    public final String A01;
    public final Map<C8U, List<String>> A02;
    public final JSONObject A03;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 9);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        byte[] r3 = {-23, -18, -27, -38, -69, -72, -78};
        String[] r2 = A05;
        String r1 = r2[2];
        String r0 = r2[5];
        if (r1.length() != r0.length()) goto L5;
        String[] r4 = A05;
        r4[4] = "sekG1ort6wl";
        r4[7] = "5zf1LSqUL7z";
        A04 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A05 = new String[]{"MRuBx", "tnrUNtkj", "pjyIxrC6Yt5E7Bc8e3CsDS5x0xMg", "2xISKY0hJDtdJSu4Q6JXzE3xpGdbyGij", "ditV1dZQcpc", "LaRPF5Qegj7e827D6k5bX2o3j9w5", "b", "ieJW9hY3GIu"};
        A01();
    }

    public C8Q(String r7, String r8, JSONObject r9, JSONArray r10) {
        this.A02 = new HashMap();
        this.A00 = r7;
        this.A01 = r8;
        this.A03 = r9;
        if (r10 != null) goto L5;
        return;
    L5:
        if (r10.length() == 0) goto L28;
        C8U[] r5 = C8U.values();
        int r4 = r5.length;
        int r3 = 0;
    L8:
        if (r3 >= r4) goto L10;
        C8U r2 = r5[r3];
        this.A02.put(r2, new LinkedList());
        r3 = r3 + 1;
        goto L8
    L10:
        int r6 = 0;
    L11:
        int i = r10.length();
        if (r6 >= i) goto L19;
        JSONObject r11 = r10.getJSONObject(r6);     // Catch: Exception -> L20
        String trackerUrl = r11.getString(A00(0, 4, 108));     // Catch: Exception -> L20
        String trackerTypeStr = r11.getString(A00(4, 3, 61));     // Catch: Exception -> L20
        C8U r1 = C8U.valueOf(trackerUrl.toUpperCase(Locale.US));     // Catch: Exception -> L20
        if (TextUtils.isEmpty(trackerTypeStr) == true) goto L18;
        List<String> r0 = this.A02.get(r1);     // Catch: Exception -> L20
        if (r0 == null) goto L18;
        r0.add(trackerTypeStr);     // Catch: Exception -> L20
    L18:
        r6 = r6 + 1;
        goto L11
    L19:
        return;
    }

    public final String A02() {
        return this.A00;
    }

    public final List<String> A03(C8U r2) {
        return this.A02.get(r2);
    }

    public final JSONObject A04() {
        return this.A03;
    }
}
