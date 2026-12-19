package net.ihago.money.api.aipack;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.hiyo.proto.RealRpcCall;
import com.yy.hiyo.proto.j0;
import com.yy.hiyo.proto.l;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class b implements l {
    public b() {
    }

    @NotNull
    public final j0<GetPackInfoReq, GetPackInfoRes> a(@NotNull GetPackInfoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.aipack", "CPack", "GetPackInfo", r9, GetPackInfoRes.class, 21000);
    }
}
