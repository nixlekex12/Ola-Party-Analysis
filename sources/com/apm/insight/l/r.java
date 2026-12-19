package com.apm.insight.l;

import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public class r {
    private static int a;

    static {
    }

    public static int a(Object r1, int r2) {
        if (r1 != null) goto L5;
        return r2;
    L5:
        if ((r1 instanceof Integer) == false) goto L9;
        return ((Integer) r1).intValue();
    L9:
        if ((r1 instanceof String) == true) goto L14;
    L12:
        return r2;
    L14:
        return Integer.parseInt(String.valueOf(r1));
    }

    public static Float a(Map<? super String, Float> r2) {
        Iterator<Float> r3 = r2.values().iterator();
        float r0 = 0.0f;
    L4:
        if (r3.hasNext() == false) goto L9;
        Float r1 = r3.next();
        if (r1 == null) goto L4;
        r0 = r0 + r1.floatValue();
        goto L4
    L9:
        return Float.valueOf(r0);
    }

    public static Long a(Map<? super String, Long> r4, String r5, Long r6) {
        if (r5 == null) goto L11;
        if (r4 == null) goto L11;
        Long r0 = r4.get(r5);
        if (r0 == null) goto L8;
        r6 = Long.valueOf(r0.longValue() + r6.longValue());
    L8:
        r4.put(r5, r6);
        return r6;
    L11:
        return -1L;
    }

    public static void a(JSONObject r0) {
    }

    public static boolean a(int r0) {
        return false;
    }

    public static int b(int r2) {
        if (r2 != 0) goto L5;
        return 4;
    L5:
        if (r2 != 1) goto L7;
        return 8;
    L7:
        if (r2 != 2) goto L9;
        return 16;
    L9:
        if (r2 == 3) goto L19;
        if (r2 != 4) goto L12;
        return 64;
    L12:
        if (r2 == 5) goto L15;
        return 0;
    L15:
        return TJ.FLAG_FORCESSE3;
    L19:
        return 32;
    }
}
