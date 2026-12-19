package com.yy.hiyo.newchannellist;

import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.newchannellist.internal.InnerDeepLinkService;
import com.yy.hiyo.newchannellist.v5.listui.eventtab.EventTabService;
import com.yy.hiyo.newchannellist.v5.listui.location.NearByService;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public final class NewChannelListModuleLoader extends com.yy.appbase.core.a {
    public NewChannelListModuleLoader() {
    }

    private static final h afterEnvInit$lambda$5$lambda$0(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return NewChannelListService.h.a();
    }

    private static final com.yy.hiyo.newchannellist.v5.a afterEnvInit$lambda$5$lambda$1(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.newchannellist.v5.b();
    }

    private static final com.yy.hiyo.newchannellist.internal.a afterEnvInit$lambda$5$lambda$2(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new InnerDeepLinkService();
    }

    private static final com.yy.hiyo.newchannellist.v5.listui.location.a afterEnvInit$lambda$5$lambda$3(com.yy.framework.core.m r1, com.yy.appbase.service.c0 r2) {
        FragmentActivity r3 = r1.getActivity();
        Intrinsics.checkNotNullExpressionValue(r3, "env.activity");
        return new NearByService(r3);
    }

    private static final com.yy.hiyo.newchannellist.v5.listui.eventtab.k afterEnvInit$lambda$5$lambda$4(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new EventTabService();
    }

    public static /* synthetic */ com.yy.hiyo.newchannellist.v5.listui.location.a g(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return afterEnvInit$lambda$5$lambda$3(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.newchannellist.v5.a h(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return afterEnvInit$lambda$5$lambda$1(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.newchannellist.v5.listui.eventtab.k i(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return afterEnvInit$lambda$5$lambda$4(r0, r1);
    }

    public static /* synthetic */ h j(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return afterEnvInit$lambda$5$lambda$0(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.newchannellist.internal.a k(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return afterEnvInit$lambda$5$lambda$2(r0, r1);
    }

    @Override // com.yy.appbase.core.a
    public void afterEnvInit() {
        super.afterEnvInit();
        com.yy.appbase.service.c0 r2 = ServiceManagerProxy.c();
        if (r2 == null) goto L6;
        r2.a(h.class, new p());
        r2.a(com.yy.hiyo.newchannellist.v5.a.class, new q());
        r2.a(com.yy.hiyo.newchannellist.internal.a.class, new s());
        r2.a(com.yy.hiyo.newchannellist.v5.listui.location.a.class, new t());
        r2.a(com.yy.hiyo.newchannellist.v5.listui.eventtab.k.class, new u());
        r2.U(h.class);
        r2.U(com.yy.hiyo.newchannellist.internal.a.class);
        return;
    }
}
