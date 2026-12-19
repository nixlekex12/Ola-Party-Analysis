package com.yy.hiyo.videoeffect;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;

/* JADX INFO: loaded from: classes9.dex */
public class w extends com.yy.appbase.core.b {
    public w() {
    }

    public static /* synthetic */ com.yy.hiyo.videoeffect.venus.a g(com.yy.framework.core.m r0, c0 r1) {
        return i(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.videoeffect.orangefilter.a h(com.yy.framework.core.m r0, c0 r1) {
        return j(r0, r1);
    }

    private static /* synthetic */ com.yy.hiyo.videoeffect.venus.a i(com.yy.framework.core.m r0, c0 r1) {
        return t.g.a();
    }

    private static /* synthetic */ com.yy.hiyo.videoeffect.orangefilter.a j(com.yy.framework.core.m r0, c0 r1) {
        return m.A.a();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        ServiceManagerProxy.d().a(com.yy.hiyo.videoeffect.venus.a.class, new u());
        ServiceManagerProxy.d().a(com.yy.hiyo.videoeffect.orangefilter.a.class, new v());
        ((com.yy.hiyo.videoeffect.orangefilter.a) ServiceManagerProxy.getService(com.yy.hiyo.videoeffect.orangefilter.a.class)).UF();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupTenSecond() {
        a.a();
    }
}
