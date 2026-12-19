package org.apache.commons.lang3.builder;

/* JADX INFO: loaded from: classes10.dex */
public class d {
    private static volatile ToStringStyle d;
    private final StringBuffer a;
    private final Object b;
    private final ToStringStyle c;

    static {
        d = ToStringStyle.DEFAULT_STYLE;
    }

    public d(Object r2, ToStringStyle r3) {
        this(r2, r3, null);
    }

    public d(Object r2, ToStringStyle r3, StringBuffer r4) {
        if (r3 != null) goto L5;
        r3 = c();
    L5:
        if (r4 != null) goto L7;
        r4 = new StringBuffer(512);
    L7:
        this.a = r4;
        this.c = r3;
        this.b = r2;
        r3.appendStart(r4, r2);
    }

    public static ToStringStyle c() {
        return d;
    }

    public d a(String r4, Object r5) {
        this.c.append(this.a, r4, r5, null);
        return this;
    }

    public String b() {
        return toString();
    }

    public Object d() {
        return this.b;
    }

    public StringBuffer e() {
        return this.a;
    }

    public ToStringStyle f() {
        return this.c;
    }

    public String toString() {
        if (d() != null) goto L5;
        e().append(f().getNullText());
    L7:
        return e().toString();
    L5:
        this.c.appendEnd(e(), d());
        goto L7
    }
}
