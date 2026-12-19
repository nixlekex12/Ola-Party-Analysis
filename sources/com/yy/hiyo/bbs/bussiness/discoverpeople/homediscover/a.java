package com.yy.hiyo.bbs.bussiness.discoverpeople.homediscover;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.datamapper.b;
import com.yy.hiyo.bbs.base.bean.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.DiscoverUser;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a implements b<DiscoverUser, c> {
    public a() {
    }

    @Override // com.yy.base.datamapper.b
    public /* bridge */ /* synthetic */ boolean a(DiscoverUser r1) {
        return c(r1);
    }

    @Override // com.yy.base.datamapper.b
    public /* bridge */ /* synthetic */ c b(DiscoverUser r1, Object[] r2) {
        return d(r1, r2);
    }

    public boolean c(@NotNull DiscoverUser r5) {
        Intrinsics.checkNotNullParameter(r5, "input");
        Long r6 = r5.user.uid;
        Intrinsics.checkNotNullExpressionValue(r6, "input.user.uid");
        if (r6.longValue() <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public c d(@NotNull DiscoverUser r13, @NotNull Object... r14) {
        Intrinsics.checkNotNullParameter(r13, "input");
        Intrinsics.checkNotNullParameter(r14, "params");
        g0 r15 = (g0) ServiceManagerProxy.getService(g0.class);
        Long r0 = r13.user.uid;
        Intrinsics.checkNotNullExpressionValue(r0, "input.user.uid");
        UserInfoKS r3 = r15.u3(r0.longValue());
        Intrinsics.checkNotNullExpressionValue(r3, "serviceOf<IUserInfoServi…tUserInfo(input.user.uid)");
        Long r16 = r13.offline_at;
        Intrinsics.checkNotNullExpressionValue(r16, "input.offline_at");
        return new c(r3, "", "", false, 1, "", r16.longValue());
    }
}
