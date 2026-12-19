package net.ihago.rec.srv.home;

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
    public final j0<GetGameExitPopReq, GetGameExitPopRes> a(@NotNull GetGameExitPopReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.rec.srv.home", "Home", "GetGameExitPop", r9, GetGameExitPopRes.class, 21000);
    }

    @NotNull
    public final j0<GetGameNotifyInfoReq, GetGameNotifyInfoRes> b(@NotNull GetGameNotifyInfoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.rec.srv.home", "Home", "GetGameNotifyInfo", r9, GetGameNotifyInfoRes.class, 21000);
    }

    @NotNull
    public final j0<GetGameStaticsReq, GetGameStaticsRes> c(@NotNull GetGameStaticsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.rec.srv.home", "Home", "GetGameStatics", r9, GetGameStaticsRes.class, 21000);
    }

    @NotNull
    public final j0<GetGameTabsReq, GetGameTabsRes> d(@NotNull GetGameTabsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.rec.srv.home", "Home", "GetGameTabs", r9, GetGameTabsRes.class, 21000);
    }

    @NotNull
    public final j0<GetGrayReq, GetGrayRes> e(@NotNull GetGrayReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.rec.srv.home", "Home", "GetGray", r9, GetGrayRes.class, 21000);
    }

    @NotNull
    public final j0<GetIMGameListReq, GetIMGameListRes> f(@NotNull GetIMGameListReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.rec.srv.home", "Home", "GetIMGameList", r9, GetIMGameListRes.class, 21000);
    }

    @NotNull
    public final j0<GetPopupsReq, GetPopupsRes> g(@NotNull GetPopupsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.rec.srv.home", "Home", "GetPopups", r9, GetPopupsRes.class, 21000);
    }

    @NotNull
    public final j0<GetPreLoadGameReq, GetPreLoadGameRes> h(@NotNull GetPreLoadGameReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.rec.srv.home", "Home", "GetPreLoadGame", r9, GetPreLoadGameRes.class, 21000);
    }

    @NotNull
    public final j0<ListAlgoRecomGamesReq, ListAlgoRecomGamesRes> i(@NotNull ListAlgoRecomGamesReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.rec.srv.home", "Home", "ListAlgoRecomGames", r9, ListAlgoRecomGamesRes.class, 21000);
    }
}
