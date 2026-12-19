package net.matrix.advert.api.mgr;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.hiyo.proto.RealRpcCall;
import com.yy.hiyo.proto.j0;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.q0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class a implements l {
    public a() {
    }

    @NotNull
    public final j0<ListAdConfReq, ListAdConfRes> a(@NotNull ListAdConfReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.matrix.advert.api.mgr", "Mgr", "ListAdConf", r9, ListAdConfRes.class, 21000);
    }

    @NotNull
    public final j0<ListAllLocationIdsReq, ListAllLocationIdsRes> b(@NotNull ListAllLocationIdsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.matrix.advert.api.mgr", "Mgr", "ListAllLocationIds", r9, ListAllLocationIdsRes.class, 21000);
    }

    public final void c() {
        q0.a(this);
    }

    public final void d(@NotNull Function1<? super RefreshAdNotify, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        q0.b(this, "net.matrix.advert.api.mgr", RefreshAdNotify.class, r3);
    }

    @NotNull
    public final j0<WatchAdReportReq, WatchAdReportRes> e(@NotNull WatchAdReportReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.matrix.advert.api.mgr", "Mgr", "WatchAdReport", r9, WatchAdReportRes.class, 21000);
    }
}
