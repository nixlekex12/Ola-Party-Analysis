package net.ihago.ymicro.api.pkgameactivity;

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
    public final j0<GetDanConfReq, GetDanConfRes> a(@NotNull GetDanConfReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.api.pkgameactivity", "Pkgameactivity", "GetDanConf", r9, GetDanConfRes.class, 21000);
    }

    @NotNull
    public final j0<GetGameResultReq, GetGameResultRes> b(@NotNull GetGameResultReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.api.pkgameactivity", "Pkgameactivity", "GetGameResult", r9, GetGameResultRes.class, 21000);
    }

    @NotNull
    public final j0<GetMatchPageInfoReq, GetMatchPageInfoRes> c(@NotNull GetMatchPageInfoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.api.pkgameactivity", "Pkgameactivity", "GetMatchPageInfo", r9, GetMatchPageInfoRes.class, 21000);
    }

    @NotNull
    public final j0<GetUserActivityInfoReq, GetUserActivityInfoRes> d(@NotNull GetUserActivityInfoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.api.pkgameactivity", "Pkgameactivity", "GetUserActivityInfo", r9, GetUserActivityInfoRes.class, 21000);
    }

    @NotNull
    public final j0<GetUserDanInfoReq, GetUserDanInfoRes> e(@NotNull GetUserDanInfoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.api.pkgameactivity", "Pkgameactivity", "GetUserDanInfo", r9, GetUserDanInfoRes.class, 21000);
    }
}
