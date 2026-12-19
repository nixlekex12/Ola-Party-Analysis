package net.ihago.bbs.srv.mgr;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.hiyo.proto.RealRpcCall;
import com.yy.hiyo.proto.j0;
import com.yy.hiyo.proto.l;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class a implements l {
    public a() {
    }

    @NotNull
    public final j0<CheckIsTagReq, CheckIsTagRes> a(@NotNull CheckIsTagReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.bbs.srv.mgr", "Bbs", "CheckIsTag", r9, CheckIsTagRes.class, 21000);
    }

    @NotNull
    public final j0<DiscoverPeopleReq, DiscoverPeopleRes> b(@NotNull DiscoverPeopleReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.bbs.srv.mgr", "Bbs", "DiscoverPeople", r9, DiscoverPeopleRes.class, 21000);
    }

    @NotNull
    public final j0<GetConfigReq, GetConfigRes> c(@NotNull GetConfigReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.bbs.srv.mgr", "Bbs", "GetConfig", r9, GetConfigRes.class, 21000);
    }

    @NotNull
    public final j0<GetOfficialAccountReq, GetOfficialAccountRes> d(@NotNull GetOfficialAccountReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.bbs.srv.mgr", "Bbs", "GetOfficialAccount", r9, GetOfficialAccountRes.class, 21000);
    }

    @NotNull
    public final j0<GetPermissionStatusReq, GetPermissionStatusRes> e(@NotNull GetPermissionStatusReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.bbs.srv.mgr", "Bbs", "GetPermissionStatus", r9, GetPermissionStatusRes.class, 21000);
    }
}
