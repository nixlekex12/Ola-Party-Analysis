package net.ihago.money.api.micwave;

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
    public final j0<GetCpMicEffectConfigReq, GetCpMicEffectConfigRes> a(@NotNull GetCpMicEffectConfigReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.micwave", "Micwave", "GetCpMicEffectConfig", r9, GetCpMicEffectConfigRes.class, 21000);
    }

    @NotNull
    public final j0<GetRoomCpMicEffectReq, GetRoomCpMicEffectRes> b(@NotNull GetRoomCpMicEffectReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.micwave", "Micwave", "GetRoomCpMicEffect", r9, GetRoomCpMicEffectRes.class, 21000);
    }
}
