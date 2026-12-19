package com.huawei.hms.hatool;

import android.util.Pair;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class u0 {
    public static long a(String r2, long r3) {
        SimpleDateFormat r0 = new SimpleDateFormat(r2, Locale.getDefault());     // Catch: ParseException -> L4
        return r0.parse(r0.format(Long.valueOf(r3))).getTime();
    L4:
        y.f("hmsSdk/stringUtil", "getMillisOfDate(): Time conversion Exception !");
        return 0;
    }

    public static Pair<String, String> a(String r5) {
        if ("_default_config_tag".equals(r5) == true) goto L11;
        String[] r0 = r5.split("-");
        if (r0.length <= 2) goto L7;
        String r1 = r0[r0.length - 1];
        int r2 = r1.length();
        String r6 = r5.substring(0, (r5.length() - r2) - 1);
    L9:
        return new Pair(r6, r1);
    L7:
        r6 = r0[0];
        r1 = r0[1];
        goto L9
    L11:
        return new Pair(r5, "");
    }

    public static String a(int r1) {
        if (r1 != 0) goto L4;
        return "oper";
    L4:
        if (r1 != 1) goto L6;
        return "maint";
    L6:
        if (r1 != 2) goto L8;
        return "preins";
    L8:
        if (r1 == 3) goto L11;
        return "alltype";
    L11:
        return "diffprivacy";
    }

    public static String a(String r1, String r2) {
        if ("_default_config_tag".equals(r1) == false) goto L6;
        return r1;
    L6:
        return r1 + "-" + r2;
    }

    public static String a(String r1, String r2, String r3) {
        if ("_default_config_tag".equals(r1) == false) goto L6;
        return "_default_config_tag#" + r3;
    L6:
        return r1 + "-" + r2 + "#" + r3;
    }

    public static Set<String> a(Set<String> r6) {
        if (r6 == null) goto L15;
        if (r6.size() == 0) goto L15;
        HashSet r0 = new HashSet();
        Iterator<String> r7 = r6.iterator();
    L8:
        if (r7.hasNext() == false) goto L13;
        String r1 = r7.next();
        if ("_default_config_tag".equals(r1) == false) goto L11;
        r0.add("_default_config_tag");
        goto L8
    L11:
        String r2 = r1 + "-oper";
        String r4 = r1 + "-maint";
        r0.add(r2);
        r0.add(r4);
        r0.add(r1 + "-diffprivacy");
        goto L8
    L13:
        return r0;
    L15:
        return new HashSet();
    }
}
