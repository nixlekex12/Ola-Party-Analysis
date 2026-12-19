package com.apm.insight.l;

import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class m {
    final Writer a;
    private final List<a> b;

    static final enum a extends Enum<a> {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        public static final a d = null;
        public static final a e = null;
        public static final a f = null;
        private static final /* synthetic */ a[] g = null;

        static {
            a r0 = new a("EMPTY_ARRAY", 0);
            a = r0;
            a r1 = new a("NONEMPTY_ARRAY", 1);
            b = r1;
            a r3 = new a("EMPTY_OBJECT", 2);
            c = r3;
            a r5 = new a("DANGLING_KEY", 3);
            d = r5;
            a r7 = new a("NONEMPTY_OBJECT", 4);
            e = r7;
            a r9 = new a("NULL", 5);
            f = r9;
            g = new a[]{r0, r1, r3, r5, r7, r9};
        }

        private a(String r1, int r2) {
            super(r1, r2);
        }

        public static a valueOf(String r1) {
            return (a) Enum.valueOf(a.class, r1);
        }

        public static a[] values() {
            return (a[]) g.clone();
        }
    }

    public m(Writer r2) {
        this.b = new ArrayList();
        this.a = r2;
    }

    private void a(a r3) {
        List<a> r0 = this.b;
        r0.set(r0.size() - 1, r3);
    }

    private void a(JSONArray r3) {
        a();
        int r0 = 0;
    L4:
        if (r0 >= r3.length()) goto L6;
        a(r3.get(r0));
        r0 = r0 + 1;
        goto L4
    L6:
        b();
    }

    public static void a(JSONArray r1, Writer r2) {
        new m(r2).a(r1);
        r2.flush();
    }

    private void a(JSONObject r4) {
        c();
        Iterator<String> r0 = r4.keys();
    L4:
        if (r0.hasNext() == false) goto L6;
        String r1 = r0.next();
        Object r2 = r4.get(r1);
        a(r1).a(r2);
        goto L4
    L6:
        d();
    }

    public static void a(JSONObject r1, Writer r2) {
        new m(r2).a(r1);
        r2.flush();
    }

    private void b(String r8) {
        this.a.write("\"");
        int r0 = r8.length();
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L26;
        char r4 = r8.charAt(r3);
        if (r4 != '\f') goto L7;
        Writer r5 = this.a;
        String r6 = "\\f";
    L20:
        r5.write(r6);
    L25:
        r3 = r3 + 1;
        goto L3
    L7:
        if (r4 != '\r') goto L9;
        r5 = this.a;
        r6 = "\\r";
        goto L20
    L9:
        if (r4 != '\"') goto L11;
    L21:
        this.a.write(92);
    L22:
        this.a.write(r4);
        goto L25
    L11:
        if (r4 == '/') goto L21;
        if (r4 == '\\') goto L21;
        switch(r4) {
            case 8: goto L19;
            case 9: goto L18;
            case 10: goto L17;
            default: goto L15;
        };
    L17:
        r5 = this.a;
        r6 = "\\n";
        goto L20
    L18:
        r5 = this.a;
        r6 = "\\t";
        goto L20
    L19:
        r5 = this.a;
        r6 = "\\b";
        goto L20
    L15:
        if (r4 > 31) goto L22;
        this.a.write(String.format("\\u%04x", new Object[]{Integer.valueOf(r4)}));
        goto L25
    L26:
        this.a.write("\"");
    }

    private a e() {
        List<a> r0 = this.b;
        return r0.get(r0.size() - 1);
    }

    private void f() {
        a r0 = e();
        if (r0 != a.e) goto L6;
        this.a.write(44);
    L7:
        a(a.d);
        return;
    L6:
        if (r0 == a.c) goto L7;
        throw new JSONException("Nesting problem");
    }

    private void g() {
        if (this.b.isEmpty() == false) goto L5;
        return;
    L5:
        a r0 = e();
        if (r0 != a.a) goto L10;
        a r1 = a.b;
    L8:
        a(r1);
        return;
    L10:
        if (r0 != a.b) goto L13;
        this.a.write(44);
        return;
    L13:
        if (r0 != a.d) goto L16;
        this.a.write(":");
        r1 = a.e;
        goto L8
    L16:
        if (r0 != a.f) goto L19;
        return;
    L19:
        throw new JSONException("Nesting problem");
    }

    public m a() {
        return a(a.a, "[");
    }

    m a(a r1, a r2, String r3) {
        e();
        List<a> r4 = this.b;
        r4.remove(r4.size() - 1);
        this.a.write(r3);
        return this;
    }

    m a(a r2, String r3) {
        g();
        this.b.add(r2);
        this.a.write(r3);
        return this;
    }

    public m a(Object r2) {
        if ((r2 instanceof JSONArray) == false) goto L7;
        a((JSONArray) r2);
        return this;
    L7:
        if ((r2 instanceof JSONObject) == false) goto L10;
        a((JSONObject) r2);
        return this;
    L10:
        g();
        if (r2 != null) goto L13;
    L23:
        this.a.write("null");
    L24:
        return this;
    L13:
        if (r2 == JSONObject.NULL) goto L23;
        if ((r2 instanceof Boolean) == false) goto L20;
        Writer r0 = this.a;
        String r3 = String.valueOf(r2);
    L18:
        r0.write(r3);
        goto L24
    L20:
        if ((r2 instanceof Number) == false) goto L22;
        r0 = this.a;
        r3 = JSONObject.numberToString((Number) r2);
        goto L18
    L22:
        b(r2.toString());
        goto L24
    }

    public m a(String r1) {
        f();
        b(r1);
        return this;
    }

    public m b() {
        return a(a.a, a.b, "]");
    }

    public m c() {
        return a(a.c, "{");
    }

    public m d() {
        return a(a.c, a.e, "}");
    }

    public String toString() {
        return "";
    }
}
