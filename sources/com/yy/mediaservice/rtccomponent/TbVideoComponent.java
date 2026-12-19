package com.yy.mediaservice.rtccomponent;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.thunder.livesdk.ThunderVideoCanvas;
import com.thunder.livesdk.ThunderVideoEncoderConfiguration;
import com.thunder.livesdk.video.ThunderPlayerView;
import com.thunder.livesdk.video.ThunderPreviewView;
import com.ycloud.mediarecord.BuildConfig;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q9;
import com.yy.appbase.unifyconfig.config.r9;
import com.yy.appbase.unifyconfig.config.u6;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.mediaservice.rtc.bean.PreviewMode;
import com.yy.mediaservice.rtc.bean.PreviewQuality;
import com.yy.weight.extensions.k;
import com.yy.weight.extensions.l;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;
import tv.athena.live.api.broadcast.IBroadcastComponentApi;
import tv.athena.live.api.broadcast.ILivePublishQualityListener;
import tv.athena.live.api.broadcast.bean.AthCatonPromptInfo;
import tv.athena.live.api.broadcast.bean.StartPreviewParams;
import tv.athena.live.api.wath.MediaType;
import tv.athena.live.api.wath.WatchComponentApi;
import tv.athena.live.base.manager.LiveRoomComponentManager;
import tv.athena.live.component.videoeffect.IVideoEffectService;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class TbVideoComponent implements e {

    @NotNull
    public static final a e = null;

    @Nullable
    private static ThunderPreviewView f;

    @Nullable
    private final LiveRoomComponentManager a;

    @NotNull
    private final String b;

    @Nullable
    private final IBroadcastComponentApi c;

    @Nullable
    private final WatchComponentApi d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final ThunderPreviewView a() {
            return TbVideoComponent.e();
        }

        public final void b(@Nullable ThunderPreviewView r1) {
            TbVideoComponent.f(r1);
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;
        public static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[PreviewQuality.values().length];
            r0[PreviewQuality.KTV.ordinal()] = 1;     // Catch: NoSuchFieldError -> L17
        L32:
            r0[PreviewQuality.LOW.ordinal()] = 2;     // Catch: NoSuchFieldError -> L18
        L42:
            r0[PreviewQuality.NORMAL.ordinal()] = 3;     // Catch: NoSuchFieldError -> L19
        L34:
            r0[PreviewQuality.HIGH.ordinal()] = 4;     // Catch: NoSuchFieldError -> L20
        L36:
            r0[PreviewQuality.EXTRA_HIGH.ordinal()] = 5;     // Catch: NoSuchFieldError -> L21
        L26:
            r0[PreviewQuality.EXTREMELY_LOW.ordinal()] = 6;     // Catch: NoSuchFieldError -> L22
        L11:
            a = r0;
            int[] r1 = new int[PreviewMode.values().length];
            r1[PreviewMode.NORMAL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L23
        L38:
            r1[PreviewMode.CONNECT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L24
        L28:
            r1[PreviewMode.MULTI_CONNECT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L25
        L15:
            b = r1;
        }
    }

    static {
        e = new a(null);
    }

    public TbVideoComponent(@Nullable LiveRoomComponentManager r3) {
        this.a = r3;
        this.b = "TbVideoComponent";
        WatchComponentApi r0 = null;
        if (r3 == null) goto L5;
        IBroadcastComponentApi r1 = (IBroadcastComponentApi) r3.b(IBroadcastComponentApi.class);
    L6:
        this.c = r1;
        if (r3 == null) goto L9;
        r0 = (WatchComponentApi) r3.b(WatchComponentApi.class);
    L9:
        this.d = r0;
        com.yy.voice.yyvoicemanager.b.c(new i(this));
        return;
    L5:
        r1 = null;
        goto L6
    }

    public static /* synthetic */ void c(TbVideoComponent r0) {
        d(r0);
    }

    private static final void d(TbVideoComponent r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.y();
    }

    public static final /* synthetic */ ThunderPreviewView e() {
        return f;
    }

    public static final /* synthetic */ void f(ThunderPreviewView r0) {
        f = r0;
    }

    public static final /* synthetic */ void h(TbVideoComponent r0, ViewGroup r1) {
        r0.q(r1);
    }

    public static final /* synthetic */ void j(TbVideoComponent r0, ViewGroup r1) {
        r0.s(r1);
    }

    private final void k(Activity r3) {
        IBroadcastComponentApi r0 = this.c;
        if (r0 == null) goto L6;
        r0.setCustomVideoCamera(new com.ycloud.adapteriath.a(r3));
        return;
    }

    private final Integer l(int r2) {
        IBroadcastComponentApi r0 = this.c;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.setLocalCanvasScaleMode(r2);
    }

    private final Integer n(ThunderVideoCanvas r2) {
        IBroadcastComponentApi r0 = this.c;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.setLocalVideoCanvas(r2);
    }

    private final void q(ViewGroup r6) {
        Iterator<View> r7 = l.b(r6).iterator();     // Catch: Exception -> L16
    L4:
        if (r7.hasNext() == false) goto L31;
        View r1 = r7.next();     // Catch: Exception -> L16
        if ((r1 instanceof SurfaceView) == false) goto L13;
        m.l(this.b, r1 + " setZOrderOnTop", new Object[0]);     // Catch: Exception -> L10
        ((SurfaceView) r1).setZOrderOnTop(true);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        m.d(this.b, "setSurfaceViewOrderOnTop failed because " + e.getMessage(), new Object[0]);     // Catch: Exception -> L16
        e.printStackTrace();     // Catch: Exception -> L16
        goto L4
    L13:
        if ((r1 instanceof ViewGroup) == false) goto L4;
        q((ViewGroup) r1);     // Catch: Exception -> L16
        goto L4
    L31:
        return;
    L16:
        e = move-exception;
        m.l(this.b, "setSurfaceViewOrderOnTop error:" + e, new Object[0]);
    }

    private final void s(ViewGroup r6) {
        Iterator<View> r7 = l.b(r6).iterator();     // Catch: Exception -> L16
    L4:
        if (r7.hasNext() == false) goto L31;
        View r1 = r7.next();     // Catch: Exception -> L16
        if ((r1 instanceof SurfaceView) == false) goto L13;
        m.l(this.b, r1 + " setZOrderMediaOverlay attached:" + ((SurfaceView) r1).isAttachedToWindow(), new Object[0]);     // Catch: Exception -> L10
        ((SurfaceView) r1).setZOrderMediaOverlay(true);     // Catch: Exception -> L10
        m.l(this.b, "setSurfaceViewOrderOnTop", new Object[0]);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        m.d(this.b, "setSurfaceViewOrderOnTop failed because " + e.getMessage(), new Object[0]);     // Catch: Exception -> L16
        e.printStackTrace();     // Catch: Exception -> L16
        goto L4
    L13:
        if ((r1 instanceof ViewGroup) == false) goto L4;
        s((ViewGroup) r1);     // Catch: Exception -> L16
        goto L4
    L31:
        return;
    L16:
        e = move-exception;
        m.l(this.b, "setSurfaceViewOrderOnTop error:" + e, new Object[0]);
    }

    private final void t(final ViewGroup r13, String r14, com.yy.mediaservice.rtc.bean.b r15) {
        m.l(this.b, "startCustomPreview, useFront:" + r15.q(), new Object[0]);
        if ((r13.getContext() instanceof Activity) == false) goto L5;
        Context r0 = r13.getContext();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.app.Activity");
        Activity r1 = (Activity) r0;
    L6:
        k.w(this, new TbVideoComponent$startCustomPreview$1(r13));
        if (r1 != null) goto L9;
        r1 = com.yy.base.startup.a.g().c();
    L9:
        k(r1);
        String r2 = String.valueOf(com.yy.appbase.account.b.n());
        String r4 = CommonHttpHeader.getAppVer();
        Intrinsics.checkNotNullExpressionValue(r4, "getAppVer()");
        u(r13, r15, new AthCatonPromptInfo(r2, r14, r4, CommonHttpHeader.getHagoDeviceId(), true, BuildConfig.VERSION_NAME, String.valueOf(com.yy.base.g.e), null, TJ.FLAG_FORCESSE3, null));
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void u(ViewGroup r5, com.yy.mediaservice.rtc.bean.b r6, AthCatonPromptInfo r7) {
        boolean r0 = r6.q();
        IBroadcastComponentApi r1 = this.c;
        if (r1 == null) goto L6;
        boolean r3 = r6.p();
        boolean r8 = r6.k();
        r1.startPreview(r5, new StartPreviewParams(r0 ? 1 : 0, r3, r8), r7);
        return;
    }

    private final void v(final ViewGroup r4, boolean r5, final boolean r6, final boolean r7) {
        m.l(this.b, "startRtcPreview, useFront:" + r5 + ", container:" + r4, new Object[0]);
        ThunderPreviewView r8 = f;
        if (r8 == null) goto L10;
        if (r8 != null) goto L6;
    L8:
        boolean r9 = false;
    L9:
        if (r9 == true) goto L10;
    L11:
        k.w(this, new TbVideoComponent$startRtcPreview$1(r4, r6, this, r7));
        ThunderPreviewView r10 = f;
        if (r10 == null) goto L18;
        String r11 = this.b;
        StringBuilder r12 = new StringBuilder();
        r12.append("startRtcPreview, cachePreviewView:");
        r12.append(r10.getChildCount());
        r12.append(", child:");
        if (r10.getChildCount() <= 0) goto L16;
        View r13 = r10.getChildAt(0);
    L17:
        r12.append(r13);
        m.l(r11, r12.toString(), new Object[0]);
        goto L18
    L16:
        r13 = r10.getSurfaceView();
    L18:
        n(new ThunderVideoCanvas(f, 2, String.valueOf(com.yy.appbase.account.b.n())));
        l(2);
        w();
        return;
    L6:
        if (r8.getChildCount() != 0) goto L8;
        r9 = true;
    L10:
        f = new ThunderPreviewView(r4.getContext());
        goto L11
    }

    private final void y() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.RADIO_LIVE_CONFIG);
        if ((r0 instanceof q9) == false) goto L5;
        q9 r1 = (q9) r0;
    L6:
        boolean r2 = com.yy.base.utils.g.e();
        int r3 = d1.l("dynamic_beauty", 0);
        boolean r4 = true;
        if (r2 == false) goto L10;
        if (r3 == 0) goto L17;
    L16:
        r4 = false;
    L17:
        m.l(this.b, "updateDynamicBeauty useDynamicBeauty:" + r4 + ", , showEnv:" + r2 + ", intValue:" + r3, new Object[0]);
        IVideoEffectService r5 = (IVideoEffectService) tv.athena.core.axis.a.a.a(IVideoEffectService.class);
        if (r5 == null) goto L21;
        r5.enableDynamicBeauty(r4);
        return;
    L21:
        return;
    L10:
        if (r1 == null) goto L16;
        r9 r6 = r1.b();
        if (r6 == null) goto L16;
        if (r6.i() != true) goto L16;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.mediaservice.rtccomponent.e
    public void a(boolean r1) {
        com.ycloud.api.common.g.i(r1);
    }

    @Override // com.yy.mediaservice.rtccomponent.e
    public void b(long r3, @NotNull ViewGroup r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "container");
        String r4 = String.valueOf(r3);
        Integer r0 = stopRemoteVideoStream(r4, false);
        if (r0 != null) goto L6;
    L15:
        boolean r7 = false;
    L16:
        m.l(this.b, "startPlay " + r7, new Object[0]);
        return;
    L6:
        if (r0.intValue() != 0) goto L15;
        if ((r5 instanceof ThunderPlayerView) == false) goto L15;
        k.Z(r5);
        Integer r8 = o(new ThunderVideoCanvas(r5, 2, r4, r6));
        if (r8 == null) goto L15;
        if (r8.intValue() != 0) goto L15;
        r7 = true;
        goto L16
    }

    @Override // com.yy.mediaservice.rtccomponent.e
    public void captureLocalScreenShot(@NotNull String r8, int r9, int r10, int r11, @NotNull IBroadcastComponentApi.SnapshotListener r12) {
        Intrinsics.checkNotNullParameter(r8, "path");
        Intrinsics.checkNotNullParameter(r12, "listener");
        IBroadcastComponentApi r1 = this.c;
        if (r1 == null) goto L6;
        r1.captureLocalScreenShot(r8, r9, r10, r11, r12);
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.e
    public void g(@NotNull ArrayList<com.yy.hiyo.voice.base.bean.i> r5, @Nullable com.yy.hiyo.voice.base.bean.i r6, @Nullable Bitmap r7, @Nullable ViewGroup r8) {
        Intrinsics.checkNotNullParameter(r5, "videoPositionWrappers");
        WatchComponentApi r0 = this.d;
        if (r0 == null) goto L11;
        ArrayList r1 = new ArrayList(r.w(r5, 10));
        Iterator<T> r9 = r5.iterator();
    L6:
        if (r9.hasNext() == false) goto L8;
        com.yy.hiyo.voice.base.bean.i r2 = (com.yy.hiyo.voice.base.bean.i) r9.next();
        r1.add(com.yy.voice.yyvoicemanager.yyvoicesdk.watchers.utils.a.a.a(r2));
        goto L6
    L8:
        r0.updateMultiVideoViewLayoutParam(new ArrayList(r1), com.yy.voice.yyvoicemanager.yyvoicesdk.watchers.utils.a.a.a(r6), r7, r8);
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.e
    public int i(@NotNull ViewGroup r4, @NotNull com.yy.mediaservice.rtc.bean.b r5) {
        Intrinsics.checkNotNullParameter(r4, "previewView");
        Intrinsics.checkNotNullParameter(r5, "options");
        if (com.yy.voice.yyvoicemanager.yyvoicesdk.b.a.a() == false) goto L5;
        t(r4, r5.o(), r5);
    L6:
        r(r5.l(), r5.n());
        if (r5.m() == false) goto L12;
        p(r5.i());
        Integer r6 = stopLocalVideoStream(false);
        if (r6 != null) goto L11;
        return -1;
    L11:
        return r6.intValue();
    L12:
        return -1;
    L5:
        v(r4, r5.q(), r5.p(), r5.k());
        goto L6
    }

    @Override // com.yy.mediaservice.rtccomponent.e
    public void m(int r2) {
        IBroadcastComponentApi r0 = this.c;
        if (r0 == null) goto L6;
        r0.setVideoCaptureOrientation(r2);
        return;
    }

    @Nullable
    public Integer o(@NotNull ThunderVideoCanvas r2) {
        Intrinsics.checkNotNullParameter(r2, "remoteView");
        IBroadcastComponentApi r0 = this.c;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.setRemoteVideoCanvas(r2);
    }

    @Override // com.yy.mediaservice.rtccomponent.e
    public void observeLivePublishQuality(boolean r2, @Nullable ILivePublishQualityListener r3) {
        IBroadcastComponentApi r0 = this.c;
        if (r0 == null) goto L6;
        r0.observeLivePublishQuality(r2, r3);
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.e
    public void p(boolean r3) {
        IBroadcastComponentApi r0 = this.c;     // Catch: Exception -> L6
        if (r0 == null) goto L10;
        r0.isPushToCDN(MediaType.MT_AV, r3);     // Catch: Exception -> L6
        return;
    L10:
        return;
    L6:
        m.w(this.b, "publishToCdn error", new Object[0]);
    }

    @Override // com.yy.mediaservice.rtccomponent.e
    @Nullable
    public Integer r(@NotNull PreviewMode r6, @NotNull PreviewQuality r7) {
        Intrinsics.checkNotNullParameter(r6, "previewMode");
        Intrinsics.checkNotNullParameter(r7, "previewQuality");
        int r0 = 0;
        int r3 = 1;
        switch(b.a[r7.ordinal()]) {
            case 1: goto L12;
            case 2: goto L10;
            case 3: goto L9;
            case 4: goto L8;
            case 5: goto L7;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        int r8 = 1;
    L26:
        int r9 = b.b[r6.ordinal()];
        if (r9 == 1) goto L34;
        if (r9 == 2) goto L33;
        if (r9 != 3) goto L32;
        r0 = 3;
        goto L34
    L32:
        throw new NoWhenBranchMatchedException();
    L33:
        r0 = 1;
    L34:
        if (r0 == 1) goto L37;
        r3 = r8;
    L37:
        IBroadcastComponentApi r10 = this.c;
        if (r10 != null) goto L42;
        return null;
    L42:
        return r10.setVideoEncoderConfig(new ThunderVideoEncoderConfiguration(r0, r3));
    L7:
        r8 = 5;
        goto L26
    L8:
        r8 = 4;
        goto L26
    L9:
        r8 = 3;
        goto L26
    L10:
        r8 = 2;
        goto L26
    L5:
        throw new NoWhenBranchMatchedException();
    L12:
        if (com.yy.base.utils.g.e() == false) goto L19;
        int r11 = d1.l("KTV_LIVE_CONFIG_SELECT", 0);
        if (r11 == 1) goto L18;
        if (r11 != 2) goto L19;
        r8 = 6;
    L20:
        if (r8 != (-1)) goto L22;
        r8 = u6.b.b();
    L22:
        if (r8 != (-1)) goto L24;
        r8 = u6.b.a();
    L24:
        if (r8 != (-1)) goto L26;
    L18:
        r8 = 1;
    L19:
        r8 = -1;
        goto L20
    }

    @Override // com.yy.mediaservice.rtccomponent.e
    @NotNull
    public Integer setATHRtcVideoTransConfig(@NotNull tv.athena.live.basesdk.config.a r2) {
        Intrinsics.checkNotNullParameter(r2, "config");
        IBroadcastComponentApi r0 = this.c;
        if (r0 == null) goto L6;
        r0.setATHRtcVideoTransConfig(r2);
    L6:
        return 0;
    }

    @Override // com.yy.mediaservice.rtccomponent.e
    @Nullable
    public Integer setLocalVideoMirrorMode(int r2) {
        IBroadcastComponentApi r0 = this.c;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.setLocalVideoMirrorMode(r2);
    }

    @Override // com.yy.mediaservice.rtccomponent.e
    public void setMultiVideoViewAmount(int r2) {
        WatchComponentApi r0 = this.d;
        if (r0 == null) goto L6;
        r0.setMultiVideoViewAmount(r2);
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.e
    @Nullable
    public Integer setRemoteCanvasScaleMode(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "uid");
        IBroadcastComponentApi r0 = this.c;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.setRemoteCanvasScaleMode(r2, r3);
    }

    @Override // com.yy.mediaservice.rtccomponent.e
    public void setRemotePlayType(int r2) {
        IBroadcastComponentApi r0 = this.c;
        if (r0 == null) goto L6;
        r0.setRemotePlayType(r2);
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.e
    @NotNull
    public Integer setRtcDefaultTransIdInAuto(int r2) {
        IBroadcastComponentApi r3 = this.c;
        if (r3 == null) goto L6;
        r3.setRtcDefaultTransIdInAuto(com.yy.hiyo.voice.base.mediav1.protocal.b.a.a());
    L6:
        return 0;
    }

    @Override // com.yy.mediaservice.rtccomponent.e
    @NotNull
    public Integer setSubscribeVideoTransId(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "uid");
        IBroadcastComponentApi r0 = this.c;
        if (r0 == null) goto L6;
        r0.setSubscribeVideoTransId(r2, r3);
    L6:
        return 0;
    }

    @Override // com.yy.mediaservice.rtccomponent.e
    public void startMultiRemotePreview(@NotNull String r2, @NotNull String r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "sid");
        Intrinsics.checkNotNullParameter(r3, "remoteUid");
        WatchComponentApi r0 = this.d;
        if (r0 == null) goto L6;
        r0.startMultiRemotePreview(r2, r3, r4);
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.e
    @Nullable
    public Integer stopAllRemoteVideoStreams(boolean r2) {
        IBroadcastComponentApi r0 = this.c;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.stopAllRemoteVideoStreams(r2);
    }

    @Override // com.yy.mediaservice.rtccomponent.e
    @Nullable
    public Integer stopLocalVideoStream(boolean r2) {
        IBroadcastComponentApi r0 = this.c;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.stopLocalVideoStream(r2);
    }

    @Override // com.yy.mediaservice.rtccomponent.e
    public void stopMultiRemotePreview(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "sid");
        Intrinsics.checkNotNullParameter(r3, "remoteUid");
        WatchComponentApi r0 = this.d;
        if (r0 == null) goto L6;
        r0.stopMultiRemotePreview(r2, r3);
        return;
    }

    @Override // com.yy.mediaservice.rtccomponent.e
    @Nullable
    public Integer stopRemoteVideoStream(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "uid");
        IBroadcastComponentApi r0 = this.c;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.stopRemoteVideoStream(r2, r3);
    }

    @Override // com.yy.mediaservice.rtccomponent.e
    @Nullable
    public Integer stopVideoPreview() {
        m.l(this.b, "stopVideoPreview", new Object[0]);
        IBroadcastComponentApi r0 = this.c;
        if (r0 == null) goto L5;
        Integer r1 = r0.stopVideoPreview();
    L6:
        k.w(this, AnonymousClass1.INSTANCE);
        return r1;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.mediaservice.rtccomponent.e
    @Nullable
    public Integer switchFrontCamera(boolean r2) {
        IBroadcastComponentApi r0 = this.c;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.switchFrontCamera(r2);
    }

    @Nullable
    public Integer w() {
        IBroadcastComponentApi r0 = this.c;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.startVideoPreview();
    }

    @Override // com.yy.mediaservice.rtccomponent.e
    public void x(@NotNull FragmentActivity r5, @Nullable final com.yy.appbase.callback.b<Boolean> r6) {
        Intrinsics.checkNotNullParameter(r5, "activity");
        IBroadcastComponentApi r0 = this.c;
        if (r0 == null) goto L5;
        r0.setVideoEncoderConfig(new ThunderVideoEncoderConfiguration(2, 4));
    L5:
        IBroadcastComponentApi r1 = this.c;
        if (r1 == null) goto L9;
        r1.openScreenCap(r5, new TbVideoComponent$startRecordScreen$1(r6));
        return;
    }
}
