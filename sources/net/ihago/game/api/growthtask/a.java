package net.ihago.game.api.growthtask;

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
    public final j0<GetActBannerReq, GetActBannerRes> a(@NotNull GetActBannerReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.game.api.growthtask", "Growthtask", "GetActBanner", r9, GetActBannerRes.class, 21000);
    }

    @NotNull
    public final j0<ReportInviteFriendTaskReq, ReportInviteFriendTaskRes> b(@NotNull ReportInviteFriendTaskReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.game.api.growthtask", "Growthtask", "ReportInviteFriendTask", r9, ReportInviteFriendTaskRes.class, 21000);
    }
}
