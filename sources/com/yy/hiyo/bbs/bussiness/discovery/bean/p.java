package com.yy.hiyo.bbs.bussiness.discovery.bean;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.MakeFriendsBCTab;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends com.yy.hiyo.bbs.base.bean.c {

    @NotNull
    private final MakeFriendsBCTab i;

    public p(@NotNull MakeFriendsBCTab r14) {
        Intrinsics.checkNotNullParameter(r14, "friendsBCTab");
        UserInfoKS r4 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(0);
        Intrinsics.checkNotNullExpressionValue(r4, "getService(IUserInfoServ…\n        .getUserInfo(0L)");
        super(r4, "", "", false, 0, "", 0);
        this.i = r14;
    }

    @NotNull
    public final MakeFriendsBCTab j() {
        return this.i;
    }
}
