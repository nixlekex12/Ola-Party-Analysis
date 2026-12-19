package com.tp.adx.sdk.util;

import android.text.TextUtils;
import java.io.InputStream;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class Strings {
    public static Pattern a;
    public static Pattern b;

    static {
        a = Pattern.compile("((\\d{1,2})|(100))%");
        b = Pattern.compile("\\d{2}:\\d{2}:\\d{2}(.\\d{3})?");
    }

    public Strings() {
    }

    public static String fromStream(InputStream r5) {
        StringBuilder r0 = new StringBuilder();
        byte[] r1 = new byte[4096];
        int r3 = 0;
    L4:
        if (r3 == (-1)) goto L6;
        r0.append(new String(r1, 0, r3));
        r3 = r5.read(r1);
        goto L4
    L6:
        r5.close();
        return r0.toString();
    }

    public static boolean isAbsoluteTracker(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
    L7:
        return false;
    L5:
        if (b.matcher(r1).matches() == false) goto L7;
        return true;
    }

    public static boolean isPercentageTracker(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
    L7:
        return false;
    L5:
        if (a.matcher(r1).matches() == false) goto L7;
        return true;
    }

    public static Integer parseAbsoluteOffset(String r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        String[] r4 = r3.split(":");
        if (r4.length == 3) goto L8;
        return null;
    L8:
        int r0 = ((Integer.parseInt(r4[0]) * 60) * 60) * 1000;
        return Integer.valueOf((((Integer.parseInt(r4[1]) * 60) * 1000) + r0) + ((int) (Float.parseFloat(r4[2]) * 1000.0f)));
    }
}
