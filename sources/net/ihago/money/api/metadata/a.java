package net.ihago.money.api.metadata;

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
    public final j0<BatchGetCommoditiesReq, BatchGetCommoditiesRes> a(@NotNull BatchGetCommoditiesReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.metadata", "CommodityApi", "BatchGetCommodities", r9, BatchGetCommoditiesRes.class, 21000);
    }

    @NotNull
    public final j0<ListPreloadCommoditiesReq, ListPreloadCommoditiesRes> b(@NotNull ListPreloadCommoditiesReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.metadata", "CommodityApi", "ListPreloadCommodities", r9, ListPreloadCommoditiesRes.class, 21000);
    }
}
