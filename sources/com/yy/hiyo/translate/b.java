package com.yy.hiyo.translate;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.core.m;

/* JADX INFO: loaded from: classes9.dex */
public class b extends com.yy.appbase.core.b {
    public b() {
    }

    public static /* synthetic */ com.yy.hiyo.translate.base.a g(m r0, c0 r1) {
        return h(r0, r1);
    }

    private static /* synthetic */ com.yy.hiyo.translate.base.a h(m r0, c0 r1) {
        return new TranslateService();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        ServiceManagerProxy.d().a(com.yy.hiyo.translate.base.a.class, new a());
    }
}
