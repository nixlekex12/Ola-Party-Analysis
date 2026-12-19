package com.yy.hiyo.channel.plugins.radio;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.plugins.radio.forecast.ForeCastController;
import com.yy.hiyo.channel.plugins.radio.service.FansClubServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public class RadioModuleLoader extends com.yy.appbase.core.e {
    public RadioModuleLoader() {
    }

    private static final com.yy.hiyo.channel.service.radio.a afterStartupThreeSecond$lambda$0(com.yy.framework.core.m r0, c0 r1) {
        return new com.yy.hiyo.channel.plugins.radio.service.i();
    }

    private static final com.yy.hiyo.channel.anchorfansclub.b afterStartupThreeSecond$lambda$1(com.yy.framework.core.m r0, c0 r1) {
        return new FansClubServiceImpl();
    }

    private static final com.yy.hiyo.channel.base.u afterStartupThreeSecond$lambda$2(com.yy.framework.core.m r0, c0 r1) {
        return new com.yy.hiyo.channel.plugins.radio.service.k();
    }

    public static /* synthetic */ com.yy.hiyo.channel.base.u g(com.yy.framework.core.m r0, c0 r1) {
        return afterStartupThreeSecond$lambda$2(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.service.radio.a h(com.yy.framework.core.m r0, c0 r1) {
        return afterStartupThreeSecond$lambda$0(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.anchorfansclub.b i(com.yy.framework.core.m r0, c0 r1) {
        return afterStartupThreeSecond$lambda$1(r0, r1);
    }

    public static /* synthetic */ ForeCastController j(com.yy.framework.core.m r0) {
        return registerForeCastController$lambda$3(r0);
    }

    private final void registerForeCastController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.G0, com.yy.appbase.a.d.H0, com.yy.appbase.a.d.I0}, null, ForeCastController.class, new h());
    }

    private static final ForeCastController registerForeCastController$lambda$3(com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        return new ForeCastController(r2);
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        super.afterStartupThreeSecond();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L5;
        r0.a(com.yy.hiyo.channel.service.radio.a.class, new e());
    L5:
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L8;
        r1.a(com.yy.hiyo.channel.anchorfansclub.b.class, new f());
    L8:
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L11;
        r2.a(com.yy.hiyo.channel.base.u.class, new g());
    L11:
        registerForeCastController();
    }
}
