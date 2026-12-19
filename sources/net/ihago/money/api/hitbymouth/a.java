package net.ihago.money.api.hitbymouth;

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
        return new RealRpcCall("net.ihago.money.api.hitbymouth", "Hitbymouth", "CloseGame", r9, CloseGameRes.class, 21000);
    }

    @NotNull
    public final j0<GetGameConfigReq, GetGameConfigRes> b(@NotNull GetGameConfigReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.hitbymouth", "Hitbymouth", "GetGameConfig", r9, GetGameConfigRes.class, 21000);
    }

    @NotNull
    public final j0<GetGameInfoReq, GetGameInfoRes> c(@NotNull GetGameInfoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.hitbymouth", "Hitbymouth", "GetGameInfo", r9, GetGameInfoRes.class, 21000);
    }

    @NotNull
    public final j0<GetRankReq, GetRankRes> d(@NotNull GetRankReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.hitbymouth", "Hitbymouth", "GetRank", r9, GetRankRes.class, 21000);
    }

    @NotNull
    public final j0<PublishAnswerReq, PublishAnswerRes> e(@NotNull PublishAnswerReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.hitbymouth", "Hitbymouth", "PublishAnswer", r9, PublishAnswerRes.class, 21000);
    }

    @NotNull
    public final j0<RandomWordReq, RandomWordRes> f(@NotNull RandomWordReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.hitbymouth", "Hitbymouth", "RandomWord", r9, RandomWordRes.class, 21000);
    }

    @NotNull
    public final j0<StartGameReq, StartGameRes> g(@NotNull StartGameReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.hitbymouth", "Hitbymouth", "StartGame", r9, StartGameRes.class, 21000);
    }
}
