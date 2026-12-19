package net.ihago.omega.api.gamelead;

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
    public final j0<GetGameConfigReq, GetGameConfigRes> a(@NotNull GetGameConfigReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.omega.api.gamelead", "Gamelead", "GetGameConfig", r9, GetGameConfigRes.class, 21000);
    }

    @NotNull
    public final j0<SendOfficialIMReq, SendOfficialIMRes> b(@NotNull SendOfficialIMReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.omega.api.gamelead", "Gamelead", "SendOfficialIM", r9, SendOfficialIMRes.class, 21000);
    }
}
