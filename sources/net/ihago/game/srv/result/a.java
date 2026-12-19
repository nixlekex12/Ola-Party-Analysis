package net.ihago.game.srv.result;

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
    public final j0<GetGameStatusFromChannelReq, GetGameStatusFromChannelReqRes> a(@NotNull GetGameStatusFromChannelReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.game.srv.result", "GameResult", "GetGameStatusFromChannel", r9, GetGameStatusFromChannelReqRes.class, 21000);
    }

    @NotNull
    public final j0<RecomGameUsersReq, RecomGameUsersRes> b(@NotNull RecomGameUsersReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.game.srv.result", "GameResult", "RecomGameUsers", r9, RecomGameUsersRes.class, 21000);
    }

    @NotNull
    public final j0<ReportPKInvitationReq, ReportPKInvitationRes> c(@NotNull ReportPKInvitationReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.game.srv.result", "GameResult", "ReportPKInvitation", r9, ReportPKInvitationRes.class, 21000);
    }
}
