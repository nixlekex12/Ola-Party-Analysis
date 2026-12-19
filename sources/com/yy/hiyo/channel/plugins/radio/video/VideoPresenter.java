package com.yy.hiyo.channel.plugins.radio.video;

import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.component.music.musicplayer.MusicPlayerPresenter;
import com.yy.hiyo.channel.module.recommend.base.bean.f0;
import com.yy.hiyo.channel.plugins.radio.RadioPage;
import com.yy.hiyo.channel.plugins.radio.RadioPresenter;
import com.yy.hiyo.channel.plugins.radio.bottom.RadioBottomPresenterV2;
import com.yy.hiyo.channel.plugins.radio.bottommore.RadioBottomMorePresenter;
import com.yy.hiyo.channel.plugins.radio.ktv.VideoLyricViewModel;
import com.yy.hiyo.channel.plugins.radio.paidlive.StreamBlockPresenter;
import com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter;
import com.yy.hiyo.channel.plugins.radio.video.live.RadioLivePresenter;
import com.yy.hiyo.channel.plugins.radio.video.top.VideoGiftContributionPresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.channel.v2;
import com.yy.hiyo.mvp.base.BasePresenter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class VideoPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> implements com.yy.hiyo.channel.base.service.plugin.a.b, t {

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ VideoPresenter a;
        final /* synthetic */ boolean b;
        final /* synthetic */ boolean c;

        public a(VideoPresenter r1, boolean r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ((RadioSeatPresenter) this.a.getPresenter(RadioSeatPresenter.class)).Ug(this.b);
            this.a.lf().g1(this.b, this.c, false);
        }
    }

    public VideoPresenter() {
    }

    public static /* synthetic */ void jf(VideoPresenter r0, boolean r1) {
        rf(r0, r1);
    }

    private final BaseImMsg kf(String r8) {
        PureTextMsg r9 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().j(getChannel().e(), r8, 0, 0);
        r9.setMsgStateUnbind(1);
        return r9;
    }

    private final void mf(boolean r3) {
        boolean r0 = getChannel().R2().yf().isVideoMode();
        if (r0 == true) goto L5;
        ((VideoPkPresenter) getPresenter(VideoPkPresenter.class)).Vf();
    L5:
        uf(r0, r3);
    }

    private static final void rf(VideoPresenter r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r0 = ((IPublicScreenModulePresenter) r2.getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r0 == null) goto L9;
        if (r3 == false) goto L6;
        int r4 = R.string.tips_open_video_msg;
    L7:
        String r5 = x0.k(r4);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(\n             …                        )");
        r0.b8(r2.kf(r5));
        return;
    L6:
        r4 = R.string.tips_close_video_msg;
        goto L7
    }

    private final void sf() {
        com.yy.appbase.ui.toast.h.j(x0.k(R.string.teenager_age_limit_open_camera_tip), x0.b(R.color.error_toast_bg), 4000, 20, 0.0f, false);
    }

    private final void uf(boolean r4, boolean r5) {
        com.yy.base.logger.m.l("VideoPresenter", "statusUIChange,[videoMode:" + r4 + ']', new Object[0]);
        boolean r0 = ((RadioLivePresenter) getPresenter(RadioLivePresenter.class)).vf();
        if (r5 == true) goto L5;
    L7:
        ((RadioSeatPresenter) getPresenter(RadioSeatPresenter.class)).Ug(r4);
        lf().g1(r4, r0, ((StreamBlockPresenter) getPresenter(StreamBlockPresenter.class)).tf());
    L8:
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r6 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r6 == null) goto L11;
        r6.f2(r4);
    L11:
        ((RadioBottomPresenterV2) getPresenter(RadioBottomPresenterV2.class)).tj();
        com.yy.hiyo.channel.cbase.module.ktv.base.h r7 = ((RadioPresenter) getPresenter(RadioPresenter.class)).Hf();
        if (r7 == null) goto L14;
        r7.e(r4);
    L14:
        ((VideoLyricViewModel) getViewModel(VideoLyricViewModel.class)).pf(r4);
        return;
    L5:
        if (getChannel().t().baseInfo.isLoopMicRoom() == false) goto L7;
        u.X(com.yy.hiyo.mvp.base.callback.n.f(this, new a(this, r4, r0)), 0);
        goto L8
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public /* bridge */ /* synthetic */ void Fc(com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        qf((com.yy.hiyo.channel.plugins.voiceroom.b) r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a.b
    public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, x r3) {
        com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a.b
    public /* synthetic */ void fh(String r1, ChannelPluginData r2) {
        com.yy.hiyo.channel.base.service.plugin.b.b(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public /* bridge */ /* synthetic */ void mo751if(com.yy.hiyo.channel.cbase.context.c r1) {
        pf((ChannelPageContext) r1);
    }

    @NotNull
    protected final RadioPage lf() {
        com.yy.hiyo.channel.cbase.c r0 = bf();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.RadioPage");
        return (RadioPage) r0;
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a.b
    public void n9(@Nullable String r3, final boolean r4) {
        mf(false);
        if (r4 == false) goto L5;
        ((MusicPlayerPresenter) getPresenter(MusicPlayerPresenter.class)).jg(false);
        ((VideoGiftContributionPresenter) getPresenter(VideoGiftContributionPresenter.class)).S5(true);
    L5:
        u.X(com.yy.hiyo.mvp.base.callback.n.f(this, new r(this, r4)), 3000);
    }

    public final boolean nf() {
        if (((VideoPkPresenter) getPresenter(VideoPkPresenter.class)).mf() == false) goto L5;
    L8:
        return true;
    L5:
        if (((UserLinkMicPresenter) getPresenter(UserLinkMicPresenter.class)).mf() == true) goto L8;
        return false;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        if (r3 == null) goto L4;
        Integer r0 = Integer.valueOf(r3.a);
    L5:
        int r1 = v2.c;
        if (r0 != null) goto L9;
        return;
    L9:
        if (r0.intValue() != r1) goto L14;
        Object r4 = r3.b;
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.channel.module.recommend.base.bean.MiniInfo");
        if (((f0) r4).c() == true) goto L15;
        uf(getChannel().R2().yf().isVideoMode(), false);
        return;
    L15:
        return;
    L14:
        return;
    L4:
        r0 = null;
        goto L5
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        vf();
        getChannel().R2().k1(this);
        z.i().t(v2.c, this);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        pf((ChannelPageContext) r1);
    }

    public void pf(@NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        r2.getPresenter(UserLinkMicPresenter.class);
        r2.getPresenter(VideoGiftContributionPresenter.class);
        z.i().p(v2.c, this);
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a.b
    public /* synthetic */ void q5(String r1, ChannelPluginData r2, ChannelPluginData r3) {
        com.yy.hiyo.channel.base.service.plugin.b.c(this, r1, r2, r3);
    }

    public void qf(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        mf(true);
        getChannel().R2().Y2(this);
        return;
    }

    public final void tf() {
        com.yy.base.logger.m.l("VideoPresenter", "startRadioLive", new Object[0]);
        if (getChannel().t().baseInfo.forbidAge == false) goto L6;
        BasePresenter r1 = getPresenter(RadioBottomMorePresenter.class);
        Intrinsics.checkNotNullExpressionValue(r1, "getPresenter(RadioBottomMorePresenter::class.java)");
        RadioBottomMorePresenter.Ff((RadioBottomMorePresenter) r1, false, null, 2, null);
        sf();
        return;
    L6:
        ((RadioLivePresenter) getPresenter(RadioLivePresenter.class)).Cf();
    }

    public final void vf() {
        com.yy.base.logger.m.l("VideoPresenter", "stopRadioLive", new Object[0]);
        if (((RadioLivePresenter) getPresenter(RadioLivePresenter.class)).vf() == false) goto L6;
        BasePresenter r3 = getPresenter(VideoPkPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r3, "getPresenter(VideoPkPresenter::class.java)");
        VideoPkPresenter.pg((VideoPkPresenter) r3, false, false, 2, null);
        ((VideoPkPresenter) getPresenter(VideoPkPresenter.class)).ag();
        ((RadioLivePresenter) getPresenter(RadioLivePresenter.class)).Ff();
        return;
    }
}
