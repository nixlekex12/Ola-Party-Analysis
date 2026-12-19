package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.mediation.MaxAdFormat;

/* JADX INFO: loaded from: classes.dex */
public class se {
    private a a;
    private String b;

    public static final enum a extends Enum {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        private static final /* synthetic */ a[] d = null;

        static {
            a = new a("AD_UNIT_ID", 0);
            b = new a("AD_FORMAT", 1);
            c = new a("AD", 2);
            d = a();
        }

        private a(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c};
        }

        public static a valueOf(String r1) {
            return (a) Enum.valueOf(a.class, r1);
        }

        public static a[] values() {
            return (a[]) d.clone();
        }
    }

    private se(a r1, String r2) {
        this.a = r1;
        this.b = r2;
    }

    public static se a(be r2) {
        String r3 = r2.Q();
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return null;
    L7:
        return new se(a.c, r3);
    }

    public static se a(MaxAdFormat r2) {
        String r3 = r2.getLabel();
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return null;
    L7:
        return new se(a.b, r3);
    }

    public static se a(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L7;
        return null;
    L7:
        return new se(a.a, r2);
    }

    public a a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }
}
