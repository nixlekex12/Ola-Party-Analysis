package tv.athena.live.component.business.link_mic.repository;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.liveplatform.proto.nano.LpfLiveinterconnect;
import com.yy.liveplatform.proto.nano.LpfMedia;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tv.athena.live.utils.l;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a {
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;
    private final String h;
    private final String i;
    private final String j;
    private final String k;
    private final String l;
    private final String m;
    private final String n;
    private final String o;
    private final String p;

    public a() {
        this.a = "lpfMedia";
        this.b = "getInterconnectUserList";
        this.c = "updateInviteSwitch";
        this.d = "getInviteSwitch";
        this.e = "inviteLiveInterconnect";
        this.f = "batchInviteLiveInterconnect";
        this.g = "inviteLiveInterconnectUnicast";
        this.h = "replyInviteLiveInterconnect";
        this.i = "inviteLiveInterconnectResultUnicast";
        this.j = "closeLiveInterconnect";
        this.k = "liveInterconnectEndUnicast";
        this.l = "liveInterconnectHeartbeat";
        this.m = "applyConnect";
        this.n = "getApplyConnectList";
        this.o = "opLivePosition";
        this.p = "directLiveInterconnect";
    }

    public final void a(@NotNull LpfLiveinterconnect.BatchInviteLiveInterconnectReq r2, @NotNull l.f<LpfLiveinterconnect.BatchInviteLiveInterconnectResp> r3) {
        Intrinsics.g(r2, HiAnalyticsConstant.Direction.REQUEST);
        Intrinsics.g(r3, "callback");
        l.e r0 = new l.e();
        r0.d = r2;
        r0.b = this.f;
        r0.c = this.a;
        l.b(r0, r3);
    }

    public final void b(@NotNull LpfLiveinterconnect.CloseLiveInterconnectReq r2, @NotNull l.f<LpfLiveinterconnect.CloseLiveInterconnectResp> r3) {
        Intrinsics.g(r2, HiAnalyticsConstant.Direction.REQUEST);
        Intrinsics.g(r3, "callback");
        l.e r0 = new l.e();
        r0.d = r2;
        r0.b = this.j;
        r0.c = this.a;
        l.b(r0, r3);
    }

    public final void c(@NotNull LpfLiveinterconnect.DirectLiveInterconnectReq r2, @NotNull l.f<LpfLiveinterconnect.DirectLiveInterconnectResp> r3) {
        Intrinsics.g(r2, HiAnalyticsConstant.Direction.REQUEST);
        Intrinsics.g(r3, "callback");
        l.e r0 = new l.e();
        r0.d = r2;
        r0.b = this.p;
        r0.c = this.a;
        l.b(r0, r3);
    }

    public final void d(@NotNull LpfLiveinterconnect.GetApplyConnectListReq r2, @NotNull l.f<LpfLiveinterconnect.GetApplyConnectListResp> r3) {
        Intrinsics.g(r2, HiAnalyticsConstant.Direction.REQUEST);
        Intrinsics.g(r3, "callback");
        l.e r0 = new l.e();
        r0.d = r2;
        r0.b = this.n;
        r0.c = this.a;
        l.b(r0, r3);
    }

    public final void e(@NotNull LpfLiveinterconnect.GetInterconnectUserListReq r2, @NotNull l.f<LpfLiveinterconnect.GetInterconnectUserListResp> r3) {
        Intrinsics.g(r2, HiAnalyticsConstant.Direction.REQUEST);
        Intrinsics.g(r3, "callback");
        l.e r0 = new l.e();
        r0.d = r2;
        r0.b = this.b;
        r0.c = this.a;
        l.b(r0, r3);
    }

    public final void f(@NotNull LpfMedia.GetLiveTokenReq r2, @NotNull l.f<LpfMedia.GetLiveTokenResp> r3) {
        Intrinsics.g(r2, HiAnalyticsConstant.Direction.REQUEST);
        Intrinsics.g(r3, "callback");
        l.e r0 = new l.e();
        r0.d = r2;
        r0.b = "getLiveToken";
        r0.c = "lpfMedia";
        l.b(r0, r3);
    }

    public final void g(@NotNull LpfLiveinterconnect.InviteLiveInterconnectReq r2, @NotNull l.f<LpfLiveinterconnect.InviteLiveInterconnectResp> r3) {
        Intrinsics.g(r2, HiAnalyticsConstant.Direction.REQUEST);
        Intrinsics.g(r3, "callback");
        l.e r0 = new l.e();
        r0.d = r2;
        r0.b = this.e;
        r0.c = this.a;
        l.b(r0, r3);
    }

    public final void h(@NotNull LpfLiveinterconnect.LiveInterconnectHeartbeatReq r2, @NotNull l.f<LpfLiveinterconnect.LiveInterconnectHeartbeatResp> r3) {
        Intrinsics.g(r2, HiAnalyticsConstant.Direction.REQUEST);
        Intrinsics.g(r3, "callback");
        l.e r0 = new l.e();
        r0.d = r2;
        r0.b = this.l;
        r0.c = this.a;
        l.b(r0, r3);
    }

    public final void i(@NotNull LpfLiveinterconnect.OpLivePositionReq r2, @NotNull l.f<LpfLiveinterconnect.OpLivePositionResp> r3) {
        Intrinsics.g(r2, HiAnalyticsConstant.Direction.REQUEST);
        Intrinsics.g(r3, "callback");
        l.e r0 = new l.e();
        r0.d = r2;
        r0.b = this.o;
        r0.c = this.a;
        l.b(r0, r3);
    }

    public final void j(@NotNull LpfLiveinterconnect.ReplyInviteLiveInterconnectReq r2, @NotNull l.f<LpfLiveinterconnect.ReplyInviteLiveInterconnectResp> r3) {
        Intrinsics.g(r2, HiAnalyticsConstant.Direction.REQUEST);
        Intrinsics.g(r3, "callback");
        l.e r0 = new l.e();
        r0.d = r2;
        r0.b = this.h;
        r0.c = this.a;
        l.b(r0, r3);
    }

    public final void k(@NotNull LpfLiveinterconnect.ApplyConnectReq r2, @NotNull l.f<LpfLiveinterconnect.ApplyConnectResp> r3) {
        Intrinsics.g(r2, HiAnalyticsConstant.Direction.REQUEST);
        Intrinsics.g(r3, "callback");
        l.e r0 = new l.e();
        r0.d = r2;
        r0.b = this.m;
        r0.c = this.a;
        l.b(r0, r3);
    }
}
