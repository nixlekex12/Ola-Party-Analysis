package com.xiaomi.push;

import android.os.Bundle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ch extends cj {
    private a a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Map<String, String> f255a;

    public static class a {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        public static final a d = null;
        public static final a e = null;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f256a;

        static {
            a = new a("get");
            b = new a("set");
            c = new a("result");
            d = new a("error");
            e = new a("command");
        }

        private a(String r1) {
            this.f256a = r1;
        }

        public static a a(String r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            String r4 = r3.toLowerCase();
            a r1 = a;
            if (r1.toString().equals(r4) == false) goto L8;
            return r1;
        L8:
            a r2 = b;
            if (r2.toString().equals(r4) == false) goto L11;
            return r2;
        L11:
            a r5 = d;
            if (r5.toString().equals(r4) == false) goto L14;
            return r5;
        L14:
            a r6 = c;
            if (r6.toString().equals(r4) == false) goto L17;
            return r6;
        L17:
            a r7 = e;
            if (r7.toString().equals(r4) == false) goto L20;
            return r7;
        L20:
            return null;
        }

        public String toString() {
            return this.f256a;
        }
    }

    public ch() {
        this.a = a.a;
        this.f255a = new HashMap();
    }

    public ch(Bundle r3) {
        super(r3);
        this.a = a.a;
        this.f255a = new HashMap();
        if (r3.containsKey("ext_iq_type") == false) goto L6;
        this.a = a.a(r3.getString("ext_iq_type"));
        return;
    }

    @Override // com.xiaomi.push.cj
    public Bundle a() {
        Bundle r0 = super.a();
        a r1 = this.a;
        if (r1 == null) goto L5;
        r0.putString("ext_iq_type", r1.toString());
    L5:
        return r0;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public a m426a() {
        return this.a;
    }

    @Override // com.xiaomi.push.cj
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String mo427a() {
        StringBuilder r0 = new StringBuilder();
        r0.append("<iq ");
        if (j() == null) goto L6;
        r0.append("id=\"" + j() + "\" ");
    L6:
        if (l() == null) goto L9;
        r0.append("to=\"");
        r0.append(cu.a(l()));
        r0.append("\" ");
    L9:
        if (m() == null) goto L12;
        r0.append("from=\"");
        r0.append(cu.a(m()));
        r0.append("\" ");
    L12:
        if (k() == null) goto L14;
        r0.append("chid=\"");
        r0.append(cu.a(k()));
        r0.append("\" ");
    L14:
        Iterator<Map.Entry<String, String>> r1 = this.f255a.entrySet().iterator();
    L16:
        if (r1.hasNext() == false) goto L19;
        Map.Entry<String, String> r3 = r1.next();
        r0.append(cu.a(r3.getKey()));
        r0.append("=\"");
        r0.append(cu.a(r3.getValue()));
        r0.append("\" ");
        goto L16
    L19:
        if (this.a != null) goto L21;
        String r2 = "type=\"get\">";
    L22:
        r0.append(r2);
        String r4 = b();
        if (r4 == null) goto L25;
        r0.append(r4);
    L25:
        r0.append(o());
        cn r5 = m428a();
        if (r5 == null) goto L28;
        r0.append(r5.m431a());
    L28:
        r0.append("</iq>");
        return r0.toString();
    L21:
        r0.append("type=\"");
        r0.append(m426a());
        r2 = "\">";
        goto L22
    }

    public void a(a r1) {
        if (r1 != null) goto L4;
        r1 = a.a;
    L4:
        this.a = r1;
    }

    public synchronized void a(Map<String, String> r2) {
        monitor-enter(this);
        this.f255a.putAll(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public String b() {
        return null;
    }
}
