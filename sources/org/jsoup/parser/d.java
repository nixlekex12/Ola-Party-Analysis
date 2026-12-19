package org.jsoup.parser;

/* JADX INFO: loaded from: classes12.dex */
public class d {
    public static final d c = null;
    public static final d d = null;
    private final boolean a;
    private final boolean b;

    static {
        c = new d(false, false);
        d = new d(true, true);
    }

    public d(boolean r1, boolean r2) {
        this.a = r1;
        this.b = r2;
    }

    public String a(String r2) {
        String r3 = r2.trim();
        if (this.b == false) goto L5;
        return r3;
    L5:
        return org.jsoup.internal.a.a(r3);
    }

    org.jsoup.nodes.b b(org.jsoup.nodes.b r2) {
        if (r2 != null) goto L4;
    L6:
        return r2;
    L4:
        if (this.b == true) goto L6;
        r2.x();
        goto L6
    }

    public String c(String r2) {
        String r3 = r2.trim();
        if (this.a == false) goto L5;
        return r3;
    L5:
        return org.jsoup.internal.a.a(r3);
    }

    public boolean d() {
        return this.b;
    }

    public boolean e() {
        return this.a;
    }
}
