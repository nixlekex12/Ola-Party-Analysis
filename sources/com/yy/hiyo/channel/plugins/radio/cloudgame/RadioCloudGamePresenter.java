package com.yy.hiyo.channel.plugins.radio.cloudgame;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.tencent.tcr.sdk.api.AsyncCallback;
import com.tencent.tcr.sdk.api.TcrSdk;
import com.tencent.tcr.sdk.api.TcrSession;
import com.tencent.tcr.sdk.api.TcrSessionConfig;
import com.tencent.tcr.sdk.api.view.MobileTouchListener;
import com.tencent.tcr.sdk.api.view.TcrRenderView;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.download.pause.DownloadPauseManager;
import com.yy.base.download.pause.strategy.PauseStrategy;
import com.yy.base.event.fw.FWEventActionKey;
import com.yy.base.event.fw.FWEventAnnotation;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.act.rightbanner.RightBannerActivityPresenter;
import com.yy.hiyo.channel.component.act.scrollact.ScrollActPresenter;
import com.yy.hiyo.channel.component.dragbar.PublicScreenDragBarPresenter;
import com.yy.hiyo.channel.plugins.radio.RadioPage;
import com.yy.hiyo.channel.plugins.radio.RadioPresenter;
import com.yy.hiyo.channel.plugins.radio.bubble.BubblePresenter;
import com.yy.hiyo.channel.plugins.radio.cloudgame.service.RadioCloudGameData;
import com.yy.hiyo.channel.plugins.radio.video.live.StreamAudiencePresenter;
import com.yy.hiyo.voice.base.SceneAudioConfig;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.srv.cloudgaming.LaunchGameRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class RadioCloudGamePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    public static final a p = null;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private YYFrameLayout h;

    @NotNull
    private final kotlin.j i;

    @Nullable
    private TcrSession j;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private TcrRenderView k;
    private int l;
    private int m;

    @NotNull
    private final com.yy.base.event.kvo.helper.a n;

    @NotNull
    private final d o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    private static final class b extends MobileTouchListener {
        public b(@NotNull TcrSession r2) {
            Intrinsics.checkNotNullParameter(r2, "p0");
            super(r2);
        }

        @Override // com.tencent.tcr.sdk.api.view.MobileTouchListener, android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(@Nullable View r1, @Nullable MotionEvent r2) {
            return super.onTouch(r1, r2);
        }
    }

    public static final class c implements AsyncCallback<Void> {
        final /* synthetic */ RadioCloudGamePresenter a;
        final /* synthetic */ String b;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[TcrSession.Event.values().length];
                r0[TcrSession.Event.STATE_INITED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
            L13:
                r0[TcrSession.Event.STATE_CONNECTED.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
            L19:
                r0[TcrSession.Event.STATE_CLOSED.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
            L15:
                r0[TcrSession.Event.STATE_RECONNECTING.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
            L7:
                a = r0;
            }
        }

        c(RadioCloudGamePresenter r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void a(RadioCloudGamePresenter r0, String r1, TcrSession.Event r2, Object r3) {
            c(r0, r1, r2, r3);
        }

        private static final void c(RadioCloudGamePresenter r4, String r5, TcrSession.Event r6, Object r7) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            Intrinsics.checkNotNullParameter(r5, "$gid");
            if (r6 == TcrSession.Event.CLIENT_STATS) goto L10;
            if (r6 == TcrSession.Event.CURSOR_IMAGE_INFO) goto L10;
            if (r6 == TcrSession.Event.REMOTE_DESKTOP_INFO) goto L10;
            com.yy.base.logger.m.l("RadioCloudGamePresenter", "start observer event: " + r6 + ", eventData: " + r7, new Object[0]);
        L10:
            if (r4.isDestroyed() == false) goto L13;
            com.yy.base.logger.m.d("RadioCloudGamePresenter", "start observer event but is destroyed", new Object[0]);
            return;
        L13:
            if (r6 != null) goto L15;
            int r8 = -1;
        L17:
            if (r8 != 1) goto L19;
            if (r7 == null) goto L44;
            RadioCloudGamePresenter.pf(r4, r5, r7.toString());
            return;
        L44:
            return;
        L19:
            if (r8 != 2) goto L21;
            YYFrameLayout r9 = RadioCloudGamePresenter.jf(r4);
            int r10 = -123;
            if (r9 == null) goto L33;
            int r11 = r9.getWidth();
        L34:
            YYFrameLayout r12 = RadioCloudGamePresenter.jf(r4);
            if (r12 == null) goto L37;
            r10 = r12.getHeight();
        L37:
            com.yy.base.logger.m.l("RadioCloudGamePresenter", "start observer event width: " + r11 + ", height: " + r10, new Object[0]);
            return;
        L33:
            r11 = -123;
            goto L34
        L21:
            if (r8 == 3) goto L28;
            if (r8 != 4) goto L45;
            int r13 = R.string.tips_gif_load_error_by_default;
        L26:
            ToastUtils.j(r13);
            return;
        L45:
            return;
        L28:
            if (Intrinsics.c(r7.toString(), "104005") == true) goto L42;
            r13 = R.string.tips_cloud_game_tcr_closed;
            goto L26
        L42:
            return;
        L15:
            r8 = a.a[r6.ordinal()];
            goto L17
        }

        public void b(@Nullable Void r6) {
            com.yy.base.logger.m.l("RadioCloudGamePresenter", "start onSuccess", new Object[0]);
            if (this.a.isDestroyed() == false) goto L6;
            com.yy.base.logger.m.d("RadioCloudGamePresenter", "start onSuccess but is destroyed", new Object[0]);
            return;
        L6:
            RadioCloudGamePresenter r7 = this.a;
            TcrSdk r0 = TcrSdk.getInstance();
            TcrSessionConfig.Builder r1 = TcrSessionConfig.builder();
            final RadioCloudGamePresenter r2 = this.a;
            final String r3 = this.b;
            RadioCloudGamePresenter.qf(r7, r0.createTcrSession(r1.observer(new h(r2, r3)).idleThreshold(CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL).build()));
        }

        @Override // com.tencent.tcr.sdk.api.AsyncCallback
        public void onFailure(int r3, @Nullable String r4) {
            StringBuilder r0 = new StringBuilder();
            r0.append("start onFailure code: ");
            r0.append(r3);
            r0.append(", msg: ");
            if (r4 != null) goto L5;
            r4 = "";
        L5:
            r0.append(r4);
            com.yy.base.logger.m.d("RadioCloudGamePresenter", r0.toString(), new Object[0]);
            RadioCloudGamePresenter.zf(this.a, null, 1, null);
        }

        @Override // com.tencent.tcr.sdk.api.AsyncCallback
        public /* bridge */ /* synthetic */ void onSuccess(Void r1) {
            b(r1);
        }
    }

    public static final class d implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ RadioCloudGamePresenter a;

        d(RadioCloudGamePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, x r3) {
            com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void fh(@Nullable String r1, @Nullable ChannelPluginData r2) {
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void n9(@Nullable String r4, boolean r5) {
            com.yy.base.logger.m.l("RadioCloudGamePresenter", "onVideoModeChanged channelId: " + r4 + ", isVideoMode: " + r5, new Object[0]);
            if (r5 == false) goto L5;
            return;
        L5:
            if (RadioCloudGamePresenter.kf(this.a).Zh().getStartInfo().a() <= 0) goto L9;
            RadioCloudGamePresenter.kf(this.a).bi(null);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void q5(String r1, ChannelPluginData r2, ChannelPluginData r3) {
            com.yy.hiyo.channel.base.service.plugin.b.c(this, r1, r2, r3);
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.k<LaunchGameRes> {
        final /* synthetic */ RadioCloudGamePresenter g;
        final /* synthetic */ String h;

        e(RadioCloudGamePresenter r1, String r2) {
            this.g = r1;
            this.h = r2;
        }

        public static /* synthetic */ void x(RadioCloudGamePresenter r0, String r1) {
            z(r0, r1);
        }

        private static final void z(RadioCloudGamePresenter r5, String r6) {
            Intrinsics.checkNotNullParameter(r5, "this$0");
            Intrinsics.checkNotNullParameter(r6, "$gid");
            if (r5.isDestroyed() == false) goto L7;
            com.yy.base.logger.m.d("RadioCloudGamePresenter", "onResponse but is destroyed", new Object[0]);
            return;
        L7:
            if (RadioCloudGamePresenter.lf(r5) != null) goto L10;
            com.yy.base.logger.m.d("RadioCloudGamePresenter", "onResponse but mTcrSession is null", new Object[0]);
            RadioCloudGamePresenter.zf(r5, null, 1, null);
            return;
        L10:
            TcrSession r0 = RadioCloudGamePresenter.lf(r5);
            Intrinsics.e(r0);
            if (RadioCloudGamePresenter.mf(r5, r0) == true) goto L14;
            RadioCloudGamePresenter.zf(r5, null, 1, null);
            return;
        L14:
            RadioCloudGamePresenter.kf(r5).Th(r6);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            y((LaunchGameRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            RadioCloudGamePresenter.nf(this.g, r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            y((LaunchGameRes) r1, r2, r4);
        }

        public void y(@NotNull LaunchGameRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            TcrSession r4 = RadioCloudGamePresenter.lf(this.g);
            if (r4 == null) goto L5;
            Boolean r6 = Boolean.valueOf(r4.start(r2.session_id));
        L6:
            com.yy.base.logger.m.l("RadioCloudGamePresenter", "onResponse tcr session result: " + r6, new Object[0]);
            if (Intrinsics.c(r6, Boolean.TRUE) == true) goto L10;
            RadioCloudGamePresenter.zf(this.g, null, 1, null);
            return;
        L10:
            final RadioCloudGamePresenter r7 = this.g;
            final String r8 = this.h;
            com.yy.base.thread.c.b(1, new i(r7, r8));
            return;
        L5:
            r6 = null;
            goto L6
        }
    }

    static {
        p = new a(null);
    }

    public RadioCloudGamePresenter() {
        this.i = kotlin.k.b(new RadioCloudGamePresenter$mService$2(this));
        this.l = 2;
        this.m = 25;
        this.n = new com.yy.base.event.kvo.helper.a(this);
        this.o = new d(this);
    }

    private final void Af(final boolean r5, final String r6) {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L10;
        com.yy.hiyo.wallet.base.k r1 = (com.yy.hiyo.wallet.base.k) r0.U(com.yy.hiyo.wallet.base.k.class);
        if (r1 == null) goto L11;
        com.yy.hiyo.wallet.base.service.b r2 = r1.i7();
        if (r2 == null) goto L12;
        r2.b(14, cf(), r6, new RadioCloudGamePresenter$refreshGift$1(this, r5, r6));
        return;
    L12:
        return;
    L11:
        return;
    }

    private final void Bf() {
        YYFrameLayout r0 = this.h;     // Catch: Exception -> L17
        if (r0 == null) goto L5;
        r0.removeAllViews();     // Catch: Exception -> L17
    L5:
        YYFrameLayout r1 = this.h;     // Catch: Exception -> L17
        if (r1 == null) goto L9;
        r1.setVisibility(8);     // Catch: Exception -> L17
    L9:
        TcrSession r2 = this.j;     // Catch: Exception -> L17
        if (r2 == null) goto L12;
        r2.release();     // Catch: Exception -> L17
    L12:
        this.j = null;     // Catch: Exception -> L17
        TcrRenderView r3 = this.k;     // Catch: Exception -> L17
        if (r3 == null) goto L15;
        r3.release();     // Catch: Exception -> L17
    L15:
        this.k = null;     // Catch: Exception -> L17
        this.l = 2;     // Catch: Exception -> L17
        return;
    L17:
        e = move-exception;
        com.yy.base.logger.m.d("RadioCloudGamePresenter", "releaseTcr " + e.getStackTrace(), new Object[0]);
    }

    private final void Cf(String r3, String r4) {
        uf().fi(r3, r4, new e(this, r3));
    }

    private final void Df() {
        ((RightBannerActivityPresenter) getPresenter(RightBannerActivityPresenter.class)).lf(Boolean.TRUE);
        ((ScrollActPresenter) getPresenter(ScrollActPresenter.class)).setVisible(true);
        ((BubblePresenter) getPresenter(BubblePresenter.class)).setVisible(true);
        ((PublicScreenDragBarPresenter) getPresenter(PublicScreenDragBarPresenter.class)).Mf(false);
        com.yy.hiyo.channel.cbase.c r0 = bf();
        ConstraintLayout.LayoutParams r3 = null;
        if ((r0 instanceof RadioPage) == false) goto L5;
        RadioPage r1 = (RadioPage) r0;
    L6:
        if (r1 == null) goto L8;
        r1.K0(false);
    L8:
        boolean r2 = getChannel().R2().yf().isVideoMode();
        com.yy.base.logger.m.l("RadioCloudGamePresenter", "resetLiveView isVideoMode: " + r2, new Object[0]);
        View r4 = bf().o().findViewById(R.id.publicScreenHolder);
        if (r4 == null) goto L19;
        ViewGroup.LayoutParams r5 = r4.getLayoutParams();
        if (r5 == null) goto L18;
        ConstraintLayout.LayoutParams r6 = (ConstraintLayout.LayoutParams) r5;
        r6.i = R.id.seatHolder;
        if (r2 == false) goto L15;
        int r7 = a1.f().e() / 2;
    L16:
        ((ViewGroup.MarginLayoutParams) r6).topMargin = r7;
        r4.setLayoutParams(r6);
        goto L19
    L15:
        r7 = 0;
        goto L16
    L18:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L19:
        com.yy.hiyo.channel.cbase.c r8 = bf();
        if ((r8 instanceof RadioPage) == false) goto L22;
        RadioPage r9 = (RadioPage) r8;
    L23:
        if (r9 == null) goto L25;
        YYLinearLayout r10 = r9.e1();
    L26:
        if (r10 == null) goto L28;
        ViewGroup.LayoutParams r11 = r10.getLayoutParams();
    L30:
        if ((r11 instanceof ConstraintLayout.LayoutParams) == false) goto L32;
        r3 = (ConstraintLayout.LayoutParams) r11;
    L32:
        if (r3 == null) goto L35;
        ((ViewGroup.MarginLayoutParams) r3).width = 0;
    L35:
        if (r3 == null) goto L38;
        ((ViewGroup.MarginLayoutParams) r3).height = 0;
    L38:
        if (r3 == null) goto L41;
        ((ViewGroup.MarginLayoutParams) r3).bottomMargin = 0;
    L41:
        if (r10 == null) goto L45;
        r10.setLayoutParams(r3);
        return;
    L45:
        return;
    L28:
        r11 = null;
        goto L30
    L25:
        r10 = null;
        goto L26
    L22:
        r9 = null;
        goto L23
    L5:
        r1 = null;
        goto L6
    }

    public static final /* synthetic */ YYFrameLayout jf(RadioCloudGamePresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.radio.cloudgame.service.a kf(RadioCloudGamePresenter r0) {
        return r0.uf();
    }

    public static final /* synthetic */ TcrSession lf(RadioCloudGamePresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ boolean mf(RadioCloudGamePresenter r0, TcrSession r1) {
        return r0.wf(r1);
    }

    public static final /* synthetic */ void nf(RadioCloudGamePresenter r0, String r1) {
        r0.yf(r1);
    }

    public static final /* synthetic */ void pf(RadioCloudGamePresenter r0, String r1, String r2) {
        r0.Cf(r1, r2);
    }

    public static final /* synthetic */ void qf(RadioCloudGamePresenter r0, TcrSession r1) {
        r0.j = r1;
    }

    private final com.yy.hiyo.channel.plugins.radio.cloudgame.service.a uf() {
        return (com.yy.hiyo.channel.plugins.radio.cloudgame.service.a) this.i.getValue();
    }

    private final void vf(String r4) {
        TcrSdk.getInstance().init(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), null, new c(this, r4));
    }

    private final boolean wf(TcrSession r4) {
        TcrRenderView r0 = TcrSdk.getInstance().createTcrRenderView(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), r4, TcrRenderView.TcrRenderViewType.TEXTURE);
        this.k = r0;
        if (r0 != null) goto L6;
        com.yy.base.logger.m.d("RadioCloudGamePresenter", "initTcrRenderView mTcrRenderView is null", new Object[0]);
        return false;
    L6:
        if (r0 == null) goto L8;
        r0.setVideoScaleType(TcrRenderView.ScaleType.SCALE_ASPECT_CROP);
    L8:
        r4.setRenderView(this.k);
        YYFrameLayout r1 = this.h;
        if (r1 == null) goto L12;
        r1.setVisibility(0);
    L12:
        YYFrameLayout r2 = this.h;
        if (r2 == null) goto L15;
        r2.addView(this.k);
    L15:
        TcrRenderView r3 = this.k;
        Intrinsics.e(r3);
        TcrSession r5 = this.j;
        Intrinsics.e(r5);
        r3.setOnTouchListener(new b(r5));
        r4.setRemoteAudioPlayProfile(0.15f);
        return true;
    }

    private final boolean xf(int r2) {
        if (r2 != 7) goto L5;
    L16:
        return true;
    L5:
        if (r2 == 8) goto L16;
        if (r2 == 9) goto L16;
        if (r2 == 2) goto L16;
        if (r2 == 3) goto L16;
        if (r2 == 4) goto L16;
        return false;
    }

    private final void yf(String r3) {
        ToastUtils.r(x0.k(R.string.tips_start_cloud_game_failed));
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("60133305").p("function_id", "Cloud_game_nostart_show").p("uid", String.valueOf(com.yy.appbase.account.b.n()));
        int r0 = getChannel().R2().yf().mode;
        if (r0 != 1) goto L5;
    L10:
        String r1 = "3";
    L11:
        com.yy.yylite.commonbase.hiido.i.O(r4.p("scence", r1).p("roomid", getChannel().e()).p("game_type", uf().Zh().getStartInfo().b()));
        return;
    L5:
        if (r0 != 14) goto L7;
        r1 = "1";
        goto L11
    L7:
        if (r0 == 15) goto L10;
        r1 = "2";
        goto L11
    }

    static /* synthetic */ void zf(RadioCloudGamePresenter r0, String r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        r0.yf(r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        com.yy.base.logger.m.l("RadioCloudGamePresenter", "onPageAttach isReAttach: " + r3, new Object[0]);
    }

    @FWEventAnnotation(name = FWEventActionKey.FWAction_On_ClickStartRadioCloudGame, thread = 1)
    public final void onClickStartRadioCloudGame(@NotNull com.yy.base.event.core.d r4) {
        Intrinsics.checkNotNullParameter(r4, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        String r5 = (String) r4.b();
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        com.yy.base.logger.m.l("RadioCloudGamePresenter", "onClickStartRadioCloudGame gid: " + r5, new Object[0]);
        DownloadPauseManager.a.b(PauseStrategy.CLOUD_GAME);
        vf(r5);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        com.yy.base.logger.m.l("RadioCloudGamePresenter", "onDestroy", new Object[0]);
        super.onDestroy();
        DownloadPauseManager.a.g(PauseStrategy.CLOUD_GAME);
        com.yy.base.event.fw.b.c(this);
        getChannel().R2().k1(this.o);     // Catch: Exception -> L7
        Bf();     // Catch: Exception -> L7
        int r1 = ((RadioPresenter) getPresenter(RadioPresenter.class)).Df();     // Catch: Exception -> L7
        com.yy.base.logger.m.l("RadioCloudGamePresenter", "onDestroy radioMode: " + r1, new Object[0]);     // Catch: Exception -> L7
        if (xf(r1) == true) goto L12;
        Df();     // Catch: Exception -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.d("RadioCloudGamePresenter", "onDestroy error: " + kotlin.e.b(e), new Object[0]);
    }

    @KvoMethodAnnotation(name = "startInfo", sourceClass = RadioCloudGameData.class, thread = 1)
    public final void onGameAnchorUidChanged(@NotNull com.yy.base.event.kvo.b r14) {
        Intrinsics.checkNotNullParameter(r14, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        if (isDestroyed() == false) goto L6;
        com.yy.base.logger.m.l("RadioCloudGamePresenter", "onGameAnchorUidChanged destroyed", new Object[0]);
        return;
    L6:
        int r1 = ((RadioPresenter) getPresenter(RadioPresenter.class)).Df();
        com.yy.base.logger.m.l("RadioCloudGamePresenter", "onGameAnchorUidChanged radioMode: " + r1, new Object[0]);
        if (xf(r1) == false) goto L9;
        return;
    L9:
        RadioCloudGameData.b r2 = (RadioCloudGameData.b) r14.o();
        if (r2 != null) goto L12;
        return;
    L12:
        String r9 = null;
        if (r2.a() <= 0) goto L85;
        DownloadPauseManager.a.b(PauseStrategy.CLOUD_GAME);
        ((RightBannerActivityPresenter) getPresenter(RightBannerActivityPresenter.class)).lf(Boolean.FALSE);
        ((ScrollActPresenter) getPresenter(ScrollActPresenter.class)).setVisible(false);
        ((BubblePresenter) getPresenter(BubblePresenter.class)).setVisible(false);
        ((PublicScreenDragBarPresenter) getPresenter(PublicScreenDragBarPresenter.class)).Mf(true);
        View r4 = bf().o().findViewById(R.id.publicScreenHolder);
        if (r4 == null) goto L21;
        ViewGroup.LayoutParams r5 = r4.getLayoutParams();
        if (r5 == null) goto L20;
        ConstraintLayout.LayoutParams r6 = (ConstraintLayout.LayoutParams) r5;
        r6.i = R.id.barrier;
        ((ViewGroup.MarginLayoutParams) r6).topMargin = 0;
        r4.setLayoutParams(r6);
        goto L21
    L20:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L21:
        com.yy.hiyo.channel.cbase.c r7 = bf();
        if ((r7 instanceof RadioPage) == false) goto L24;
        RadioPage r8 = (RadioPage) r7;
    L25:
        if (r8 == null) goto L28;
        r8.K0(true);
    L28:
        if (r2.a() != com.yy.appbase.account.b.n()) goto L74;
        com.yy.hiyo.channel.cbase.c r15 = bf();
        if ((r15 instanceof RadioPage) == false) goto L32;
        RadioPage r16 = (RadioPage) r15;
    L33:
        if (r16 == null) goto L35;
        YYLinearLayout r17 = r16.e1();
    L36:
        YYFrameLayout r0 = this.h;
        if (r0 == null) goto L39;
        ViewParent r3 = r0.getParent();
    L41:
        if ((r3 instanceof ViewGroup) == false) goto L43;
        ViewGroup r10 = (ViewGroup) r3;
    L44:
        if (r10 == null) goto L46;
        Integer r11 = Integer.valueOf(r10.getHeight());
    L47:
        StringBuilder r12 = new StringBuilder();
        r12.append("onGameStatusChanged preHeight: ");
        if (r11 == null) goto L50;
        int r13 = r11.intValue();
    L51:
        r12.append(r13);
        com.yy.base.logger.m.l("RadioCloudGamePresenter", r12.toString(), new Object[0]);
        if (r11 == null) goto L54;
        int r18 = r11.intValue();
    L55:
        if (r17 == null) goto L57;
        ViewGroup.LayoutParams r19 = r17.getLayoutParams();
    L59:
        if ((r19 instanceof ConstraintLayout.LayoutParams) == false) goto L61;
        ConstraintLayout.LayoutParams r20 = (ConstraintLayout.LayoutParams) r19;
    L62:
        if (r20 == null) goto L65;
        ((ViewGroup.MarginLayoutParams) r20).width = w0.d(80.0f);
    L65:
        if (r20 == null) goto L68;
        ((ViewGroup.MarginLayoutParams) r20).height = w0.d(110.0f);
    L68:
        if (r20 == null) goto L71;
        ((ViewGroup.MarginLayoutParams) r20).bottomMargin = r18 - w0.d(230.0f);
    L71:
        if (r17 == null) goto L80;
        r17.setLayoutParams(r20);
    L80:
        String r110 = r2.b();
        if (kotlin.text.h.C(r110) == true) goto L84;
        r9 = r110;
    L84:
        Af(true, r9);
        return;
    L61:
        r20 = null;
        goto L62
    L57:
        r19 = null;
        goto L59
    L54:
        r18 = w0.f();
        goto L55
    L50:
        r13 = -22;
        goto L51
    L46:
        r11 = null;
        goto L47
    L43:
        r10 = null;
        goto L44
    L39:
        r3 = null;
        goto L41
    L35:
        r17 = null;
        goto L36
    L32:
        r16 = null;
        goto L33
    L74:
        com.yy.base.event.kvo.e r111 = r14.t();
        Intrinsics.checkNotNullExpressionValue(r111, "intent.source<RadioCloudGameData>()");
        RadioCloudGameData r112 = (RadioCloudGameData) r111;
        if (r112.getStreamInfo().a() <= 0) goto L80;
        com.hgrouter.service.b r21 = ServiceManagerProxy.getService(com.yy.mediaservice.x.class);
        Intrinsics.checkNotNullExpressionValue(r21, "getService(IMediaComponent::class.java)");
        String r22 = getChannel().e();
        Intrinsics.checkNotNullExpressionValue(r22, "channel.channelId");
        com.yy.mediaservice.room.a r23 = com.yy.mediaservice.x.a.a((com.yy.mediaservice.x) r21, r22, false, 2, null);
        if (r23 == null) goto L79;
        r23.setRoomMode(SceneAudioConfig.Companion.b());
    L79:
        ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).kg(r112.getStreamInfo().a());
        goto L80
    L24:
        r8 = null;
        goto L25
    L85:
        boolean r113 = r14.i();
        com.yy.base.logger.m.l("RadioCloudGamePresenter", "onGameAnchorUidChanged isStickyNotify: " + r113, new Object[0]);
        if (r113 == false) goto L88;
        return;
    L88:
        DownloadPauseManager.a.g(PauseStrategy.CLOUD_GAME);
        Df();
        rf(1, 25);
        ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).ig(getChannel().getOwnerUid());
        Bf();
        Af(false, null);
    }

    @KvoMethodAnnotation(name = "streamInfo", sourceClass = RadioCloudGameData.class, thread = 1)
    public final void onMixStreamUidChanged(@NotNull com.yy.base.event.kvo.b r7) {
        Intrinsics.checkNotNullParameter(r7, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        RadioCloudGameData.c r0 = (RadioCloudGameData.c) r7.o();
        if (r0 != null) goto L9;
        return;
    L9:
        if (r0.a() > 0) goto L11;
        return;
    L11:
        com.yy.base.event.kvo.e r8 = r7.t();
        Intrinsics.checkNotNullExpressionValue(r8, "intent.source<RadioCloudGameData>()");
        RadioCloudGameData r9 = (RadioCloudGameData) r8;
        if (r9.getStartInfo().a() > 0) goto L14;
        return;
    L14:
        if (r9.getStartInfo().a() == com.yy.appbase.account.b.n()) goto L21;
        com.hgrouter.service.b r10 = ServiceManagerProxy.getService(com.yy.mediaservice.x.class);
        Intrinsics.checkNotNullExpressionValue(r10, "getService(IMediaComponent::class.java)");
        String r1 = getChannel().e();
        Intrinsics.checkNotNullExpressionValue(r1, "channel.channelId");
        com.yy.mediaservice.room.a r11 = com.yy.mediaservice.x.a.a((com.yy.mediaservice.x) r10, r1, false, 2, null);
        if (r11 == null) goto L18;
        r11.setRoomMode(SceneAudioConfig.Companion.b());
    L18:
        ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).kg(r0.a());
        return;
    }

    public final void rf(int r9, int r10) {
        com.yy.base.logger.m.l("RadioCloudGamePresenter", "onVolumeChanged type: " + r9 + ", volume: " + r10, new Object[0]);
        RadioCloudGameData.b r0 = uf().Zh().getStartInfo();
        if (r9 == 0) goto L5;
        com.yy.mediaservice.room.a r11 = getChannel().D3().N8();
        if (r11 != null) goto L17;
        com.yy.base.logger.m.d("RadioCloudGamePresenter", "onVolumeChanged audio player is null", new Object[0]);
        return;
    L17:
        this.m = r10;
        r11.setMicVolume(r10 * 4);
        return;
    L5:
        if (r0.a() > 0) goto L9;
        com.yy.base.logger.m.d("RadioCloudGamePresenter", "onVolumeChanged anchorUid is invalid", new Object[0]);
        return;
    L9:
        if (r0.a() != com.yy.appbase.account.b.n()) goto L19;
        this.l = r10;
        TcrSession r12 = this.j;
        if (r12 == null) goto L20;
        r12.setRemoteAudioPlayProfile(r10 / 10);
        return;
    L20:
        return;
    }

    public final int sf() {
        return this.l;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "container");
        com.yy.base.logger.m.l("RadioCloudGamePresenter", "setContainer", new Object[0]);
        if ((r5 instanceof YYPlaceHolderView) == true) goto L5;
        com.yy.base.logger.m.d("RadioCloudGamePresenter", "setContainer container type error", new Object[0]);
        this.h = (YYFrameLayout) r5;
    L6:
        YYFrameLayout r6 = this.h;
        if (r6 == null) goto L10;
        r6.setVisibility(8);
    L10:
        com.yy.base.event.fw.b.b(this);
        this.n.d(uf().Zh());
        getChannel().R2().Y2(this.o);
        uf().bi(null);
        return;
    L5:
        YYFrameLayout r0 = new YYFrameLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        this.h = r0;
        Intrinsics.e(r0);
        ((YYPlaceHolderView) r5).c(r0);
        goto L6
    }

    public final int tf() {
        return this.m;
    }
}
