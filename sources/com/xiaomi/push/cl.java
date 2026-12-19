package com.xiaomi.push;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public class cl extends cj {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private a f263a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private b f264a;
    private String b;

    public static final enum a extends Enum<a> {
        public static final a a = null;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private static final /* synthetic */ a[] f265a = null;
        public static final a b = null;
        public static final a c = null;
        public static final a d = null;
        public static final a e = null;

        static {
            a r0 = new a("chat", 0);
            a = r0;
            a r1 = new a("available", 1);
            b = r1;
            a r3 = new a("away", 2);
            c = r3;
            a r5 = new a("xa", 3);
            d = r5;
            a r7 = new a("dnd", 4);
            e = r7;
            f265a = new a[]{r0, r1, r3, r5, r7};
        }

        private a(String r1, int r2) {
            super(r1, r2);
        }

        public static a valueOf(String r1) {
            return (a) Enum.valueOf(a.class, r1);
        }

        public static a[] values() {
            return (a[]) f265a.clone();
        }
    }

    public static final enum b extends Enum<b> {
        public static final b a = null;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private static final /* synthetic */ b[] f266a = null;
        public static final b b = null;
        public static final b c = null;
        public static final b d = null;
        public static final b e = null;
        public static final b f = null;
        public static final b g = null;
        public static final b h = null;

        static {
            b r0 = new b("available", 0);
            a = r0;
            b r1 = new b("unavailable", 1);
            b = r1;
            b r3 = new b("subscribe", 2);
            c = r3;
            b r5 = new b("subscribed", 3);
            d = r5;
            b r7 = new b("unsubscribe", 4);
            e = r7;
            b r9 = new b("unsubscribed", 5);
            f = r9;
            b r11 = new b("error", 6);
            g = r11;
            b r13 = new b("probe", 7);
            h = r13;
            f266a = new b[]{r0, r1, r3, r5, r7, r9, r11, r13};
        }

        private b(String r1, int r2) {
            super(r1, r2);
        }

        public static b valueOf(String r1) {
            return (b) Enum.valueOf(b.class, r1);
        }

        public static b[] values() {
            return (b[]) f266a.clone();
        }
    }

    public cl(Bundle r3) {
        super(r3);
        this.f264a = b.a;
        this.a = Integer.MIN_VALUE;
        if (r3.containsKey("ext_pres_type") == false) goto L6;
        this.f264a = b.valueOf(r3.getString("ext_pres_type"));
    L6:
        if (r3.containsKey("ext_pres_status") == false) goto L9;
        this.b = r3.getString("ext_pres_status");
    L9:
        if (r3.containsKey("ext_pres_prio") == false) goto L12;
        this.a = r3.getInt("ext_pres_prio");
    L12:
        if (r3.containsKey("ext_pres_mode") == false) goto L15;
        this.f263a = a.valueOf(r3.getString("ext_pres_mode"));
        return;
    }

    public cl(b r2) {
        this.f264a = b.a;
        this.a = Integer.MIN_VALUE;
        a(r2);
    }

    @Override // com.xiaomi.push.cj
    public Bundle a() {
        Bundle r0 = super.a();
        b r1 = this.f264a;
        if (r1 == null) goto L5;
        r0.putString("ext_pres_type", r1.toString());
    L5:
        String r2 = this.b;
        if (r2 == null) goto L8;
        r0.putString("ext_pres_status", r2);
    L8:
        int r3 = this.a;
        if (r3 == Integer.MIN_VALUE) goto L11;
        r0.putInt("ext_pres_prio", r3);
    L11:
        a r4 = this.f263a;
        if (r4 != null) goto L14;
    L16:
        return r0;
    L14:
        if (r4 == a.b) goto L16;
        r0.putString("ext_pres_mode", r4.toString());
        goto L16
    }

    @Override // com.xiaomi.push.cj
    /* JADX INFO: renamed from: a */
    public String mo427a() {
        StringBuilder r0 = new StringBuilder();
        r0.append("<presence");
        if (p() == null) goto L6;
        r0.append(" xmlns=\"");
        r0.append(p());
        r0.append("\"");
    L6:
        if (j() == null) goto L9;
        r0.append(" id=\"");
        r0.append(j());
        r0.append("\"");
    L9:
        if (l() == null) goto L12;
        r0.append(" to=\"");
        r0.append(cu.a(l()));
        r0.append("\"");
    L12:
        if (m() == null) goto L15;
        r0.append(" from=\"");
        r0.append(cu.a(m()));
        r0.append("\"");
    L15:
        if (k() == null) goto L18;
        r0.append(" chid=\"");
        r0.append(cu.a(k()));
        r0.append("\"");
    L18:
        if (this.f264a == null) goto L20;
        r0.append(" type=\"");
        r0.append(this.f264a);
        r0.append("\"");
    L20:
        r0.append(">");
        if (this.b == null) goto L24;
        r0.append("<status>");
        r0.append(cu.a(this.b));
        r0.append("</status>");
    L24:
        if (this.a == Integer.MIN_VALUE) goto L26;
        r0.append("<priority>");
        r0.append(this.a);
        r0.append("</priority>");
    L26:
        a r1 = this.f263a;
        if (r1 != null) goto L29;
    L31:
        r0.append(o());
        cn r2 = m428a();
        if (r2 == null) goto L34;
        r0.append(r2.m431a());
    L34:
        r0.append("</presence>");
        return r0.toString();
    L29:
        if (r1 == a.b) goto L31;
        r0.append("<show>");
        r0.append(this.f263a);
        r0.append("</show>");
        goto L31
    }

    public void a(int r4) {
        if (r4 < (-128)) goto L9;
        if (r4 > 128) goto L9;
        this.a = r4;
        return;
    L9:
        throw new IllegalArgumentException("Priority value " + r4 + " is not valid. Valid range is -128 through 128.");
    }

    public void a(a r1) {
        this.f263a = r1;
    }

    public void a(b r2) {
        if (r2 == null) goto L6;
        this.f264a = r2;
        return;
    L6:
        throw new NullPointerException("Type cannot be null");
    }

    public void a(String r1) {
        this.b = r1;
    }
}
