package com.yy.hiyo.search;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.search.ui.HomeSearchController;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class SearchModuleLoader extends com.yy.appbase.core.b {
    public SearchModuleLoader() {
    }

    public static /* synthetic */ com.yy.hiyo.search.base.b g(com.yy.framework.core.m r0, c0 r1) {
        return lambda$afterStartupFiveSecond$1(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.search.base.a h(com.yy.framework.core.m r0, c0 r1) {
        return lambda$afterStartupFiveSecond$2(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.search.base.c i(com.yy.framework.core.m r0, c0 r1) {
        return lambda$afterStartupFiveSecond$0(r0, r1);
    }

    private static /* synthetic */ com.yy.hiyo.search.base.c lambda$afterStartupFiveSecond$0(com.yy.framework.core.m r0, c0 r1) {
        return new SearchService();
    }

    private static /* synthetic */ com.yy.hiyo.search.base.b lambda$afterStartupFiveSecond$1(com.yy.framework.core.m r0, c0 r1) {
        return new NSearchService();
    }

    private static /* synthetic */ com.yy.hiyo.search.base.a lambda$afterStartupFiveSecond$2(com.yy.framework.core.m r0, c0 r1) {
        return new HomeSearchService();
    }

    private void registerHomeSearchController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.F}, new int[]{com.yy.framework.core.e.k}, HomeSearchController.class, new m());
    }

    private void registerNSearchController() {
        int[] r0 = {com.yy.framework.core.d.OPEN_N_HOME_SEARCH_RESULT_WINDOW, com.yy.framework.core.d.CLOSE_N_HOME_SEARCH_RESULT_WINDOW};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(r0, new int[0], com.yy.hiyo.search.ui.newui.o.class, new q());
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        ServiceManagerProxy.d().a(com.yy.hiyo.search.base.c.class, new n());
        ServiceManagerProxy.d().a(com.yy.hiyo.search.base.b.class, new o());
        ServiceManagerProxy.d().a(com.yy.hiyo.search.base.a.class, new p());
        registerHomeSearchController();
        registerNSearchController();
    }
}
