package com.yy.hiyo.channel.plugins.cloudgame;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.tencent.tcr.sdk.api.AsyncCallback;
import com.tencent.tcr.sdk.api.TcrSdk;
import com.tencent.tcr.sdk.api.TcrSession;
import com.tencent.tcr.sdk.api.TcrSessionConfig;
import com.tencent.tcr.sdk.api.view.MobileTouchListener;
import com.tencent.tcr.sdk.api.view.TcrRenderView;
import com.yy.base.download.pause.DownloadPauseManager;
import com.yy.base.download.pause.strategy.PauseStrategy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hago.media.MediaEntity;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.voice.base.mediav1.bean.StreamType;
import com.yy.mediaservice.PlaybackStatus;
import com.yy.mediaservice.PlayerErrorReason;
import com.yy.mediaservice.Status;
import com.yy.weight.YYPlaceHolderView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.srv.cloudgaming.CloudGamingNotify;
import net.ihago.ymicro.srv.cloudgaming.GetRoomGameStatusRes;
import net.ihago.ymicro.srv.cloudgaming.LaunchGameRes;
import net.ihago.ymicro.srv.cloudgaming.NotifyUri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class CloudGamePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    public static final a u = null;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final kotlin.j j;

    @Nullable
    private com.yy.hiyo.voice.base.mediav1.bean.c k;

    @Nullable
    private TcrSession l;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private TcrRenderView m;
    private boolean n;
    private long o;
    private int p;
    private int q;

    @NotNull
    private final d r;

    @NotNull
    private final f s;

    @NotNull
    private final e t;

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
        final /* synthetic */ CloudGamePresenter a;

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

        c(CloudGamePresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(CloudGamePresenter r0, TcrSession.Event r1, Object r2) {
            d(r0, r1, r2);
        }

        public static /* synthetic */ void b(CloudGamePresenter r0) {
            e(r0);
        }

        private static final void d(final CloudGamePresenter r4, TcrSession.Event r5, Object r6) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            if (r5 == TcrSession.Event.CLIENT_STATS) goto L10;
            if (r5 == TcrSession.Event.CURSOR_IMAGE_INFO) goto L10;
            if (r5 == TcrSession.Event.REMOTE_DESKTOP_INFO) goto L10;
            com.yy.base.logger.m.l("CloudGamePresenter", "start observer event: " + r5 + ", eventData: " + r6, new Object[0]);
        L10:
            if (r4.isDestroyed() == false) goto L13;
            com.yy.base.logger.m.d("CloudGamePresenter", "start observer event but is destroyed", new Object[0]);
            return;
        L13:
            if (r5 != null) goto L15;
            int r7 = -1;
        L17:
            if (r7 != 1) goto L19;
            if (r6 == null) goto L37;
            CloudGamePresenter.Af(r4, r6.toString());
            return;
        L37:
            return;
        L19:
            if (r7 != 2) goto L21;
            com.yy.base.thread.c.b(1, new p(r4));
            return;
        L21:
            if (r7 == 3) goto L27;
            if (r7 != 4) goto L38;
            ToastUtils.j(R.string.tips_gif_load_error_by_default);
            return;
        L38:
            return;
        L27:
            if (Intrinsics.c(r6.toString(), "104005") == true) goto L34;
            ToastUtils.j(R.string.tips_cloud_game_tcr_closed);
            CloudGamePresenter.xf(r4, true, x0.k(R.string.title_wemeet_main_no_network));
            return;
        L34:
            return;
        L15:
            r7 = a.a[r5.ordinal()];
            goto L17
        }

        private static final void e(CloudGamePresenter r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            if (r1.isDestroyed() == false) goto L6;
            return;
        L6:
            if (CloudGamePresenter.rf(r1).getParent() == null) goto L9;
            CloudGamePresenter.lf(r1).removeView(CloudGamePresenter.rf(r1));
            return;
        }

        public void c(@Nullable Void r5) {
            com.yy.base.logger.m.l("CloudGamePresenter", "start onSuccess", new Object[0]);
            if (this.a.isDestroyed() == false) goto L6;
            com.yy.base.logger.m.d("CloudGamePresenter", "start onSuccess but is destroyed", new Object[0]);
            return;
        L6:
            CloudGamePresenter r6 = this.a;
            TcrSdk r0 = TcrSdk.getInstance();
            TcrSessionConfig.Builder r1 = TcrSessionConfig.builder();
            final CloudGamePresenter r2 = this.a;
            CloudGamePresenter.Cf(r6, r0.createTcrSession(r1.observer(new o(r2)).idleThreshold(CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL).build()));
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
            com.yy.base.logger.m.d("CloudGamePresenter", r0.toString(), new Object[0]);
            CloudGamePresenter.Pf(this.a, true, null, 2, null);
        }

        @Override // com.tencent.tcr.sdk.api.AsyncCallback
        public /* bridge */ /* synthetic */ void onSuccess(Void r1) {
            c(r1);
        }
    }

    public static final class d implements com.yy.hiyo.proto.callback.f<CloudGamingNotify> {
        final /* synthetic */ CloudGamePresenter a;

        d(CloudGamePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull CloudGamingNotify r5) {
            Intrinsics.checkNotNullParameter(r5, "notify");
            com.yy.base.logger.m.l("CloudGamePresenter", "onNotify " + r5.uri + ". " + r5.game.gid + ", " + r5.game.anchor_uid + ", " + r5.game.mix_stream_uid + ", " + r5.game.game_uid + ", " + r5.game.game_status + ", current game: " + this.a.getChannel().R2().yf().getPluginId() + ", + mIsUseHagoRtc: " + CloudGamePresenter.pf(this.a) + ", mGameUid: " + CloudGamePresenter.nf(this.a), new Object[0]);
            Integer r6 = r5.uri;
            int r0 = NotifyUri.NotifyUriGameStatus.getValue();
            if (r6 != null) goto L6;
            return;
        L6:
            if (r6.intValue() == r0) goto L8;
            return;
        L8:
            if (this.a.isDestroyed() == false) goto L12;
            com.yy.base.logger.m.d("CloudGamePresenter", "onNotify destroyed", new Object[0]);
            return;
        L12:
            if (CloudGamePresenter.pf(this.a) == true) goto L14;
            return;
        L14:
            if (CloudGamePresenter.nf(this.a) > 0) goto L21;
            CloudGamePresenter.zf(this.a);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.ymicro.srv.cloudgaming";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((CloudGamingNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class e implements com.yy.mediaservice.b0 {
        final /* synthetic */ CloudGamePresenter a;

        e(CloudGamePresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(CloudGamePresenter r0) {
            b(r0);
        }

        private static final void b(CloudGamePresenter r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (r2.isDestroyed() == false) goto L7;
            com.yy.base.logger.m.d("CloudGamePresenter", "onPlaybackStatusChanged destroyed", new Object[0]);
            return;
        L7:
            if (CloudGamePresenter.rf(r2).getParent() == null) goto L10;
            CloudGamePresenter.lf(r2).removeView(CloudGamePresenter.rf(r2));
            return;
        }

        @Override // com.yy.mediaservice.b0
        public void Ie(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r4, @NotNull PlaybackStatus r5) {
            Intrinsics.checkNotNullParameter(r4, "stream");
            Intrinsics.checkNotNullParameter(r5, "status");
            com.yy.base.logger.m.l("CloudGamePresenter", "onPlaybackStatusChanged  status:" + r5 + ", stream:" + r4 + ", mCurrentStream: " + CloudGamePresenter.mf(this.a), new Object[0]);
            if (Intrinsics.c(r4, CloudGamePresenter.mf(this.a)) == true) goto L6;
            return;
        L6:
            if (r5 != PlaybackStatus.PLAYING) goto L9;
            final CloudGamePresenter r6 = this.a;
            com.yy.base.thread.c.b(1, new q(r6));
            return;
        }

        @Override // com.yy.mediaservice.b0
        public void J3(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r3, "stream");
            com.yy.base.logger.m.l("CloudGamePresenter", "onPlaySucceed stream:" + r3 + ", width: " + r4 + ", height: " + r5, new Object[0]);
            CloudGamePresenter.Df(this.a, Long.parseLong(r3.e()));
        }

        @Override // com.yy.mediaservice.b0
        public void W2(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r3, "stream");
            com.yy.base.logger.m.l("CloudGamePresenter", "onVideoSizeChanged stream: " + r3 + ", width: " + r4 + ", height: " + r5, new Object[0]);
        }

        @Override // com.yy.mediaservice.b0
        public void Xd(@Nullable String r1, @NotNull MediaEntity r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        }

        @Override // com.yy.mediaservice.b0
        public void fe(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r3) {
            Intrinsics.checkNotNullParameter(r3, "stream");
            com.yy.base.logger.m.l("CloudGamePresenter", "onStartPlayStream stream: " + r3, new Object[0]);
        }

        @Override // com.yy.mediaservice.b0
        public void l9(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r3, @NotNull PlayerErrorReason r4) {
            Intrinsics.checkNotNullParameter(r3, "stream");
            Intrinsics.checkNotNullParameter(r4, "reason");
            com.yy.base.logger.m.d("CloudGamePresenter", "onPlayerError stream: " + r3 + ", reason: " + r4, new Object[0]);
        }
    }

    public static final class f implements com.yy.mediaservice.x0 {
        final /* synthetic */ CloudGamePresenter a;

        f(CloudGamePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.x0
        public void a(@NotNull Status r2, @NotNull StreamType r3) {
            Intrinsics.checkNotNullParameter(r2, "status");
            Intrinsics.checkNotNullParameter(r3, "type");
        }

        @Override // com.yy.mediaservice.x0
        public void b(@NotNull List<? extends com.yy.hiyo.voice.base.mediav1.bean.c> r3, @NotNull StreamType r4) {
            Intrinsics.checkNotNullParameter(r3, "added");
            Intrinsics.checkNotNullParameter(r4, "type");
            com.yy.base.logger.m.l("CloudGamePresenter", "onStreamAdded type: " + r4, new Object[0]);
            CloudGamePresenter.Ef(this.a, r3);
        }

        @Override // com.yy.mediaservice.x0
        public void c(@NotNull List<? extends com.yy.hiyo.voice.base.mediav1.bean.c> r2, @NotNull StreamType r3) {
            Intrinsics.checkNotNullParameter(r2, "removed");
            Intrinsics.checkNotNullParameter(r3, "type");
        }
    }

    public static final class g extends com.yy.hiyo.proto.callback.k<GetRoomGameStatusRes> {
        final /* synthetic */ CloudGamePresenter g;

        g(CloudGamePresenter r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetRoomGameStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetRoomGameStatusRes) r1, r2, r4);
        }

        public void x(@NotNull GetRoomGameStatusRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            if (this.g.isDestroyed() == false) goto L6;
            com.yy.base.logger.m.d("CloudGamePresenter", "requestGameUid onResponse is destroyed", new Object[0]);
            return;
        L6:
            Long r7 = r5.game_uid;
            Intrinsics.checkNotNullExpressionValue(r7, "res.game_uid");
            if (r7.longValue() <= 0) goto L15;
            com.yy.mediaservice.room.a r9 = this.g.getChannel().D3().N8();
            if (r9 == null) goto L11;
            Long r0 = r5.game_uid;
            Intrinsics.checkNotNullExpressionValue(r0, "res.game_uid");
            r9.E(r0.longValue(), false);
        L11:
            com.yy.mediaservice.room.a r10 = this.g.getChannel().D3().N8();
            if (r10 == null) goto L16;
            Long r11 = r5.game_uid;
            Intrinsics.checkNotNullExpressionValue(r11, "res.game_uid");
            r10.N(r11.longValue());
            return;
        L16:
            return;
        }
    }

    public static final class h extends com.yy.hiyo.proto.callback.k<GetRoomGameStatusRes> {
        final /* synthetic */ CloudGamePresenter g;

        h(CloudGamePresenter r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetRoomGameStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            CloudGamePresenter.xf(this.g, false, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetRoomGameStatusRes) r1, r2, r4);
        }

        public void x(@NotNull GetRoomGameStatusRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            if (this.g.isDestroyed() == false) goto L6;
            com.yy.base.logger.m.d("CloudGamePresenter", "initRtcStream onResponse destroyed", new Object[0]);
            return;
        L6:
            com.yy.base.logger.m.l("CloudGamePresenter", "onResponse mGameUid: " + CloudGamePresenter.nf(this.g), new Object[0]);
            if (CloudGamePresenter.nf(this.g) <= 0) goto L9;
            return;
        L9:
            Long r7 = r5.game_uid;
            Intrinsics.checkNotNullExpressionValue(r7, "res.game_uid");
            if (r7.longValue() <= 0) goto L18;
            CloudGamePresenter r9 = this.g;
            Long r10 = r5.game_uid;
            Intrinsics.checkNotNullExpressionValue(r10, "res.game_uid");
            CloudGamePresenter.Bf(r9, r10.longValue());
            com.yy.mediaservice.f r11 = this.g.getChannel().D3().v();
            if (r11 == null) goto L19;
            CloudGamePresenter r12 = this.g;
            r11.b(CloudGamePresenter.sf(r12));
            com.yy.mediaservice.g r13 = r12.getChannel().D3().h();
            if (r13 == null) goto L16;
            r13.a(CloudGamePresenter.qf(r12));
        L16:
            CloudGamePresenter.Ef(r12, r11.a());
            return;
        L19:
            return;
        }
    }

    public static final class i extends com.yy.hiyo.proto.callback.k<LaunchGameRes> {
        final /* synthetic */ CloudGamePresenter g;

        i(CloudGamePresenter r1) {
            this.g = r1;
        }

        public static /* synthetic */ void x(CloudGamePresenter r0) {
            z(r0);
        }

        private static final void z(CloudGamePresenter r6) {
            Intrinsics.checkNotNullParameter(r6, "this$0");
            if (r6.isDestroyed() == false) goto L7;
            com.yy.base.logger.m.d("CloudGamePresenter", "onResponse but is destroyed", new Object[0]);
            return;
        L7:
            if (CloudGamePresenter.tf(r6) != null) goto L10;
            com.yy.base.logger.m.d("CloudGamePresenter", "onResponse but mTcrSession is null", new Object[0]);
            CloudGamePresenter.Pf(r6, true, null, 2, null);
            return;
        L10:
            TcrSession r0 = CloudGamePresenter.tf(r6);
            Intrinsics.e(r0);
            if (CloudGamePresenter.wf(r6, r0) == true) goto L13;
            CloudGamePresenter.Pf(r6, true, null, 2, null);
        L13:
            CloudGamePresenter.yf(r6);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            y((LaunchGameRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            CloudGamePresenter.xf(this.g, true, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            y((LaunchGameRes) r1, r2, r4);
        }

        public void y(@NotNull LaunchGameRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            if (this.g.isDestroyed() == false) goto L6;
            com.yy.base.logger.m.d("CloudGamePresenter", "onResponse but is destroyed", new Object[0]);
            return;
        L6:
            TcrSession r5 = CloudGamePresenter.tf(this.g);
            if (r5 == null) goto L9;
            Boolean r7 = Boolean.valueOf(r5.start(r3.session_id));
        L10:
            com.yy.base.logger.m.l("CloudGamePresenter", "onResponse tcr session result: " + r7, new Object[0]);
            if (Intrinsics.c(r7, Boolean.TRUE) == true) goto L14;
            CloudGamePresenter.Pf(this.g, true, null, 2, null);
            return;
        L14:
            final CloudGamePresenter r8 = this.g;
            com.yy.base.thread.c.b(1, new s(r8));
            return;
        L9:
            r7 = null;
            goto L10
        }
    }

    public static final class j extends com.yy.hiyo.proto.callback.k<GetRoomGameStatusRes> {
        final /* synthetic */ CloudGamePresenter g;

        j(CloudGamePresenter r1) {
            this.g = r1;
        }

        public static /* synthetic */ void x(GetRoomGameStatusRes r0, CloudGamePresenter r1) {
            z(r0, r1);
        }

        private static final void z(GetRoomGameStatusRes r5, CloudGamePresenter r6) {
            Intrinsics.checkNotNullParameter(r5, "$res");
            Intrinsics.checkNotNullParameter(r6, "this$0");
            Long r0 = r5.anchor_uid;
            Intrinsics.checkNotNullExpressionValue(r0, "res.anchor_uid");
            if (r0.longValue() > 0) goto L8;
            boolean r7 = r6.getChannel().t3().O(com.yy.appbase.account.b.n());
            com.yy.base.logger.m.l("CloudGamePresenter", "setContainer onResponse isOwnerOrMaster: " + r7, new Object[0]);
            if (r7 == false) goto L7;
        L6:
            CloudGamePresenter.uf(r6);
            return;
        L7:
            CloudGamePresenter.Pf(r6, false, null, 2, null);
            return;
        L8:
            Long r8 = r5.anchor_uid;
            long r1 = com.yy.appbase.account.b.n();
            if (r8 != null) goto L12;
        L14:
            CloudGamePresenter.vf(r6);
            return;
        L12:
            if (r8.longValue() != r1) goto L14;
            goto L14
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            y((GetRoomGameStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            if (this.g.isDestroyed() == false) goto L6;
            com.yy.base.logger.m.d("CloudGamePresenter", "setContainer onError destroyed", new Object[0]);
            return;
        L6:
            boolean r6 = this.g.getChannel().t3().S1();
            com.yy.base.logger.m.l("CloudGamePresenter", "setContainer onError isOwner: " + r6, new Object[0]);
            CloudGamePresenter.Pf(this.g, r6, null, 2, null);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            y((GetRoomGameStatusRes) r1, r2, r4);
        }

        public void y(@NotNull final GetRoomGameStatusRes r1, long r2, @Nullable String r4) {
            Intrinsics.checkNotNullParameter(r1, "res");
            if (this.g.isDestroyed() == false) goto L6;
            com.yy.base.logger.m.d("CloudGamePresenter", "setContainer onResponse destroyed", new Object[0]);
            return;
        L6:
            final CloudGamePresenter r3 = this.g;
            com.yy.base.thread.c.b(1, new t(r1, r3));
        }
    }

    static {
        u = new a(null);
    }

    public CloudGamePresenter() {
        this.h = kotlin.k.b(new CloudGamePresenter$mContainerView$2(this));
        this.i = kotlin.k.b(new CloudGamePresenter$mStatusView$2(this));
        this.j = kotlin.k.b(new CloudGamePresenter$mService$2(this));
        this.p = 2;
        this.q = 25;
        this.r = new d(this);
        this.s = new f(this);
        this.t = new e(this);
    }

    public static final /* synthetic */ void Af(CloudGamePresenter r0, String r1) {
        r0.Tf(r1);
    }

    public static final /* synthetic */ void Bf(CloudGamePresenter r0, long r1) {
        r0.o = r1;
    }

    public static final /* synthetic */ void Cf(CloudGamePresenter r0, TcrSession r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ boolean Df(CloudGamePresenter r0, long r1) {
        return r0.Uf(r1);
    }

    public static final /* synthetic */ void Ef(CloudGamePresenter r0, List r1) {
        r0.Vf(r1);
    }

    private final YYFrameLayout If() {
        return (YYFrameLayout) this.h.getValue();
    }

    private final com.yy.hiyo.channel.plugins.cloudgame.service.b Jf() {
        return (com.yy.hiyo.channel.plugins.cloudgame.service.b) this.j.getValue();
    }

    private final y Kf() {
        return (y) this.i.getValue();
    }

    private final void Lf() {
        this.n = false;
        this.p = 2;
        TcrSdk.getInstance().init(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), null, new c(this));
    }

    private final void Mf() {
        com.yy.base.logger.m.l("CloudGamePresenter", "initRtcStream", new Object[0]);
        this.n = true;
        this.p = 25;
        r.o().B(this.r);
        Sf();
    }

    private final boolean Nf(TcrSession r4) {
        TcrRenderView r0 = TcrSdk.getInstance().createTcrRenderView(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), r4, TcrRenderView.TcrRenderViewType.SURFACE);
        this.m = r0;
        if (r0 != null) goto L6;
        com.yy.base.logger.m.d("CloudGamePresenter", "initTcrRenderView mTcrRenderView is null", new Object[0]);
        return false;
    L6:
        if (r0 == null) goto L8;
        r0.setVideoScaleType(TcrRenderView.ScaleType.SCALE_ASPECT_CROP);
    L8:
        r4.setRenderView(this.m);
        If().addView(this.m);
        TcrRenderView r1 = this.m;
        Intrinsics.e(r1);
        TcrSession r2 = this.l;
        Intrinsics.e(r2);
        r1.setOnTouchListener(new b(r2));
        r4.setRemoteAudioPlayProfile(0.15f);
        return true;
    }

    private final void Of(boolean r4, String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        r5 = x0.k(R.string.tips_start_cloud_game_failed);
    L11:
        ToastUtils.r(r5);
        if (r4 == false) goto L16;
        com.yy.hiyo.channel.base.service.plugin.a r6 = getChannel().R2();
        if (r6 == null) goto L17;
        r6.Dc(null);
    L17:
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("60133305").p("function_id", "Cloud_game_nostart_show").p("uid", String.valueOf(com.yy.appbase.account.b.n()));
        int r8 = getChannel().R2().yf().mode;
        if (r8 != 1) goto L20;
    L25:
        String r9 = "3";
    L26:
        com.yy.yylite.commonbase.hiido.a r10 = r7.p("scence", r9).p("roomid", getChannel().e());
        String r11 = getChannel().R2().yf().getPluginId();
        if (r11 != null) goto L29;
        r11 = "";
    L29:
        com.yy.yylite.commonbase.hiido.i.O(r10.p("game_type", r11));
        return;
    L20:
        if (r8 != 14) goto L22;
        r9 = "1";
        goto L26
    L22:
        if (r8 == 15) goto L25;
        r9 = "2";
        goto L26
    L16:
        com.yy.base.thread.c.b(1, new n(this));
        goto L17
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r1 = false;
        goto L9
    }

    static /* synthetic */ void Pf(CloudGamePresenter r0, boolean r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.Of(r1, r2);
    }

    private static final void Qf(CloudGamePresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.isDestroyed() == false) goto L6;
        return;
    L6:
        if (r2.Kf().getParent() != null) goto L8;
        r2.If().addView(r2.Kf());
    L8:
        r2.Kf().U();
    }

    private final void Rf() {
        Jf().Th(new g(this));
    }

    private final void Sf() {
        Jf().Th(new h(this));
    }

    private final void Tf(String r4) {
        com.yy.hiyo.channel.plugins.cloudgame.service.b r0 = Jf();
        String r1 = getChannel().R2().yf().getPluginId();
        Intrinsics.checkNotNullExpressionValue(r1, "channel.pluginService.curPluginData.pluginId");
        r0.Zh(r1, r4, new i(this));
    }

    private final boolean Uf(long r4) {
        if (com.yy.appbase.account.b.n() != r4) goto L5;
        return true;
    L5:
        return false;
    }

    private final void Vf(List<? extends com.yy.hiyo.voice.base.mediav1.bean.c> r14) {
        if (isDestroyed() == false) goto L7;
        com.yy.base.logger.m.d("CloudGamePresenter", "startWatch destroyed", new Object[0]);
        return;
    L7:
        if (this.o > 0) goto L11;
        com.yy.base.logger.m.d("CloudGamePresenter", "startWatch game uid is invalid: " + this.o, new Object[0]);
        return;
    L11:
        if (this.k == null) goto L14;
        com.yy.base.logger.m.w("CloudGamePresenter", "startWatch mCurrentStream is already init", new Object[0]);
        return;
    L14:
        com.yy.base.logger.m.l("CloudGamePresenter", "startWatch gameUid: " + this.o + ", " + kotlin.collections.r.r0(r14, ", ", null, null, 0, null, null, 62, null), new Object[0]);
        Iterator<T> r15 = r14.iterator();
    L16:
        if (r15.hasNext() == false) goto L25;
        Object r0 = r15.next();
        com.yy.hiyo.voice.base.mediav1.bean.c r1 = (com.yy.hiyo.voice.base.mediav1.bean.c) r0;
        if (Intrinsics.c(r1.e(), String.valueOf(this.o)) == true) goto L20;
    L22:
        boolean r2 = false;
    L23:
        if (r2 == false) goto L16;
    L26:
        final com.yy.hiyo.voice.base.mediav1.bean.c r3 = (com.yy.hiyo.voice.base.mediav1.bean.c) r0;
        if (r3 == null) goto L35;
        com.yy.base.taskexecutor.u.W(new m(this, r3));
        return;
    L35:
        return;
    L20:
        if (r1.d() != StreamType.STREAM_TYPE_RTC) goto L22;
        r2 = true;
        goto L23
    L25:
        r0 = null;
        goto L26
    }

    private static final void Wf(CloudGamePresenter r7, com.yy.hiyo.voice.base.mediav1.bean.c r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$streamInfo");
        if (r7.isDestroyed() == false) goto L6;
        com.yy.base.logger.m.d("CloudGamePresenter", "startWatch has destroyed", new Object[0]);
        return;
    L6:
        r7.k = r8;
        com.yy.mediaservice.g r1 = r7.getChannel().D3().h();
        if (r1 == null) goto L9;
        com.yy.mediaservice.w.a.a(r1, r7.If(), r8, null, 4, null);
    L9:
        com.yy.mediaservice.room.a r9 = r7.getChannel().D3().N8();
        if (r9 == null) goto L13;
        r9.f0(Long.parseLong(r8.e()), 15);
        return;
    }

    public static /* synthetic */ void jf(CloudGamePresenter r0, com.yy.hiyo.voice.base.mediav1.bean.c r1) {
        Wf(r0, r1);
    }

    public static /* synthetic */ void kf(CloudGamePresenter r0) {
        Qf(r0);
    }

    public static final /* synthetic */ YYFrameLayout lf(CloudGamePresenter r0) {
        return r0.If();
    }

    public static final /* synthetic */ com.yy.hiyo.voice.base.mediav1.bean.c mf(CloudGamePresenter r0) {
        return r0.k;
    }

    public static final /* synthetic */ long nf(CloudGamePresenter r2) {
        return r2.o;
    }

    public static final /* synthetic */ boolean pf(CloudGamePresenter r0) {
        return r0.n;
    }

    public static final /* synthetic */ e qf(CloudGamePresenter r0) {
        return r0.t;
    }

    public static final /* synthetic */ y rf(CloudGamePresenter r0) {
        return r0.Kf();
    }

    public static final /* synthetic */ f sf(CloudGamePresenter r0) {
        return r0.s;
    }

    public static final /* synthetic */ TcrSession tf(CloudGamePresenter r0) {
        return r0.l;
    }

    public static final /* synthetic */ void uf(CloudGamePresenter r0) {
        r0.Lf();
    }

    public static final /* synthetic */ void vf(CloudGamePresenter r0) {
        r0.Mf();
    }

    public static final /* synthetic */ boolean wf(CloudGamePresenter r0, TcrSession r1) {
        return r0.Nf(r1);
    }

    public static final /* synthetic */ void xf(CloudGamePresenter r0, boolean r1, String r2) {
        r0.Of(r1, r2);
    }

    public static final /* synthetic */ void yf(CloudGamePresenter r0) {
        r0.Rf();
    }

    public static final /* synthetic */ void zf(CloudGamePresenter r0) {
        r0.Sf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        com.yy.base.logger.m.l("CloudGamePresenter", "onPageAttach isReAttach: " + r3, new Object[0]);
    }

    public final void Ff(int r10, int r11) {
        com.yy.base.logger.m.l("CloudGamePresenter", "changeVolume type: " + r10 + ", volume: " + r11, new Object[0]);
        if (r10 == 0) goto L5;
        com.yy.mediaservice.room.a r12 = getChannel().D3().N8();
        if (r12 != null) goto L22;
        com.yy.base.logger.m.d("CloudGamePresenter", "changeVolume audio player is null", new Object[0]);
        return;
    L22:
        this.q = r11;
        Iterator<T> r0 = getChannel().T2().E().iterator();
    L24:
        if (r0.hasNext() == false) goto L40;
        m1 r1 = (m1) r0.next();
        long r2 = r1.b;
        if (r2 <= 0) goto L24;
        if (r2 == com.yy.appbase.account.b.n()) goto L24;
        r12.f0(r1.b, r11 * 4);
        goto L24
    L40:
        return;
    L5:
        if (this.n == true) goto L7;
        this.p = r11;
        TcrSession r13 = this.l;
        if (r13 == null) goto L38;
        r13.setRemoteAudioPlayProfile(r11 / 10);
        return;
    L38:
        return;
    L7:
        if (this.o > 0) goto L10;
        com.yy.base.logger.m.d("CloudGamePresenter", "changeVolume mGameUid is invalid", new Object[0]);
        return;
    L10:
        com.yy.mediaservice.room.a r14 = getChannel().D3().N8();
        if (r14 != null) goto L14;
        com.yy.base.logger.m.d("CloudGamePresenter", "changeVolume audio player is null", new Object[0]);
        return;
    L14:
        this.p = r11;
        r14.f0(this.o, r11 * 4);
    }

    public final int Gf() {
        return this.p;
    }

    public final int Hf() {
        return this.q;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        com.yy.base.logger.m.l("CloudGamePresenter", "onDestroy ", new Object[0]);
        super.onDestroy();
        com.yy.base.event.fw.b.c(this);
        DownloadPauseManager.a.g(PauseStrategy.CLOUD_GAME);
        if (this.o <= 0) goto L8;
        com.yy.mediaservice.room.a r1 = getChannel().D3().N8();
        if (r1 == null) goto L7;
        r1.E(this.o, false);
    L7:
        this.o = 0;
    L8:
        r.o().S(this.r);
        TcrSession r0 = this.l;
        if (r0 == null) goto L11;
        r0.release();
    L11:
        this.l = null;
        TcrRenderView r2 = this.m;
        if (r2 == null) goto L14;
        r2.release();
    L14:
        this.m = null;
        if (this.n == false) goto L22;
        com.yy.mediaservice.f r3 = getChannel().D3().v();
        if (r3 == null) goto L19;
        r3.i(this.s);
    L19:
        com.yy.mediaservice.g r4 = getChannel().D3().h();
        if (r4 == null) goto L22;
        r4.b(this.t);
        r4.stop();
    L22:
        this.k = null;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "container");
        com.yy.base.logger.m.l("CloudGamePresenter", "setContainer", new Object[0]);
        if ((r5 instanceof YYPlaceHolderView) == true) goto L6;
        com.yy.base.logger.m.d("CloudGamePresenter", "setContainer container type error", new Object[0]);
        return;
    L6:
        com.yy.base.event.fw.b.b(this);
        ((YYPlaceHolderView) r5).c(If());
        if (Kf().getParent() != null) goto L9;
        If().addView(Kf());
    L9:
        Kf().V();
        DownloadPauseManager.a.b(PauseStrategy.CLOUD_GAME);
        String r6 = (String) getChannel().R2().yf().getExt("plugin_launcher", "");
        com.yy.base.logger.m.l("CloudGamePresenter", "setContainer pluginLauncher: " + r6, new Object[0]);
        Intrinsics.checkNotNullExpressionValue(r6, "pluginLauncher");
        if (kotlin.text.h.C(r6) == false) goto L13;
        Jf().Th(new j(this));
        return;
    L13:
        if (Intrinsics.c(r6, String.valueOf(com.yy.appbase.account.b.n())) == false) goto L15;
        Lf();
        return;
    L15:
        Mf();
    }
}
