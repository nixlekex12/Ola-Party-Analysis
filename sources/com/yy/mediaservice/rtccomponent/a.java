package com.yy.mediaservice.rtccomponent;

import android.view.ViewGroup;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.base.logger.m;
import com.yy.hiyo.voice.base.channelvoice.CdnPlayerABManager;
import java.util.HashSet;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.IDataCallback;
import tv.athena.live.api.wath.AudienceLineStreamInfoListener;
import tv.athena.live.api.wath.WatchComponentApi;
import tv.athena.live.api.wath.bean.LineStreamInfo;
import tv.athena.live.base.manager.LiveRoomComponentManager;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements b {

    @NotNull
    public static final C2653a c = null;

    @Nullable
    private final LiveRoomComponentManager a;

    @NotNull
    private final HashSet<String> b;

    /* JADX INFO: renamed from: com.yy.mediaservice.rtccomponent.a$a, reason: collision with other inner class name */
    public static final class C2653a {
        private C2653a() {
        }

        public /* synthetic */ C2653a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new C2653a(null);
    }

    public a(@Nullable LiveRoomComponentManager r1) {
        this.a = r1;
        this.b = new HashSet();
    }

    private final String i(String r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append("minstance=");
        com.yy.voice.yyvoicemanager.yyvoicesdk.b r1 = com.yy.voice.yyvoicemanager.yyvoicesdk.b.a;
        r0.append(r1.b() ? 1 : 0);
        r0.append("&mpreload=");
        r0.append(r1.c() ? 1 : 0);
        r0.append("&firopen=");
        r0.append(j(r4) ? 1 : 0);
        return r0.toString();
    }

    private final boolean j(String r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (this.b.contains(r3) == false) goto L8;
        return false;
    L8:
        this.b.add(r3);
        return true;
    }

    @Override // com.yy.mediaservice.rtccomponent.b
    public void a(@NotNull String r16, @NotNull ViewGroup r17, @NotNull com.yy.hiyo.voice.base.mediav1.bean.a r18, @Nullable String r19, long r20, boolean r22, @Nullable tv.athena.live.player.a r23) {
        Intrinsics.checkNotNullParameter(r16, "cid");
        Intrinsics.checkNotNullParameter(r17, "viewGroup");
        Intrinsics.checkNotNullParameter(r18, "streamInfo");
        Object r1 = r18.g();
        Intrinsics.f(r1, "null cannot be cast to non-null type tv.athena.live.api.wath.bean.LineStreamInfo");
        LineStreamInfo r2 = (LineStreamInfo) r1;
        LiveRoomComponentManager r3 = this.a;
        if (r3 == null) goto L8;
        WatchComponentApi r13 = (WatchComponentApi) r3.b(WatchComponentApi.class);
        if (r13 == null) goto L9;
        String r4 = String.valueOf(com.yy.appbase.account.b.n());
        String r6 = CommonHttpHeader.getAppVer();
        Intrinsics.checkNotNullExpressionValue(r6, "getAppVer()");
        r13.setBlitzMediaPlayer(r17, r2, r22, new tv.athena.live.player.bean.e((int) r20, r4, r16, r6, CommonHttpHeader.getHagoDeviceId(), String.valueOf(com.yy.base.g.e), "", r19, i((String) r.k0(r2.getStreamUrls(), 0))), true, r23);
        return;
    L9:
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.b
    public void b(@NotNull ViewGroup r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "viewGroup");
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L11;
        WatchComponentApi r1 = (WatchComponentApi) r0.b(WatchComponentApi.class);
        if (r1 == null) goto L12;
        if (r4 == false) goto L8;
        WatchComponentApi.CdnStopType r5 = WatchComponentApi.CdnStopType.CANNEL;
    L9:
        r1.stopBlitzMediaPlayer(r3, r5);
        return;
    L8:
        r5 = WatchComponentApi.CdnStopType.NORMAL;
        goto L9
    L12:
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.b
    public void c(@NotNull String r2, @Nullable String r3, @Nullable IDataCallback<Integer> r4) {
        Intrinsics.checkNotNullParameter(r2, "streamRoomId");
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L6;
        r0.t(r2, r3, r4);
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.b
    @Nullable
    public Boolean d() {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L7;
        WatchComponentApi r1 = (WatchComponentApi) r0.b(WatchComponentApi.class);
        if (r1 == null) goto L7;
        return Boolean.valueOf(r1.isHwDecodeEnabled());
    L7:
        return null;
    }

    @Override // com.yy.mediaservice.rtccomponent.b
    public void e(@NotNull Function1<? super AudienceLineStreamInfoListener, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L8;
        WatchComponentApi r1 = (WatchComponentApi) r0.b(WatchComponentApi.class);
        if (r1 == null) goto L9;
        r1.setLineStreamInfoListener(r3);
        return;
    L9:
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.b
    public void f(@NotNull String r2, @Nullable IDataCallback<Integer> r3) {
        Intrinsics.checkNotNullParameter(r2, "streamRoomId");
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L6;
        r0.v(r2, r3);
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.b
    public void g(int r23) {
        CdnPlayerABManager r0 = CdnPlayerABManager.a;
        if (r0.b() == false) goto L7;
        m.l("CdnComponent", "cdn video player params directRenderToSurface", new Object[0]);
        WatchComponentApi.ATHCdnPlayerConfig r1 = new WatchComponentApi.ATHCdnPlayerConfig(r23, false, true, 0, 0, false, 32, null);
    L10:
        LiveRoomComponentManager r2 = this.a;
        if (r2 == null) goto L16;
        WatchComponentApi r3 = (WatchComponentApi) r2.b(WatchComponentApi.class);
        if (r3 == null) goto L17;
        r3.updateATHCdnPlayerConfig(r1);
        return;
    L17:
        return;
    L16:
        return;
    L7:
        if (Intrinsics.c(com.yy.appbase.abtest.newab.d.U.getTest(), com.yy.appbase.abtest.newab.a.f) == false) goto L9;
        m.l("CdnComponent", "cdn video player params 测试色偏", new Object[0]);
        r1 = new WatchComponentApi.ATHCdnPlayerConfig(r23, true, false, 0, 0, false, 32, null);
        goto L10
    L9:
        boolean r4 = r0.a();
        WatchComponentApi.ATHCdnPlayerConfig r5 = new WatchComponentApi.ATHCdnPlayerConfig(r23, false, false, 0, r4 ? 1 : 0, false, 32, null);
        m.l("CdnComponent", "cdn video player params 旧方案 avSyncStrategy:" + (r4 ? 1 : 0), new Object[0]);
        r1 = r5;
        goto L10
    }

    @Override // com.yy.mediaservice.rtccomponent.b
    public void h(@NotNull com.yy.hiyo.voice.base.mediav1.bean.a r3) {
        Intrinsics.checkNotNullParameter(r3, "streamInfo");
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L8;
        WatchComponentApi r1 = (WatchComponentApi) r0.b(WatchComponentApi.class);
        if (r1 == null) goto L9;
        Object r4 = r3.g();
        Intrinsics.f(r4, "null cannot be cast to non-null type tv.athena.live.api.wath.bean.LineStreamInfo");
        r1.startPreload((LineStreamInfo) r4);
        return;
    L9:
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.b
    public void setSceneId(long r3) {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L8;
        WatchComponentApi r1 = (WatchComponentApi) r0.b(WatchComponentApi.class);
        if (r1 == null) goto L9;
        r1.setBlitzSceneId(r3);
        return;
    L9:
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.b
    public void stopPreload() {
        LiveRoomComponentManager r0 = this.a;
        if (r0 == null) goto L8;
        WatchComponentApi r1 = (WatchComponentApi) r0.b(WatchComponentApi.class);
        if (r1 == null) goto L9;
        r1.stopPreload();
        return;
    L9:
        return;
    }
}
