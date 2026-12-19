package net.ihago.money.api.family;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.hiyo.proto.RealRpcCall;
import com.yy.hiyo.proto.j0;
import com.yy.hiyo.proto.l;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class c implements l {
    public c() {
    }

    @NotNull
    public final j0<GetDisbandInfoReq, GetDisbandInfoRes> a(@NotNull GetDisbandInfoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.family", "FamilyDisband", "GetDisbandInfo", r9, GetDisbandInfoRes.class, 21000);
    }
}
