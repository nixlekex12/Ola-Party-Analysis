package net.ihago.ymicro.api.interactivegamematch;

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
    public final j0<AcceptInvitationReq, AcceptInvitationRes> a(@NotNull AcceptInvitationReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.api.interactivegamematch", "Interactivegamematch", "AcceptInvitation", r9, AcceptInvitationRes.class, 21000);
    }

    @NotNull
    public final j0<CancelRandomMatchReq, CancelRandomMatchRes> b(@NotNull CancelRandomMatchReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.api.interactivegamematch", "Interactivegamematch", "CancelRandomMatch", r9, CancelRandomMatchRes.class, 21000);
    }

    @NotNull
    public final j0<GetFriendsReq, GetFriendsRes> c(@NotNull GetFriendsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.api.interactivegamematch", "Interactivegamematch", "GetFriends", r9, GetFriendsRes.class, 21000);
    }

    @NotNull
    public final j0<GetGiftConfReq, GetGiftConfRes> d(@NotNull GetGiftConfReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.api.interactivegamematch", "Interactivegamematch", "GetGiftConf", r9, GetGiftConfRes.class, 21000);
    }

    @NotNull
    public final j0<GetMyRoomStateReq, GetMyRoomStateRes> e(@NotNull GetMyRoomStateReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.api.interactivegamematch", "Interactivegamematch", "GetMyRoomState", r9, GetMyRoomStateRes.class, 21000);
    }

    @NotNull
    public final j0<GetUserReadyInfoReq, GetUserReadyInfoRes> f(@NotNull GetUserReadyInfoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.api.interactivegamematch", "Interactivegamematch", "GetUserReadyInfo", r9, GetUserReadyInfoRes.class, 21000);
    }

    @NotNull
    public final j0<InviteFriendReq, InviteFriendRes> g(@NotNull InviteFriendReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.api.interactivegamematch", "Interactivegamematch", "InviteFriend", r9, InviteFriendRes.class, 21000);
    }

    @NotNull
    public final j0<RandomMatchReq, RandomMatchRes> h(@NotNull RandomMatchReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.api.interactivegamematch", "Interactivegamematch", "RandomMatch", r9, RandomMatchRes.class, 21000);
    }

    @NotNull
    public final j0<RejectInvitationReq, RejectInvitationRes> i(@NotNull RejectInvitationReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.api.interactivegamematch", "Interactivegamematch", "RejectInvitation", r9, RejectInvitationRes.class, 21000);
    }
}
