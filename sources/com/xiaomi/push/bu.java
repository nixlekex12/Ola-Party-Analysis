package com.xiaomi.push;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class bu implements Cloneable {
    public static final String a = null;
    public static String b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f238a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private bw f239a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f240a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private boolean f241b;
    private String c;
    private String d;
    private String e;

    static {
        a = l.a;
    }

    public bu(Map<String, Integer> r2, int r3, String r4, bw r5) {
        this.f240a = bt.f223a;
        this.f241b = true;
        a(r2, r3, r4, r5);
    }

    public static final String a() {
        String r0 = b;
        if (r0 == null) goto L6;
        return r0;
    L6:
        if (j.m582a() == false) goto L10;
        return "";
    L10:
        if (j.b() == true) goto L12;
        return "app.chat.global.xiaomi.net";
    L12:
        return a;
    }

    public static final void a(String r1) {
        if (com.xiaomi.channel.commonutils.android.f.m180a(com.xiaomi.channel.commonutils.android.j.m184a()) == true) goto L5;
    L7:
        b = r1;
        return;
    L5:
        if (j.b() == false) goto L7;
    }

    private void a(Map<String, Integer> r1, int r2, String r3, bw r4) {
        this.f238a = r2;
        this.c = r3;
        this.f239a = r4;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public int m397a() {
        return this.f238a;
    }

    public void a(boolean r1) {
        this.f240a = r1;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m398a() {
        return this.f240a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] mo399a() {
        return null;
    }

    public String b() {
        return this.e;
    }

    public void b(String r1) {
        this.e = r1;
    }

    public String c() {
        if (this.d != null) goto L6;
        this.d = a();
    L6:
        return this.d;
    }

    public void c(String r1) {
        this.d = r1;
    }
}
