package net.ihago.space.ktv.popularity;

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
    public final j0<GetRoomPopRankSimpleInfoReq, GetRoomPopRankSimpleInfoRes> a(@NotNull GetRoomPopRankSimpleInfoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.space.ktv.popularity", "Popularity", "GetRoomPopRankSimpleInfo", r9, GetRoomPopRankSimpleInfoRes.class, 21000);
    }

    @NotNull
    public final j0<GetUserPopInfoAndConfigReq, GetUserPopInfoAndConfigRes> b(@NotNull GetUserPopInfoAndConfigReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.space.ktv.popularity", "Popularity", "GetUserPopInfoAndConfig", r9, GetUserPopInfoAndConfigRes.class, 21000);
    }
}
