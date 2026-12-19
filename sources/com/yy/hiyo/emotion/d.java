package com.yy.hiyo.emotion;

import com.yy.appbase.service.ServiceManagerProxy;

/* JADX INFO: loaded from: classes5.dex */
public class d extends com.yy.appbase.core.b {
    public d() {
    }

    private void g() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.h.a}, null, b.class, new c());
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        g();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupTenSecond() {
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
    }
}
