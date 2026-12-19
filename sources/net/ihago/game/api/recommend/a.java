package net.ihago.game.api.recommend;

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
    public final j0<GetGameConfReq, GetGameConfRsp> a(@NotNull GetGameConfReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.game.api.recommend", "Recommend", "GetGameConf", r9, GetGameConfRsp.class, 21000);
    }

    @NotNull
    public final j0<GetRecommendGamesReq, GetRecommendGamesRsp> b(@NotNull GetRecommendGamesReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.game.api.recommend", "Recommend", "GetRecommendGames", r9, GetRecommendGamesRsp.class, 21000);
    }
}
