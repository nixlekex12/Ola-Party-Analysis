package com.applovin.impl;

import android.net.Uri;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.utils.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public class jq {
    private a a;
    private Uri b;
    private String c;

    public static final enum a extends Enum {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        public static final a d = null;
        private static final /* synthetic */ a[] f = null;

        static {
            a = new a("UNSPECIFIED", 0);
            b = new a("STATIC", 1);
            c = new a("IFRAME", 2);
            d = new a("HTML", 3);
            f = a();
        }

        private a(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c, d};
        }

        public static a valueOf(String r1) {
            return (a) Enum.valueOf(a.class, r1);
        }

        public static a[] values() {
            return (a[]) f.clone();
        }
    }

    private jq() {
    }

    static jq a(fs r2, jq r3, com.applovin.impl.sdk.k r4) {
        if (r2 == null) goto L38;
        if (r4 == null) goto L36;
        if (r3 != null) goto L8;
        r3 = new jq();     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        r4.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L33;
        r4.L().a("VastNonVideoResource", "Error occurred while initializing", th);
    L33:
        r4.B().a("VastNonVideoResource", th);
        return null;
    L8:
        if (r3.b == null) goto L10;
    L28:
        return r3;
    L10:
        if (StringUtils.isValidString(r3.c) == true) goto L28;
        String r0 = a(r2, "StaticResource");     // Catch: Throwable -> L29
        if (URLUtil.isValidUrl(r0) == false) goto L15;
        r3.b = Uri.parse(r0);     // Catch: Throwable -> L29
        r3.a = a.b;     // Catch: Throwable -> L29
        return r3;
    L15:
        String r1 = a(r2, "IFrameResource");     // Catch: Throwable -> L29
        if (StringUtils.isValidString(r1) == false) goto L22;
        r3.a = a.c;     // Catch: Throwable -> L29
        if (URLUtil.isValidUrl(r1) == false) goto L20;
        r3.b = Uri.parse(r1);     // Catch: Throwable -> L29
    L21:
        return r3;
    L20:
        r3.c = r1;     // Catch: Throwable -> L29
        goto L21
    L22:
        String r5 = a(r2, "HTMLResource");     // Catch: Throwable -> L29
        if (StringUtils.isValidString(r5) == false) goto L28;
        r3.a = a.d;     // Catch: Throwable -> L29
        if (URLUtil.isValidUrl(r5) == false) goto L27;
        r3.b = Uri.parse(r5);     // Catch: Throwable -> L29
        goto L28
    L27:
        r3.c = r5;     // Catch: Throwable -> L29
        goto L28
    L36:
        throw new IllegalArgumentException("No sdk specified.");
    L38:
        throw new IllegalArgumentException("No node specified.");
    }

    private static String a(fs r0, String r1) {
        fs r2 = r0.c(r1);
        if (r2 != null) goto L5;
        return null;
    L5:
        return r2.d();
    }

    public String a() {
        return this.c;
    }

    public void a(Uri r1) {
        this.b = r1;
    }

    public void a(String r1) {
        this.c = r1;
    }

    public Uri b() {
        return this.b;
    }

    public a c() {
        return this.a;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof jq) == true) goto L8;
        return false;
    L8:
        jq r6 = (jq) r5;
        if (this.a == r6.a) goto L11;
        return false;
    L11:
        Uri r1 = this.b;
        if (r1 == null) goto L17;
        if (r1.equals(r6.b) == false) goto L18;
    L19:
        String r2 = this.c;
        String r7 = r6.c;
        if (r2 != null) goto L26;
        if (r7 == null) goto L27;
        return false;
    L27:
        return true;
    L26:
        return r2.equals(r7);
    L18:
        return false;
    L17:
        if (r6.b == null) goto L19;
        goto L18
    }

    public int hashCode() {
        a r0 = this.a;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = r2 * 31;
        Uri r4 = this.b;
        if (r4 == null) goto L9;
        int r5 = r4.hashCode();
    L10:
        int r6 = (r3 + r5) * 31;
        String r7 = this.c;
        if (r7 == null) goto L14;
        r1 = r7.hashCode();
    L14:
        return r6 + r1;
    L9:
        r5 = 0;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }

    public String toString() {
        return "VastNonVideoResource{type=" + this.a + ", resourceUri=" + this.b + ", resourceContents='" + this.c + "'}";
    }
}
