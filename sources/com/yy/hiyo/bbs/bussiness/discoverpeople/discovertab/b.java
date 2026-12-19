package com.yy.hiyo.bbs.bussiness.discoverpeople.discovertab;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.DiscoverUser;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class b implements com.yy.base.datamapper.b<DiscoverUser, com.yy.hiyo.bbs.bussiness.discovery.bean.e> {
    public b() {
    }

    @Override // com.yy.base.datamapper.b
    public /* bridge */ /* synthetic */ boolean a(DiscoverUser r1) {
        return c(r1);
    }

    @Override // com.yy.base.datamapper.b
    public /* bridge */ /* synthetic */ com.yy.hiyo.bbs.bussiness.discovery.bean.e b(DiscoverUser r1, Object[] r2) {
        return d(r1, r2);
    }

    public boolean c(@NotNull DiscoverUser r4) {
        Intrinsics.checkNotNullParameter(r4, "input");
        String r0 = r4.game.gid;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        return false;
    L11:
        if (((i) ServiceManagerProxy.getService(i.class)).getGameInfoByGid(r4.game.gid) == null) goto L15;
        return true;
    L15:
        return false;
    L5:
        if (kotlin.text.h.C(r0) == true) goto L8;
        r1 = false;
        goto L9
    }

    @NotNull
    public com.yy.hiyo.bbs.bussiness.discovery.bean.e d(@NotNull DiscoverUser r13, @NotNull Object... r14) {
        Intrinsics.checkNotNullParameter(r13, "input");
        Intrinsics.checkNotNullParameter(r14, "params");
        GameInfo r0 = ((i) ServiceManagerProxy.getService(i.class)).getGameInfoByGid(r13.game.gid);
        Intrinsics.e(r0);
        net.ihago.bbs.srv.mgr.GameInfo r1 = r13.game;
        String r3 = r1.desc;
        if (r3 != null) goto L5;
        r3 = "";
    L5:
        String r2 = r1.im;
        if (r2 != null) goto L8;
        r2 = "";
    L8:
        com.yy.hiyo.bbs.bussiness.discovery.bean.d r4 = new com.yy.hiyo.bbs.bussiness.discovery.bean.d(r0, r3, r2);
        Object r5 = r14[3];
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.appbase.kvo.UserInfoKS");
        UserInfoKS r6 = (UserInfoKS) r5;
        String r7 = r13.reason;
        if (r7 != null) goto L11;
        String r8 = "";
    L12:
        String r9 = r13.distance;
        if (r9 != null) goto L15;
        String r10 = "";
    L16:
        Boolean r11 = r13.online;
        if (r11 != null) goto L19;
        boolean r12 = false;
    L20:
        Long r15 = r13.type;
        Intrinsics.checkNotNullExpressionValue(r15, "input.type");
        long r16 = r15.longValue();
        Object r17 = r14[0];
        Intrinsics.f(r17, "null cannot be cast to non-null type kotlin.String");
        Long r18 = r13.offline_at;
        Intrinsics.checkNotNullExpressionValue(r18, "input.offline_at");
        String r19 = r8;
        String r20 = r10;
        boolean r21 = r12;
        return new com.yy.hiyo.bbs.bussiness.discovery.bean.e(r4, r6, r19, r20, r21, r16, (String) r17, r18.longValue());
    L19:
        r12 = r11.booleanValue();
        goto L20
    L15:
        r10 = r9;
        goto L16
    L11:
        r8 = r7;
        goto L12
    }
}
