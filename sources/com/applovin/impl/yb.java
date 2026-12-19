package com.applovin.impl;

import android.content.Context;
import android.text.SpannedString;
import android.text.TextUtils;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
public class yb {
    protected c a;
    protected boolean b;
    protected SpannedString c;
    protected SpannedString d;
    protected String e;
    protected String f;
    protected int g;
    protected int h;
    protected int i;
    protected int j;
    protected int k;
    protected int l;
    protected boolean m;

    static /* synthetic */ class a {
    }

    public static class b {
        final c a;
        boolean b;
        SpannedString c;
        SpannedString d;
        String e;
        String f;
        int g;
        int h;
        int i;
        int j;
        int k;
        int l;
        boolean m;

        public b(c r3) {
            this.g = 0;
            this.h = 0;
            this.i = -16777216;
            this.j = -16777216;
            this.k = 0;
            this.l = 0;
            this.a = r3;
        }

        public b a(int r1) {
            this.h = r1;
            return this;
        }

        public b a(Context r2) {
            this.h = R.drawable.applovin_ic_disclosure_arrow;
            this.l = r3.a(R.color.applovin_sdk_disclosureButtonColor, r2);
            return this;
        }

        public b a(SpannedString r1) {
            this.d = r1;
            return this;
        }

        public b a(String r1) {
            this.f = r1;
            return this;
        }

        public b a(boolean r1) {
            this.b = r1;
            return this;
        }

        public yb a() {
            return new yb(this, null);
        }

        public b b(int r1) {
            this.l = r1;
            return this;
        }

        public b b(SpannedString r1) {
            this.c = r1;
            return this;
        }

        public b b(String r1) {
            this.e = r1;
            return this;
        }

        public b b(boolean r1) {
            this.m = r1;
            return this;
        }

        public b c(int r1) {
            this.j = r1;
            return this;
        }

        public b c(String r2) {
            if (TextUtils.isEmpty(r2) == true) goto L5;
            SpannedString r0 = new SpannedString(r2);
        L7:
            return a(r0);
        L5:
            r0 = null;
            goto L7
        }

        public b d(int r1) {
            this.i = r1;
            return this;
        }

        public b d(String r2) {
            if (TextUtils.isEmpty(r2) == true) goto L5;
            SpannedString r0 = new SpannedString(r2);
        L7:
            return b(r0);
        L5:
            r0 = null;
            goto L7
        }
    }

    public static final enum c extends Enum {
        public static final c b = null;
        public static final c c = null;
        public static final c d = null;
        public static final c f = null;
        public static final c g = null;
        public static final c h = null;
        private static final /* synthetic */ c[] i = null;
        private final int a;

        static {
            b = new c("SECTION", 0, 0);
            c = new c("SECTION_CENTERED", 1, 1);
            d = new c("SIMPLE", 2, 2);
            f = new c("DETAIL", 3, 3);
            g = new c("RIGHT_DETAIL", 4, 4);
            h = new c("COUNT", 5, 5);
            i = a();
        }

        private c(String r1, int r2, int r3) {
            super(r1, r2);
            this.a = r3;
        }

        private static /* synthetic */ c[] a() {
            return new c[]{b, c, d, f, g, h};
        }

        public static c valueOf(String r1) {
            return (c) Enum.valueOf(c.class, r1);
        }

        public static c[] values() {
            return (c[]) i.clone();
        }

        public int b() {
            if (this != b) goto L7;
            return R.layout.mediation_debugger_list_section;
        L7:
            if (this != c) goto L11;
            return R.layout.mediation_debugger_list_section_centered;
        L11:
            if (this != d) goto L15;
            return android.R.layout.simple_list_item_1;
        L15:
            if (this != f) goto L18;
            return R.layout.applovin_debugger_list_item_detail;
        L18:
            return R.layout.mediation_debugger_list_item_right_detail;
        }

        public int c() {
            return this.a;
        }
    }

    private yb(b r3) {
        this.g = 0;
        this.h = 0;
        this.i = -16777216;
        this.j = -16777216;
        this.k = 0;
        this.l = 0;
        this.a = r3.a;
        this.b = r3.b;
        this.c = r3.c;
        this.d = r3.d;
        this.e = r3.e;
        this.f = r3.f;
        this.g = r3.g;
        this.h = r3.h;
        this.i = r3.i;
        this.j = r3.j;
        this.k = r3.k;
        this.l = r3.l;
        this.m = r3.m;
    }

    /* synthetic */ yb(b r1, a r2) {
        this(r1);
    }

    protected yb(c r3) {
        this.g = 0;
        this.h = 0;
        this.i = -16777216;
        this.j = -16777216;
        this.k = 0;
        this.l = 0;
        this.a = r3;
    }

    public static b a() {
        return a(c.g);
    }

    public static b a(c r1) {
        return new b(r1);
    }

    public static int n() {
        return c.h.c();
    }

    public String b() {
        return this.f;
    }

    public String c() {
        return this.e;
    }

    public int d() {
        return this.h;
    }

    public int e() {
        return this.l;
    }

    public SpannedString f() {
        return this.d;
    }

    public int g() {
        return this.j;
    }

    public int h() {
        return this.g;
    }

    public int i() {
        return this.k;
    }

    public int j() {
        return this.a.b();
    }

    public SpannedString k() {
        return this.c;
    }

    public int l() {
        return this.i;
    }

    public int m() {
        return this.a.c();
    }

    public boolean o() {
        return this.b;
    }

    public boolean p() {
        return this.m;
    }
}
