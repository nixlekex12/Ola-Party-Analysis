package net.ihago.money.api.vote;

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
    public final j0<CloseVoteReq, CloseVoteRes> a(@NotNull CloseVoteReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.vote", "Vote", "CloseVote", r9, CloseVoteRes.class, 21000);
    }

    @NotNull
    public final j0<CreateVoteReq, CreateVoteRes> b(@NotNull CreateVoteReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.vote", "Vote", "CreateVote", r9, CreateVoteRes.class, 21000);
    }

    @NotNull
    public final j0<GetConfigReq, GetConfigRes> c(@NotNull GetConfigReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.vote", "Vote", "GetConfig", r9, GetConfigRes.class, 21000);
    }

    @NotNull
    public final j0<GetVoteReq, GetVoteRes> d(@NotNull GetVoteReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.vote", "Vote", "GetVote", r9, GetVoteRes.class, 21000);
    }

    @NotNull
    public final j0<SettleVoteReq, SettleVoteRes> e(@NotNull SettleVoteReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.vote", "Vote", "SettleVote", r9, SettleVoteRes.class, 21000);
    }

    @NotNull
    public final j0<VoteReq, VoteRes> f(@NotNull VoteReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.vote", "Vote", "Vote", r9, VoteRes.class, 21000);
    }
}
