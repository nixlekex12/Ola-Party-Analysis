package net.ihago.channel.srv.callact;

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
    public final j0<BatchGetLatestCreateReq, BatchGetLatestCreateRes> a(@NotNull BatchGetLatestCreateReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.callact", "Callact", "BatchGetLatestCreate", r9, BatchGetLatestCreateRes.class, 21000);
    }

    @NotNull
    public final j0<BatchGetRoomLatestActsReq, BatchGetRoomLatestActsRes> b(@NotNull BatchGetRoomLatestActsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.callact", "Callact", "BatchGetRoomLatestActs", r9, BatchGetRoomLatestActsRes.class, 21000);
    }

    @NotNull
    public final j0<BookReq, BookRes> c(@NotNull BookReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.callact", "Callact", "Book", r9, BookRes.class, 21000);
    }

    @NotNull
    public final j0<BookCancelReq, BookCancelRes> d(@NotNull BookCancelReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.callact", "Callact", "BookCancel", r9, BookCancelRes.class, 21000);
    }

    @NotNull
    public final j0<CancelReq, CancelRes> e(@NotNull CancelReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.callact", "Callact", "Cancel", r9, CancelRes.class, 21000);
    }

    @NotNull
    public final j0<CreateReq, CreateRes> f(@NotNull CreateReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.callact", "Callact", "Create", r9, CreateRes.class, 21000);
    }

    @NotNull
    public final j0<FeedbackReq, FeedbackRes> g(@NotNull FeedbackReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.callact", "Callact", "Feedback", r9, FeedbackRes.class, 21000);
    }

    @NotNull
    public final j0<GetReq, GetRes> h(@NotNull GetReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.callact", "Callact", "Get", r9, GetRes.class, 21000);
    }

    @NotNull
    public final j0<GetActsByPidReq, GetActsByPidRes> i(@NotNull GetActsByPidReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.callact", "Callact", "GetActsByPid", r9, GetActsByPidRes.class, 21000);
    }

    @NotNull
    public final j0<GetBookOngoingInfoReq, GetBookOngoingInfoRes> j(@NotNull GetBookOngoingInfoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.callact", "Callact", "GetBookOngoingInfo", r9, GetBookOngoingInfoRes.class, 21000);
    }

    @NotNull
    public final j0<GetConfigReq, GetConfigRes> k(@NotNull GetConfigReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.callact", "Callact", "GetConfig", r9, GetConfigRes.class, 21000);
    }

    @NotNull
    public final j0<GetFeedbackInfoReq, GetFeedbackInfoRes> l(@NotNull GetFeedbackInfoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.callact", "Callact", "GetFeedbackInfo", r9, GetFeedbackInfoRes.class, 21000);
    }

    @NotNull
    public final j0<GetHomePageTabRecommendReq, GetHomePageTabRecommendRes> m(@NotNull GetHomePageTabRecommendReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.callact", "Callact", "GetHomePageTabRecommend", r9, GetHomePageTabRecommendRes.class, 21000);
    }

    @NotNull
    public final j0<GetMyActsReq, GetMyActsRes> n(@NotNull GetMyActsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.callact", "Callact", "GetMyActs", r9, GetMyActsRes.class, 21000);
    }

    @NotNull
    public final j0<GetMyBookActsReq, GetMyBookActsRes> o(@NotNull GetMyBookActsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.callact", "Callact", "GetMyBookActs", r9, GetMyBookActsRes.class, 21000);
    }

    @NotNull
    public final j0<GetMyCreateActsReq, GetMyCreateActsRes> p(@NotNull GetMyCreateActsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.callact", "Callact", "GetMyCreateActs", r9, GetMyCreateActsRes.class, 21000);
    }

    @NotNull
    public final j0<GetPermitReq, GetPermitRes> q(@NotNull GetPermitReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.callact", "Callact", "GetPermit", r9, GetPermitRes.class, 21000);
    }

    @NotNull
    public final j0<GetRecommendListReq, GetRecommendListRes> r(@NotNull GetRecommendListReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.callact", "Callact", "GetRecommendList", r9, GetRecommendListRes.class, 21000);
    }

    @NotNull
    public final j0<GetRecommendTabsReq, GetRecommendTabsRes> s(@NotNull GetRecommendTabsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.callact", "Callact", "GetRecommendTabs", r9, GetRecommendTabsRes.class, 21000);
    }

    @NotNull
    public final j0<GetRoomActsReq, GetRoomActsRes> t(@NotNull GetRoomActsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.callact", "Callact", "GetRoomActs", r9, GetRoomActsRes.class, 21000);
    }

    @NotNull
    public final j0<GetWinAwardsReq, GetWinAwardsRes> u(@NotNull GetWinAwardsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.callact", "Callact", "GetWinAwards", r9, GetWinAwardsRes.class, 21000);
    }

    @NotNull
    public final j0<ModifyReq, ModifyRes> v(@NotNull ModifyReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.callact", "Callact", "Modify", r9, ModifyRes.class, 21000);
    }

    @NotNull
    public final j0<ReceiveAwardReq, ReceiveAwardRes> w(@NotNull ReceiveAwardReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.callact", "Callact", "ReceiveAward", r9, ReceiveAwardRes.class, 21000);
    }

    @NotNull
    public final j0<SetBriefSwitchReq, SetBriefSwitchRes> x(@NotNull SetBriefSwitchReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.callact", "Callact", "SetBriefSwitch", r9, SetBriefSwitchRes.class, 21000);
    }
}
