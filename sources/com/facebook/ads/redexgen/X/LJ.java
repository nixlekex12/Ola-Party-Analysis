package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class LJ {
    public static byte[] A00;
    public static String[] A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 85);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A05() {
        A00 = new byte[]{-10, -3, -12, -12};
    }

    static {
        A01 = new String[]{"bCA0WV7g9cnA4ltB5qqjp12FxZMghyDz", "WzMdgVuSy86surt8IbRNO89xVpYcFvZR", "vBmFH1fuq9MEDYSajFcKFjMjxlndPyIT", "AjQwhKg0BmylW2zY2qnRPlrsdpwDD7xX", "WDfLMW4THrL4GDR7l8Ogbnx7jWIf1LVp", "J", "Un7ie3hNu6oSxsviCElGpaw70qJ7D3pr", "I6rRJYdApv2XGptUPw1U"};
        A05();
    }

    public static String A01(Map<String, String> map) {
        JSONObject r4 = new JSONObject();
        if (map == null) goto L16;
        Iterator<Map.Entry<String, String>> r5 = map.entrySet().iterator();
    L6:
        if (r5.hasNext() == false) goto L16;
        Map.Entry<String, String> r0 = r5.next();
        r4.put(r0.getKey(), r0.getValue());     // Catch: JSONException -> L9
    L9:
        e = move-exception;
        String[] r2 = A01;
        String r1 = r2[0];
        String r3 = r2[1];
        if (r1.charAt(5) != r3.charAt(5)) goto L13;
        String[] r6 = A01;
        r6[2] = "ndgFEZBTUbwthgxyC0k1ffQbXbGUnRaA";
        r6[3] = "ZnYv6Dz0eIiuCYzsHLE25vrPVm9Ysg64";
        e.printStackTrace();
        goto L6
    L13:
        throw new RuntimeException();
    L16:
        return r4.toString();
    }

    public static String A02(JSONObject r1, String r2) {
        return A03(r1, r2, null);
    }

    public static String A03(JSONObject r1, String r2, String r3) {
        String r4 = r1.optString(r2, r3);
        String value = A00(0, 4, 51);
        if (value.equals(r4) == false) goto L6;
        return null;
    L6:
        return r4;
    }

    public static List<String> A04(JSONArray r4) {
        if (r4 == null) goto L4;
        ArrayList r3 = new ArrayList();
        int r2 = 0;
    L7:
        if (r2 >= r4.length()) goto L12;
        String r1 = r4.optString(r2);
        if (TextUtils.isEmpty(r1) == true) goto L11;
        r3.add(r1);
    L11:
        r2 = r2 + 1;
        goto L7
    L12:
        return r3;
    L4:
        return new ArrayList();
    }
}
