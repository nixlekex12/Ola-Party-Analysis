package net.ihago.money.api.renew;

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
    public final j0<MgrCloseRenewReq, MgrCloseRenewRes> a(@NotNull MgrCloseRenewReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.renew", "Renew", "MgrCloseRenew", r9, MgrCloseRenewRes.class, 21000);
    }

    @NotNull
    public final j0<MgrGetRenewReq, MgrGetRenewRes> b(@NotNull MgrGetRenewReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.renew", "Renew", "MgrGetRenew", r9, MgrGetRenewRes.class, 21000);
    }

    @NotNull
    public final j0<MgrOpenRenewReq, MgrOpenRenewRes> c(@NotNull MgrOpenRenewReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.renew", "Renew", "MgrOpenRenew", r9, MgrOpenRenewRes.class, 21000);
    }
}
