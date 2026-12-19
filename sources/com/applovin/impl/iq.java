package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public class iq {
    private final String a;
    private final String b;

    private iq(String r1, String r2) {
        this.a = r1;
        this.b = r2;
    }

    public static iq a(fs r3, com.applovin.impl.sdk.k r4) {
        if (r3 == null) goto L15;
        if (r4 == null) goto L13;
        return new iq((String) r3.a().get("apiFramework"), r3.d());
    L6:
        th = move-exception;
        r4.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L10;
        r4.L().a("VastJavaScriptResource", "Error occurred while initializing", th);
    L10:
        r4.B().a("VastJavaScriptResource", th);
        return null;
    L13:
        throw new IllegalArgumentException("No sdk specified.");
    L15:
        throw new IllegalArgumentException("No node specified.");
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L25:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L25;
        iq r6 = (iq) r5;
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

    public String toString() {
        return "VastJavaScriptResource{apiFramework='" + this.a + "', javascriptResourceUrl='" + this.b + "'}";
    }
}
