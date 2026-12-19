package net.ihago.money.api.appconfigcenter;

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
    public final j0<GetActivityBannerInfoReq, GetActivityBannerInfoRsp> a(@NotNull GetActivityBannerInfoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.appconfigcenter", "ActivityConfigService", "GetActivityBannerInfo", r9, GetActivityBannerInfoRsp.class, 20000);
    }

    @NotNull
    public final j0<GetActivityBannerInfoV2Req, GetActivityBannerInfoV2Rsp> b(@NotNull GetActivityBannerInfoV2Req r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.appconfigcenter", "ActivityConfigService", "GetActivityBannerInfoV2", r9, GetActivityBannerInfoV2Rsp.class, 21000);
    }

    @NotNull
    public final j0<GetRedPointBannerIdsReq, GetRedPointBannerIdsRes> c(@NotNull GetRedPointBannerIdsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.appconfigcenter", "ActivityConfigService", "GetRedPointBannerIds", r9, GetRedPointBannerIdsRes.class, 21000);
    }
}
