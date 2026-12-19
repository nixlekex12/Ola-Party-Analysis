package com.yy.hiyo.bbs.bussiness.discovery.bean;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.SelfieTagTab;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends com.yy.hiyo.bbs.base.bean.c {

    @NotNull
    private final SelfieTagTab i;

    public m(@NotNull SelfieTagTab r14) {
        Intrinsics.checkNotNullParameter(r14, "selfieTagTab");
        UserInfoKS r4 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(0);
        Intrinsics.checkNotNullExpressionValue(r4, "getService(IUserInfoServ…\n        .getUserInfo(0L)");
        super(r4, "", "", false, 0, "", 0);
        this.i = r14;
    }

    @NotNull
    public final SelfieTagTab j() {
        return this.i;
    }
}
