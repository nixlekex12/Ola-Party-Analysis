package net.ihago.recommend.api.discovery;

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
    public final j0<GetConfigReq, GetConfigRes> a(@NotNull GetConfigReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.recommend.api.discovery", "Discovery", "GetConfig", r9, GetConfigRes.class, 21000);
    }

    @NotNull
    public final j0<GetFirstPageMastersReq, GetFirstPageMastersRes> b(@NotNull GetFirstPageMastersReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.recommend.api.discovery", "Discovery", "GetFirstPageMasters", r9, GetFirstPageMastersRes.class, 21000);
    }

    @NotNull
    public final j0<GetFirstPageRankListsReq, GetFirstPageRankListsRes> c(@NotNull GetFirstPageRankListsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.recommend.api.discovery", "Discovery", "GetFirstPageRankLists", r9, GetFirstPageRankListsRes.class, 21000);
    }

    @NotNull
    public final j0<GetGameMastersReq, GetGameMastersRes> d(@NotNull GetGameMastersReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.recommend.api.discovery", "Discovery", "GetGameMasters", r9, GetGameMastersRes.class, 21000);
    }

    @NotNull
    public final j0<GetKtvMastersReq, GetKtvMastersRes> e(@NotNull GetKtvMastersReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.recommend.api.discovery", "Discovery", "GetKtvMasters", r9, GetKtvMastersRes.class, 21000);
    }

    @NotNull
    public final j0<GetPartyMastersReq, GetPartyMastersRes> f(@NotNull GetPartyMastersReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.recommend.api.discovery", "Discovery", "GetPartyMasters", r9, GetPartyMastersRes.class, 21000);
    }

    @NotNull
    public final j0<GetUserRankReq, GetUserRankRes> g(@NotNull GetUserRankReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.recommend.api.discovery", "Discovery", "GetUserRank", r9, GetUserRankRes.class, 21000);
    }
}
