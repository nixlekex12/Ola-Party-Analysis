package com.yy.hiyo.channel.plugins.radio.video;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.v;
import com.yy.hago.media.MediaEntity;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.radio.IVideoLinkMicPresenter;
import com.yy.hiyo.channel.plugins.radio.RadioNewPresenter;
import com.yy.hiyo.channel.plugins.radio.RadioPage;
import com.yy.hiyo.channel.plugins.radio.video.live.StreamAudiencePresenter;
import com.yy.hiyo.voice.base.bean.LinkMicRoleEnum;
import com.yy.mediaservice.PlaybackStatus;
import com.yy.mediaservice.PlayerErrorReason;
import com.yy.mediaservice.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class VideoLinkMicPresenter extends IVideoLinkMicPresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> implements com.yy.hiyo.channel.base.service.plugin.a.b, b0, com.yy.hiyo.channel.plugins.radio.b {

    @Nullable
    private com.yy.appbase.media.b h;

    @Nullable
    private com.yy.appbase.media.c i;

    @Nullable
    private com.yy.appbase.safelivedata.a<com.yy.hiyo.pk.base.video.create.bean.b> j;
    private boolean k;
    private boolean l;

    @Nullable
    private Runnable m;

    public VideoLinkMicPresenter() {
    }

    private final YYLinearLayout Cf() {
        return Bf().e1();
    }

    private static final void Jf(VideoLinkMicPresenter r8, com.yy.hiyo.voice.base.mediav1.bean.c r9, int r10, int r11) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$stream");
        com.yy.appbase.media.c r2 = r8.i;
        if (r2 == null) goto L6;
        r8.Mf(r2, Long.parseLong(r9.e()), r10, r11, false);
        return;
    }

    private static final void Kf(VideoLinkMicPresenter r2, com.yy.appbase.media.c r3, com.yy.hiyo.voice.base.mediav1.bean.c r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$it");
        Intrinsics.checkNotNullParameter(r4, "$stream");
        r2.Qf(r3, Long.parseLong(r4.e()));
    }

    private final void Lf(com.yy.appbase.media.c r8, long r9, int r11, int r12, int r13) {
        com.yy.appbase.media.b r0 = this.h;
        if (r0 == null) goto L6;
        r0.onVideoSizeChange(r8, r9, r11, r12, r13);
        return;
    }

    private final void Mf(com.yy.appbase.media.c r8, long r9, int r11, int r12, boolean r13) {
        com.yy.appbase.media.b r0 = this.h;
        if (r0 == null) goto L6;
        r0.onVideoStart(r8, r9, r11, r12, r13);
        return;
    }

    private final void Qf(com.yy.appbase.media.c r2, long r3) {
        com.yy.appbase.media.b r0 = this.h;
        if (r0 == null) goto L6;
        r0.onVideoStreamOpen(r2, r3);
        return;
    }

    public static /* synthetic */ void qf(VideoLinkMicPresenter r0, com.yy.hiyo.voice.base.mediav1.bean.c r1, int r2, int r3) {
        Jf(r0, r1, r2, r3);
    }

    public static /* synthetic */ void rf(VideoLinkMicPresenter r0, com.yy.appbase.media.c r1, com.yy.hiyo.voice.base.mediav1.bean.c r2) {
        Kf(r0, r1, r2);
    }

    public static /* synthetic */ void sf(VideoLinkMicPresenter r0) {
        wf(r0);
    }

    private static final void wf(VideoLinkMicPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Gf();
        r1.l = true;
        v.r().a(com.yy.hiyo.channel.cbase.d.v);
    }

    @NotNull
    public final LinkMicRoleEnum Af(@NotNull com.yy.appbase.media.c r6) {
        Intrinsics.checkNotNullParameter(r6, "info");
        if ((r6 instanceof com.yy.hiyo.linkmic.base.bean.b) == false) goto L19;
        long r0 = com.yy.appbase.account.b.n();
        com.yy.hiyo.linkmic.base.bean.b r7 = (com.yy.hiyo.linkmic.base.bean.b) r6;
        Long r2 = r7.e();
        if (r2 != null) goto L8;
    L10:
        long r1 = com.yy.appbase.account.b.n();
        Long r8 = r7.h();
        if (r8 == null) goto L17;
        if (r1 != r8.longValue()) goto L17;
        return LinkMicRoleEnum.LinkMicAudience;
    L17:
        return LinkMicRoleEnum.Audience;
    L8:
        if (r0 != r2.longValue()) goto L10;
        return LinkMicRoleEnum.Anchor;
    L19:
        if ((r6 instanceof com.yy.hiyo.pk.base.video.create.bean.a) == false) goto L23;
        return LinkMicRoleEnum.Anchor;
    L23:
        return LinkMicRoleEnum.Anchor;
    }

    @NotNull
    protected final RadioPage Bf() {
        com.yy.hiyo.channel.cbase.c r0 = bf();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.RadioPage");
        return (RadioPage) r0;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.b
    public void Da(boolean r1, int r2, boolean r3) {
        if (r2 != (-1)) goto L5;
        return;
    L5:
        this.l = Ef(r2);
    }

    @Nullable
    protected final com.yy.appbase.safelivedata.a<com.yy.hiyo.pk.base.video.create.bean.b> Df() {
        return this.j;
    }

    protected boolean Ef(int r1) {
        return false;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public /* bridge */ /* synthetic */ void Fc(com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        If((com.yy.hiyo.channel.plugins.voiceroom.b) r1, r2);
    }

    public final boolean Ff() {
        return this.l;
    }

    protected final void Gf() {
        com.yy.appbase.media.b r0 = this.h;
        if (r0 == null) goto L6;
        r0.onAudienceWatchTwoSourceVideo();
        return;
    }

    public void Hf(@NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).Kf(this);
    }

    @Override // com.yy.mediaservice.b0
    public void Ie(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2, @NotNull PlaybackStatus r3) {
        Intrinsics.checkNotNullParameter(r2, "stream");
        Intrinsics.checkNotNullParameter(r3, "status");
    }

    public void If(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        getChannel().R2().Y2(this);
        return;
    }

    @Override // com.yy.mediaservice.b0
    public void J3(@NotNull final com.yy.hiyo.voice.base.mediav1.bean.c r2, final int r3, final int r4) {
        Intrinsics.checkNotNullParameter(r2, "stream");
        u.W(new p(this, r2, r3, r4));
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a.b
    public void JI(boolean r1, @Nullable ChannelDetailInfo r2, @Nullable x r3) {
        if (r1 == false) goto L7;
        com.yy.appbase.media.b r4 = this.h;
        if (r4 == null) goto L8;
        r4.rejoinChannel();
        return;
    L8:
        return;
    }

    protected final void Nf(@Nullable com.yy.appbase.media.b r1) {
        this.h = r1;
    }

    protected final void Of(@Nullable com.yy.appbase.media.c r1) {
        this.i = r1;
    }

    protected final void Pf(@Nullable com.yy.appbase.safelivedata.a<com.yy.hiyo.pk.base.video.create.bean.b> r1) {
        this.j = r1;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.b
    public void Q5(boolean r1, int r2, boolean r3) {
        com.yy.hiyo.channel.plugins.radio.b.a.a(this, r1, r2, r3);
    }

    protected void Rf(@NotNull com.yy.appbase.media.c r1, @NotNull View r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "info");
        Intrinsics.checkNotNullParameter(r2, "container");
    }

    @Override // com.yy.mediaservice.b0
    public void W2(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r9, int r10, int r11) {
        Intrinsics.checkNotNullParameter(r9, "stream");
        com.yy.appbase.media.c r2 = this.i;
        if (r2 == null) goto L6;
        Lf(r2, Long.parseLong(r9.e()), r10, r11, 0);
        return;
    }

    @Override // com.yy.mediaservice.b0
    public void Xd(@Nullable String r1, @NotNull MediaEntity r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
    }

    protected final boolean d7() {
        return ((RadioNewPresenter) getPresenter(RadioNewPresenter.class)).d7();
    }

    @Override // com.yy.mediaservice.b0
    public void fe(@NotNull final com.yy.hiyo.voice.base.mediav1.bean.c r3) {
        Intrinsics.checkNotNullParameter(r3, "stream");
        final com.yy.appbase.media.c r0 = this.i;
        if (r0 == null) goto L6;
        u.W(new o(this, r0, r3));
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a.b
    public /* synthetic */ void fh(String r1, ChannelPluginData r2) {
        com.yy.hiyo.channel.base.service.plugin.b.b(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public /* bridge */ /* synthetic */ void mo751if(com.yy.hiyo.channel.cbase.context.c r1) {
        Hf((ChannelPageContext) r1);
    }

    @Override // com.yy.mediaservice.b0
    public void l9(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2, @NotNull PlayerErrorReason r3) {
        Intrinsics.checkNotNullParameter(r2, "stream");
        Intrinsics.checkNotNullParameter(r3, "reason");
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IVideoLinkMicPresenter
    public boolean mf() {
        if (this.i == null) goto L5;
        return true;
    L5:
        return false;
    }

    public /* synthetic */ void n9(String r1, boolean r2) {
        com.yy.hiyo.channel.base.service.plugin.b.d(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ((StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class)).hg(this);
        getChannel().R2().k1(this);
        Runnable r0 = this.m;
        if (r0 == null) goto L6;
        u.Y(r0);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        Hf((ChannelPageContext) r1);
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a.b
    public /* synthetic */ void q5(String r1, ChannelPluginData r2, ChannelPluginData r3) {
        com.yy.hiyo.channel.base.service.plugin.b.c(this, r1, r2, r3);
    }

    protected final void tf() {
        if (isDestroyed() == false) goto L7;
        com.yy.base.logger.m.d("VideoLinkMicPresenter", "addVideoSizeListener 内存泄露了？ %d", new Object[]{Integer.valueOf(hashCode())});
        return;
    L7:
        if (this.k == false) goto L10;
        return;
    L10:
        if (Cf() == null) goto L13;
        this.k = true;
        return;
    }

    protected final void uf(@NotNull com.yy.appbase.media.c r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "info");
        com.yy.base.logger.m.l("VideoLinkMicPresenter", "anchorLinkMic info:" + r4 + ", mode:" + r5, new Object[0]);
        Rf(r4, Bf().s(), r5);
    }

    protected final void vf(@NotNull com.yy.appbase.media.c r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        u.W(new n(this));
    }

    public final void xf() {
        com.yy.appbase.media.c r0 = this.i;
        if (r0 == null) goto L5;
        com.yy.base.logger.m.l("VideoLinkMicPresenter", "checkLinkMicStop info: %s", new Object[]{r0});
    L5:
        this.i = null;
    }

    @Nullable
    protected final com.yy.appbase.media.b yf() {
        return this.h;
    }

    @Nullable
    protected final com.yy.appbase.media.c zf() {
        return this.i;
    }
}
