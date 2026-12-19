package net.ihago.ymicro.srv.cloudgaming;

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
    public final j0<CloseGameReq, CloseGameRes> a(@NotNull CloseGameReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.srv.cloudgaming", "Cloudgaming", "CloseGame", r9, CloseGameRes.class, 21000);
    }

    @NotNull
    public final j0<GetGiftConfReq, GetGiftConfRes> b(@NotNull GetGiftConfReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.srv.cloudgaming", "Cloudgaming", "GetGiftConf", r9, GetGiftConfRes.class, 21000);
    }

    @NotNull
    public final j0<GetRoomGameStatusReq, GetRoomGameStatusRes> c(@NotNull GetRoomGameStatusReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.srv.cloudgaming", "Cloudgaming", "GetRoomGameStatus", r9, GetRoomGameStatusRes.class, 21000);
    }

    @NotNull
    public final j0<LaunchGameReq, LaunchGameRes> d(@NotNull LaunchGameReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.ymicro.srv.cloudgaming", "Cloudgaming", "LaunchGame", r9, LaunchGameRes.class, 21000);
    }
}
