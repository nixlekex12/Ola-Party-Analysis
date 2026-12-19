package com.yy.hiyo.user.profile.online;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.online.srv.online.GetOnlineStatusReq;
import net.ihago.online.srv.online.GetOnlineStatusRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class OnlineRequest {
    public OnlineRequest() {
    }

    public final void a(@NotNull List<Long> r4, @NotNull final com.yy.appbase.callback.b<GetOnlineStatusRes> r5) {
        Intrinsics.checkNotNullParameter(r4, "uids");
        Intrinsics.checkNotNullParameter(r5, "callback");
        m.l("OnlineRequest", "requestOnlineStatus", new Object[0]);
        GetOnlineStatusReq r6 = new GetOnlineStatusReq.Builder().uids(r4).build();
        p0.a r0 = p0.a;
        Object r1 = net.ihago.online.srv.online.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r6, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.online.srv.online.a) ((l) r1)).a(r6).a().a(new OnlineRequest$requestOnlineStatus$1(r5)).a(new OnlineRequest$requestOnlineStatus$2(r5));
    }
}
