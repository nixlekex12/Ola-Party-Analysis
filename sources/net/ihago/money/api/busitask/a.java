package net.ihago.money.api.busitask;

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
    public final j0<GetResourceConfigReq, GetResourceConfigRes> a(@NotNull GetResourceConfigReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.busitask", "Busitask", "GetResourceConfig", r9, GetResourceConfigRes.class, 21000);
    }

    @NotNull
    public final j0<GetRoomTaskReq, GetRoomTaskRes> b(@NotNull GetRoomTaskReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.busitask", "Busitask", "GetRoomTask", r9, GetRoomTaskRes.class, 21000);
    }
}
