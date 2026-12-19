package net.ihago.recommend.api.family;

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
    public final j0<GetAllFamilyTabsReq, GetAllFamilyTabsRes> a(@NotNull GetAllFamilyTabsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.recommend.api.family", "RecFamily", "GetAllFamilyTabs", r9, GetAllFamilyTabsRes.class, 21000);
    }

    @NotNull
    public final j0<GetTabFamilyReq, GetTabFamilyRes> b(@NotNull GetTabFamilyReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.recommend.api.family", "RecFamily", "GetTabFamily", r9, GetTabFamilyRes.class, 21000);
    }
}
