package com.yy.hiyo.channel.plugins.ktv;

import android.content.DialogInterface;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.e0;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomData;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.component.base.ProxyPresenter;
import com.yy.hiyo.channel.component.music.musicplayer.MusicPlayerPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.plugins.ktv.seat.KTVSeatPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.ktv.IKTVPluginPresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.ktvtool.base.common.h;
import com.yy.hiyo.ktvtool.base.widget.swipe.KTVSwipeContainer;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import net.ihago.ktv.api.search.RankingType;

/* JADX INFO: loaded from: classes7.dex */
public class KTVPresenter extends IKTVPluginPresenter implements com.yy.hiyo.ktvtool.base.callback.f {
    private com.yy.hiyo.ktvtool.base.inter.controller.b l;
    private t<Boolean> m;
    private boolean n;
    private com.yy.hiyo.channel.plugins.ktv.publicscreen.a o;
    private com.yy.hiyo.ktvtool.base.widget.swipe.f p;
    private boolean q;
    private final com.yy.hiyo.channel.base.service.plugin.a.b r;
    private final com.yy.hiyo.ktvtool.base.common.c s;
    private Runnable t;

    class a implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ KTVPresenter a;

        a(KTVPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void JI(boolean r1, ChannelDetailInfo r2, x r3) {
            if (r1 == false) goto L5;
            ((com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.c().U(com.yy.hiyo.ktvtool.base.service.d.class)).Yg().e(this.a.e());
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void fh(String r1, ChannelPluginData r2) {
            com.yy.hiyo.channel.base.service.plugin.b.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void n9(String r1, boolean r2) {
            com.yy.hiyo.channel.base.service.plugin.b.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void q5(String r1, ChannelPluginData r2, ChannelPluginData r3) {
            com.yy.hiyo.channel.base.service.plugin.b.c(this, r1, r2, r3);
        }
    }

    class b implements h0 {
        final /* synthetic */ com.yy.hiyo.channel.cbase.context.c a;
        final /* synthetic */ KTVPresenter b;

        b(KTVPresenter r1, com.yy.hiyo.channel.cbase.context.c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            if (((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).getDialogLinkManager() == null) goto L6;
            ((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).getDialogLinkManager().a();
            return;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            this.a.getChannel().T2().Yb(null);
            com.yy.hiyo.channel.plugins.ktv.utils.a.a.e("4");
        }
    }

    class c implements DialogInterface.OnCancelListener {
        final /* synthetic */ KTVPresenter a;

        c(KTVPresenter r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r1) {
            if (((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getDialogLinkManager() == null) goto L6;
            ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getDialogLinkManager().a();
            return;
        }
    }

    class d extends h {
        final /* synthetic */ KTVPresenter a;

        d(KTVPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.base.common.h, com.yy.hiyo.ktvtool.base.common.c
        public void a(boolean r3) {
            if (r3 == false) goto L5;
            KTVPresenter.yf(this.a).k(true);
            KTVPresenter.yf(this.a).m(KTVPresenter.zf(this.a), false);
            KTVPresenter.yf(this.a).l();
            return;
        L5:
            KTVPresenter r4 = this.a;
            KTVPresenter.Af(r4, KTVPresenter.yf(r4).i());
            KTVPresenter.yf(this.a).j();
            KTVPresenter.yf(this.a).k(false);
        }

        @Override // com.yy.hiyo.ktvtool.base.common.h, com.yy.hiyo.ktvtool.base.common.c
        public void c(com.yy.hiyo.ktvtool.base.common.f r2) {
            ((ProxyPresenter) this.a.getPresenter(ProxyPresenter.class)).mf(null);
        }
    }

    class e implements com.yy.hiyo.ktvtool.base.inter.operator.e.a {
        final /* synthetic */ KTVPresenter a;

        e(KTVPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.base.inter.operator.e.a
        public boolean a(com.yy.base.callback.a r3) {
            ((SeatPresenter) this.a.getPresenter(SeatPresenter.class)).a9(-1, r3);
            return true;
        }
    }

    class f implements com.yy.hiyo.ktvtool.base.callback.d<com.yy.hiyo.ktvtool.base.bean.h> {
        final /* synthetic */ KTVPresenter a;

        f(KTVPresenter r1) {
            this.a = r1;
        }

        public void a(@NonNull com.yy.hiyo.ktvtool.base.bean.h r7) {
            if (r7 != null) goto L5;
        L18:
            com.yy.base.featurelog.d.b("FTKTVBase", "mRecommendSongRunnable getRankingList null", new Object[0]);
            return;
        L5:
            if (this.a.isDestroyed() == true) goto L18;
            List<KTVMusicInfo> r8 = r7.b;
            if (r8 != null) goto L10;
        L16:
            com.yy.base.featurelog.d.b("FTKTVBase", "mRecommendSongRunnable getRankingList songList null", new Object[0]);
            return;
        L10:
            if (r8.size() == 0) goto L16;
            int r2 = new Random().nextInt(r8.size());
            if (r8.size() <= r2) goto L20;
            com.yy.base.featurelog.d.b("FTKTVBase", "getRankingList songList:%s, index:%s", new Object[]{r8, Integer.valueOf(r2)});
            KTVPresenter.Bf(this.a, true);
            com.yy.hiyo.channel.plugins.ktv.utils.a.a.d();
            KTVMusicInfo r9 = r8.get(r2);
            String r0 = "《" + r9.getSongName() + "》";
            String r1 = x0.l(R.string.tips_hot_song, new Object[]{r0});
            SpannableString r3 = new SpannableString(r1);
            ForegroundColorSpan r4 = new ForegroundColorSpan(x0.b(R.color.channel_chat_text_link));
            int r5 = r1.indexOf(r0);
            r3.setSpan(r4, r5, r0.length() + r5, 17);
            ((IPublicScreenModulePresenter) this.a.getPresenter(IPublicScreenModulePresenter.class)).pf().b8(KTVPresenter.Cf(this.a).a(this.a.getChannel().e(), r9, r3, ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8()));
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r3, String r4) {
            com.yy.base.featurelog.d.b("FTKTVBase", "mRecommendSongRunnable getRankingList error, code:%s, msg:%s", new Object[]{Integer.valueOf(r3), r4});
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull com.yy.hiyo.ktvtool.base.bean.h r1) {
            a(r1);
        }
    }

    public KTVPresenter() {
        this.o = new com.yy.hiyo.channel.plugins.ktv.publicscreen.a();
        this.p = new com.yy.hiyo.ktvtool.base.widget.swipe.f();
        this.q = false;
        this.r = new a(this);
        this.s = new d(this);
        this.t = new com.yy.hiyo.channel.plugins.ktv.b(this);
    }

    static /* synthetic */ boolean Af(KTVPresenter r0, boolean r1) {
        r0.q = r1;
        return r1;
    }

    static /* synthetic */ boolean Bf(KTVPresenter r0, boolean r1) {
        r0.n = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.ktv.publicscreen.a Cf(KTVPresenter r0) {
        return r0.o;
    }

    private boolean If() {
        if (df() != null) goto L5;
        return false;
    L5:
        return df().getSeatData().isOnlyInOtherSeat(com.yy.appbase.account.b.n());
    }

    private /* synthetic */ void Jf() {
        if (isDestroyed() == false) goto L7;
        com.yy.base.featurelog.d.b("FTKTVBase", "mRecommendSongRunnable isDestroy", new Object[0]);
        return;
    L7:
        if (df() != null) goto L11;
        com.yy.base.featurelog.d.b("FTKTVBase", "mRecommendSongRunnable getRoomData null", new Object[0]);
        return;
    L11:
        if (Ef() != null) goto L15;
        com.yy.base.featurelog.d.b("FTKTVBase", "mRecommendSongRunnable getKtvManager null", new Object[0]);
        return;
    L15:
        if (Ef().d() != null) goto L19;
        com.yy.base.featurelog.d.b("FTKTVBase", "mRecommendSongRunnable getKTVMusiclistProvider null", new Object[0]);
        return;
    L19:
        if (df().getRoomGame() == null) goto L25;
        if ("ktv".equals(df().getRoomGame().getPluginId()) == true) goto L25;
        com.yy.base.featurelog.d.b("FTKTVBase", "mRecommendSongRunnable not ktv, current gameId:%s", new Object[]{df().getRoomGame().getPluginId()});
        return;
    L25:
        if (getChannel().T2().Fa(com.yy.appbase.account.b.n()) == false) goto L28;
        return;
    L28:
        if (getChannel().T2().I2() == true) goto L39;
        com.yy.base.featurelog.d.b("FTKTVBase", "mRecommendSongRunnable not in seat", new Object[0]);
        List<KTVMusicInfo> r0 = Ef().d().getMusicHistoryList();
        if (r0 != null) goto L32;
    L37:
        Ef().d().getRankingList(RankingType.kRankingAll, true, new f(this));
        return;
    L32:
        if (r0.size() == 0) goto L37;
        int r4 = new Random().nextInt(r0.size());
        if (r0.size() <= r4) goto L40;
        this.n = true;
        com.yy.base.featurelog.d.b("FTKTVBase", "mRecommendSongRunnable songList:%s, index:%s", new Object[]{r0, Integer.valueOf(r4)});
        KTVMusicInfo r1 = r0.get(r4);
        String r2 = "《" + r1.getSongName() + "》";
        String r3 = x0.l(R.string.tips_show_song, new Object[]{r2});
        SpannableString r5 = new SpannableString(r3);
        ForegroundColorSpan r6 = new ForegroundColorSpan(x0.b(R.color.channel_chat_text_link));
        int r7 = r3.indexOf(r2);
        r5.setSpan(r6, r7, r2.length() + r7, 17);
        ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf().b8(this.o.a(getChannel().e(), r1, r5, ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8()));
        com.yy.hiyo.channel.plugins.ktv.utils.a.a.d();
        return;
    L40:
        return;
    }

    private /* synthetic */ boolean Kf(com.yy.hiyo.channel.cbase.context.c r9) {
        if (Gf() == false) goto L6;
        f0 r0 = new f0(x0.k(R.string.tips_delete_song_after_leave_seat), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, false, new b(this, r9));
        r0.c(new c(this));
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getDialogLinkManager().x(r0);
        return true;
    L6:
        return false;
    }

    private FragmentActivity getContext() {
        return ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
    }

    public static /* synthetic */ void wf(KTVPresenter r0) {
        r0.Jf();
    }

    public static /* synthetic */ boolean xf(KTVPresenter r0, com.yy.hiyo.channel.cbase.context.c r1) {
        return r0.Kf(r1);
    }

    static /* synthetic */ com.yy.hiyo.ktvtool.base.widget.swipe.f yf(KTVPresenter r0) {
        return r0.p;
    }

    static /* synthetic */ boolean zf(KTVPresenter r0) {
        return r0.q;
    }

    public boolean Df() {
        com.yy.base.featurelog.d.b("FTKTVBase", "closeKTV", new Object[0]);
        if (ServiceManagerProxy.d() != null) goto L5;
    L9:
        u.Y(this.t);
        com.yy.hiyo.ktvtool.base.inter.controller.b r0 = this.l;
        if (r0 == null) goto L14;
        r0.a();
        this.l = null;
        return true;
    L14:
        return true;
    L5:
        if (ServiceManagerProxy.d().U(com.yy.mediaservice.x.class) == null) goto L9;
        com.yy.mediaservice.room.a r1 = ((com.yy.mediaservice.x) ServiceManagerProxy.d().U(com.yy.mediaservice.x.class)).SE(e(), false);
        if (r1 == null) goto L9;
        r1.setEnableReverb(false);
        goto L9
    }

    @Nullable
    public com.yy.hiyo.ktvtool.base.common.d Ef() {
        com.yy.hiyo.ktvtool.base.inter.controller.b r0 = this.l;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.b();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        super.Fc(r1, r2);
        if (r2 == true) goto L6;
        ((com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.c().U(com.yy.hiyo.ktvtool.base.service.d.class)).Yg().d(e());
        return;
    }

    @Nullable
    public com.yy.hiyo.channel.cbase.module.ktv.room.b Ff() {
        com.yy.hiyo.ktvtool.base.inter.controller.b r0 = this.l;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.T0();
    }

    @Override // com.yy.hiyo.ktvtool.base.callback.f
    public void G3() {
        if (If() == false) goto L5;
        int r0 = 2;
    L6:
        long r1 = getChannel().T2().H(com.yy.appbase.account.b.n());
        m.l("KTVPresenter", "Record complete play audio && close mic , status: " + r1, new Object[0]);
        if (e0.f(r1) == false) goto L10;
        getChannel().D3().T8(r0, null);
        return;
    L10:
        return;
    L5:
        r0 = 1;
        goto L6
    }

    public boolean Gf() {
        com.yy.hiyo.ktvtool.base.inter.controller.b r0 = this.l;
        if (r0 != null) goto L5;
    L9:
        int r1 = 0;
    L10:
        if (r1 <= 0) goto L13;
        return true;
    L13:
        return false;
    L5:
        if (r0.T0().getMySongList() == null) goto L9;
        if (this.l.T0().hasWhiteRoomConfig() == true) goto L9;
        r1 = this.l.T0().getMySongList().size();
        goto L10
    }

    public void Hf() {
        com.yy.hiyo.ktvtool.base.widget.swipe.f r0 = this.p;
        KTVSwipeContainer r1 = (KTVSwipeContainer) bf().m(R.id.swipe_container);
        Objects.requireNonNull(r1);
        r0.h(r1);
        this.p.k(false);
        this.p.f(bf().o().findViewById(R.id.topBarHolder));
        this.p.f(bf().m(R.id.topNoticeHolder));
        this.p.f(bf().m(R.id.noticeHolder));
        this.p.f(bf().m(R.id.giftContributeHolder));
        this.p.f(bf().m(R.id.topLeftActivityHolder));
        this.p.f(bf().m(R.id.topActHolder));
        this.p.f(bf().m(R.id.debugHolder));
        com.yy.hiyo.ktvtool.base.inter.controller.b r2 = this.l;
        if (r2 == null) goto L8;
        List<View> r3 = r2.getScrollViews();
        if (r.f(r3) == true) goto L9;
        this.p.g(r3);
        return;
    L9:
        return;
    }

    public void Lf() {
        if (d1.g("key_ktv_hasjoin", false) == true) goto L6;
        d1.u("key_ktv_hasjoin", true);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean Mf(YYFrameLayout r6, com.yy.framework.core.ui.e0 r7) {
        m.l("KTVPresenter", "startKTV", new Object[0]);
        if (this.l != null) goto L5;
        com.yy.hiyo.ktvtool.base.inter.controller.b r2 = ((com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.ktvtool.base.service.d.class)).sI((ChannelPageContext) getMvpContext());
        this.l = r2;
        r2.R0(this.s);
    L5:
        com.yy.hiyo.channel.plugins.ktv.utils.a.a.f(e());
        Lf();
        this.l.V0(r6, r7);
        ((MusicPlayerPresenter) getPresenter(MusicPlayerPresenter.class)).jg(false);
        if (ServiceManagerProxy.d() != null) goto L8;
    L12:
        this.l.S0(this);
        this.l.e(new e(this));
        com.yy.base.featurelog.d.b("FTKTVBase", "startKTV，recommendTipsShow:%s", new Object[]{Boolean.valueOf(this.n)});
        if (this.n == true) goto L17;
        u.Y(this.t);
        u.X(this.t, 60000);
    L17:
        if (Ef() == null) goto L19;
        Ef().d().getRankingList(RankingType.kRankingAll, true, null);
    L19:
        return true;
    L8:
        if (ServiceManagerProxy.d().U(com.yy.mediaservice.x.class) == null) goto L12;
        com.yy.mediaservice.room.a r8 = ((com.yy.mediaservice.x) ServiceManagerProxy.d().U(com.yy.mediaservice.x.class)).SE(e(), false);
        if (r8 == null) goto L12;
        r8.enableAudioPlaySpectrum(true);
        goto L12
    }

    public boolean Q0(String r6, com.yy.hiyo.channel.cbase.module.ktv.a r7) {
        if (this.l != null) goto L7;
        com.yy.base.featurelog.d.b("FTKTVBase", "addSongFromChat ktvRoomPageController null", new Object[0]);
        ToastUtils.l(getContext(), R.string.short_tips_choose_fail);
        return false;
    L7:
        if (df().getRoomGame() == null) goto L13;
        if ("ktv".equals(df().getRoomGame().getPluginId()) == true) goto L13;
        com.yy.base.featurelog.d.b("FTKTVBase", "addSongFromChat not ktv, current gameId:%s", new Object[]{df().getRoomGame().getPluginId()});
        ToastUtils.l(getContext(), R.string.short_tips_choose_fail);
        return false;
    L13:
        if (getChannel().T2().Fa(com.yy.appbase.account.b.n()) == true) goto L21;
        if (df().isKTVPlayManager(com.yy.appbase.account.b.n()) == true) goto L21;
        if (getChannel().T2().I2() == false) goto L21;
        com.yy.appbase.ui.toast.h.g(x0.k(R.string.select_song_must_inseat), 0);
        return false;
    L21:
        return this.l.Q0(r6, r7);
    }

    @Override // com.yy.hiyo.ktvtool.base.callback.f
    public void Vd(boolean r8) {
        long r0 = getChannel().T2().H(com.yy.appbase.account.b.n());
        m.l("KTVPresenter", "Record complete play audio && close mic , status: " + r0, new Object[0]);
        if (If() == false) goto L5;
        int r2 = 2;
    L7:
        if (e0.f(r0) == false) goto L11;
        if (r8 == true) goto L11;
        getChannel().D3().T8(r2, null);
        m.l("KTVPresenter", "operLocalMic CLOSE MIC", new Object[0]);
        return;
    L11:
        if (e0.d(r0) == false) goto L16;
        if (r8 == false) goto L17;
        getChannel().D3().p7(r2, null);
        m.l("KTVPresenter", "operLocalMic OPEN MIC", new Object[0]);
        return;
    L17:
        return;
    L16:
        return;
    L5:
        r2 = 1;
        goto L7
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.d
    public boolean d8() {
        return false;
    }

    @Nullable
    public View getSongLibView() {
        com.yy.hiyo.ktvtool.base.inter.controller.b r0 = this.l;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getSongLibView();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(final com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        super.mo751if(r3);
        ((com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.c().U(com.yy.hiyo.ktvtool.base.service.d.class)).Yg().g(e());
        getChannel().R2().Y2(this.r);
        this.m = new com.yy.appbase.safelivedata.a();
        ((IPublicScreenModulePresenter) r3.getPresenter(IPublicScreenModulePresenter.class)).jf(this.o.b().c(r3));
        ((SeatPresenter) getPresenter(SeatPresenter.class)).Dg(new com.yy.hiyo.channel.plugins.ktv.c(this, r3));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter
    public com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a jf(@Nullable GameInfo r1, @Nullable GameInfo r2) {
        com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a r3 = new com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a();
        com.yy.hiyo.ktvtool.base.inter.controller.b r4 = this.l;
        if (r4 != null) goto L5;
    L8:
        boolean r5 = true;
    L9:
        r3.a = r5;
        return r3;
    L5:
        if (r4.T0().getKTVRoomSongInfoList().isEmpty() == true) goto L8;
        r5 = false;
        goto L9
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(com.yy.hiyo.channel.cbase.c r1) {
        super.la(r1);
        com.yy.hiyo.ktvtool.base.inter.controller.b r2 = this.l;
        if (r2 == null) goto L6;
        r2.f();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter
    public void lf(long r1) {
        super.lf(r1);
        this.m.q(Boolean.TRUE);
        rf(true);
        sf(true);
    }

    public boolean o3() {
        com.yy.hiyo.ktvtool.base.inter.controller.b r0 = this.l;
        if (r0 != null) goto L5;
        return false;
    L5:
        KTVRoomData r1 = r0.T0().getCurrentKTVRoomData();
        if (r1 != null) goto L8;
        return false;
    L8:
        KTVRoomSongInfo r2 = r1.getCurrentSongInfo();
        if (r2 != null) goto L12;
        return false;
    L12:
        if (r2.getStatus() != 1) goto L14;
    L15:
        return true;
    L14:
        if (r2.getStatus() == 2) goto L15;
        return false;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        getChannel().R2().k1(this.r);
        com.yy.base.featurelog.d.b("FTKTVBase", "onDestroy", new Object[0]);
        Df();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NonNull View r3) {
        super.ta(r3);
        if ((r3 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        YYFrameLayout r0 = new YYFrameLayout(getContext());
        ((YYPlaceHolderView) r3).c(r0);
        Mf(r0, ((com.yy.hiyo.channel.plugins.voiceroom.d) bf()).b().getPanelLayer());
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.ktv.IKTVPluginPresenter
    public void tf() {
        ((KTVSeatPresenter) getPresenter(KTVSeatPresenter.class)).Zg(getChannel().T2().E());
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.ktv.IKTVPluginPresenter
    @Nullable
    public KTVRoomSongInfo uf() {
        com.yy.hiyo.ktvtool.base.inter.controller.b r0 = this.l;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.T0().getCurrentKTVRoomData().getCurrentSongInfo();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.ktv.IKTVPluginPresenter
    public void vf(String r4, long r5, int r7) {
        com.yy.hiyo.ktvtool.base.inter.controller.b r0 = this.l;
        if (r0 != null) goto L5;
        return;
    L5:
        KTVRoomData r1 = r0.T0().getCurrentKTVRoomData();
        if (r1 != null) goto L8;
        return;
    L8:
        long r2 = r1.getCurrentSongInfo().getUid();
        if (r5 != r2) goto L14;
        com.yy.hiyo.ktvtool.base.inter.controller.b r6 = this.l;
        if (r6 == null) goto L15;
        r6.U0(r4, r7, r2);
        return;
    L15:
        return;
    }
}
