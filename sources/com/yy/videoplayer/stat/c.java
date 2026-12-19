package com.yy.videoplayer.stat;

import com.yy.videoplayer.utils.n;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes10.dex */
public class c {
    private static LinkedHashMap<String, Object> a;
    private static LinkedHashMap<String, Object> b;
    private static LinkedHashMap<String, Object> c;
    private static String d;
    private static String e;
    private static String f;
    private static HashMap<Long, Integer> g;
    private static HashMap<Long, Integer> h;
    private static HashMap<Long, Integer> i;
    private static HashMap<Long, Integer> j;
    private static HashMap<Long, Integer> k;
    private static HashMap<Long, Integer> l;
    private static HashMap<Long, Integer> m;
    private static HashMap<Long, Integer> n;
    private static HashMap<Long, Integer> o;
    private static HashMap<Long, Integer> p;
    private static HashMap<Long, Integer> q;
    private static HashMap<Long, Integer> r;
    private static HashMap<Long, Integer> s;
    private static Object t;

    static {
        a = new LinkedHashMap();
        b = new LinkedHashMap();
        c = new LinkedHashMap();
        d = "";
        e = "";
        f = "";
        g = new HashMap();
        h = new HashMap();
        i = new HashMap();
        j = new HashMap();
        k = new HashMap();
        l = new HashMap();
        m = new HashMap();
        n = new HashMap();
        o = new HashMap();
        p = new HashMap();
        q = new HashMap();
        r = new HashMap();
        s = new HashMap();
        t = new Object();
    }

    public c() {
        d();
    }

    public static String b(int r3) {
        if (r3 >= 3) goto L6;
        c.put("vver", a.f(e));
        c.put("cpu", a.f(d));
        c.put("gpu", a.f(f));
        String r4 = a.e(c);
        n.e("VideoPlayerStatistic", "[Stat    ]", "videoplayer hiido data:" + r4);
        c.clear();
        return r4;
    L6:
        return "";
    }

    public static String c(boolean r5, long r6) {
        Object r0 = t;
        monitor-enter(r0);
        if (r5 == false) goto L41;
        LinkedHashMap<String, Object> r7 = a;     // Catch: Throwable -> L45
        int r3 = 0;
        if (g.get(Long.valueOf(r6)) == null) goto L8;
        int r2 = g.get(Long.valueOf(r6)).intValue();     // Catch: Throwable -> L45
    L9:
        r7.put("did", Integer.valueOf(r2));     // Catch: Throwable -> L45
        LinkedHashMap<String, Object> r8 = a;     // Catch: Throwable -> L45
        if (h.get(Long.valueOf(r6)) == null) goto L12;
        int r4 = h.get(Long.valueOf(r6)).intValue();     // Catch: Throwable -> L45
    L13:
        r8.put("dow", Integer.valueOf(r4));     // Catch: Throwable -> L45
        LinkedHashMap<String, Object> r9 = a;     // Catch: Throwable -> L45
        if (i.get(Long.valueOf(r6)) == null) goto L16;
        int r10 = i.get(Long.valueOf(r6)).intValue();     // Catch: Throwable -> L45
    L17:
        r9.put("doh", Integer.valueOf(r10));     // Catch: Throwable -> L45
        LinkedHashMap<String, Object> r11 = a;     // Catch: Throwable -> L45
        if (j.get(Long.valueOf(r6)) == null) goto L20;
        r3 = j.get(Long.valueOf(r6)).intValue();     // Catch: Throwable -> L45
    L20:
        r11.put("dofr", Integer.valueOf(r3));     // Catch: Throwable -> L45
        LinkedHashMap<String, Object> r12 = a;     // Catch: Throwable -> L45
        int r13 = -1;
        if (k.get(Long.valueOf(r6)) == null) goto L23;
        int r14 = k.get(Long.valueOf(r6)).intValue();     // Catch: Throwable -> L45
    L24:
        r12.put("frdc", Integer.valueOf(r14));     // Catch: Throwable -> L45
        LinkedHashMap<String, Object> r15 = a;     // Catch: Throwable -> L45
        if (m.get(Long.valueOf(r6)) == null) goto L27;
        int r16 = m.get(Long.valueOf(r6)).intValue();     // Catch: Throwable -> L45
    L28:
        r15.put("vrsi", Integer.valueOf(r16));     // Catch: Throwable -> L45
        LinkedHashMap<String, Object> r17 = a;     // Catch: Throwable -> L45
        if (n.get(Long.valueOf(r6)) == null) goto L31;
        int r18 = n.get(Long.valueOf(r6)).intValue();     // Catch: Throwable -> L45
    L32:
        r17.put("rpd", Integer.valueOf(r18));     // Catch: Throwable -> L45
        LinkedHashMap<String, Object> r19 = a;     // Catch: Throwable -> L45
        if (r.get(Long.valueOf(r6)) == null) goto L35;
        int r20 = r.get(Long.valueOf(r6)).intValue();     // Catch: Throwable -> L45
    L36:
        r19.put("dal", Integer.valueOf(r20));     // Catch: Throwable -> L45
        LinkedHashMap<String, Object> r21 = a;     // Catch: Throwable -> L45
        if (s.get(Long.valueOf(r6)) == null) goto L39;
        r13 = s.get(Long.valueOf(r6)).intValue();     // Catch: Throwable -> L45
    L39:
        r21.put("ral", Integer.valueOf(r13));     // Catch: Throwable -> L45
        LinkedHashMap<String, Object> r22 = a;     // Catch: Throwable -> L45
    L40:
        String r23 = a.e(r22);     // Catch: Throwable -> L45
        monitor-exit(r0);     // Catch: Throwable -> L45
        n.e("VideoPlayerStatistic", "[Procedur]", "videoplayer hiido streamId:" + r6 + " data:" + r23);
        return r23;
    L35:
        r20 = -1;
        goto L36
    L31:
        r18 = -1;
        goto L32
    L27:
        r16 = -1;
        goto L28
    L23:
        r14 = -1;
        goto L24
    L16:
        r10 = 0;
        goto L17
    L12:
        r4 = 0;
        goto L13
    L8:
        r2 = 0;
        goto L9
    L41:
        b.put("dml", o.get(Long.valueOf(r6)));     // Catch: Throwable -> L45
        b.put("rml", q.get(Long.valueOf(r6)));     // Catch: Throwable -> L45
        b.put("dmt", p.get(Long.valueOf(r6)));     // Catch: Throwable -> L45
        r22 = b;     // Catch: Throwable -> L45
    L45:
        th = move-exception;
        throw th;
    }

    private void d() {
        e = "200.3.8.0.8";
        d = com.yy.videoplayer.utils.c.a();
    }

    public void a(long r4) {
        Object r0 = t;
        monitor-enter(r0);
        HashMap<Long, Integer> r1 = g;     // Catch: Throwable -> L66
        if (r1 != null) goto L7;
    L9:
        HashMap<Long, Integer> r2 = h;     // Catch: Throwable -> L66
        if (r2 != null) goto L12;
    L14:
        HashMap<Long, Integer> r3 = j;     // Catch: Throwable -> L66
        if (r3 != null) goto L17;
    L19:
        HashMap<Long, Integer> r5 = k;     // Catch: Throwable -> L66
        if (r5 != null) goto L22;
    L24:
        HashMap<Long, Integer> r6 = m;     // Catch: Throwable -> L66
        if (r6 != null) goto L27;
    L29:
        HashMap<Long, Integer> r7 = n;     // Catch: Throwable -> L66
        if (r7 != null) goto L32;
    L34:
        HashMap<Long, Integer> r8 = o;     // Catch: Throwable -> L66
        if (r8 != null) goto L37;
    L39:
        HashMap<Long, Integer> r9 = p;     // Catch: Throwable -> L66
        if (r9 != null) goto L42;
    L44:
        HashMap<Long, Integer> r10 = r;     // Catch: Throwable -> L66
        if (r10 != null) goto L47;
    L49:
        HashMap<Long, Integer> r11 = s;     // Catch: Throwable -> L66
        if (r11 != null) goto L52;
    L54:
        HashMap<Long, Integer> r12 = q;     // Catch: Throwable -> L66
        if (r12 != null) goto L57;
    L59:
        HashMap<Long, Integer> r13 = i;     // Catch: Throwable -> L66
        if (r13 != null) goto L62;
    L64:
        monitor-exit(r0);     // Catch: Throwable -> L66
        return;
    L62:
        if (r13.containsKey(Long.valueOf(r4)) == false) goto L64;
        i.remove(Long.valueOf(r4));     // Catch: Throwable -> L66
        goto L64
    L57:
        if (r12.containsKey(Long.valueOf(r4)) == false) goto L59;
        q.remove(Long.valueOf(r4));     // Catch: Throwable -> L66
        goto L59
    L52:
        if (r11.containsKey(Long.valueOf(r4)) == false) goto L54;
        s.remove(Long.valueOf(r4));     // Catch: Throwable -> L66
        goto L54
    L47:
        if (r10.containsKey(Long.valueOf(r4)) == false) goto L49;
        r.remove(Long.valueOf(r4));     // Catch: Throwable -> L66
        goto L49
    L42:
        if (r9.containsKey(Long.valueOf(r4)) == false) goto L44;
        p.remove(Long.valueOf(r4));     // Catch: Throwable -> L66
        goto L44
    L37:
        if (r8.containsKey(Long.valueOf(r4)) == false) goto L39;
        o.remove(Long.valueOf(r4));     // Catch: Throwable -> L66
        goto L39
    L32:
        if (r7.containsKey(Long.valueOf(r4)) == false) goto L34;
        n.remove(Long.valueOf(r4));     // Catch: Throwable -> L66
        goto L34
    L27:
        if (r6.containsKey(Long.valueOf(r4)) == false) goto L29;
        m.remove(Long.valueOf(r4));     // Catch: Throwable -> L66
        goto L29
    L22:
        if (r5.containsKey(Long.valueOf(r4)) == false) goto L24;
        k.remove(Long.valueOf(r4));     // Catch: Throwable -> L66
        goto L24
    L17:
        if (r3.containsKey(Long.valueOf(r4)) == false) goto L19;
        j.remove(Long.valueOf(r4));     // Catch: Throwable -> L66
        goto L19
    L12:
        if (r2.containsKey(Long.valueOf(r4)) == false) goto L14;
        h.remove(Long.valueOf(r4));     // Catch: Throwable -> L66
        goto L14
    L7:
        if (r1.containsKey(Long.valueOf(r4)) == false) goto L9;
        g.remove(Long.valueOf(r4));     // Catch: Throwable -> L66
    L66:
        th = move-exception;
        throw th;
    }

    public void e(long r2, int r4) {
        HashMap<Long, Integer> r0 = o;
        if (r0 == null) goto L6;
        r0.put(Long.valueOf(r2), Integer.valueOf(r4));
        return;
    }

    public void f(long r2, int r4) {
        HashMap<Long, Integer> r0 = r;
        if (r0 == null) goto L6;
        r0.put(Long.valueOf(r2), Integer.valueOf(r4));
        return;
    }

    public void g(long r2, int r4) {
        HashMap<Long, Integer> r0 = j;
        if (r0 == null) goto L6;
        r0.put(Long.valueOf(r2), Integer.valueOf(r4));
        return;
    }

    public void h(long r2, int r4) {
        HashMap<Long, Integer> r0 = i;
        if (r0 == null) goto L6;
        r0.put(Long.valueOf(r2), Integer.valueOf(r4));
        return;
    }

    public void i(long r2, int r4) {
        HashMap<Long, Integer> r0 = p;
        if (r0 == null) goto L6;
        r0.put(Long.valueOf(r2), Integer.valueOf(r4));
        return;
    }

    public void j(long r2, int r4) {
        HashMap<Long, Integer> r0 = k;
        if (r0 == null) goto L6;
        r0.put(Long.valueOf(r2), Integer.valueOf(r4));
        return;
    }

    public void k(long r2, int r4) {
        HashMap<Long, Integer> r0 = q;
        if (r0 == null) goto L6;
        r0.put(Long.valueOf(r2), Integer.valueOf(r4));
        return;
    }

    public void l(long r2, int r4) {
        HashMap<Long, Integer> r0 = s;
        if (r0 == null) goto L6;
        r0.put(Long.valueOf(r2), Integer.valueOf(r4));
        return;
    }

    public void m(long r2, int r4) {
        HashMap<Long, Integer> r0 = n;
        if (r0 == null) goto L6;
        r0.put(Long.valueOf(r2), Integer.valueOf(r4));
        return;
    }

    public void n(long r2, int r4) {
        HashMap<Long, Integer> r0 = m;
        if (r0 == null) goto L6;
        r0.put(Long.valueOf(r2), Integer.valueOf(r4));
        return;
    }

    public void o(long r2, int r4) {
        HashMap<Long, Integer> r0 = g;
        if (r0 == null) goto L6;
        r0.put(Long.valueOf(r2), Integer.valueOf(a.g(r4)));
        return;
    }

    public void p(long r2, int r4) {
        HashMap<Long, Integer> r0 = h;
        if (r0 == null) goto L6;
        r0.put(Long.valueOf(r2), Integer.valueOf(r4));
        return;
    }
}
