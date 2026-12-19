package com.yy.hiyo.record;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;

/* JADX INFO: loaded from: classes9.dex */
public class n extends com.yy.appbase.core.b {
    public n() {
    }

    public static /* synthetic */ com.yy.hiyo.record.base.b g(com.yy.framework.core.m r0, c0 r1) {
        return h(r0, r1);
    }

    private static /* synthetic */ com.yy.hiyo.record.base.b h(com.yy.framework.core.m r0, c0 r1) {
        return new k(r0);
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        ServiceManagerProxy.getService(com.yy.hiyo.record.base.b.class);
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupTenSecond() {
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        ServiceManagerProxy.d().a(com.yy.hiyo.record.base.b.class, new m());
    }
}
