package com.yy.hiyo.channel.module.mini;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.v;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.SeatData;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.component.familygroup.setting.ui.FamilyMemberWindow;
import com.yy.hiyo.channel.component.familygroup.setting.ui.InActivityWindow;
import com.yy.hiyo.channel.component.familygroup.setting.ui.edit.FamilyEditMemberWindow;
import com.yy.hiyo.channel.component.music.addmusic.AddMusicWindow;
import com.yy.hiyo.channel.component.music.playlist.PlaylistWindow;
import com.yy.hiyo.channel.component.music.searchmusic.SearchMusicWindow;
import com.yy.hiyo.channel.component.setting.theme.ui.mine.ChannelThemeMineWindow;
import com.yy.hiyo.channel.component.setting.theme.ui.tabs.ChannelThemeWindow;
import com.yy.hiyo.channel.module.follow.recommend.FollowRecommendMgr;
import com.yy.hiyo.channel.module.main.ChannelWindow;
import com.yy.hiyo.channel.module.recommend.base.bean.f0;
import com.yy.hiyo.channel.v2;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.mediaservice.d0;
import com.yy.webservice.webwindow.IWebUi;
import com.yy.webservice.webwindow.WebWindow;
import com.yy.webservice.webwindow.WebWindowNew;
import com.yy.weight.image.CircleImageView;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class g extends com.yy.framework.core.k implements m, j1, com.yy.hiyo.channel.base.service.plugin.a.b {
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;
    private static u o;
    private MiniView a;
    private MiniViewNew b;
    private CircleImageView c;
    private com.yy.framework.core.ui.f d;
    private DefaultWindow.a f;
    private f0 g;
    private l h;
    private k i;
    private FollowRecommendMgr j;
    private com.yy.hiyo.channel.base.service.plugin.a.b k;

    class a implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, x r3) {
            com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void fh(String r2, ChannelPluginData r3) {
            com.yy.hiyo.channel.base.service.plugin.b.b(this, r2, r3);
            if (r3.isParty3D() == false) goto L6;
            com.yy.hiyo.channel.base.service.j r4 = ((com.yy.hiyo.channel.base.l) this.a.getServiceManager().U(com.yy.hiyo.channel.base.l.class)).tm(r2);
            g.AO(this.a, r4);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void n9(String r1, boolean r2) {
            g.zO(this.a, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void q5(String r1, ChannelPluginData r2, ChannelPluginData r3) {
            com.yy.hiyo.channel.base.service.plugin.b.c(this, r1, r2, r3);
            if (r3.mode != 14) goto L5;
            return;
        L5:
            if (r2.mode != 14) goto L9;
            g.zO(this.a, r2.isVideoMode());
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ g a;

        b(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.GO(this.a);
        }
    }

    class c implements com.yy.hiyo.mixmodule.base.minilist.a {
        final /* synthetic */ g a;

        c(g r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.mixmodule.base.minilist.a
        public void a() {
            g.IO(this.a);
            g.KO(this.a, null);
            g.MO(this.a, null);
        }

        @Override // com.yy.hiyo.mixmodule.base.minilist.a
        @NotNull
        public View b() {
            return g.LO(this.a);
        }

        @Override // com.yy.hiyo.mixmodule.base.minilist.a
        @NotNull
        public View c() {
            return g.JO(this.a);
        }

        @Override // com.yy.hiyo.mixmodule.base.minilist.a
        public void onHidden() {
            this.a.ah();
            if (g.HO(this.a) == null) goto L6;
            g.HO(this.a).u0();
            g.HO(this.a).setVisibility(0);
            return;
        }

        @Override // com.yy.hiyo.mixmodule.base.minilist.a
        public void onShow() {
            if (g.HO(this.a) == null) goto L6;
            g.HO(this.a).v0();
            g.HO(this.a).setVisibility(8);
            return;
        }
    }

    class d implements y.c {
        final /* synthetic */ com.yy.hiyo.channel.base.service.j a;
        final /* synthetic */ g b;

        d(g r1, com.yy.hiyo.channel.base.service.j r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(String r1, int r2, String r3, Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(String r3, ChannelDetailInfo r4) {
            com.yy.base.logger.m.l("FTVoice ChannelMiniController", "updateChannelView fetchChannelDetailInfo success", new Object[0]);
            if (g.NO(this.b, this.a, r4) == true) goto L8;
            f0 r5 = g.OO(this.b);
            if (r5 == null) goto L9;
            long r6 = r5.b();
            g.PO(this.b, r6);
            return;
        L9:
            return;
        }
    }

    class e implements com.yy.appbase.service.callback.t {
        final /* synthetic */ long a;
        final /* synthetic */ g b;

        e(g r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@NonNull String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NonNull List<UserInfoKS> r6) {
            if (g.OO(this.b) != null) goto L5;
            return;
        L5:
            if (g.OO(this.b).b() == this.a) goto L7;
            return;
        L7:
            if (r6.isEmpty() == true) goto L12;
            g.BO(this.b, this.a, r6.get(0));
            return;
        }
    }

    class f implements com.yy.hiyo.channel.base.callback.d {
        final /* synthetic */ g a;

        f(g r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.callback.d
        public void a(boolean r1, boolean r2) {
            if (r1 == true) goto L4;
            return;
        L4:
            if (g.CO(this.a) != null) goto L12;
            g.DO(this.a);
            if (g.OO(this.a) != null) goto L8;
            return;
        L8:
            if (p1.G(g.OO(this.a).a()) == true) goto L10;
            return;
        L10:
            if (com.yy.base.env.a.e() == true) goto L17;
            g.EO(this.a).b(g.OO(this.a).a());
            return;
        L17:
            return;
        L12:
            g.CO(this.a).a();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.mini.g$g, reason: collision with other inner class name */
    class C1419g implements DefaultWindow.a {
        final /* synthetic */ g a;

        C1419g(g r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void b(AbstractWindow r1) {
            com.yy.framework.core.ui.q.c(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void c(AbstractWindow r1) {
            com.yy.framework.core.ui.q.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void d(boolean r1, int r2, int r3, int r4, int r5) {
            com.yy.framework.core.ui.q.g(this, r1, r2, r3, r4, r5);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void e(DefaultWindow r2) {
            g.FO(this.a, r2);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void f(DefaultWindow r1) {
            com.yy.framework.core.ui.q.f(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void h(AbstractWindow r1) {
            com.yy.framework.core.ui.q.e(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void i(AbstractWindow r1) {
            com.yy.framework.core.ui.q.h(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void l(DefaultWindow r1) {
            com.yy.framework.core.ui.q.k(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void n(DefaultWindow r1) {
            com.yy.framework.core.ui.q.d(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void p(DefaultWindow r1) {
            com.yy.framework.core.ui.q.b(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void q(AbstractWindow r1) {
            com.yy.framework.core.ui.q.j(this, r1);
        }
    }

    static {
        int r0 = w0.j(com.yy.base.g.b) - w0.d(98.0f);
        l = r0;
        m = w0.j(com.yy.base.g.b) - w0.d(118.0f);
        int r1 = (w0.g(com.yy.base.g.b) - w0.d(220.0f)) - SystemUtils.m(com.yy.base.g.b);
        n = r1;
        o = new u(r0, r1, x0.d(R.dimen.channel_mini_video_width), x0.d(R.dimen.channel_mini_video_height));
    }

    public g(com.yy.framework.core.m r3) {
        super(r3);
        this.k = new a(this);
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "ChannelMiniController init", new Object[0]);
        pP(getEnvironment().k2());
        QO();
        registerMessage(com.yy.hiyo.channel.cbase.d.A);
        z.i().p(com.yy.framework.core.e.e, this);
        z.i().p(com.yy.hiyo.channel.cbase.module.radio.c.b, this);
        z.i().p(a0.Q, this);
        z r4 = z.i();
        com.yy.hiyo.multivideo.d r0 = com.yy.hiyo.multivideo.d.a;
        r4.p(r0.a(), this);
        z.i().p(r0.b(), this);
        z.i().p(com.yy.hiyo.channel.cbase.module.radio.c.c, this);
        z.i().p(com.yy.hiyo.multivideo.d.c(), this);
    }

    static /* synthetic */ void AO(g r0, com.yy.hiyo.channel.base.service.j r1) {
        r0.nP(r1);
    }

    private void AP(String r4) {
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "updateNormalMiniCover: " + r4, new Object[0]);
        MiniViewNew r0 = this.b;
        if (r0 != null) goto L5;
    L7:
        MiniView r1 = this.a;
        if (r1 == null) goto L11;
        r1.setCover(r4);
        return;
    L11:
        return;
    L5:
        if (this.c == null) goto L7;
        r0.setCover(r4);
        com.yy.base.imageloader.g.Q(this.c, r4 + x1.s(75));
        goto L7
    }

    static /* synthetic */ void BO(g r0, long r1, UserInfoKS r3) {
        r0.zP(r1, r3);
    }

    private void BP() {
        if (this.g != null) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).tm(this.g.a());
        if (r0 != null) goto L8;
        return;
    L8:
        ChannelPluginData r1 = r0.R2().yf();
        boolean r3 = false;
        if (r1 != null) goto L11;
    L19:
        this.g.e(-1);
        SeatData r2 = r0.T2().g6();
        if (r3 == true) goto L32;
        if (r2 != null) goto L23;
        return;
    L23:
        if (r2.hasUserInSeat() == false) goto L34;
        m1 r4 = r2.getSeatByIndex(1);
        if (r4 == null) goto L35;
        long r5 = r4.b;
        if (r5 > 0) goto L29;
        return;
    L29:
        if (r5 == this.g.b()) goto L37;
        this.g.e(r4.b);
        return;
    L37:
        return;
    L35:
        return;
    L34:
        return;
    L32:
        return;
    L11:
        if (r1.getMode() != 16) goto L13;
        boolean r6 = true;
    L14:
        if (r6 == false) goto L16;
        r3 = r6;
        goto L19
    L16:
        if (r1.getMode() != 17) goto L19;
        r3 = true;
        goto L19
    L13:
        r6 = false;
        goto L14
    }

    static /* synthetic */ l CO(g r0) {
        return r0.h;
    }

    static /* synthetic */ void DO(g r0) {
        r0.fP();
    }

    static /* synthetic */ FollowRecommendMgr EO(g r0) {
        return r0.TO();
    }

    static /* synthetic */ void FO(g r0, DefaultWindow r1) {
        r0.tP(r1);
    }

    static /* synthetic */ void GO(g r0) {
        r0.qP();
    }

    static /* synthetic */ MiniView HO(g r0) {
        return r0.a;
    }

    static /* synthetic */ void IO(g r0) {
        r0.gP();
    }

    static /* synthetic */ MiniViewNew JO(g r0) {
        return r0.b;
    }

    static /* synthetic */ MiniViewNew KO(g r0, MiniViewNew r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ CircleImageView LO(g r0) {
        return r0.c;
    }

    static /* synthetic */ CircleImageView MO(g r0, CircleImageView r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ boolean NO(g r0, com.yy.hiyo.channel.base.service.j r1, ChannelDetailInfo r2) {
        return r0.mP(r1, r2);
    }

    static /* synthetic */ f0 OO(g r0) {
        return r0.g;
    }

    static /* synthetic */ void PO(g r0, long r1) {
        r0.xP(r1);
    }

    private void QO() {
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "addWindowMonitor", new Object[0]);
        C1419g r0 = new C1419g(this);
        this.f = r0;
        DefaultWindow.addGlobalMonitor(r0);
    }

    private void RO() {
        if (this.a == null) goto L15;
        Object r0 = sendMessageSync(com.yy.hiyo.channel.cbase.d.I);
        if (r0 != null) goto L7;
    L10:
        Object r1 = sendMessageSync(com.yy.hiyo.channel.cbase.d.f930J);
        if ((r1 instanceof Drawable) == false) goto L13;
        YYFrameLayout r2 = this.a.getVideoContainer();
        r2.setBackgroundDrawable((Drawable) r1);
    L14:
        MiniView r3 = this.a;
        int r4 = 2;
    L9:
        r3.setMiniViewType(r4);
        return;
    L13:
        this.a.getVideoContainer().setBackgroundResource(R.color.color_d8d8d8);
        goto L14
    L7:
        if (((Integer) r0).intValue() != 1) goto L10;
        r3 = this.a;
        r4 = 3;
        goto L9
    }

    private k SO() {
        if (this.i != null) goto L6;
        this.i = new k(getServiceManager(), this.mEnvironment, this.mDialogLinkManager);
    L6:
        return this.i;
    }

    private FollowRecommendMgr TO() {
        if (this.j != null) goto L6;
        this.j = new FollowRecommendMgr();
    L6:
        return this.j;
    }

    private void UO(String r5) {
        Object r0 = v.r().i(com.yy.appbase.a.d.j);
        Object[] r1 = new Object[3];
        r1[0] = r5;
        r1[1] = r0;
        f0 r2 = this.g;
        if (r2 == null) goto L5;
        String r3 = r2.a();
    L6:
        r1[2] = r3;
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "update channel:%s, sub:%s, curMini:%s", r1);
        f0 r4 = this.g;
        if (r4 != null) goto L9;
    L13:
        com.yy.hiyo.channel.base.service.j r6 = ((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).tm(r5);
        ChannelDetailInfo r7 = null;
        if (r6 == null) goto L16;
        r7 = r6.x().U5(null);
    L16:
        if (r7 != null) goto L18;
        return;
    L18:
        if (r7.baseInfo == null) goto L22;
        Q3();
        kP();
        r6.T2().o2(this);
        r6.R2().Y2(this);
        this.g = new f0(r5, r7.baseInfo.ownerUid);
        BP();
        QO();
        return;
    L22:
        return;
    L9:
        if ((r0 instanceof String) == false) goto L13;
        if (p1.m((String) r0, r4.a()) == false) goto L13;
        return;
    L5:
        r3 = "";
        goto L6
    }

    private void VO(String r4) {
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "exit channel:%s", new Object[]{r4});
        f0 r0 = this.g;
        if (r0 != null) goto L5;
    L7:
        com.yy.hiyo.channel.base.service.j r5 = ((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).tm(r4);
        if (r5 == null) goto L11;
        r5.T2().Q6(this);
        r5.R2().k1(this);
        return;
    L11:
        return;
    L5:
        if (p1.k(r0.a(), r4) == false) goto L7;
        Q3();
        kP();
        this.g = null;
        hP();
        goto L7
    }

    private void WO(boolean r3) {
        if (r3 == false) goto L22;
        Object r4 = sendMessageSync(com.yy.hiyo.channel.cbase.d.K);
        if (r4 != null) goto L6;
        return;
    L6:
        if (this.a == null) goto L26;
        View r5 = (View) r4;
        if (((Boolean) sendMessageSync(com.yy.hiyo.channel.cbase.d.H)).booleanValue() == false) goto L10;
        f0 r0 = this.g;
        if (r0 != null) goto L17;
        long r1 = 0;
    L18:
        XO(r1);
        ViewGroup.LayoutParams r2 = new ViewGroup.LayoutParams(-1, -1);
        if (r5.getParent() == null) goto L21;
        com.yy.framework.extension.d.a(r5);
    L21:
        com.yy.weight.span.d r6 = (com.yy.weight.span.d) sendMessageSync(com.yy.hiyo.channel.cbase.d.D);
        this.a.getVideoContainer().addView(r5, r2);
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "add radio mini view", new Object[0]);
        RO();
        return;
    L17:
        r1 = r0.b();
        goto L18
    L10:
        if (com.yy.base.taskexecutor.u.O() == false) goto L12;
        sP();
        return;
    L12:
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.channel.module.mini.b(this));
        return;
    L26:
        return;
    L22:
        sP();
    }

    private void XO(long r1) {
        if (com.yy.base.taskexecutor.u.O() == false) goto L5;
        RO();
        return;
    L5:
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.channel.module.mini.f(this));
    }

    private boolean YO(DefaultWindow r2) {
        if (r2 != null) goto L6;
        return false;
    L6:
        return p1.k(r2.getName(), "ChangeRoomLoadingWindow");
    }

    private /* synthetic */ void ZO() {
        sP();
    }

    private /* synthetic */ void aP() {
        RO();
    }

    private /* synthetic */ void bP() {
        RO();
    }

    private /* synthetic */ void cP() {
        RO();
    }

    private /* synthetic */ void dP() {
        sP();
    }

    private /* synthetic */ void eP() {
        MiniView r0 = this.a;
        if (r0 == null) goto L6;
        r0.u0();
        return;
    }

    private void fP() {
        if (this.g != null) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "exitRoom", new Object[0]);
        Bundle r0 = new Bundle();
        r0.putInt("channel_exit_type", 1);
        Message r1 = new Message();
        r1.what = com.yy.appbase.a.d.g;
        r1.arg1 = -1;
        r1.arg2 = -1;
        r1.obj = this.g.a();
        r1.setData(r0);
        sendMessage(r1);
        this.h = null;
        hP();
    }

    private void gP() {
        MiniView r0 = this.a;
        if (r0 == null) goto L5;
        r0.v0();
        this.d.t(this.a);
        this.a = null;
    L5:
        ((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).tm(this.g.a()).R2().k1(this.k);
    }

    private void hP() {
    }

    private void iP() {
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "hideMiniUi", new Object[0]);
        if (this.g.c() == true) goto L5;
        return;
    L5:
        if (this.b == null) goto L9;
        ((com.yy.hiyo.mixmodule.base.minilist.b) getServiceManager().U(com.yy.hiyo.mixmodule.base.minilist.b.class)).yJ(9);
        this.b = null;
        this.c = null;
        return;
    }

    private void jP() {
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "hideMiniUi", new Object[0]);
        if (this.g.c() == false) goto L6;
        oP(false);
        z.i().l(com.yy.framework.core.y.b(v2.c, this.g));
        gP();
        return;
    }

    private void kP() {
        DefaultWindow.removeGlobalMonitor(this.f);
    }

    private boolean mP(com.yy.hiyo.channel.base.service.j r8, ChannelDetailInfo r9) {
        if (r8.R2().yf().mode != 1) goto L14;
        CircleImageView r6 = this.c;
        if (r6 == null) goto L7;
        com.yy.hiyo.channel.base.utils.a r1 = com.yy.hiyo.channel.base.utils.a.a;
        ChannelInfo r10 = r9.baseInfo;
        r1.b(r10.version, r10.avatar, r10.ownerUid, r6);
    L7:
        MiniViewNew r11 = this.b;
        if (r11 == null) goto L10;
        r11.setChannelCover(r9);
        this.b.setChannelInfo(r9.baseInfo);
    L10:
        MiniView r12 = this.a;
        if (r12 == null) goto L13;
        ChannelInfo r13 = r9.baseInfo;
        r12.o0(r13.avatar, r13.version, r13.ownerUid);
    L13:
        return true;
    L14:
        MiniViewNew r14 = this.b;
        if (r14 == null) goto L18;
        r14.setChannelInfo(r9.baseInfo);
    L18:
        if (wP() == false) goto L21;
        return true;
    L21:
        if (TextUtils.isEmpty(r9.baseInfo.roomAvatar) == true) goto L24;
        AP(r9.baseInfo.roomAvatar);
        return true;
    L24:
        return false;
    }

    private void nP(com.yy.hiyo.channel.base.service.j r3) {
        if (r3.R2().yf().mode != 19) goto L7;
        if (vP(r3) == true) goto L7;
    L8:
        yP(r3);
        return;
    L7:
        if (r3.R2().yf().mode != 19) goto L8;
    }

    private void oP(boolean r6) {
        f0 r0 = this.g;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.c() != r6) goto L8;
        return;
    L8:
        com.yy.hiyo.channel.base.service.j r1 = ((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).tm(this.g.a());
        Object[] r2 = new Object[3];
        r2[0] = Boolean.valueOf(r6);
        Boolean r3 = null;
        if (r1 == null) goto L11;
        String r4 = r1.e();
    L12:
        r2[1] = r4;
        if (r1 == null) goto L15;
        r3 = Boolean.valueOf(r1.y());
    L15:
        r2[2] = r3;
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "setMinimize %b, cid: %s, isJoined: %b", r2);
        com.yy.base.env.l.b0(this.g.a(), r6);
        this.g.d(r6);
        SO().h(r6);
        if (r1 != null) goto L18;
        return;
    L18:
        if (r1.y() == false) goto L24;
        if (r6 == false) goto L21;
        com.yy.hiyo.channel.module.main.web.c.a.i(r1);
        return;
    L21:
        com.yy.hiyo.channel.module.main.web.c.a.h(r1);
        return;
    L24:
        return;
    L11:
        r4 = null;
        goto L12
    }

    private void pP(com.yy.framework.core.ui.f r4) {
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "setWindowManager %s", new Object[]{r4});
        this.d = r4;
    }

    private void qP() {
        if (this.a != null) goto L5;
        return;
    L5:
        Object r0 = sendMessageSync(com.yy.hiyo.channel.b.e);
        if ((r0 instanceof com.yy.hiyo.multivideo.c) == false) goto L31;
        com.yy.hiyo.multivideo.c r1 = (com.yy.hiyo.multivideo.c) r0;
        View r2 = r1.a();
        View r3 = r1.b();
        if (r2 == null) goto L29;
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "showMultiVideoView", new Object[0]);
        this.a.setMiniViewType(4);
        this.a.t0(Math.min(o.a, m), o.b);
        this.d.a(this.a);
        float r4 = (r2.getWidth() * 1.0f) / r2.getHeight();
        int r5 = w0.d(82.0f);
        if (r4 > 0.0f) goto L12;
        int r6 = w0.d(114.0f);
    L14:
        if (r2.getParent() != null) goto L16;
    L18:
        ConstraintLayout.LayoutParams r7 = (ConstraintLayout.LayoutParams) this.a.getMultiVideoContainer().getLayoutParams();
        ((ViewGroup.MarginLayoutParams) r7).width = r5;
        ((ViewGroup.MarginLayoutParams) r7).height = r6;
        this.a.getMultiVideoContainer().setLayoutParams(r7);
        this.a.getMultiVideoContainer().addView(r2, new ViewGroup.LayoutParams(-1, -1));
        if (r3 != null) goto L21;
    L26:
        Object r8 = sendMessageSync(com.yy.hiyo.channel.b.f);
        if ((r8 instanceof Integer) == false) goto L32;
        this.a.w0(((Integer) r8).intValue());
        return;
    L32:
        return;
    L21:
        if (r3.getParent() != null) goto L23;
    L25:
        this.a.getMultiVideoAudioSeatContainer().addView(r3, new ViewGroup.LayoutParams(-1, -2));
        goto L26
    L23:
        if ((r3.getParent() instanceof ViewGroup) == false) goto L25;
        ((ViewGroup) r3.getParent()).removeView(r3);
        goto L25
    L16:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L18;
        ((ViewGroup) r2.getParent()).removeView(r2);
        goto L18
    L12:
        r6 = (int) (r5 / r4);
        goto L14
    L29:
        MiniView r9 = this.a;
        u r10 = o;
        r9.t0(r10.a, r10.b);
        this.d.a(this.a);
        sP();
        return;
    }

    private void sP() {
        if (this.a != null) goto L5;
        return;
    L5:
        if (this.g == null) goto L15;
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).tm(this.g.a());
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "showNormalView cid: %s, channel: %s", new Object[]{this.g.a(), r0});
        if (r0 != null) goto L9;
        return;
    L9:
        if (r0.R2().yf().mode != 1) goto L11;
        this.a.setMiniViewType(1);
    L12:
        nP(r0);
        return;
    L11:
        this.a.setMiniViewType(0);
        this.a.post(new com.yy.hiyo.channel.module.mini.a(this));
        goto L12
    }

    public static /* synthetic */ void tO(g r0) {
        r0.cP();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void tP(DefaultWindow r6) {
        if (this.g == null) goto L93;
        if (r6 == 0) goto L100;
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "WindowMonitor onShown %s", new Object[]{r6.getName()});
        if (p1.k(r6.getName(), "ChannelWindow") == true) goto L14;
        if (this.d.k("ChannelWindow") == true) goto L14;
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "channel window had exit, %s", new Object[]{"ChannelWindow"});
        if (this.g.c() == true) goto L14;
        rP();
    L14:
        if ((r6 instanceof com.yy.appbase.room.b) == false) goto L18;
        if (((com.yy.appbase.room.b) r6).s7() == false) goto L18;
    L90:
        if (this.g.c() == false) goto L99;
        Q3();
        return;
    L99:
        return;
    L18:
        if ((r6 instanceof AddMusicWindow) == true) goto L90;
        if ((r6 instanceof PlaylistWindow) == true) goto L90;
        if ((r6 instanceof SearchMusicWindow) == true) goto L90;
        if ((r6 instanceof com.yy.hiyo.channel.cbase.module.ktv.base.e) == true) goto L90;
        if ((r6 instanceof ChannelThemeWindow) == true) goto L90;
        if ((r6 instanceof FamilyMemberWindow) == true) goto L90;
        if ((r6 instanceof FamilyEditMemberWindow) == true) goto L90;
        if ((r6 instanceof InActivityWindow) == true) goto L90;
        if ((r6 instanceof ChannelThemeMineWindow) == true) goto L90;
        if ((r6 instanceof com.yy.hiyo.channel.cbase.module.ktv.base.f) == true) goto L90;
        if ((r6 instanceof com.yy.hiyo.channel.cbase.module.ktv.base.d) == true) goto L90;
        if ((r6 instanceof com.yy.hiyo.channel.cbase.module.ktv.base.a) == false) goto L44;
        if (((com.yy.hiyo.channel.cbase.module.ktv.base.a) r6).B1() == true) goto L90;
    L44:
        if ((r6 instanceof ChannelWindow) == false) goto L48;
        if (p1.k(((ChannelWindow) r6).getCoexistenceVoiceChannel(), this.g.a()) == false) goto L90;
    L48:
        if (p1.k(r6.getName(), "RechargeWebWindow") == true) goto L90;
        if (p1.k(r6.getName(), "Game") == true) goto L90;
        if (p1.k(r6.getName(), "MicUpResultWindow") == true) goto L90;
        if (p1.k(r6.getName(), "MicUpGuideWindow") == true) goto L90;
        boolean r0 = r6 instanceof IWebUi;
        if (r0 == false) goto L62;
        if (r6.isTransparent() == false) goto L62;
        if ((this.d.h(r6) instanceof ChannelWindow) == true) goto L90;
    L62:
        if ((r6 instanceof WebWindow) == true) goto L64;
    L65:
        boolean r1 = r6 instanceof WebWindowNew;
        if (r1 == true) goto L68;
    L71:
        if (r1 == false) goto L76;
        if (((WebWindowNew) r6).getWebUi().getWebEnvSettings().hideMinimizedRoomPanel == true) goto L90;
    L76:
        if (this.g.c() == true) goto L94;
        if (r0 == false) goto L87;
        if (r6.isTransparent() == true) goto L81;
    L82:
        IWebUi r2 = (IWebUi) r6;
        if (r2.getWebEnvSettings() == null) goto L87;
        if (r2.getWebEnvSettings().isTransparentBg() == false) goto L87;
        return;
    L81:
        if (r6.isSingleTop() == true) goto L82;
        return;
    L87:
        if (YO(r6) == true) goto L97;
        rP();
        return;
    L97:
        return;
    L94:
        return;
    L68:
        if (((WebWindowNew) r6).isTransparent() == false) goto L71;
        if ((this.d.h(r6) instanceof ChannelWindow) == true) goto L90;
    L64:
        if (((WebWindow) r6).getWebEnvSettings().hideMinimizedRoomPanel == true) goto L90;
    L100:
        return;
    }

    public static /* synthetic */ void uO(g r0) {
        r0.aP();
    }

    public static /* synthetic */ void vO(g r0) {
        r0.bP();
    }

    private boolean vP(com.yy.hiyo.channel.base.service.j r5) {
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "updateChannelView", new Object[0]);
        if (r5 != null) goto L5;
        return false;
    L5:
        com.yy.hiyo.channel.base.service.plugin.a r6 = r5.R2();
        if (r6 != null) goto L8;
        return false;
    L8:
        String r7 = r6.yf().getPluginId();
        if (p1.E(r7) == false) goto L11;
        return false;
    L11:
        com.duowan.hago.virtualscenelist.base.c r1 = (com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class);
        if (r1 != null) goto L14;
        return false;
    L14:
        String r8 = r1.rF(r7);
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "update3DPartyCover gameId: " + r8, new Object[0]);
        com.yy.hiyo.game.service.i r2 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r2 != null) goto L17;
        return false;
    L17:
        Iterator<GameInfo> r3 = r2.get3DSceneGameInfoList().iterator();
    L19:
        if (r3.hasNext() == false) goto L24;
        GameInfo r4 = r3.next();
        if (r4.gid.equals(r8) == false) goto L19;
        AP(r4.getIconUrl());
        return true;
    L24:
        return false;
    }

    public static /* synthetic */ void wO(g r0) {
        r0.eP();
    }

    private boolean wP() {
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "updateRoomView", new Object[0]);
        if (this.g != null) goto L5;
        return false;
    L5:
        ChannelDetailInfo r1 = ((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).tm(this.g.a()).x().a1();
        if (r1 != null) goto L8;
        return false;
    L8:
        if ("hago.amongus".equals(r1.baseInfo.source) == false) goto L14;
        MiniView r2 = this.a;
        if (r2 == null) goto L15;
        r2.setAvatarLocal(R.drawable.icon_among_us_robot);
        return true;
    L15:
        return false;
    L14:
        return false;
    }

    public static /* synthetic */ void xO(g r0) {
        r0.dP();
    }

    private void xP(long r3) {
        g0 r0 = (g0) ServiceManagerProxy.getService(g0.class);
        zP(r3, r0.u3(r3));
        r0.EB(r3, new e(this, r3));
    }

    public static /* synthetic */ void yO(g r0) {
        r0.ZO();
    }

    private void yP(com.yy.hiyo.channel.base.service.j r4) {
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "updateChannelView", new Object[0]);
        r4.x().zb(new d(this, r4));
    }

    static /* synthetic */ void zO(g r0, boolean r1) {
        r0.WO(r1);
    }

    private void zP(long r4, UserInfoKS r6) {
        if (r6 == null) goto L12;
        MiniViewNew r0 = this.b;
        if (r0 != null) goto L6;
    L8:
        MiniView r1 = this.a;
        if (r1 == null) goto L13;
        r1.n0(r6.avatar, r4);
        return;
    L13:
        return;
    L6:
        if (this.c == null) goto L8;
        r0.w3(r6.avatar, r4);
        com.yy.base.imageloader.g.Q(this.c, r6.avatar + x1.s(75));
        goto L8
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a.b
    public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, x r3) {
        com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.module.mini.m
    public void P() {
        k r0 = SO();
        f r1 = new f(this);
        f0 r2 = this.g;
        if (r2 != null) goto L5;
        String r3 = "";
    L6:
        r0.m(r1, null, r3);
        if (this.g == null) goto L16;
        com.yy.hiyo.channel.base.service.j r4 = ((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).tm(this.g.a());
        if (r4 != null) goto L11;
        return;
    L11:
        if (r4.R2() != null) goto L13;
        return;
    L13:
        if (r4.R2().yf() == null) goto L19;
        RoomTrack.INSTANCE.smallIconCloseNewClick(r4.e(), r4.R2().yf().getPluginId());
        return;
    L19:
        return;
    L16:
        return;
    L5:
        r3 = r2.a();
        goto L6
    }

    @Override // com.yy.hiyo.channel.module.mini.m
    public void Q3() {
        if (this.g != null) goto L5;
        return;
    L5:
        iP();
        jP();
    }

    @Override // com.yy.hiyo.channel.module.mini.m
    public void ah() {
        f0 r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        boolean r3 = false;
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "showMiniUi mRoomMiniView %s, cid: %s", new Object[]{this.a, r0.a()});
        oP(true);
        z.i().l(com.yy.framework.core.y.b(v2.c, this.g));
        if (this.a != null) goto L26;
        MiniView r1 = new MiniView(com.yy.base.g.b);
        this.a = r1;
        r1.setPresenter(this);
        this.a.setRoomId(this.g.a());
        if (this.g == null) goto L25;
        com.yy.hiyo.channel.base.service.j r2 = ((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).tm(this.g.a());
        if (r2.t3().N() == false) goto L12;
        MiniView r4 = this.a;
        u r5 = o;
        r4.t0(r5.a, r5.b);
        this.d.a(this.a);
        sP();
    L21:
        if (r2.R2() != null) goto L23;
        return;
    L23:
        if (r2.R2().yf() == null) goto L29;
        RoomTrack.INSTANCE.smallIconShowMiniView(r2.e(), r2.R2().yf().getPluginId());
        return;
    L29:
        return;
    L12:
        d0 r6 = (d0) ServiceManagerProxy.getService(d0.class);
        if (r6 == null) goto L16;
        r3 = r6.isStreaming();
    L16:
        if (r2.R2().yf().getMode() != 15) goto L19;
        if (r3 == true) goto L19;
        com.yy.base.taskexecutor.u.W(new b(this));
    L19:
        MiniView r7 = this.a;
        u r8 = o;
        r7.t0(r8.a, r8.b);
        this.d.a(this.a);
        r2.R2().Y2(this.k);
        WO(r2.R2().yf().isVideoMode());
        goto L21
    L25:
        MiniView r9 = this.a;
        u r10 = o;
        r9.t0(r10.a, r10.b);
        this.d.a(this.a);
        sP();
        return;
    L26:
        com.yy.base.logger.m.w("FTVoice ChannelMiniController", "showMiniUi 最小化已显示, 不重复执行", new Object[0]);
    }

    @Override // com.yy.hiyo.channel.module.mini.m
    public void b1(int r4, int r5) {
        u r1 = o;
        o = new u(r4, r5, r1.c, r1.d);
    }

    @Override // com.yy.hiyo.channel.module.mini.m
    public boolean d9(String r4) {
        if (getServiceManager().U(com.yy.hiyo.channel.base.l.class) != null) goto L5;
        return false;
    L5:
        com.yy.hiyo.channel.base.service.j r5 = ((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).tm(r4);
        if (r5 != null) goto L8;
    L12:
        return false;
    L8:
        if (r5.v() == null) goto L12;
        return ((Boolean) r5.v().getExtra("create_mini_window", Boolean.FALSE)).booleanValue();
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a.b
    public void fh(String r1, ChannelPluginData r2) {
    }

    @Override // com.yy.hiyo.channel.module.mini.m
    public u getLocation() {
        return o;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r4) {
        super.handleMessage(r4);
        int r0 = r4.what;
        if (r0 != com.yy.framework.core.d.ADD_EXIT_CHANNEL_INTERCEPTOR) goto L8;
        Object r5 = r4.obj;
        if ((r5 instanceof l) == false) goto L45;
        this.h = (l) r5;
        return;
    L45:
        return;
    L8:
        if (r0 != com.yy.framework.core.d.REAL_EXIT_CHANNEL) goto L11;
        fP();
        return;
    L11:
        if (r0 != com.yy.framework.core.d.SHOW_MINI_EXIT_CHANNEL_DIALOG) goto L27;
        Object r1 = r4.obj;
        EnterParam r2 = null;
        if ((r1 instanceof com.yy.hiyo.channel.base.callback.d) == false) goto L15;
        com.yy.hiyo.channel.base.callback.d r3 = (com.yy.hiyo.channel.base.callback.d) r1;
    L17:
        if (r4.getData() == null) goto L21;
        Serializable r6 = r4.getData().getSerializable("enter_param");
        if ((r6 instanceof EnterParam) == false) goto L21;
        r2 = (EnterParam) r6;
    L21:
        k r7 = SO();
        f0 r8 = this.g;
        if (r8 != null) goto L24;
        String r9 = "";
    L25:
        r7.m(r3, r2, r9);
        return;
    L24:
        r9 = r8.a();
        goto L25
    L15:
        r3 = null;
        goto L17
    L27:
        if (r0 != com.yy.hiyo.channel.cbase.d.u) goto L35;
        Object r10 = r4.obj;
        if ((r10 instanceof String) == false) goto L31;
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "update channelInfo:%s", new Object[]{(String) r10});
        UO((String) r4.obj);
    L31:
        DefaultWindow.a r11 = this.f;
        if (r11 == null) goto L49;
        r11.e((DefaultWindow) this.d.f());
        return;
    L49:
        return;
    L35:
        if (r0 != com.yy.hiyo.channel.cbase.d.A) goto L40;
        if ((getCurrentWindow() instanceof DefaultWindow) == false) goto L51;
        tP((DefaultWindow) getCurrentWindow());
        return;
    L51:
        return;
    L40:
        if (r0 == com.yy.hiyo.channel.cbase.d.Q) goto L42;
        return;
    L42:
        if (com.yy.base.env.a.e() == true) goto L54;
        TO().c((String) r4.obj);
        return;
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r3) {
        if (r3.what != com.yy.hiyo.channel.b.t) goto L11;
        f0 r4 = this.g;
        if (r4 != null) goto L9;
        return Boolean.FALSE;
    L9:
        return Boolean.valueOf(r4.c());
    L11:
        return super.handleMessageSync(r3);
    }

    public void lP() {
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "resumeAnim", new Object[0]);
        MiniView r0 = this.a;
        if (r0 == null) goto L6;
        r0.u0();
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a.b
    public /* synthetic */ void n9(String r1, boolean r2) {
        com.yy.hiyo.channel.base.service.plugin.b.d(this, r1, r2);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r5) {
        int r0 = r5.a;
        if (r0 != com.yy.framework.core.e.e) goto L9;
        if (((Boolean) r5.b).booleanValue() == false) goto L7;
        lP();
        return;
    L7:
        uP();
        return;
    L9:
        if (r0 != com.yy.appbase.notify.a.H) goto L14;
        Object r6 = r5.b;
        if ((r6 instanceof String) == false) goto L74;
        UO((String) r6);
        return;
    L74:
        return;
    L14:
        if (r0 != com.yy.appbase.notify.a.I) goto L19;
        Object r7 = r5.b;
        if ((r7 instanceof String) == false) goto L76;
        VO((String) r7);
        return;
    L76:
        return;
    L19:
        if (r0 != a0.Q) goto L22;
        Q3();
        return;
    L22:
        if (r0 != com.yy.hiyo.channel.cbase.module.radio.c.c) goto L31;
        if (this.g != null) goto L27;
        return;
    L27:
        if (((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).tm(this.g.a()) != null) goto L29;
        return;
    L29:
        WO(true);
        return;
    L31:
        if (r0 != com.yy.hiyo.channel.cbase.module.radio.c.f) goto L38;
        if (this.g != null) goto L35;
        return;
    L35:
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "N_VIDEO_STREAM_START", new Object[0]);
        Runnable r8 = new com.yy.hiyo.channel.module.mini.c(this);
    L36:
        com.yy.base.taskexecutor.u.W(r8);
        return;
    L38:
        if (r0 != com.yy.hiyo.channel.cbase.module.radio.c.d) goto L53;
        if (this.g != null) goto L42;
        return;
    L42:
        Object r9 = sendMessageSync(com.yy.hiyo.channel.cbase.d.G);
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "N_VIDEO_STREAM_SIZE_CHANGED " + r9, new Object[0]);
        if ((r9 instanceof Boolean) == false) goto L51;
        boolean r10 = ((Boolean) r9).booleanValue();
        if (this.a == null) goto L51;
        com.yy.weight.span.d r1 = (com.yy.weight.span.d) sendMessageSync(com.yy.hiyo.channel.cbase.d.D);
        if (r10 == false) goto L49;
        MiniView r11 = this.a;
        float r2 = r1.a;
        float r3 = 2.0f;
    L50:
        r11.setVideoRatio((r2 * r3) / r1.b);
        goto L51
    L49:
        r11 = this.a;
        r2 = r1.a;
        r3 = 1.0f;
    L51:
        r8 = new com.yy.hiyo.channel.module.mini.d(this);
        goto L36
    L53:
        if (r0 != com.yy.hiyo.channel.cbase.module.radio.c.g) goto L65;
        if (this.g != null) goto L57;
        return;
    L57:
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "N_VIDEO_STREAM_STOP", new Object[0]);
        if ((sendMessageSync(com.yy.hiyo.channel.cbase.d.f930J) instanceof Drawable) == false) goto L61;
        RO();
        return;
    L61:
        if (com.yy.base.taskexecutor.u.O() == false) goto L63;
        sP();
        return;
    L63:
        r8 = new com.yy.hiyo.channel.module.mini.e(this);
        goto L36
    L65:
        if (r0 == com.yy.hiyo.multivideo.d.c()) goto L67;
        return;
    L67:
        if (this.a == null) goto L84;
        Object r12 = sendMessageSync(com.yy.hiyo.channel.b.f);
        if ((r12 instanceof Integer) == false) goto L85;
        this.a.w0(((Integer) r12).intValue());
        return;
    L85:
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(List<m1> r1) {
        BP();
    }

    @Override // com.yy.hiyo.channel.module.mini.m
    public void pB() {
        if (this.g != null) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "enterRoom", new Object[0]);
        sendMessage(com.yy.appbase.a.d.a, -1, -1, this.g.a());
        if (this.g == null) goto L17;
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).tm(this.g.a());
        if (r0 != null) goto L10;
    L14:
        if (r0 == null) goto L18;
        com.yy.hiyo.channel.ad.b.c(r0.e());
        return;
    L18:
        return;
    L10:
        if (r0.R2() == null) goto L14;
        if (r0.R2().yf() == null) goto L14;
        RoomTrack.INSTANCE.smallIconAvatarClick(r0.e(), r0.R2().yf().getPluginId());
        goto L14
    }

    @Override // com.yy.hiyo.channel.base.service.plugin.a.b
    public void q5(String r1, ChannelPluginData r2, ChannelPluginData r3) {
        BP();
    }

    public void rP() {
        if (this.g != null) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "showMiniUi showNewMiniUi", new Object[0]);
        oP(true);
        z.i().l(com.yy.framework.core.y.b(v2.c, this.g));
        if (this.b != null) goto L8;
        this.b = new MiniViewNew(this.mContext, this, this.g.a());
        this.c = new CircleImageView(this.mContext);
        int r1 = com.yy.appbase.f.e;
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(r1, r1);
        this.c.setLayoutParams(r0);
        this.c.setBorderColor(x0.b(R.color.white));
        this.c.setBorderWidth(w0.d(2.0f));
        ((com.yy.hiyo.mixmodule.base.minilist.b) getServiceManager().U(com.yy.hiyo.mixmodule.base.minilist.b.class)).es(9, new c(this));
        nP(((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).tm(this.g.a()));
        return;
    L8:
        com.yy.base.logger.m.w("FTVoice ChannelMiniController", "showMiniUi 最小化已显示, 不重复执行", new Object[0]);
    }

    @Override // com.yy.hiyo.channel.module.mini.m
    public void rt(int r2, int r3, int r4, int r5) {
        o = new u(r2, r3, r4, r5);
    }

    public void uP() {
        com.yy.base.logger.m.l("FTVoice ChannelMiniController", "stopAnim", new Object[0]);
        MiniView r0 = this.a;
        if (r0 == null) goto L6;
        r0.v0();
        return;
    }
}
