package tv.athena.live.component.business.broadcasting.repository;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.liveplatform.proto.nano.LpfHeartbeat;
import com.yy.liveplatform.proto.nano.LpfMedia;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tv.athena.live.utils.l;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a {
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    public final void a(@NotNull LpfMedia.UpdateMediaTypeReq r2, @NotNull l.f<LpfMedia.UpdateMediaTypeResp> r3) {
        Intrinsics.g(r2, HiAnalyticsConstant.Direction.REQUEST);
        Intrinsics.g(r3, "callback");
        l.e r0 = new l.e();
        r0.d = r2;
        r0.b = "updateMediaType";
        r0.c = "lpfMedia";
        l.b(r0, r3);
    }

    public final void b(@NotNull LpfMedia.ChangeLiveRoomTypeReq r2, @NotNull l.f<LpfMedia.ChangeLiveRoomTypeResp> r3) {
        Intrinsics.g(r2, HiAnalyticsConstant.Direction.REQUEST);
        Intrinsics.g(r3, "callback");
        l.e r0 = new l.e();
        r0.d = r2;
        r0.b = "changeLiveRoomType";
        r0.c = "lpfMedia";
        l.b(r0, r3);
    }

    public final void c(@NotNull LpfMedia.CheckLivePermissionReq r2, @NotNull l.f<LpfMedia.CheckLivePermissionResp> r3) {
        Intrinsics.g(r2, HiAnalyticsConstant.Direction.REQUEST);
        Intrinsics.g(r3, "callback");
        l.e r0 = new l.e();
        r0.d = r2;
        r0.b = "checkLivePermission";
        r0.c = "lpfMedia";
        l.b(r0, r3);
    }

    public final void d(@NotNull LpfMedia.EndLiveReq r2, @NotNull l.f<LpfMedia.EndLiveResp> r3) {
        Intrinsics.g(r2, HiAnalyticsConstant.Direction.REQUEST);
        Intrinsics.g(r3, "callback");
        l.e r0 = new l.e();
        r0.d = r2;
        r0.b = "endLive";
        r0.c = "lpfMedia";
        l.b(r0, r3);
    }

    public final void e(@NotNull LpfHeartbeat.ReportLivePublishMediaParamReq r2, @NotNull l.f<LpfHeartbeat.ReportLivePublishMediaParamResp> r3) {
        Intrinsics.g(r2, HiAnalyticsConstant.Direction.REQUEST);
        Intrinsics.g(r3, "callback");
        l.e r0 = new l.e();
        r0.d = r2;
        r0.b = "reportLivePublishMediaParam";
        r0.c = "lpfHeartbeat";
        l.c(r0, r3);
    }

    public final void f(@NotNull LpfMedia.StartLiveReq r2, @NotNull l.f<LpfMedia.StartLiveResp> r3) {
        Intrinsics.g(r2, HiAnalyticsConstant.Direction.REQUEST);
        Intrinsics.g(r3, "callback");
        l.e r0 = new l.e();
        r0.d = r2;
        r0.b = "startLive";
        r0.c = "lpfMedia";
        l.b(r0, r3);
    }

    public final void g(@NotNull LpfMedia.StreamPushCDNReq r2, @NotNull l.f<LpfMedia.StreamPushCDNResp> r3) {
        Intrinsics.g(r2, HiAnalyticsConstant.Direction.REQUEST);
        Intrinsics.g(r3, "callback");
        l.e r0 = new l.e();
        r0.d = r2;
        r0.b = "streamPushCDN";
        r0.c = "lpfMedia";
        l.c(r0, r3);
    }

    public final void h(@NotNull LpfMedia.StreamStopCDNReq r2, @NotNull l.f<LpfMedia.StreamStopCDNResp> r3) {
        Intrinsics.g(r2, HiAnalyticsConstant.Direction.REQUEST);
        Intrinsics.g(r3, "callback");
        l.e r0 = new l.e();
        r0.d = r2;
        r0.b = "streamStopCDN";
        r0.c = "lpfMedia";
        l.c(r0, r3);
    }
}
