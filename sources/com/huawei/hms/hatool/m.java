package com.huawei.hms.hatool;

/* JADX INFO: loaded from: classes4.dex */
public class m {
    public k a;
    public k b;
    public k c;
    public k d;

    public m(String r1) {
    }

    public k a() {
        return this.c;
    }

    public k a(String r3) {
        if (r3.equals("oper") == false) goto L7;
        return c();
    L7:
        if (r3.equals("maint") == false) goto L11;
        return b();
    L11:
        if (r3.equals("diffprivacy") == false) goto L15;
        return a();
    L15:
        if (r3.equals("preins") == true) goto L17;
        y.f("hmsSdk", "HiAnalyticsInstData.getConfig(type): wrong type: " + r3);
        return null;
    L17:
        return d();
    }

    public void a(k r1) {
        this.a = r1;
    }

    public k b() {
        return this.a;
    }

    public void b(k r1) {
        this.b = r1;
    }

    public k c() {
        return this.b;
    }

    public k d() {
        return this.d;
    }
}
