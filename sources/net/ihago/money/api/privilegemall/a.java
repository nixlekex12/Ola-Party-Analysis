package net.ihago.money.api.privilegemall;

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
    public final j0<BuyGoodsReq, BuyGoodsRes> a(@NotNull BuyGoodsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.privilegemall", "PrivilegeMall", "BuyGoods", r9, BuyGoodsRes.class, 21000);
    }

    @NotNull
    public final j0<GetGoodsListReq, GetGoodsListRes> b(@NotNull GetGoodsListReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.privilegemall", "PrivilegeMall", "GetGoodsList", r9, GetGoodsListRes.class, 21000);
    }
}
