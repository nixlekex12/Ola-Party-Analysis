package com.yy.hiyo.bbs.bussiness.discoverpeople.homerecommend;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.hiyo.bbs.base.bean.m;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.DiscoverUser;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements com.yy.base.datamapper.b<DiscoverUser, m> {
    public c() {
    }

    @Override // com.yy.base.datamapper.b
    public /* bridge */ /* synthetic */ boolean a(DiscoverUser r1) {
        return c(r1);
    }

    @Override // com.yy.base.datamapper.b
    public /* bridge */ /* synthetic */ m b(DiscoverUser r1, Object[] r2) {
        return d(r1, r2);
    }

    public boolean c(@NotNull DiscoverUser r5) {
        Intrinsics.checkNotNullParameter(r5, "input");
        Long r6 = r5.user.uid;
        if (r6 != null) goto L6;
    L7:
        return true;
    L6:
        if (r6.longValue() != 0) goto L7;
        return false;
    }

    @NotNull
    public m d(@NotNull DiscoverUser r12, @NotNull Object... r13) {
        Intrinsics.checkNotNullParameter(r12, "input");
        Intrinsics.checkNotNullParameter(r13, "params");
        UserInfoKS r2 = ((g0) ServiceManagerProxy.getService(g0.class)).QD(r12);
        Intrinsics.checkNotNullExpressionValue(r2, "getService(IUserInfoServ…).fromDiscoverUser(input)");
        String r1 = r12.reason;
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        String r3 = r1;
        Long r4 = r12.type;
        Intrinsics.checkNotNullExpressionValue(r4, "input.type");
        long r5 = r4.longValue();
        Object r14 = r13[0];
        Intrinsics.f(r14, "null cannot be cast to non-null type kotlin.String");
        String r6 = (String) r14;
        Boolean r15 = r12.online;
        if (r15 != null) goto L8;
        boolean r8 = false;
    L10:
        return new m(r2, r3, r5, r6, false, r8, 16, null);
    L8:
        r8 = r15.booleanValue();
        goto L10
    }
}
