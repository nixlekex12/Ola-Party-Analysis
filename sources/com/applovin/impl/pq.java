package com.applovin.impl;

import android.net.Uri;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class pq {
    private Uri a;
    private Uri b;
    private a c;
    private String d;
    private int e;
    private int f;
    private long g;

    public static final enum a extends Enum {
        public static final a a = null;
        public static final a b = null;
        private static final /* synthetic */ a[] c = null;

        static {
            a = new a("Progressive", 0);
            b = new a("Streaming", 1);
            c = a();
        }

        private a(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b};
        }

        public static a valueOf(String r1) {
            return (a) Enum.valueOf(a.class, r1);
        }

        public static a[] values() {
            return (a[]) c.clone();
        }
    }

    private pq() {
    }

    private static long a(fs r5) {
        Map r6 = r5.a();
        long r3 = StringUtils.parseLong((String) r6.get("bitrate"), 0);
        if (r3 == 0) goto L6;
        return r3;
    L6:
        return (StringUtils.parseLong((String) r6.get("minBitrate"), 0) + StringUtils.parseLong((String) r6.get("maxBitrate"), 0)) / 2;
    }

    private static a a(String r1) {
        if (StringUtils.isValidString(r1) == false) goto L13;
        if ("progressive".equalsIgnoreCase(r1) == false) goto L9;
        return a.a;
    L9:
        if ("streaming".equalsIgnoreCase(r1) == false) goto L13;
        return a.b;
    L13:
        return a.a;
    }

    public static pq a(fs r5, com.applovin.impl.sdk.k r6) {
        if (r5 == null) goto L23;
        if (r6 == null) goto L21;
        String r1 = r5.d();     // Catch: Throwable -> L13
        if (URLUtil.isValidUrl(r1) == false) goto L9;
        Uri r2 = Uri.parse(r1);     // Catch: Throwable -> L13
        pq r3 = new pq();     // Catch: Throwable -> L13
        r3.a = r2;     // Catch: Throwable -> L13
        r3.b = r2;     // Catch: Throwable -> L13
        r3.g = a(r5);     // Catch: Throwable -> L13
        r3.c = a((String) r5.a().get("delivery"));     // Catch: Throwable -> L13
        r3.f = StringUtils.parseInt((String) r5.a().get("height"));     // Catch: Throwable -> L13
        r3.e = StringUtils.parseInt((String) r5.a().get("width"));     // Catch: Throwable -> L13
        r3.d = ((String) r5.a().get("type")).toLowerCase(Locale.ENGLISH);     // Catch: Throwable -> L13
        return r3;
    L9:
        r6.L();     // Catch: Throwable -> L13
        if (com.applovin.impl.sdk.t.a() == false) goto L25;
        r6.L().b("VastVideoFile", "Unable to create video file. Could not find URL.");     // Catch: Throwable -> L13
        return null;
    L25:
        return null;
    L13:
        th = move-exception;
        r6.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L17;
        r6.L().a("VastVideoFile", "Error occurred while initializing", th);
    L17:
        r6.B().a("VastVideoFile", th);
        return null;
    L21:
        throw new IllegalArgumentException("No sdk specified.");
    L23:
        throw new IllegalArgumentException("No node specified.");
    }

    public long a() {
        return this.g;
    }

    public void a(Uri r1) {
        this.b = r1;
    }

    public String b() {
        return this.d;
    }

    public Uri c() {
        return this.a;
    }

    public Uri d() {
        return this.b;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof pq) == true) goto L8;
        return false;
    L8:
        pq r9 = (pq) r8;
        if (this.e == r9.e) goto L12;
        return false;
    L12:
        if (this.f == r9.f) goto L15;
        return false;
    L15:
        if (this.g == r9.g) goto L17;
        return false;
    L17:
        Uri r1 = this.a;
        if (r1 == null) goto L23;
        if (r1.equals(r9.a) == false) goto L24;
    L25:
        Uri r2 = this.b;
        if (r2 == null) goto L31;
        if (r2.equals(r9.b) == true) goto L34;
    L32:
        return false;
    L34:
        if (this.c == r9.c) goto L36;
        return false;
    L36:
        String r3 = this.d;
        String r10 = r9.d;
        if (r3 != null) goto L43;
        if (r10 == null) goto L44;
        return false;
    L44:
        return true;
    L43:
        return r3.equals(r10);
    L31:
        if (r9.b == null) goto L34;
    L24:
        return false;
    L23:
        if (r9.a == null) goto L25;
        goto L24
    }

    public int hashCode() {
        Uri r0 = this.a;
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
        a r7 = this.c;
        if (r7 == null) goto L13;
        int r8 = r7.hashCode();
    L14:
        int r9 = (r6 + r8) * 31;
        String r10 = this.d;
        if (r10 == null) goto L18;
        r1 = r10.hashCode();
    L18:
        return ((((((r9 + r1) * 31) + this.e) * 31) + this.f) * 31) + Long.valueOf(this.g).hashCode();
    L13:
        r8 = 0;
        goto L14
    L9:
        r5 = 0;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }

    public String toString() {
        return "VastVideoFile{sourceVideoUri=" + this.a + ", videoUri=" + this.b + ", deliveryType=" + this.c + ", fileType='" + this.d + "', width=" + this.e + ", height=" + this.f + ", bitrate=" + this.g + '}';
    }
}
