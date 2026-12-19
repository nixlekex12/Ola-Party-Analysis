package com.applovin.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class x0 implements jm.b, hm.b {
    private final com.applovin.impl.sdk.k a;
    private final a b;
    private v0 c;
    private String d;

    public interface a {
        void a(v0 r1, String r2);

        void a(b r1, String r2);
    }

    public static final enum b extends Enum {
        public static final b a = null;
        public static final b b = null;
        public static final b c = null;
        public static final b d = null;
        private static final /* synthetic */ b[] f = null;

        static {
            a = new b("DEVELOPER_URI_NOT_FOUND", 0);
            b = new b("APPADSTXT_NOT_FOUND", 1);
            c = new b("MISSING_APPLOVIN_ENTRIES", 2);
            d = new b("MISSING_NON_APPLOVIN_ENTRIES", 3);
            f = a();
        }

        private b(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ b[] a() {
            return new b[]{a, b, c, d};
        }

        public static b valueOf(String r1) {
            return (b) Enum.valueOf(b.class, r1);
        }

        public static b[] values() {
            return (b[]) f.clone();
        }
    }

    public x0(com.applovin.impl.sdk.k r1, a r2) {
        this.a = r1;
        this.b = r2;
    }

    public void a() {
        v0 r0 = this.c;
        if (r0 == null) goto L5;
        this.b.a(r0, this.d);
        return;
    L5:
        jm r1 = new jm(this.a, this);
        this.a.l0().a(r1);
    }

    @Override // com.applovin.impl.jm.b
    public void a(b r3) {
        this.b.a(r3, null);
    }

    @Override // com.applovin.impl.hm.b
    public void a(b r2, String r3) {
        this.b.a(r2, r3);
    }

    @Override // com.applovin.impl.jm.b
    public void a(String r3) {
        hm r0 = new hm(this.a, r3, this);
        this.a.l0().a(r0);
    }

    @Override // com.applovin.impl.hm.b
    public void a(String r9, String r10) {
        HashMap r0 = new HashMap();
        ArrayList r1 = new ArrayList();
        String[] r11 = r9.split("\n");
        int r2 = r11.length;
        int r3 = 1;
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L14;
        int r7 = r3 + 1;
        w0 r6 = new w0(r11[r4], r3);
        if (r6.h() == false) goto L12;
        String r5 = r6.b();
        if (r0.containsKey(r5) == false) goto L9;
        List r8 = (List) r0.get(r5);
    L10:
        if (r8 == null) goto L13;
        r8.add(r6);
        r0.put(r5, r8);
    L13:
        r4 = r4 + 1;
        r3 = r7;
        goto L3
    L9:
        r8 = new ArrayList();
        goto L10
    L12:
        r1.add(r6);
        goto L13
    L14:
        this.c = new v0(r0, r1);
        this.d = r10;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L17;
        this.a.L().a("AppAdsTxtService", "app-ads.txt fetched: " + this.c);
    L17:
        this.b.a(this.c, r10);
    }
}
