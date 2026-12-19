package com.huawei.hms.hatool;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class m1 {
    public k a;
    public k b;
    public Context c;
    public String d;

    public m1(Context r1) {
        if (r1 == null) goto L5;
        this.c = r1.getApplicationContext();
    L5:
        this.a = new k();
        this.b = new k();
    }

    public m1 a(int r3, String r4) {
        y.c("hmsSdk", "Builder.setCollectURL(int type,String collectURL) is execute.TYPE : " + r3);
        if (v0.b(r4) == true) goto L5;
        r4 = "";
    L5:
        if (r3 != 0) goto L7;
        k r5 = this.a;
    L11:
        r5.b(r4);
    L12:
        return this;
    L7:
        if (r3 == 1) goto L9;
        y.f("hmsSdk", "Builder.setCollectURL(int type,String collectURL): invalid type!");
        goto L12
    L9:
        r5 = this.b;
        goto L11
    }

    public m1 a(String r3) {
        y.c("hmsSdk", "Builder.setAppID is execute");
        this.d = r3;
        return this;
    }

    @Deprecated
    public m1 a(boolean r3) {
        y.c("hmsSdk", "Builder.setEnableImei(boolean isReportAndroidImei) is execute.");
        this.a.j().a(r3);
        this.b.j().a(r3);
        return this;
    }

    public void a() {
        if (this.c != null) goto L6;
        y.b("hmsSdk", "analyticsConf create(): context is null,create failed!");
        return;
    L6:
        y.c("hmsSdk", "Builder.create() is execute.");
        j1 r0 = new j1("_hms_config_tag");
        r0.b(new k(this.a));
        r0.a(new k(this.b));
        h1.a().a(this.c);
        i1.a().a(this.c);
        o1.c().a(r0);
        h1.a().a(this.d);
    }

    @Deprecated
    public m1 b(boolean r3) {
        y.c("hmsSdk", "Builder.setEnableSN(boolean isReportSN) is execute.");
        this.a.j().b(r3);
        this.b.j().b(r3);
        return this;
    }

    @Deprecated
    public m1 c(boolean r3) {
        y.c("hmsSdk", "Builder.setEnableUDID(boolean isReportUDID) is execute.");
        this.a.j().c(r3);
        this.b.j().c(r3);
        return this;
    }
}
