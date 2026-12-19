package net.ihago.inform.srv.mgr;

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
    public final j0<GetBanInfoReq, GetBanInfoRes> a(@NotNull GetBanInfoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.inform.srv.mgr", "InformAgainst", "GetBanInfo", r9, GetBanInfoRes.class, 21000);
    }

    @NotNull
    public final j0<GetPunishTypeTextReq, GetPunishTypeTextRes> b(@NotNull GetPunishTypeTextReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.inform.srv.mgr", "InformAgainst", "GetPunishTypeText", r9, GetPunishTypeTextRes.class, 21000);
    }

    @NotNull
    public final j0<GetUnsealScoreReq, GetUnsealScoreRes> c(@NotNull GetUnsealScoreReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.inform.srv.mgr", "InformAgainst", "GetUnsealScore", r9, GetUnsealScoreRes.class, 21000);
    }

    @NotNull
    public final j0<UnsealAbuseUserReq, UnsealAbuseUserRes> d(@NotNull UnsealAbuseUserReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.inform.srv.mgr", "InformAgainst", "UnsealAbuseUser", r9, UnsealAbuseUserRes.class, 21000);
    }
}
