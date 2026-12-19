package net.ihago.act.api.goldcoingame;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.hiyo.proto.RealRpcCall;
import com.yy.hiyo.proto.j0;
import com.yy.hiyo.proto.l;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class a implements l {
    public a() {
    }

    @NotNull
    public final j0<GetGoldCoinWorthReq, GetGoldCoinWorthRes> a(@NotNull GetGoldCoinWorthReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetGoldCoinWorth", r9, GetGoldCoinWorthRes.class, 21000);
    }

    @NotNull
    public final j0<GetMineCoinInfoReq, GetMineCoinInfoRsp> b(@NotNull GetMineCoinInfoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.act.api.goldcoingame", "GoldCoinGameService", "GetMineCoinInfo", r9, GetMineCoinInfoRsp.class, 20000);
    }
}
