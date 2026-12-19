package net.ihago.channel.srv.mgr;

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
    public final j0<AcceptFreeSitdownApplyReq, AcceptFreeSitdownApplyRes> a(@NotNull AcceptFreeSitdownApplyReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.mgr", "Channel", "AcceptFreeSitdownApply", r9, AcceptFreeSitdownApplyRes.class, 21000);
    }

    @NotNull
    public final j0<FreeSitdownApplyReq, FreeSitdownApplyRes> b(@NotNull FreeSitdownApplyReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.mgr", "Channel", "FreeSitdownApply", r9, FreeSitdownApplyRes.class, 21000);
    }

    @NotNull
    public final j0<GetBackgroundInfoReq, GetBackgroundInfoRes> c(@NotNull GetBackgroundInfoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.mgr", "Channel", "GetBackgroundInfo", r9, GetBackgroundInfoRes.class, 21000);
    }

    @NotNull
    public final j0<GetBackgroundListReq, GetBackgroundListRes> d(@NotNull GetBackgroundListReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.mgr", "Channel", "GetBackgroundList", r9, GetBackgroundListRes.class, 21000);
    }

    @NotNull
    public final j0<GetChannelOnlineCountsReq, GetChannelOnlineCountsRes> e(@NotNull GetChannelOnlineCountsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.mgr", "Channel", "GetChannelOnlineCounts", r9, GetChannelOnlineCountsRes.class, 21000);
    }

    @NotNull
    public final j0<GetCreateFamilyPermitReq, GetCreateFamilyPermitRes> f(@NotNull GetCreateFamilyPermitReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.mgr", "Channel", "GetCreateFamilyPermit", r9, GetCreateFamilyPermitRes.class, 21000);
    }

    @NotNull
    public final j0<GetFamilyConfigReq, GetFamilyConfigRes> g(@NotNull GetFamilyConfigReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.mgr", "Channel", "GetFamilyConfig", r9, GetFamilyConfigRes.class, 21000);
    }

    @NotNull
    public final j0<GetFamilyThemesReq, GetFamilyThemesRes> h(@NotNull GetFamilyThemesReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.mgr", "Channel", "GetFamilyThemes", r9, GetFamilyThemesRes.class, 21000);
    }

    @NotNull
    public final j0<GetMyFamilyReq, GetMyFamilyRes> i(@NotNull GetMyFamilyReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.mgr", "Channel", "GetMyFamily", r9, GetMyFamilyRes.class, 21000);
    }

    @NotNull
    public final j0<GetPartyOnlinesWithStatusReq, GetPartyOnlinesWithStatusRes> j(@NotNull GetPartyOnlinesWithStatusReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.mgr", "Channel", "GetPartyOnlinesWithStatus", r9, GetPartyOnlinesWithStatusRes.class, 21000);
    }

    @NotNull
    public final j0<GetUnreadNoticeCountsReq, GetUnreadNoticeCountsRes> k(@NotNull GetUnreadNoticeCountsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.mgr", "Channel", "GetUnreadNoticeCounts", r9, GetUnreadNoticeCountsRes.class, 21000);
    }

    @NotNull
    public final j0<LoadPluginReq, LoadPluginRes> l(@NotNull LoadPluginReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.mgr", "Channel", "LoadPlugin", r9, LoadPluginRes.class, 21000);
    }

    @NotNull
    public final j0<ReadyReq, ReadyRes> m(@NotNull ReadyReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.mgr", "Channel", "Ready", r9, ReadyRes.class, 21000);
    }

    @NotNull
    public final j0<StartGameReq, StartGameRes> n(@NotNull StartGameReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.channel.srv.mgr", "Channel", "StartGame", r9, StartGameRes.class, 21000);
    }
}
