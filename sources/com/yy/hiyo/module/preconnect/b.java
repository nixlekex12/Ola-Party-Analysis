package com.yy.hiyo.module.preconnect;

import com.hiyo.grace.components.dispatcher.BizScenc;
import com.hiyo.grace.s0;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.unifyconfig.config.u5;
import com.yy.base.okhttp.g;
import com.yy.base.utils.d1;
import com.yy.hiyo.login.account.m;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class b {
    private long a;
    private long b;

    static /* synthetic */ class a {
    }

    /* JADX INFO: renamed from: com.yy.hiyo.module.preconnect.b$b, reason: collision with other inner class name */
    private static final class C2148b {
        private static final b a = null;

        static {
            a = new b(null);
        }

        static /* synthetic */ b a() {
            return a;
        }
    }

    private b() {
    }

    /* synthetic */ b(a r1) {
        this();
    }

    public static b a() {
        return C2148b.a();
    }

    public static boolean b() {
        return !d1.g("key_pre_connect_enable", true);
    }

    public void c() {
        if (b() == false) goto L6;
        return;
    L6:
        if ((System.currentTimeMillis() - this.a) <= 300000) goto L9;
        this.a = System.currentTimeMillis();
        g.r().V(u5.a());
        return;
    }

    public void d() {
        if (m.A() == false) goto L7;
        com.yy.base.logger.m.l("HostPreConnectManager", "preConnectLogin cancel, logined", new Object[0]);
        return;
    L7:
        if (b() == false) goto L9;
        return;
    L9:
        List<s0.a.C0498a> r0 = u5.b();
        if (r0.isEmpty() == false) goto L12;
        s0.a.C0498a r3 = new s0.a.C0498a(UriProvider.v0(), BizScenc.NORMAL_LOGIN);
        com.yy.base.logger.m.l("HostPreConnectManager", "preConnectLogin host: " + UriProvider.v0(), new Object[0]);
        r0.add(r3);
        com.yy.base.logger.m.l("HostPreConnectManager", "using default login host", new Object[0]);
    L12:
        g.r().V(r0);
    }

    public void e() {
        if (b() == false) goto L6;
        return;
    L6:
        if ((System.currentTimeMillis() - this.b) <= 300000) goto L9;
        this.b = System.currentTimeMillis();
        g.r().V(u5.c());
        return;
    }
}
