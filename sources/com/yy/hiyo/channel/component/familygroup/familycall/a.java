package com.yy.hiyo.channel.component.familygroup.familycall;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.appbase.unifyconfig.config.r2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    public final boolean a() {
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
        if (kotlin.text.h.z("US", r0.region, true) == false) goto L14;
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r1 instanceof q2) == false) goto L7;
        q2 r2 = (q2) r1;
    L8:
        if (r2 == null) goto L12;
        r2 r3 = r2.a();
        if (r3 == null) goto L12;
        return r3.V1;
    L12:
        return false;
    L7:
        r2 = null;
        goto L8
    L14:
        return true;
    }
}
