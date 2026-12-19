package net.ihago.room.api.rrec;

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
    public final j0<ChRecom4DeepLinkReq, ChRecom4DeepLinkRes> a(@NotNull ChRecom4DeepLinkReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.api.rrec", "RoomRec", "ChRecom4DeepLink", r9, ChRecom4DeepLinkRes.class, 21000);
    }

    @NotNull
    public final j0<GetAllLabelMetasReq, GetAllLabelMetasRes> b(@NotNull GetAllLabelMetasReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.api.rrec", "RoomRec", "GetAllLabelMetas", r9, GetAllLabelMetasRes.class, 21000);
    }

    @NotNull
    public final j0<GetAllTabsReq, GetAllTabsRes> c(@NotNull GetAllTabsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.api.rrec", "RoomRec", "GetAllTabs", r9, GetAllTabsRes.class, 21000);
    }

    @NotNull
    public final j0<GetAllTopTabsReq, GetAllTopTabsRes> d(@NotNull GetAllTopTabsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.api.rrec", "RoomRec", "GetAllTopTabs", r9, GetAllTopTabsRes.class, 21000);
    }

    @NotNull
    public final j0<GetModuleChannelsReq, GetModuleChannelsRes> e(@NotNull GetModuleChannelsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.api.rrec", "RoomRec", "GetModuleChannels", r9, GetModuleChannelsRes.class, 21000);
    }

    @NotNull
    public final j0<GetPersonalizedRecomInfoReq, GetPersonalizedRecomInfoRes> f(@NotNull GetPersonalizedRecomInfoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.api.rrec", "RoomRec", "GetPersonalizedRecomInfo", r9, GetPersonalizedRecomInfoRes.class, 21000);
    }

    @NotNull
    public final j0<GetRankInfoReq, GetRankInfoRes> g(@NotNull GetRankInfoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.api.rrec", "RoomRec", "GetRankInfo", r9, GetRankInfoRes.class, 21000);
    }

    @NotNull
    public final j0<GetSearchRecommendChannelsReq, GetSearchRecommendChannelsRes> h(@NotNull GetSearchRecommendChannelsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.api.rrec", "RoomRec", "GetSearchRecommendChannels", r9, GetSearchRecommendChannelsRes.class, 21000);
    }

    @NotNull
    public final j0<GetTabReq, GetTabRes> i(@NotNull GetTabReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.api.rrec", "RoomRec", "GetTab", r9, GetTabRes.class, 21000);
    }

    @NotNull
    public final j0<GetTabChannelsReq, GetTabChannelsRes> j(@NotNull GetTabChannelsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.api.rrec", "RoomRec", "GetTabChannels", r9, GetTabChannelsRes.class, 21000);
    }

    @NotNull
    public final j0<GetTopImChannelsRequest, GetTopImChannelsResponse> k(@NotNull GetTopImChannelsRequest r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.api.rrec", "RoomRec", "GetTopImChannels", r9, GetTopImChannelsResponse.class, 21000);
    }

    @NotNull
    public final j0<GetV5AllLabelsReq, GetV5AllLabelsRes> l(@NotNull GetV5AllLabelsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.api.rrec", "RoomRec", "GetV5AllLabels", r9, GetV5AllLabelsRes.class, 21000);
    }

    @NotNull
    public final j0<IncrSyncLabelReq, IncrSyncLabelRes> m(@NotNull IncrSyncLabelReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.api.rrec", "RoomRec", "IncrSyncLabel", r9, IncrSyncLabelRes.class, 21000);
    }

    @NotNull
    public final j0<ReportGameConveneStatusReq, ReportGameConveneStatusRes> n(@NotNull ReportGameConveneStatusReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.api.rrec", "RoomRec", "ReportGameConveneStatus", r9, ReportGameConveneStatusRes.class, 21000);
    }

    @NotNull
    public final j0<UpdatePersonalizedRecomInfoReq, UpdatePersonalizedRecomInfoRes> o(@NotNull UpdatePersonalizedRecomInfoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.room.api.rrec", "RoomRec", "UpdatePersonalizedRecomInfo", r9, UpdatePersonalizedRecomInfoRes.class, 21000);
    }
}
