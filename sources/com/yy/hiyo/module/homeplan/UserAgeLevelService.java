package com.yy.hiyo.module.homeplan;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.j;
import com.yy.appbase.service.f0;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.framework.core.a0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import java.util.Collections;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.policy.srv.minors.AgeInfo;
import net.ihago.policy.srv.minors.GetAgeLevelReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class UserAgeLevelService implements f0, t {

    @NotNull
    private final String a;

    @NotNull
    private final HashMap<Long, Integer> b;

    @Nullable
    private j c;

    public UserAgeLevelService() {
        this.a = "UserAgeLevelService";
        this.b = new HashMap();
        z.i().p(a0.A, this);
    }

    public static final /* synthetic */ HashMap b(UserAgeLevelService r0) {
        return r0.b;
    }

    public static final /* synthetic */ j c(UserAgeLevelService r0) {
        return r0.c;
    }

    private final void d(final long r3, String r5, final j r6) {
        AgeInfo r7 = new AgeInfo.Builder().uid(Long.valueOf(r3)).birthday(r5).build();
        GetAgeLevelReq r8 = new GetAgeLevelReq.Builder().infos(Collections.singletonList(r7)).build();
        p0.a r0 = p0.a;
        Object r1 = net.ihago.policy.srv.minors.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r8, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.policy.srv.minors.a) ((l) r1)).a(r8).a().a(new UserAgeLevelService$requestAgeLevel$1(this, r3, r6)).a(new UserAgeLevelService$requestAgeLevel$2(this, r3, r6));
    }

    @Override // com.yy.appbase.service.f0
    public void DN(long r5, @Nullable j r7) {
        String r2 = "";
        if (r5 == com.yy.appbase.account.b.n()) goto L5;
    L4:
        d(r5, r2, r7);
        return;
    L5:
        c0 r0 = ServiceManagerProxy.d();
        String r1 = null;
        if (r0 == null) goto L10;
        g0 r3 = (g0) r0.U(g0.class);
        if (r3 == null) goto L10;
        UserInfoKS r4 = r3.u3(r5);
    L11:
        if (r4 == null) goto L13;
        r1 = r4.birthday;
    L13:
        if (r1 == null) goto L4;
        r2 = r1;
    L10:
        r4 = null;
        goto L11
    }

    @Override // com.yy.appbase.service.f0
    public void GJ(@Nullable j r1) {
        this.c = r1;
    }

    @Override // com.yy.appbase.service.f0
    public int aC(long r10) {
        if (r10 > 0) goto L5;
        return -1;
    L5:
        Integer r1 = this.b.get(Long.valueOf(r10));
        if (r1 != null) goto L8;
        Integer r2 = Integer.valueOf(d1.l("agelevel_" + r10, -1));
        if (r2.intValue() == (-1)) goto L12;
        this.b.put(Long.valueOf(r10), r2);
    L12:
        f0.a.a(this, r10, null, 2, null);
        return r2.intValue();
    L8:
        return r1.intValue();
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.NOTIFICATION);
        if (r9.a == a0.A) goto L5;
        return;
    L5:
        if (com.yy.appbase.account.b.n() <= 0) goto L9;
        m.l(this.a, "user info update notify", new Object[0]);
        f0.a.a(this, com.yy.appbase.account.b.n(), null, 2, null);
        return;
    }
}
