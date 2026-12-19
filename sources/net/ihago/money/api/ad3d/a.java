package net.ihago.money.api.ad3d;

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
    public final j0<GetMotionReq, GetMotionRes> a(@NotNull GetMotionReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.ad3d", "Ad3D", "GetMotion", r9, GetMotionRes.class, 21000);
    }

    @NotNull
    public final j0<GetSeatReq, GetSeatRes> b(@NotNull GetSeatReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.ad3d", "Ad3D", "GetSeat", r9, GetSeatRes.class, 21000);
    }
}
