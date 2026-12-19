package com.yy.hiyo.channel.plugins.radio;

import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q9;
import com.yy.appbase.unifyconfig.config.r9;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hago.media.MediaEntity;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.d1;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.service.a1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.module.recommend.base.bean.f0;
import com.yy.hiyo.channel.paidlive.AuthorizationStatus;
import com.yy.hiyo.channel.plugins.radio.paidlive.StreamBlockPresenter;
import com.yy.hiyo.channel.plugins.radio.paidlive.StreamPreviewCountdownPresenter;
import com.yy.hiyo.channel.plugins.radio.seat.view.RadioVideoSeatView;
import com.yy.hiyo.channel.plugins.radio.video.VideoPresenter;
import com.yy.hiyo.channel.plugins.radio.video.live.LinkStreamAudiencePresenter;
import com.yy.hiyo.channel.plugins.radio.video.live.RadioLivePresenter;
import com.yy.hiyo.channel.plugins.radio.video.live.StreamAudiencePresenter;
import com.yy.hiyo.channel.plugins.radio.video.top.bar.RadioVideoTopView;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.channel.v2;
import com.yy.mediaservice.PlaybackStatus;
import com.yy.mediaservice.PlayerErrorReason;
import com.yy.mediaservice.PlayerStatus;
import com.yy.mediaservice.b0;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class RadioNewPresenter extends AbsPluginPresenter implements com.yy.framework.core.t, b0 {
    private StreamAudiencePresenter l;
    private com.yy.hiyo.channel.base.service.plugin.a.b m;
    private j1 n;
    protected boolean o;

    class a implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ RadioNewPresenter a;

        a(RadioNewPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, x r3) {
            com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void fh(String r1, ChannelPluginData r2) {
            RadioNewPresenter.vf(this.a);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void n9(String r2, boolean r3) {
            com.yy.base.logger.m.l("RadioNewPresenter", "onVideoModeChanged " + r3, new Object[0]);
            RadioNewPresenter.vf(this.a);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void q5(String r1, ChannelPluginData r2, ChannelPluginData r3) {
            com.yy.base.logger.m.l("RadioNewPresenter", "onPluginModeChanged " + r2, new Object[0]);
        }
    }

    private class b implements j1 {
        private final boolean a;
        final /* synthetic */ RadioNewPresenter b;

        b(RadioNewPresenter r3, boolean r4) {
            this.b = r3;
            this.a = r4;
            if (r4 == true) goto L5;
            return;
        L5:
            if (RadioNewPresenter.wf(r3) == false) goto L9;
            r3.Nf(0L);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j1
        public void onSeatUpdate(List<m1> r7) {
            if (this.b.isDestroyed() == false) goto L5;
            return;
        L5:
            RadioNewPresenter.xf(this.b);
            if (this.a == false) goto L16;
            if (r7 != null) goto L9;
        L14:
            RadioNewPresenter.yf(this.b);
            return;
        L9:
            if (r7.isEmpty() == true) goto L14;
            if (r7.get(0).b == 0) goto L14;
            this.b.Mf(Long.valueOf(r7.get(0).b));
            return;
        L16:
            if (RadioNewPresenter.zf(this.b) == false) goto L24;
            if (r7 != null) goto L19;
            return;
        L19:
            if (r7.isEmpty() == true) goto L26;
            this.b.Nf(Long.valueOf(r7.get(0).b));
            return;
        L26:
            return;
        }
    }

    public RadioNewPresenter() {
    }

    private long Bf() {
        long r0 = getChannel().t3().K();
        if (r0 > 0) goto L10;
        long r1 = getChannel().x().a1().baseInfo.ownerUid;
        if (r1 <= 0) goto L9;
        return r1;
    L9:
        return 0;
    L10:
        return r0;
    }

    private void Cf(final com.yy.base.callback.a<d1> r11) {
        if (c() == true) goto L5;
        r11.onResponse(new d1(-1, -1, 0, 0));
        return;
    L5:
        ChannelPluginData r0 = getChannel().R2().yf();
        if (r0 != null) goto L8;
    L11:
        ((a1) ServiceManagerProxy.getService(a1.class)).zs(e(), new k(r11));
        return;
    L8:
        if (r0.getPaidLiveStatus() == null) goto L11;
        com.yy.base.logger.m.l("RadioNewPresenter", "use paid live status from enter res:" + r0.getPaidLiveStatus(), new Object[0]);
        r11.onResponse(r0.getPaidLiveStatus());
        r0.setPaidLiveStatus(null);
    }

    private void Ff() {
        if (d7() == false) goto L5;
        getChannel().t3().a8().setLiveAuthorStatus(AuthorizationStatus.NO_LIMIT);
        if (If() == true) goto L11;
        ((VideoPresenter) getPresenter(VideoPresenter.class)).vf();
        return;
    L11:
        if (getChannel().t().baseInfo.isLoopMicRoom() == false) goto L13;
        return;
    L13:
        if (((RadioLivePresenter) getPresenter(RadioLivePresenter.class)).vf() == true) goto L20;
        ((VideoPresenter) getPresenter(VideoPresenter.class)).tf();
        return;
    L20:
        return;
    L5:
        if (If() == false) goto L7;
        Cf(new j(this));
        return;
    L7:
        Tf(false);
        ((StreamBlockPresenter) getPresenter(StreamBlockPresenter.class)).zf();
        ((StreamPreviewCountdownPresenter) getPresenter(StreamPreviewCountdownPresenter.class)).uf();
    }

    private void Gf() {
        RadioPage r0 = (RadioPage) bf();
        r0.O0(false);
        if (((StreamBlockPresenter) getPresenter(StreamBlockPresenter.class)).tf() == true) goto L6;
        r0.z0();
        return;
    }

    private static /* synthetic */ Unit Kf(com.yy.base.callback.a r0, d1 r1) {
        r0.onResponse(r1);
        return null;
    }

    private /* synthetic */ void Lf(d1 r9) {
        if (r9.d() <= 0) goto L6;
        getChannel().v().setExtra("ANCHOR_STREAMED_TIME", Long.valueOf(r9.d()));
        getChannel().v().setExtra("ANCHOR_STREAMED_TIME_UPDATE_TIME", Long.valueOf(SystemClock.elapsedRealtime()));
    L6:
        if (r9.c() >= 0) goto L9;
        getChannel().t3().a8().setLiveAuthorStatus(AuthorizationStatus.NO_LIMIT);
        Sf();
        ((StreamBlockPresenter) getPresenter(StreamBlockPresenter.class)).zf();
        return;
    L9:
        if (r9.c() > 1) goto L11;
        com.yy.base.logger.m.l("RadioNewPresenter", "need to pay for full live, remain time:" + r9.c(), new Object[0]);
        Tf(true);
        StreamBlockPresenter r1 = (StreamBlockPresenter) getPresenter(StreamBlockPresenter.class);
        long r2 = -1;
        long r4 = -1;
    L12:
        r1.qf(r2, r4, r9.b());
        return;
    L11:
        Sf();
        r1 = (StreamBlockPresenter) getPresenter(StreamBlockPresenter.class);
        r2 = r9.c();
        r4 = r9.a();
        goto L12
    }

    private void Of() {
        if (this.n == null) goto L6;
        getChannel().T2().g6().removeSeatUpdateListener(this.n);
        this.n = null;
        return;
    }

    private void Qf() {
        RadioPage r0 = (RadioPage) bf();
        Drawable r1 = com.yy.hiyo.channel.module.main.enter.p.b((String) getChannel().v().getExtra("live_cover_url", ""));
        if (r1 != null) goto L5;
        r1 = x0.e(com.yy.hiyo.channel.module.main.enter.p.c());
    L5:
        if (r1 == null) goto L8;
        r0.U0(r1, false);
        return;
    }

    private void Rf() {
        ((RadioPage) bf()).O0(true);
        Qf();
    }

    private void Sf() {
        long r0 = Bf();
        com.yy.base.logger.m.l("RadioNewPresenter", "startWatchVideo uid: " + r0, new Object[0]);
        com.yy.hiyo.channel.plugins.radio.cloudgame.service.a r2 = (com.yy.hiyo.channel.plugins.radio.cloudgame.service.a) getChannel().c3(com.yy.hiyo.channel.plugins.radio.cloudgame.service.a.class);
        if (r2 == null) goto L9;
        long r6 = r2.Zh().getStreamInfo().a();
        String r3 = this.l.Of();
        com.yy.base.logger.m.l("RadioNewPresenter", "startWatchVideo mixStreamUid: " + r6 + ", streamAudienceAnchorUid: " + r3, new Object[0]);
        if (r6 <= 0) goto L9;
        if (String.valueOf(r6).equals(r3) == false) goto L9;
        r0 = r6;
    L9:
        boolean r4 = getChannel().t().baseInfo.isLoopMicRoom();
        if (this.l.Qf() == PlayerStatus.PLAYED) goto L14;
        com.yy.base.logger.m.l("RadioNewPresenter", "startWatchVideo " + this.l.Qf(), new Object[0]);
        if (r4 == true) goto L17;
        Rf();
    L17:
        this.l.lg(r0);
        return;
    L14:
        com.yy.base.logger.m.l("RadioNewPresenter", "startWatchVideo: already played", new Object[0]);
        com.yy.hiyo.voice.base.mediav1.bean.c r5 = this.l.Rf();
        if (r5 == null) goto L17;
        J3(r5, this.l.Uf(), this.l.Tf());
        W2(r5, this.l.Uf(), this.l.Tf());
        goto L17
    }

    private void Tf(boolean r2) {
        this.l.og(r2);
        Gf();
    }

    public static /* synthetic */ Unit tf(com.yy.base.callback.a r0, d1 r1) {
        return Kf(r0, r1);
    }

    public static /* synthetic */ void uf(RadioNewPresenter r0, d1 r1) {
        r0.Lf(r1);
    }

    static /* synthetic */ void vf(RadioNewPresenter r0) {
        r0.Ff();
    }

    static /* synthetic */ boolean wf(RadioNewPresenter r0) {
        return r0.ff();
    }

    static /* synthetic */ void xf(RadioNewPresenter r0) {
        r0.Of();
    }

    static /* synthetic */ void yf(RadioNewPresenter r0) {
        r0.Gf();
    }

    static /* synthetic */ boolean zf(RadioNewPresenter r0) {
        return r0.ff();
    }

    protected void Af(boolean r2) {
        this.n = new b(this, r2);
        getChannel().T2().g6().addSeatUpdateListener(this.n);
    }

    public long Df() {
        return getChannel().t3().K();
    }

    public StreamAudiencePresenter Ef() {
        return this.l;
    }

    public void Hf() {
        z.i().p(v2.c, this);
        z.i().p(v2.d, this);
        z.i().p(v2.a, this);
        z.i().p(v2.k, this);
        z.i().p(v2.l, this);
        z.i().p(v2.m, this);
        StreamAudiencePresenter r0 = (StreamAudiencePresenter) getPresenter(StreamAudiencePresenter.class);
        this.l = r0;
        r0.Kf(this);
        if (this.m != null) goto L5;
        this.m = new a(this);
    L5:
        getChannel().R2().Y2(this.m);
        if (d7() == false) goto L8;
    L14:
        Ff();
        return;
    L8:
        if (If() == false) goto L14;
        boolean r1 = getChannel().t().baseInfo.isLoopMicRoom();
        if (r1 == false) goto L12;
    L13:
        Af(r1);
        goto L14
    L12:
        if (ff() == false) goto L14;
        goto L13
    }

    @Override // com.yy.mediaservice.b0
    public void Ie(@NonNull com.yy.hiyo.voice.base.mediav1.bean.c r1, @NonNull PlaybackStatus r2) {
    }

    public boolean If() {
        ChannelPluginData r0 = getChannel().R2().yf();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.isVideoMode() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.yy.mediaservice.b0
    public void J3(@NonNull com.yy.hiyo.voice.base.mediav1.bean.c r1, int r2, int r3) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        Gf();
    }

    public boolean Jf() {
        StreamAudiencePresenter r0 = this.l;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.Qf() != PlayerStatus.PLAYED) goto L9;
        return true;
    L9:
        return false;
    }

    protected void Mf(Long r2) {
        com.yy.appbase.unifyconfig.config.a r3 = UnifyConfig.INSTANCE.getConfigData(BssCode.RADIO_LIVE_CONFIG);
        if ((r3 instanceof q9) == false) goto L8;
        r9 r4 = ((q9) r3).b();
        if (r4 == null) goto L9;
        r4.q();
        return;
    L9:
        return;
    }

    protected void Nf(Long r15) {
        View r0 = bf().m(R.id.seatViewHolder);
        RadioVideoSeatView r3 = null;
        if ((r0 instanceof RadioVideoSeatView) == false) goto L5;
        r3 = (RadioVideoSeatView) r0;
    L12:
        if (r3 == null) goto L32;
        UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r15.longValue());
        String r2 = r1.nick;
        String r4 = r1.avatar;
        if (r15.equals(getChannel().v().getExtra("key_radio_owner_uid", 0L)) == false) goto L22;
        if (TextUtils.isEmpty(r2) == false) goto L19;
        r2 = (String) getChannel().v().getExtra("key_radio_owner_nick", "");
    L19:
        if (TextUtils.isEmpty(r4) == false) goto L22;
        r4 = (String) getChannel().v().getExtra("key_radio_owner_avatar", "");
    L22:
        if (TextUtils.isEmpty(r2) == true) goto L29;
        long r6 = r15.longValue();
        if (com.yy.appbase.account.b.n() != r15.longValue()) goto L26;
        boolean r8 = true;
    L27:
        r3.x2(new com.yy.hiyo.channel.plugins.radio.seat.a(r6, r2, r8), false);
        r3.setRootLayoutVisible(true);
        goto L29
    L26:
        r8 = false;
    L29:
        if (TextUtils.isEmpty(r4) == true) goto L33;
        r3.H1(r4, r15.longValue(), r1.sex);
        return;
    L33:
        return;
    L32:
        return;
    L5:
        if (r0 == null) goto L12;
        if ((r0 instanceof YYPlaceHolderView) == true) goto L12;
        View r5 = bf().m(R.id.topBarHolder);
        if ((r5 instanceof RadioVideoTopView) == false) goto L11;
        ((RadioVideoTopView) r5).z0(false);
    L11:
        YYPlaceHolderView r7 = new YYPlaceHolderView(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        w.a.b(r0, r7);
        RadioVideoSeatView r9 = new RadioVideoSeatView(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), null, null, getChannel());
        r7.c(r9);
        r3 = r9;
        goto L12
    }

    public void Pf() {
        this.o = true;
    }

    @Override // com.yy.mediaservice.b0
    public void W2(@NonNull com.yy.hiyo.voice.base.mediav1.bean.c r3, int r4, int r5) {
        if (isDestroyed() == false) goto L6;
        return;
    L6:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(LinkStreamAudiencePresenter.class) == true) goto L8;
    L10:
        boolean r6 = false;
    L11:
        ((RadioPage) bf()).y0(d7(), r4, r5, r6);
        return;
    L8:
        if (((LinkStreamAudiencePresenter) getPresenter(LinkStreamAudiencePresenter.class)).pf() == false) goto L10;
        r6 = true;
        goto L11
    }

    @Override // com.yy.mediaservice.b0
    public void Xd(@Nullable String r1, @NotNull MediaEntity r2) {
    }

    public boolean c() {
        ChannelPluginData r0 = getChannel().R2().yf();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.isPaidLive() == false) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean d7() {
        return getChannel().t3().N();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.d
    public boolean d8() {
        return false;
    }

    @Override // com.yy.mediaservice.b0
    public void fe(@NonNull com.yy.hiyo.voice.base.mediav1.bean.c r1) {
    }

    @Override // com.yy.mediaservice.b0
    public void l9(@NonNull com.yy.hiyo.voice.base.mediav1.bean.c r1, @NonNull PlayerErrorReason r2) {
    }

    @Override // com.yy.framework.core.t
    public void notify(y r5) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (isDestroyed() == true) goto L56;
        int r1 = r5.a;
        if (r1 != v2.c) goto L17;
        Object r6 = r5.b;
        if ((r6 instanceof f0) == false) goto L43;
        f0 r7 = (f0) r6;
        if (com.yy.base.utils.d1.g("adjustensureradippresenter", true) == true) goto L14;
    L15:
        ((RadioPresenter) getPresenter(RadioPresenter.class)).Kf(r7);
        return;
    L14:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(RadioPresenter.class) == true) goto L15;
        return;
    L43:
        return;
    L17:
        if (r1 != v2.d) goto L28;
        if ((r5.b instanceof String) == true) goto L21;
        return;
    L21:
        if (d7() == true) goto L23;
        return;
    L23:
        if (If() == true) goto L25;
        return;
    L25:
        if (p1.k(e(), (String) r5.b) == false) goto L49;
        com.yy.appbase.ui.toast.a.b(x0.k(R.string.tips_video_warn), 15000, (w0.f() / 2) - w0.d(100.0f), false);
        return;
    L49:
        return;
    L28:
        if (r1 != v2.a) goto L33;
        Object r8 = r5.b;
        if ((r8 instanceof Integer) == false) goto L51;
        this.l.Lf(((Integer) r8).intValue());
        return;
    L51:
        return;
    L33:
        if (r1 != v2.k) goto L36;
        this.l.jg();
        return;
    L36:
        if (r1 != v2.l) goto L39;
        this.l.og(true);
        Qf();
        return;
    L39:
        if (r1 != v2.m) goto L55;
        ((StreamBlockPresenter) getPresenter(StreamBlockPresenter.class)).zf();
        ((StreamPreviewCountdownPresenter) getPresenter(StreamPreviewCountdownPresenter.class)).uf();
        getChannel().t3().a8().setLiveAuthorStatus(AuthorizationStatus.NO_LIMIT);
        Sf();
        ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf().b8(((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().e(e(), x0.k(R.string.tips_live_paid_success)));
        return;
    L55:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        com.yy.base.logger.m.l("RadioNewPresenter", "onDestroy", new Object[0]);
        super.onDestroy();
        StreamAudiencePresenter r0 = this.l;
        if (r0 == null) goto L5;
        r0.hg(this);
    L5:
        z.i().t(v2.c, this);
        z.i().t(v2.d, this);
        z.i().t(v2.a, this);
        z.i().t(v2.k, this);
        z.i().t(v2.l, this);
        z.i().t(v2.m, this);
        Of();
        if (this.m == null) goto L9;
        getChannel().R2().k1(this.m);
        this.m = null;
        return;
    }
}
