package net.ihago.ymicro.api.hmmatch;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.hiyo.proto.RealRpcCall;
import com.yy.hiyo.proto.j0;
import com.yy.hiyo.proto.l;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class a implements l {
    public a() {
    }

    @NotNull
    public final j0<CheckUsersMatchHistoryReq, CheckUsersMatchHistoryRes> a(@NotNull CheckUsersMatchHistoryReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.api.hmmatch", "Hmmatch", "CheckUsersMatchHistory", r9, CheckUsersMatchHistoryRes.class, 21000);
    }

    @NotNull
    public final j0<GetUserTwoWayMatchHistoryReq, GetUserTwoWayMatchHistoryRes> b(@NotNull GetUserTwoWayMatchHistoryReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.api.hmmatch", "Hmmatch", "GetUserTwoWayMatchHistory", r9, GetUserTwoWayMatchHistoryRes.class, 21000);
    }

    @NotNull
    public final j0<ThrowMessageBottleRequest, ThrowMessageBottleResponse> c(@NotNull ThrowMessageBottleRequest r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.api.hmmatch", "Hmmatch", "ThrowMessageBottle", r9, ThrowMessageBottleResponse.class, 21000);
    }
}
