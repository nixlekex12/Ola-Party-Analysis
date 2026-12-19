package com.yy.hiyo.share.base;

import com.yy.socialplatformbase.data.HagoShareData;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class n {
    protected String a;
    protected String b;
    protected String c;
    protected String d;
    protected Map<String, Object> e;
    private HagoShareData f;

    public n() {
    }

    public Map<String, Object> a() {
        return this.e;
    }

    public HagoShareData b() {
        return this.f;
    }

    public String c() {
        return this.d;
    }

    public String d() {
        return this.b;
    }

    public String e() {
        return this.a;
    }

    public String f() {
        return this.c;
    }

    public void g(Map<String, Object> r1) {
        this.e = r1;
    }

    public void h(HagoShareData r1) {
        this.f = r1;
    }

    public String toString() {
        return "ShareBundle{title:" + this.a + ",text:" + this.b + ",url:" + this.c + ",imagePath:" + this.d + "}";
    }
}
