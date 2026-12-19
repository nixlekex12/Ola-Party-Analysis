package org.jsoup.nodes;

import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import org.jsoup.SerializationException;

/* JADX INFO: loaded from: classes12.dex */
public class a implements Map.Entry<String, String>, Cloneable {
    private static final String[] d = null;
    private String a;
    private String b;
    b c;

    static {
        d = new String[]{"allowfullscreen", "async", "autofocus", "checked", "compact", "declare", "default", "defer", "disabled", "formnovalidate", "hidden", "inert", "ismap", "itemscope", "multiple", "muted", "nohref", "noresize", "noshade", "novalidate", "nowrap", "open", "readonly", "required", "reversed", "seamless", "selected", "sortable", "truespeed", "typemustmatch"};
    }

    public a(String r1, String r2, b r3) {
        org.jsoup.helper.a.i(r1);
        String r4 = r1.trim();
        org.jsoup.helper.a.g(r4);
        this.a = r4;
        this.b = r2;
        this.c = r3;
    }

    protected static void h(String r6, String r7, Appendable r8, Document.OutputSettings r9) throws IOException {
        r8.append(r6);
        if (k(r6, r7, r9) == true) goto L6;
        r8.append("=\"");
        Entities.e(r8, b.j(r7), r9, true, false, false);
        r8.append('\"');
        return;
    }

    protected static boolean i(String r1) {
        if (Arrays.binarySearch(d, r1) < 0) goto L5;
        return true;
    L5:
        return false;
    }

    protected static boolean k(String r1, String r2, Document.OutputSettings r3) {
        if (r3.m() != Document.OutputSettings.Syntax.html) goto L12;
        if (r2 != null) goto L6;
    L11:
        return true;
    L6:
        if ("".equals(r2) == true) goto L10;
        if (r2.equalsIgnoreCase(r1) == false) goto L12;
    L10:
        if (i(r1) == true) goto L11;
    L12:
        return false;
    }

    public a b() {
        return (a) super.clone();
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }

    public String c() {
        return this.a;
    }

    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return b();
    }

    public String e() {
        return b.j(this.b);
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L25:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L25;
        a r6 = (a) r5;
        String r2 = this.a;
        if (r2 == null) goto L16;
        if (r2.equals(r6.a) == false) goto L17;
    L18:
        String r3 = this.b;
        String r7 = r6.b;
        if (r3 != null) goto L26;
        if (r7 == null) goto L27;
        return false;
    L27:
        return true;
    L26:
        return r3.equals(r7);
    L17:
        return false;
    L16:
        if (r6.a == null) goto L18;
        goto L17
    }

    public String f() {
        StringBuilder r0 = org.jsoup.internal.b.b();
        g(r0, new Document("").o1());     // Catch: IOException -> L6
        return org.jsoup.internal.b.m(r0);
    L6:
        e = move-exception;
        throw new SerializationException(e);
    }

    protected void g(Appendable r3, Document.OutputSettings r4) throws IOException {
        h(this.a, this.b, r3, r4);
    }

    @Override // java.util.Map.Entry
    public /* bridge */ /* synthetic */ String getKey() {
        return c();
    }

    @Override // java.util.Map.Entry
    public /* bridge */ /* synthetic */ String getValue() {
        return e();
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        String r0 = this.a;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = r2 * 31;
        String r4 = this.b;
        if (r4 == null) goto L10;
        r1 = r4.hashCode();
    L10:
        return r3 + r1;
    L5:
        r2 = 0;
        goto L6
    }

    public String j(String r4) {
        String r0 = this.b;
        b r1 = this.c;
        if (r1 == null) goto L7;
        r0 = r1.n(this.a);
        int r2 = this.c.t(this.a);
        if (r2 == (-1)) goto L7;
        this.c.c[r2] = r4;
    L7:
        this.b = r4;
        return b.j(r0);
    }

    @Override // java.util.Map.Entry
    public /* bridge */ /* synthetic */ String setValue(String r1) {
        return j(r1);
    }

    public String toString() {
        return f();
    }
}
