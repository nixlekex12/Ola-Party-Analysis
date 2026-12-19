package net.ihago.money.api.throwthunder;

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
    public final j0<EndGameReq, EndGameRes> a(@NotNull EndGameReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.throwthunder", "Throwthunder", "EndGame", r9, EndGameRes.class, 21000);
    }

    @NotNull
    public final j0<GetGameMicsReq, GetGameMicsRes> b(@NotNull GetGameMicsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.throwthunder", "Throwthunder", "GetGameMics", r9, GetGameMicsRes.class, 21000);
    }

    @NotNull
    public final j0<GetMicThunderReq, GetMicThunderRes> c(@NotNull GetMicThunderReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.throwthunder", "Throwthunder", "GetMicThunder", r9, GetMicThunderRes.class, 21000);
    }

    @NotNull
    public final j0<GetPgInfoReq, GetPgInfoRes> d(@NotNull GetPgInfoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.throwthunder", "Throwthunder", "GetPgInfo", r9, GetPgInfoRes.class, 21000);
    }

    @NotNull
    public final j0<StartGameReq, StartGameRes> e(@NotNull StartGameReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.throwthunder", "Throwthunder", "StartGame", r9, StartGameRes.class, 21000);
    }
}
