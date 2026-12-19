package com.yy.hiyo.bbs.bussiness.discoverpeople.homerecommend;

import biz.CInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.hiyo.bbs.base.bean.l;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import net.ihago.bbs.srv.mgr.DiscoverUser;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements com.yy.base.datamapper.b<DiscoverUser, l> {
    public b() {
    }

    @Override // com.yy.base.datamapper.b
    public /* bridge */ /* synthetic */ boolean a(DiscoverUser r1) {
        return c(r1);
    }

    @Override // com.yy.base.datamapper.b
    public /* bridge */ /* synthetic */ l b(DiscoverUser r1, Object[] r2) {
        return d(r1, r2);
    }

    public boolean c(@NotNull DiscoverUser r4) {
        Intrinsics.checkNotNullParameter(r4, "input");
        String r0 = r4.channel.cinfo.cid;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L17;
        Integer r5 = r4.channel.plugin_info.type;
        if (r5 != null) goto L14;
        return false;
    L14:
        if (r5.intValue() != 14) goto L18;
        return true;
    L18:
        return false;
    L17:
        return false;
    L5:
        if (h.C(r0) == true) goto L8;
        r1 = false;
        goto L9
    }

    @NotNull
    public l d(@NotNull DiscoverUser r14, @NotNull Object... r15) {
        Intrinsics.checkNotNullParameter(r14, "input");
        Intrinsics.checkNotNullParameter(r15, "params");
        UserInfoKS r4 = ((g0) ServiceManagerProxy.getService(g0.class)).QD(r14);
        Intrinsics.checkNotNullExpressionValue(r4, "getService(IUserInfoServ…).fromDiscoverUser(input)");
        CInfo r1 = r14.channel.cinfo;
        String r2 = r1.cid;
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        String r3 = r1.room_avatar;
        if (r3 != null) goto L8;
        String r5 = "";
    L9:
        String r6 = r14.reason;
        if (r6 != null) goto L12;
        String r7 = "";
    L13:
        Long r8 = r14.type;
        Intrinsics.checkNotNullExpressionValue(r8, "input.type");
        long r9 = r8.longValue();
        Object r16 = r15[0];
        Intrinsics.f(r16, "null cannot be cast to non-null type kotlin.String");
        String r17 = (String) r16;
        Boolean r18 = r14.online;
        if (r18 != null) goto L16;
        boolean r10 = false;
    L18:
        return new l(r2, r5, r4, r7, r9, r17, false, r10, 64, null);
    L16:
        r10 = r18.booleanValue();
        goto L18
    L12:
        r7 = r6;
        goto L13
    L8:
        r5 = r3;
        goto L9
    }
}
