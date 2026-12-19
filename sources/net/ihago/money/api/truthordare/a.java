package net.ihago.money.api.truthordare;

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
    public final j0<GetGameInfoReq, GetGameInfoRsp> a(@NotNull GetGameInfoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.truthordare", "Truthordare", "GetGameInfo", r9, GetGameInfoRsp.class, 21000);
    }

    @NotNull
    public final j0<PlayGameReq, PlayGameRsp> b(@NotNull PlayGameReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.truthordare", "Truthordare", "PlayGame", r9, PlayGameRsp.class, 21000);
    }

    @NotNull
    public final j0<ReportEndReq, ReportEndRsp> c(@NotNull ReportEndReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.truthordare", "Truthordare", "ReportEnd", r9, ReportEndRsp.class, 21000);
    }

    @NotNull
    public final j0<SetSeatsReq, SetSeatsRsp> d(@NotNull SetSeatsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.truthordare", "Truthordare", "SetSeats", r9, SetSeatsRsp.class, 21000);
    }
}
