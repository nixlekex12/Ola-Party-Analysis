package com.yy.hiidostatis.inner;

import com.huawei.hms.framework.common.ContainerUtils;
import com.yy.hiidostatis.inner.util.n;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    protected static final Comparator<String> b = null;
    protected TreeMap<String, String> a;

    static class a implements Comparator<String> {
        a() {
        }

        public int a(String r3, String r4) {
            boolean r1 = "act".equals(r3);
            boolean r0 = "act".equals(r4);
            if (r1 == true) goto L7;
            if (r0 == true) goto L7;
            return r3.compareTo(r4);
        L7:
            if (r1 == true) goto L11;
            if (r0 == false) goto L11;
            return 1;
        L11:
            if (r1 == false) goto L15;
            if (r0 == true) goto L17;
            return -1;
        L17:
            return 0;
        L15:
            return 0;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(String r1, String r2) {
            return a(r1, r2);
        }
    }

    static {
        b = new a();
    }

    public b() {
        this.a = new TreeMap(b);
    }

    public boolean a(String r2) {
        return this.a.containsKey(r2);
    }

    public String b(String r2) {
        return this.a.get(r2);
    }

    public synchronized String c() {
        monitor-enter(this);
        StringBuilder r0 = new StringBuilder();     // Catch: Throwable -> L26
        Iterator<Map.Entry<String, String>> r1 = this.a.entrySet().iterator();     // Catch: Throwable -> L26
    L5:
        if (r1.hasNext() == false) goto L15;
        Map.Entry<String, String> r2 = r1.next();     // Catch: Throwable -> L26
        String r5 = r2.getValue();     // Catch: Throwable -> L26
        if (n.c(r5) == true) goto L8;
        r0.append(r2.getKey());     // Catch: Throwable -> L26
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: Throwable -> L26
        r0.append(URLEncoder.encode(r5, "UTF-8"));     // Catch: UnsupportedEncodingException -> L12 Throwable -> L26
    L13:
        r0.append(ContainerUtils.FIELD_DELIMITER);     // Catch: Throwable -> L26
        goto L5
    L12:
        com.yy.hiidostatis.inner.util.log.c.c(this, "encoding fail for key %s", new Object[]{r2.getKey()});     // Catch: Throwable -> L26
        goto L13
    L8:
        com.yy.hiidostatis.inner.util.log.c.x(this, "No value for key %s", new Object[]{r2.getKey()});     // Catch: Throwable -> L26
        goto L5
    L15:
        if (r0.length() != 0) goto L21;
        com.yy.hiidostatis.inner.util.log.c.y(this, "Warn : http content may be null?", new Object[0]);     // Catch: Throwable -> L26
        monitor-exit(this);
        return null;
    L21:
        if (r0.length() <= 0) goto L23;
        r0.append("hd_p=E&");     // Catch: Throwable -> L26
    L23:
        r0.replace(r0.length() - 1, r0.length(), "");     // Catch: Throwable -> L26
        String r3 = r0.toString();     // Catch: Throwable -> L26
        r0.setLength(0);     // Catch: Throwable -> L26
        monitor-exit(this);
        return r3;
    L26:
        th = move-exception;
        throw th;
    }

    public boolean d() {
        return this.a.isEmpty();
    }

    public String e(String r1, double r2) {
        return h(r1, String.valueOf(r2));
    }

    public String f(String r1, int r2) {
        return h(r1, String.valueOf(r2));
    }

    public String g(String r1, long r2) {
        return h(r1, String.valueOf(r2));
    }

    public synchronized String h(String r4, String r5) {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (n.c(r4) == false) goto L9;
        com.yy.hiidostatis.inner.util.log.c.c(b.class, "key is invalid for value %s", new Object[]{r5});     // Catch: Throwable -> L12
        monitor-exit(this);
        return null;
    L9:
        String r6 = this.a.put(r4, n.a(r5));     // Catch: Throwable -> L12
        monitor-exit(this);
        return r6;
    }

    public synchronized void i(b r10, boolean r11) {
        monitor-enter(this);
        if (r10 != null) goto L27;
    L25:
        monitor-exit(this);
        return;
    L27:
    L22:
        th = move-exception;
        throw th;
    L5:
        if (r10.d() == true) goto L25;
        Iterator<Map.Entry<String, String>> r12 = r10.a.entrySet().iterator();     // Catch: Throwable -> L22
    L8:
        if (r12.hasNext() == false) goto L20;
        Map.Entry<String, String> r0 = r12.next();     // Catch: Throwable -> L22
        if (r11 == true) goto L12;
        if (a(r0.getKey()) == false) goto L17;
        com.yy.hiidostatis.inner.util.log.c.a("value-cover:isCover=%b,key=%s,old-value=%s,new-value=%s,ignore-value=%s", new Object[]{Boolean.valueOf(r11), r0.getKey(), b(r0.getKey()), b(r0.getKey()), r0.getValue()});     // Catch: Throwable -> L22
        goto L8
    L17:
        h(r0.getKey(), r0.getValue());     // Catch: Throwable -> L22
        goto L8
    L12:
        String r6 = h(r0.getKey(), r0.getValue());     // Catch: Throwable -> L22
        if (r6 == null) goto L8;
        com.yy.hiidostatis.inner.util.log.c.a("value-cover:isCover=%b,key=%s,old-value=%s,new-value=%s", new Object[]{Boolean.valueOf(r11), r0.getKey(), r6, r0.getValue()});     // Catch: Throwable -> L22
        goto L8
    L20:
        monitor-exit(this);
    }

    public String toString() {
        return c();
    }
}
