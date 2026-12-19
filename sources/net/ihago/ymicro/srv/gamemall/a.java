package net.ihago.ymicro.srv.gamemall;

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
    public final j0<CheckFakeStrategyReq, CheckFakeStrategyRes> a(@NotNull CheckFakeStrategyReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.srv.gamemall", "GameMallConf", "CheckFakeStrategy", r9, CheckFakeStrategyRes.class, 21000);
    }

    @NotNull
    public final j0<GetGamePropsConfReq, GetGamePropsConfRes> b(@NotNull GetGamePropsConfReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.srv.gamemall", "GameMallConf", "GetGamePropsConf", r9, GetGamePropsConfRes.class, 21000);
    }

    @NotNull
    public final j0<UseGamePropReq, UseGamePropRes> c(@NotNull UseGamePropReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.srv.gamemall", "GameMallConf", "UseGameProp", r9, UseGamePropRes.class, 21000);
    }
}
