package com.yy.hiyo.channel.plugins.radio.video;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.v;
import com.yy.hago.media.MEBizCode;
import com.yy.hago.media.MEVideoPK;
import com.yy.hago.media.MediaEntity;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.common.MediaExtraInfoSendPresenter;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.plugins.radio.RadioNewPresenter;
import com.yy.hiyo.channel.plugins.radio.RadioPage;
import com.yy.hiyo.channel.plugins.radio.RadioPresenter;
import com.yy.hiyo.channel.plugins.radio.video.live.LinkStreamAudiencePresenter;
import com.yy.hiyo.channel.plugins.radio.video.live.StreamAudiencePresenter;
import com.yy.hiyo.channel.plugins.radio.video.pk.PkBehavior;
import com.yy.hiyo.pk.base.video.create.VideoPkCreateParam;
import com.yy.hiyo.voice.base.mediav1.bean.StreamType;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftHandlerParam;
import com.yy.mediaservice.PlaybackStatus;
import com.yy.mediaservice.PlayerErrorReason;
import com.yy.mediaservice.w0;
import com.yy.mediaservice.x;
import com.yy.weight.YYPlaceHolderView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class VideoPkPresenter extends VideoLinkMicPresenter {
    private boolean n;
    private boolean o;

    @Nullable
    private com.yy.hiyo.channel.plugins.radio.video.a p;

    @NotNull
    private final a q;

    @SourceDebugExtension
    public static final class a extends w0 {
        final /* synthetic */ VideoPkPresenter a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.video.VideoPkPresenter$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1650a implements Runnable {
            final /* synthetic */ VideoPkPresenter a;
            final /* synthetic */ com.yy.hiyo.pk.base.video.create.bean.a b;

            public RunnableC1650a(VideoPkPresenter r1, com.yy.hiyo.pk.base.video.create.bean.a r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (VideoPkPresenter.Sf(this.a) == null) goto L10;
                long r0 = this.b.g();
                com.yy.hiyo.channel.plugins.radio.video.a r2 = VideoPkPresenter.Sf(this.a);
                Intrinsics.e(r2);
                if (r0 != r2.a()) goto L11;
                com.hgrouter.service.b r1 = ServiceManagerProxy.getService(x.class);
                Intrinsics.checkNotNullExpressionValue(r1, "getService(\n            …                        )");
                com.yy.mediaservice.room.a r3 = x.a.a((x) r1, this.a.e(), false, 2, null);
                if (r3 == null) goto L12;
                com.yy.hiyo.channel.plugins.radio.video.a r4 = VideoPkPresenter.Sf(this.a);
                Intrinsics.e(r4);
                long r5 = r4.a();
                com.yy.hiyo.channel.plugins.radio.video.a r6 = VideoPkPresenter.Sf(this.a);
                Intrinsics.e(r6);
                r3.E(r5, r6.b());
                return;
            L12:
                return;
            L11:
                return;
            }
        }

        a(VideoPkPresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(VideoPkPresenter r0) {
            b(r0);
        }

        private static final void b(VideoPkPresenter r7) {
            Intrinsics.checkNotNullParameter(r7, "this$0");
            RadioPage.b1(r7.Bf(), false, null, null, 6, null);
        }

        @Override // com.yy.mediaservice.w0, com.yy.mediaservice.b0
        public void Ie(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2, @NotNull PlaybackStatus r3) {
            Intrinsics.checkNotNullParameter(r2, "stream");
            Intrinsics.checkNotNullParameter(r3, "status");
        }

        @Override // com.yy.mediaservice.w0, com.yy.mediaservice.b0
        public void J3(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r4, int r5, int r6) {
            Intrinsics.checkNotNullParameter(r4, "stream");
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            com.yy.hiyo.pk.base.video.create.bean.a r7 = this.a.cg();
            if (r7 == null) goto L9;
            final VideoPkPresenter r0 = this.a;
            com.yy.base.logger.m.l("VideoPkPresenter", "anchorLinkMic onVideoStart width: %d, height: %d", new Object[]{Integer.valueOf(r5), Integer.valueOf(r6)});
            u.W(new q(r0));
            VideoPkPresenter.Uf(r0, true);
            u.X(new RunnableC1650a(r0, r7), 0);
            return;
        }

        @Override // com.yy.mediaservice.w0, com.yy.mediaservice.b0
        public void W2(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r1, int r2, int r3) {
            Intrinsics.checkNotNullParameter(r1, "stream");
        }

        @Override // com.yy.mediaservice.w0, com.yy.mediaservice.b0
        public void Xd(@Nullable String r1, @NotNull MediaEntity r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        }

        @Override // com.yy.mediaservice.w0, com.yy.mediaservice.b0
        public void l9(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2, @NotNull PlayerErrorReason r3) {
            Intrinsics.checkNotNullParameter(r2, "stream");
            Intrinsics.checkNotNullParameter(r3, "reason");
            this.a.xf();
        }
    }

    public VideoPkPresenter() {
        this.q = new a(this);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.radio.video.a Sf(VideoPkPresenter r0) {
        return r0.p;
    }

    public static final /* synthetic */ void Tf(VideoPkPresenter r0, boolean r1) {
        r0.jg(r1);
    }

    public static final /* synthetic */ void Uf(VideoPkPresenter r0, boolean r1) {
        r0.o = r1;
    }

    private final void Wf(com.yy.hiyo.pk.base.video.create.bean.a r2, boolean r3, Function2<? super Integer, ? super Boolean, Unit> r4) {
        com.yy.hiyo.pk.base.video.create.c r0 = bg();
        if (r0 == null) goto L6;
        r0.closePk(r2, r3, r4);
        return;
    }

    private final void Xf() {
        if (isDestroyed() == false) goto L7;
        com.yy.base.logger.m.d("VideoPkPresenter", "createPkHandler 内存泄露了？ %d", new Object[]{Integer.valueOf(hashCode())});
        return;
    L7:
        if (yf() == null) goto L10;
        ag();
    L10:
        if (yf() == null) goto L12;
        return;
    L12:
        if (((com.yy.hiyo.pk.base.video.a) ServiceManagerProxy.getService(com.yy.hiyo.pk.base.video.a.class)).Ow() == false) goto L19;
        PkBehavior r5 = new PkBehavior(this);
        com.yy.hiyo.channel.plugins.radio.video.pk.b r6 = new com.yy.hiyo.channel.plugins.radio.video.pk.b(this);
        com.yy.hiyo.channel.plugins.radio.video.pk.a r7 = new com.yy.hiyo.channel.plugins.radio.video.pk.a(this);
        Pf(new com.yy.appbase.safelivedata.a());
        String r3 = e();
        com.yy.appbase.safelivedata.a<com.yy.hiyo.pk.base.video.create.bean.b> r4 = Df();
        Intrinsics.e(r4);
        Nf(((com.yy.hiyo.pk.base.video.a) ServiceManagerProxy.getService(com.yy.hiyo.pk.base.video.a.class)).KF(new VideoPkCreateParam(r3, r4, r5, r6, r7)));
        com.yy.hiyo.pk.base.video.create.c r0 = bg();
        if (r0 == null) goto L16;
        r0.onCreate();
    L16:
        tf();
        return;
    }

    private final com.yy.hiyo.pk.base.video.create.c bg() {
        com.yy.appbase.media.b r0 = yf();
        if ((r0 instanceof com.yy.hiyo.pk.base.video.create.c) == true) goto L7;
        return null;
    L7:
        return (com.yy.hiyo.pk.base.video.create.c) r0;
    }

    private final boolean fg(int r2) {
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

    private final void jg(boolean r10) {
        if (r10 == true) goto L5;
        ((MediaExtraInfoSendPresenter) getPresenter(MediaExtraInfoSendPresenter.class)).nf(MEBizCode.kVideoPK.getValue());
        return;
    L5:
        MediaEntity.Builder r1 = new MediaEntity.Builder();
        r1.bizCode = MEBizCode.kVideoPK.getValue();
        MEVideoPK r11 = new MEVideoPK.Builder().isLinkMic(Boolean.valueOf(r10)).build();
        byte[] r4 = MEVideoPK.ADAPTER.encode(r11);
        r1.info = ByteString.Companion.of$default(ByteString.Companion, r4, 0, 0, 3, null);
        MediaExtraInfoSendPresenter r12 = (MediaExtraInfoSendPresenter) getPresenter(MediaExtraInfoSendPresenter.class);
        MediaEntity r0 = r1.build();
        Intrinsics.checkNotNullExpressionValue(r0, "entity.build()");
        r12.mf(r0);
    }

    public static /* synthetic */ void og(VideoPkPresenter r0, com.yy.hiyo.pk.base.video.create.bean.a r1, boolean r2, boolean r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = false;
    L5:
        r0.mg(r1, r2, r3);
    }

    public static /* synthetic */ void pg(VideoPkPresenter r0, boolean r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.ng(r1, r2);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.VideoLinkMicPresenter, com.yy.hiyo.channel.plugins.radio.b
    public void Da(boolean r6, int r7, boolean r8) {
        super.Da(r6, r7, r8);
        c0 r9 = ServiceManagerProxy.d();
        GiftHandlerParam r1 = null;
        if (r9 == null) goto L7;
        com.yy.hiyo.wallet.base.k r10 = (com.yy.hiyo.wallet.base.k) r9.U(com.yy.hiyo.wallet.base.k.class);
        if (r10 == null) goto L7;
        com.yy.hiyo.wallet.base.revenue.prop.e r11 = r10.qm(e());
    L8:
        this.n = fg(r7);
        com.yy.base.logger.m.l("VideoPkPresenter", "onChangeRadioMode isVideo " + r8 + ",isPk " + this.n, new Object[0]);
        if (B() == 14) goto L11;
    L13:
        boolean r12 = false;
    L14:
        if (r12 == false) goto L16;
        String r0 = ((IRadioModulePresenter) getPresenter(IRadioModulePresenter.class)).Cf();
    L17:
        com.yy.base.logger.m.l("VideoPkPresenter", "onChangeRadioMode isInRadioCloudGame: " + r12 + ", radioCloudGameId: " + r0, new Object[0]);
        if (r11 == null) goto L20;
        r1 = r11.e();
    L20:
        if (r1 == null) goto L24;
        r1.setChannelId(com.yy.hiyo.channel.gift.c.a.c(getChannel(), this.n, r12, r0));
        return;
    L24:
        return;
    L16:
        r0 = null;
        goto L17
    L11:
        if (((IRadioModulePresenter) getPresenter(IRadioModulePresenter.class)).uf() == false) goto L13;
        r12 = true;
    L7:
        r11 = null;
        goto L8
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.VideoLinkMicPresenter
    protected boolean Ef(int r2) {
        if (r2 != 4) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.VideoLinkMicPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public /* bridge */ /* synthetic */ void Fc(com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        If((com.yy.hiyo.channel.plugins.voiceroom.b) r1, r2);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.VideoLinkMicPresenter
    public void Hf(@NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r4) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.Hf(r4);
        com.yy.base.logger.m.l("RadioPlugin_" + getChannel().e(), "，VideoPkPresenter create!", new Object[0]);
        ((LinkStreamAudiencePresenter) getPresenter(LinkStreamAudiencePresenter.class)).kf(this.q);
        com.yy.hiyo.mvp.base.e r5 = getPresenter(RadioPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r5, "getPresenter(RadioPresenter::class.java)");
        com.yy.hiyo.channel.plugins.radio.c.a.a((com.yy.hiyo.channel.plugins.radio.c) r5, this, false, 2, null);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.VideoLinkMicPresenter
    public void If(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.If(r2, r3);
        if (r3 == false) goto L5;
        return;
    L5:
        if (getChannel().R2().yf().isVideoMode() == false) goto L9;
        Xf();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.VideoLinkMicPresenter
    protected void Rf(@NotNull com.yy.appbase.media.c r2, @NotNull View r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "info");
        Intrinsics.checkNotNullParameter(r3, "container");
        this.o = false;
        if (cg() == null) goto L6;
        ((RadioPresenter) getPresenter(RadioPresenter.class)).Vf(r4);
        ((LinkStreamAudiencePresenter) getPresenter(LinkStreamAudiencePresenter.class)).sf((ViewGroup) r3);
        return;
    }

    public final void Vf() {
        com.yy.hiyo.pk.base.video.create.bean.a r0 = cg();
        if (r0 == null) goto L6;
        mg(r0, false, true);
        return;
    }

    public final void Yf() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (yf() != null) goto L9;
        Xf();
        return;
    }

    @NotNull
    public final ViewGroup Zf() {
        return Bf().v0();
    }

    public final void ag() {
        com.yy.hiyo.pk.base.video.create.c r0 = bg();
        if (r0 == null) goto L6;
        r0.onDestroy();
    L6:
        if (isDestroyed() == false) goto L8;
    L10:
        Nf(null);
        return;
    L8:
        if (yf() == null) goto L10;
        ((RadioThemePresenter) getPresenter(RadioThemePresenter.class)).Cf();
        goto L10
    }

    @Nullable
    public final com.yy.hiyo.pk.base.video.create.bean.a cg() {
        com.yy.appbase.media.c r0 = zf();
        if ((r0 instanceof com.yy.hiyo.pk.base.video.create.bean.a) == true) goto L7;
        return null;
    L7:
        return (com.yy.hiyo.pk.base.video.create.bean.a) r0;
    }

    @NotNull
    public final int[] dg(boolean r2) {
        com.yy.hiyo.pk.base.video.create.c r0 = bg();
        if (r0 == null) goto L7;
        int[] r3 = r0.getOwnerSeat(r2);
        if (r3 == null) goto L7;
        return r3;
    L7:
        return new int[0];
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final YYPlaceHolderView eg() {
        ViewGroup r0 = ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).pf();
        if (r0 == null) goto L5;
        View r2 = r0.findViewById(R.id.pkPointHolder);
    L7:
        if ((r2 instanceof YYPlaceHolderView) == true) goto L24;
        if (r2 != null) goto L10;
    L20:
        FragmentActivity r3 = ((ChannelPageContext) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "mvpContext.context");
        YYPlaceHolderView r4 = new YYPlaceHolderView(r3);
        r4.setId(R.id.pkPointHolder);
        if (r0 == null) goto L27;
        r0.addView(r4, -1, -1);
        return r4;
    L27:
        return r4;
    L10:
        if (r2.getParent() == null) goto L20;
        if ((r2.getParent() instanceof ViewGroup) == false) goto L20;
        ViewParent r5 = r2.getParent();     // Catch: Exception -> L15
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L15
        ((ViewGroup) r5).removeView(r2);     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L20;
        throw e;
    L24:
        return (YYPlaceHolderView) r2;
    L5:
        r2 = null;
        goto L7
    }

    @Nullable
    public final View getGiftIcon() {
        return ((BottomPresenter) getPresenter(BottomPresenter.class)).ng();
    }

    public final void gg(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        com.yy.base.logger.m.l("VideoPkPresenter", "onExitPk pkId: %s", new Object[]{r3});
        ag();
        if (getChannel().R2().yf().isVideoMode() == false) goto L6;
        Xf();
        return;
    }

    public final void hg() {
        if (isDestroyed() == false) goto L7;
        com.yy.base.logger.m.d("VideoPkPresenter", "openPk 内存泄露了？ %d", new Object[]{Integer.valueOf(hashCode())});
        return;
    L7:
        if (yf() != null) goto L9;
        Xf();
    L9:
        com.yy.hiyo.pk.base.video.create.c r0 = bg();
        if (r0 == null) goto L13;
        r0.openPk();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.VideoLinkMicPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public /* bridge */ /* synthetic */ void mo751if(com.yy.hiyo.channel.cbase.context.c r1) {
        Hf((ChannelPageContext) r1);
    }

    public final void ig(boolean r5) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("VideoPkPresenter", "resetLinkMicStatus, isRejoin：" + r5, new Object[0]);
        if (((UserLinkMicPresenter) getPresenter(UserLinkMicPresenter.class)).mf() == false) goto L9;
        com.yy.base.logger.m.l("VideoPkPresenter", "resetLinkMicStatus, UserLinkMicPresenter isLinkMic", new Object[0]);
        return;
    L9:
        Bf().G0(r5, true);
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IVideoLinkMicPresenter
    public int jf() {
        com.yy.hiyo.pk.base.video.create.c r0 = bg();
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getMinCharm();
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IVideoLinkMicPresenter
    public long kf() {
        com.yy.hiyo.pk.base.video.create.c r0 = bg();
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getPkFinishTimesTamp();
    }

    public final void kg(@NotNull String r5, long r6, boolean r8) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        com.yy.hiyo.pk.base.video.create.bean.a r0 = cg();
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L9:
        if (r1 == true) goto L12;
        this.p = null;
        return;
    L12:
        this.p = new com.yy.hiyo.channel.plugins.radio.video.a(r5, r6, r8);
        if (this.o == false) goto L18;
        com.hgrouter.service.b r7 = ServiceManagerProxy.getService(x.class);
        Intrinsics.checkNotNullExpressionValue(r7, "getService(\n            …:class.java\n            )");
        com.yy.mediaservice.room.a r9 = x.a.a((x) r7, e(), false, 2, null);
        if (r9 == null) goto L19;
        r9.E(r6, r8);
        return;
    L19:
        return;
    L18:
        return;
    L5:
        if (r0.g() != r6) goto L7;
        r1 = true;
        goto L9
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IVideoLinkMicPresenter
    @NotNull
    public String lf() {
        com.yy.hiyo.pk.base.video.create.c r0 = bg();
        if (r0 == null) goto L6;
        String r1 = r0.getPkId();
        if (r1 == null) goto L6;
        return r1;
    L6:
        return "";
    }

    public final void lg(@NotNull com.yy.hiyo.channel.cbase.module.videopk.a r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        if (isDestroyed() == false) goto L7;
        com.yy.base.logger.m.d("VideoPkPresenter", "openPk 内存泄露了？ %d", new Object[]{Integer.valueOf(hashCode())});
        return;
    L7:
        if (yf() != null) goto L9;
        Xf();
    L9:
        com.yy.hiyo.pk.base.video.create.c r0 = bg();
        if (r0 == null) goto L13;
        r0.startRandomMatch(r3.a());
        return;
    }

    public final void mg(@NotNull com.yy.hiyo.pk.base.video.create.bean.a r9, boolean r10, boolean r11) {
        Intrinsics.checkNotNullParameter(r9, "info");
        ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).qg(0);
        if (zf() != null) goto L6;
        com.yy.base.logger.m.d("VideoPkPresenter", "onStopLinkMic info is null", new Object[0]);
        return;
    L6:
        com.yy.base.logger.m.l("VideoPkPresenter", "onStopLinkMic closeByMe: %b, %s, isOw: %b", new Object[]{Boolean.valueOf(r10), zf(), Boolean.valueOf(d7())});
        com.yy.hiyo.pk.base.video.create.bean.a r1 = cg();
        if (r1 == null) goto L14;
        if (r10 == true) goto L14;
        if (r1.k() != com.yy.appbase.account.b.n()) goto L12;
    L13:
        ((LinkStreamAudiencePresenter) getPresenter(LinkStreamAudiencePresenter.class)).tf();
        v.r().a(com.yy.hiyo.channel.cbase.d.w);
        goto L14
    L12:
        if (((LinkStreamAudiencePresenter) getPresenter(LinkStreamAudiencePresenter.class)).pf() == true) goto L13;
    L14:
        if (r11 == true) goto L16;
        ((RadioPresenter) getPresenter(RadioPresenter.class)).Vf(1);
    L16:
        if (r10 == false) goto L18;
    L24:
        Of(null);
        ((BottomPresenter) getPresenter(BottomPresenter.class)).Gh();
        return;
    L18:
        if (com.yy.appbase.account.b.n() != r9.k()) goto L24;
        if (TextUtils.isEmpty(e()) == true) goto L24;
        if (Intrinsics.c(r9.j(), e()) == true) goto L24;
        ToastUtils.m(com.yy.base.g.b, R.string.tips_radio_video_pk_other_close_video, 0);
        jg(false);
        goto L24
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.VideoLinkMicPresenter, com.yy.hiyo.channel.base.service.plugin.a.b
    public void n9(@Nullable String r1, boolean r2) {
        if (r2 == false) goto L4;
        Xf();
        return;
    L4:
        ag();
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IVideoLinkMicPresenter
    public boolean nf() {
        return this.n;
    }

    public final void ng(boolean r3, final boolean r4) {
        if (zf() != null) goto L6;
        com.yy.base.logger.m.d("VideoPkPresenter", "stopLinMic info is null", new Object[0]);
        return;
    L6:
        com.yy.hiyo.pk.base.video.create.bean.a r0 = cg();
        if (r0 == null) goto L10;
        Wf(r0, r3, new VideoPkPresenter$stopLinkMic$2$1(this, r4));
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.VideoLinkMicPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ((LinkStreamAudiencePresenter) getPresenter(LinkStreamAudiencePresenter.class)).rf(this.q);
        ag();
        xf();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.VideoLinkMicPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        Hf((ChannelPageContext) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IVideoLinkMicPresenter
    public boolean pf() {
        com.yy.hiyo.pk.base.video.create.c r0 = bg();
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.isPking();
    }

    public final void setOnLayoutChangeListener(@Nullable View.OnLayoutChangeListener r2) {
        com.yy.hiyo.pk.base.video.create.c r0 = bg();
        if (r0 == null) goto L6;
        r0.setOnLayoutChangeListener(r2);
        return;
    }

    public final void startLinkMic(@NotNull com.yy.hiyo.pk.base.video.create.bean.a r10) {
        Intrinsics.checkNotNullParameter(r10, "info");
        com.yy.base.logger.m.l("VideoPkPresenter", "startLinkMic %s", new Object[]{r10});
        if (isDestroyed() == false) goto L6;
        com.yy.base.logger.m.d("VideoPkPresenter", "isDestroyed", new Object[0]);
        xf();
        return;
    L6:
        com.yy.hiyo.pk.base.video.create.bean.a r2 = cg();
        if (r2 != null) goto L9;
    L11:
        boolean r3 = false;
    L12:
        StreamType r5 = null;
        if (r3 == false) goto L22;
        com.yy.hiyo.pk.base.video.create.bean.a r4 = cg();
        if (r4 == null) goto L17;
        String r6 = r4.f();
    L19:
        if (Intrinsics.c(r6, r10.f()) == false) goto L22;
        com.yy.base.logger.m.l("VideoPkPresenter", "same linkMic ", new Object[0]);
        Of(r10);
        return;
    L17:
        r6 = null;
    L22:
        Of(r10);
        if (((RadioNewPresenter) getPresenter(RadioNewPresenter.class)).d7() == false) goto L25;
        uf(r10, 2);
        jg(true);
    L31:
        ((BottomPresenter) getPresenter(BottomPresenter.class)).Gh();
        ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).qg(r10.g());
        return;
    L25:
        this.o = false;
        ((RadioPresenter) getPresenter(RadioPresenter.class)).Vf(3);
        com.yy.hiyo.voice.base.mediav1.bean.c r1 = ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).Rf();
        if (r1 == null) goto L29;
        r5 = r1.d();
    L29:
        if (r5 != StreamType.STREAM_TYPE_RTC) goto L31;
        Rf(r10, Bf().s(), 4);
        vf(r10);
        goto L31
    L9:
        if (r2.g() != r10.g()) goto L11;
        r3 = true;
        goto L12
    }
}
