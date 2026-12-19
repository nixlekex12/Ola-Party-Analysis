package com.yy.hiyo.bbs.bussiness.discoverpeople.homerecommend;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.hiyo.bbs.base.bean.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import net.ihago.bbs.srv.mgr.DiscoverUser;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements com.yy.base.datamapper.b<DiscoverUser, n> {
    public d() {
    }

    @Override // com.yy.base.datamapper.b
    public /* bridge */ /* synthetic */ boolean a(DiscoverUser r1) {
        return c(r1);
    }

    @Override // com.yy.base.datamapper.b
    public /* bridge */ /* synthetic */ n b(DiscoverUser r1, Object[] r2) {
        return d(r1, r2);
    }

    public boolean c(@NotNull DiscoverUser r2) {
        Intrinsics.checkNotNullParameter(r2, "input");
        String r3 = r2.channel.cinfo.cid;
        if (r3 != null) goto L5;
    L8:
        boolean r4 = true;
    L10:
        return !r4;
    L5:
        if (h.C(r3) == true) goto L8;
        r4 = false;
        goto L10
    }

    @NotNull
    public n d(@NotNull DiscoverUser r13, @NotNull Object... r14) {
        Intrinsics.checkNotNullParameter(r13, "input");
        Intrinsics.checkNotNullParameter(r14, "params");
        UserInfoKS r3 = ((g0) ServiceManagerProxy.getService(g0.class)).QD(r13);
        Intrinsics.checkNotNullExpressionValue(r3, "getService(IUserInfoServ…).fromDiscoverUser(input)");
        String r1 = r13.channel.cinfo.cid;
        if (r1 != null) goto L5;
        String r4 = "";
    L6:
        String r2 = r13.reason;
        if (r2 != null) goto L9;
        String r5 = "";
    L10:
        Long r6 = r13.type;
        Intrinsics.checkNotNullExpressionValue(r6, "input.type");
        long r7 = r6.longValue();
        Object r15 = r14[0];
        Intrinsics.f(r15, "null cannot be cast to non-null type kotlin.String");
        String r16 = (String) r15;
        Boolean r17 = r13.online;
        if (r17 != null) goto L13;
        boolean r9 = false;
    L15:
        return new n(r4, r3, r5, r7, r16, false, r9, 32, null);
    L13:
        r9 = r17.booleanValue();
        goto L15
    L9:
        r5 = r2;
        goto L10
    L5:
        r4 = r1;
        goto L6
    }
}
