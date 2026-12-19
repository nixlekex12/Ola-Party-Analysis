package net.ihago.room.srv.follow;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.hiyo.proto.RealRpcCall;
import com.yy.hiyo.proto.j0;
import com.yy.hiyo.proto.l;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class b implements l {
    public b() {
    }

    @NotNull
    public final j0<BatchFollowReq, BatchFollowRes> a(@NotNull BatchFollowReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.srv.follow", "Follow", "BatchFollow", r9, BatchFollowRes.class, 21000);
    }

    @NotNull
    public final j0<GetCommonFollowListReq, GetCommonFollowListRes> b(@NotNull GetCommonFollowListReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.srv.follow", "Follow", "GetCommonFollowList", r9, GetCommonFollowListRes.class, 21000);
    }

    @NotNull
    public final j0<PullFriendsReq, PullFriendsRes> c(@NotNull PullFriendsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.srv.follow", "Follow", "PullFriendsList", r9, PullFriendsRes.class, 21000);
    }

    @NotNull
    public final j0<SetFollowReq, SetFollowRes> d(@NotNull SetFollowReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.srv.follow", "Follow", "SetFollow", r9, SetFollowRes.class, 20000);
    }

    @NotNull
    public final j0<UnFollowReq, UnFollowRes> e(@NotNull UnFollowReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.srv.follow", "Follow", "UnFollow", r9, UnFollowRes.class, 20000);
    }
}
