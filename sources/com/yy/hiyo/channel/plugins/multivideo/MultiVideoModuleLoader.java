package com.yy.hiyo.channel.plugins.multivideo;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public final class MultiVideoModuleLoader extends com.yy.appbase.core.e {
    public MultiVideoModuleLoader() {
    }

    public static /* synthetic */ com.yy.hiyo.channel.plugins.multivideo.mainpage.k g(com.yy.framework.core.m r0) {
        return registerOpenMultiVideoRoomCotroller$lambda$0(r0);
    }

    private final void registerOpenMultiVideoRoomCotroller() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.k0}, null, com.yy.hiyo.channel.plugins.multivideo.mainpage.k.class, new h());
    }

    private static final com.yy.hiyo.channel.plugins.multivideo.mainpage.k registerOpenMultiVideoRoomCotroller$lambda$0(com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullExpressionValue(r2, "env");
        return new com.yy.hiyo.channel.plugins.multivideo.mainpage.k(r2);
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        registerOpenMultiVideoRoomCotroller();
    }
}
