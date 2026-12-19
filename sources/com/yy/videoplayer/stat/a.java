package com.yy.videoplayer.stat;

import com.huawei.hms.framework.common.ContainerUtils;
import com.yy.videoplayer.utils.n;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class a {

    /* JADX INFO: renamed from: com.yy.videoplayer.stat.a$a, reason: collision with other inner class name */
    public static class C2711a {
        private int a;
        private int b;

        public C2711a() {
        }

        public C2711a(int r1, int r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    public static int a(List<Integer> r2) {
        int r0 = 0;
        if (r2 != null) goto L5;
    L12:
        return r0;
    L5:
        if (r2.size() <= 0) goto L12;
        r0 = r2.get(0).intValue();
        Iterator<Integer> r3 = r2.iterator();
    L8:
        if (r3.hasNext() == false) goto L12;
        int r1 = r3.next().intValue();
        if (r0 > r1) goto L8;
        r0 = r1;
        goto L8
    }

    public static int b(List<Integer> r3) {
        int r0 = 0;
        if (r3 == null) goto L11;
        if (r3.size() <= 0) goto L11;
        Iterator<Integer> r1 = r3.iterator();
    L8:
        if (r1.hasNext() == false) goto L11;
        r0 = r0 + r1.next().intValue();
    L11:
        return r0 / r3.size();
    }

    public static int c(List<Integer> r2) {
        int r0 = 0;
        if (r2 != null) goto L5;
    L12:
        return r0;
    L5:
        if (r2.size() <= 0) goto L12;
        r0 = r2.get(0).intValue();
        Iterator<Integer> r3 = r2.iterator();
    L8:
        if (r3.hasNext() == false) goto L12;
        int r1 = r3.next().intValue();
        if (r0 < r1) goto L8;
        r0 = r1;
        goto L8
    }

    public static int d(List<Integer> r2) {
        int r0 = 0;
        if (r2 != null) goto L5;
    L10:
        return r0;
    L5:
        if (r2.size() <= 0) goto L10;
        Iterator<Integer> r3 = r2.iterator();
    L8:
        if (r3.hasNext() == false) goto L10;
        r0 = r0 + r3.next().intValue();
        goto L8
    }

    public static String e(Map<String, Object> r4) {
        ArrayList r0 = new ArrayList(r4.size());
        r0.addAll(r4.keySet());
        Collections.sort(r0);
        Iterator r1 = r0.iterator();
        String r2 = "";
    L4:
        if (r1.hasNext() == false) goto L10;
        String r3 = (String) r1.next();
        StringBuilder r5 = new StringBuilder();
        r5.append(r2);
        r5.append(ContainerUtils.FIELD_DELIMITER);
        r5.append(r3);
        r5.append(ContainerUtils.KEY_VALUE_DELIMITER);
        if (r4.get(r3) != null) goto L8;
        Object r6 = 0;
    L9:
        r5.append(r6);
        r2 = r5.toString();
        goto L4
    L8:
        r6 = r4.get(r3);
        goto L9
    L10:
        return r2;
    }

    public static String f(String r4) {
        if (r4 != null) goto L5;
    L11:
        return "";
    L5:
        if (r4.equals("") == true) goto L11;
        return URLEncoder.encode(new String(r4.getBytes(), "UTF-8"), "UTF-8");
    L9:
        e = move-exception;
        n.c(null, "[Util    ]", "toURLEncoded exception:" + e.toString());
        goto L11
    }

    public static int g(int r3) {
        if (r3 == 0) goto L12;
        if (r3 == 1) goto L10;
        if (r3 == 2) goto L9;
        if (r3 == 3) goto L8;
        return 0;
    L8:
        return 2;
    L9:
        return 1;
    L10:
        return 4;
    L12:
        return 3;
    }
}
