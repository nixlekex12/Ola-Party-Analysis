package com.yy.hiidostatis.inner;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public static int i = 20000;
    public static int j = 62;
    protected volatile boolean a;
    protected volatile boolean b;
    protected volatile String c;
    protected volatile String d;
    protected volatile String e;
    protected volatile String f;
    protected volatile String g;
    protected volatile int h;

    static {
    }

    public a() {
        this.a = true;
        this.d = "https://config.hiido.com/";
        this.e = "https://config.hiido.com/api/upload";
        this.f = "hdcommon_module_used_file";
        this.h = 100;
    }

    public String a() {
        return this.f;
    }

    protected String b() {
        return getClass().getName();
    }

    public String c() {
        return this.g;
    }

    public String d() {
        return this.c;
    }

    public String e() {
        return this.d;
    }

    public boolean f() {
        return this.a;
    }

    public boolean g() {
        return this.b;
    }

    protected void h(String r1) {
        com.yy.hiidostatis.inner.util.log.a.x(r1);
    }

    protected void i(String r1) {
        com.yy.hiidostatis.inner.util.log.a.y(r1);
    }

    protected void j(String r1) {
        com.yy.hiidostatis.inner.util.c.c(r1);
    }

    protected void k(String r1) {
        com.yy.hiidostatis.inner.util.log.c.w(r1);
    }
}
