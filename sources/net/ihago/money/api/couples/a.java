package net.ihago.money.api.couples;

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
    public final j0<GetApplyCountReq, GetApplyCountRes> a(@NotNull GetApplyCountReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.couples", "Couples", "GetApplyCount", r9, GetApplyCountRes.class, 21000);
    }

    @NotNull
    public final j0<GetCpGiftReq, GetCpGiftRes> b(@NotNull GetCpGiftReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.couples", "Couples", "GetCpGift", r9, GetCpGiftRes.class, 21000);
    }

    @NotNull
    public final j0<GetCpListReq, GetCpListRes> c(@NotNull GetCpListReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.couples", "Couples", "GetCpList", r9, GetCpListRes.class, 21000);
    }

    @NotNull
    public final j0<GetUserCpCountReq, GetUserCpCountRes> d(@NotNull GetUserCpCountReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.couples", "Couples", "GetUserCpCount", r9, GetUserCpCountRes.class, 21000);
    }

    @NotNull
    public final j0<GetUserCpInfoReq, GetUserCpInfoRes> e(@NotNull GetUserCpInfoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.couples", "Couples", "GetUserCpInfo", r9, GetUserCpInfoRes.class, 21000);
    }

    @NotNull
    public final j0<ProcessApplicationReq, ProcessApplicationRes> f(@NotNull ProcessApplicationReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.couples", "Couples", "ProcessApplication", r9, ProcessApplicationRes.class, 21000);
    }
}
