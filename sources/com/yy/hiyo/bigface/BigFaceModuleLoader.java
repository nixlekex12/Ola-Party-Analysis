package com.yy.hiyo.bigface;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.DontProguardClass;
import com.yy.framework.core.m;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class BigFaceModuleLoader extends com.yy.appbase.core.b {
    public BigFaceModuleLoader() {
    }

    private static final b afterStartupFiveSecond$lambda$0(m r0, c0 r1) {
        return new RoomBigFaceServices();
    }

    public static /* synthetic */ b g(m r0, c0 r1) {
        return afterStartupFiveSecond$lambda$0(r0, r1);
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        super.afterStartupThreeSecond();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(b.class, new a());
        return;
    }
}
