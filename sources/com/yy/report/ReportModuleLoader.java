package com.yy.report;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.DontProguardClass;
import com.yy.framework.core.d0;
import com.yy.framework.core.m;
import com.yy.hiyo.report.base.h;
import com.yy.report.controller.BannedService;
import com.yy.report.controller.ReportController;

/* JADX INFO: loaded from: classes10.dex */
@DontProguardClass
public class ReportModuleLoader extends com.yy.appbase.core.b {
    public ReportModuleLoader() {
    }

    public static /* synthetic */ com.yy.hiyo.report.base.a g(m r0, c0 r1) {
        return lambda$afterStartupTenSecond$1(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.report.base.d h(m r0, c0 r1) {
        return lambda$afterStartupFiveSecond$0(r0, r1);
    }

    private static /* synthetic */ com.yy.hiyo.report.base.d lambda$afterStartupFiveSecond$0(m r0, c0 r1) {
        return new e();
    }

    private static /* synthetic */ com.yy.hiyo.report.base.a lambda$afterStartupTenSecond$1(m r0, c0 r1) {
        return new BannedService();
    }

    private void registerBannedController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{d0.f}, null, com.yy.report.controller.a.class, new a());
    }

    private void registerReportController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{h.a, h.b, d0.a, d0.b, d0.c, d0.d, d0.e}, null, ReportController.class, new d());
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        registerReportController();
        registerBannedController();
        ServiceManagerProxy.d().a(com.yy.hiyo.report.base.d.class, new c());
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupTenSecond() {
        ServiceManagerProxy.d().a(com.yy.hiyo.report.base.a.class, new b());
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
    }
}
