package com.yy.appbase.http.adapter.netfactory.config;

import com.hiyo.grace.components.config.e;
import com.hiyo.netlibbase.config.c;
import com.hiyo.netlibbase.config.d;
import com.hiyo.netlibbase.config.g;
import com.yy.appbase.http.GraceConfigManager;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes5.dex */
public class TimeoutConfig {
    public TimeoutConfig() {
    }

    public static g getCronetTimeOutConfig() {
        e r0 = GraceConfigManager.INSTANCE.getNetLibConfig();
        if (r0 != null) goto L5;
        c r1 = new c();
    L6:
        if (r1 != null) goto L10;
        return new g(9000, 9000, 9000);
    L10:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L35;
        int r2 = com.yy.base.utils.network.g.G(com.yy.base.g.b);
        if (com.yy.base.g.f == false) goto L15;
        m.l("TimeoutConfig", "netType = " + r2, new Object[0]);
    L15:
        if (r2 != 1) goto L19;
        return r1.j();
    L19:
        if (r2 != 6) goto L23;
        return r1.i();
    L23:
        if (r2 != 4) goto L27;
        return r1.h();
    L27:
        if (r2 != 3) goto L31;
        return r1.g();
    L31:
        if (r2 != 2) goto L35;
        return r1.f();
    L35:
        return r1.e();
    L5:
        r1 = r0.b();
        goto L6
    }

    public static g getTimeOutConfig() {
        e r0 = GraceConfigManager.INSTANCE.getNetLibConfig();
        if (r0 != null) goto L5;
        d r1 = new d();
    L6:
        if (r1 != null) goto L10;
        return new g(9000, 9000, 9000);
    L10:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L35;
        int r2 = com.yy.base.utils.network.g.G(com.yy.base.g.b);
        if (com.yy.base.g.f == false) goto L15;
        m.l("TimeoutConfig", "netType = " + r2, new Object[0]);
    L15:
        if (r2 != 1) goto L19;
        return r1.j();
    L19:
        if (r2 != 6) goto L23;
        return r1.i();
    L23:
        if (r2 != 4) goto L27;
        return r1.h();
    L27:
        if (r2 != 3) goto L31;
        return r1.g();
    L31:
        if (r2 != 2) goto L35;
        return r1.f();
    L35:
        return r1.e();
    L5:
        r1 = r0.c();
        goto L6
    }
}
