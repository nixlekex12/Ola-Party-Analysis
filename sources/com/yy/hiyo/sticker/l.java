package com.yy.hiyo.sticker;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;

/* JADX INFO: loaded from: classes9.dex */
public class l extends com.yy.appbase.core.b {
    public l() {
    }

    public static /* synthetic */ a g(com.yy.framework.core.m r0, c0 r1) {
        return h(r0, r1);
    }

    private static /* synthetic */ a h(com.yy.framework.core.m r0, c0 r1) {
        return new r();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        ServiceManagerProxy.c().a(a.class, new k());
    }
}
