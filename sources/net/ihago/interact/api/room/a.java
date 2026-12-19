package net.ihago.interact.api.room;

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
    public final j0<ClearScoreReq, ClearScoreRes> a(@NotNull ClearScoreReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.interact.api.room", "GameFootballApi", "ClearScore", r9, ClearScoreRes.class, 21000);
    }

    @NotNull
    public final j0<GetGameInfoReq, GetGameInfoRes> b(@NotNull GetGameInfoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.interact.api.room", "GameFootballApi", "GetGameInfo", r9, GetGameInfoRes.class, 21000);
    }

    @NotNull
    public final j0<JoinTeamReq, JoinTeamRes> c(@NotNull JoinTeamReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.interact.api.room", "GameFootballApi", "JoinTeam", r9, JoinTeamRes.class, 21000);
    }

    @NotNull
    public final j0<LeaveTeamReq, LeaveTeamRes> d(@NotNull LeaveTeamReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.interact.api.room", "GameFootballApi", "LeaveTeam", r9, LeaveTeamRes.class, 21000);
    }
}
