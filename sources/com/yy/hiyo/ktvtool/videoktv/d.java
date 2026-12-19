package com.yy.hiyo.ktvtool.videoktv;

import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.toast.h;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.cbase.model.bean.RoomInfo;
import com.yy.hiyo.channel.cbase.module.ktv.base.i;
import com.yy.hiyo.channel.cbase.module.ktv.base.k;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomData;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.ktvtool.base.common.g;
import com.yy.hiyo.ktvtool.panel.d0;
import com.yy.hiyo.mvp.base.x;

/* JADX INFO: loaded from: classes8.dex */
public class d extends g implements d0, com.yy.hiyo.ktvtool.base.callback.b, com.yy.hiyo.ktvtool.base.callback.c {
    private FrameLayout c;
    private e0 d;
    private VideoKTVPanelManager f;
    private boolean g;
    private boolean h;
    private String i;
    private long j;
    private String k;
    private boolean l;
    private long m;
    private com.yy.hiyo.channel.cbase.module.ktv.base.g n;
    private x o;
    private VideoKTVLyricViewModel p;
    private com.yy.hiyo.channel.cbase.module.ktv.room.a<com.yy.hiyo.channel.cbase.module.ktv.bean.b> q;
    com.yy.hiyo.ktvtool.base.callback.g r;
    private com.yy.base.event.kvo.helper.a s;
    private com.yy.hiyo.ktvtool.base.callback.a t;

    class a implements com.yy.hiyo.ktvtool.base.callback.g {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.g
        public void a(KTVMusicInfo r5, String r6, long r7, long r9) {
            if (r5 != null) goto L6;
            m.l("KTVProgress", "songInfo null", new Object[0]);
            return;
        L6:
            m.l("KTVProgress", "currentSongId:%s, songId:%s, type:%s", new Object[]{d.m(this.a), r5.getSongId(), r6});
            if (d.m(this.a).equals(r5.getSongId()) == true) goto L9;
            return;
        L9:
            if ("Instrumental".equals(r6) == true) goto L11;
            return;
        L11:
            if (d.p(this.a) == null) goto L16;
            d.p(this.a).F(r7, r9);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.g
        public void b(KTVMusicInfo r2, String r3) {
            Object[] r4 = new Object[1];
            if (r2 != null) goto L5;
            String r5 = "unKnown";
        L6:
            r4[0] = r5;
            com.yy.base.featurelog.d.b("FTKTVPanel", "start download music and lyric resource id: %s", r4);
            return;
        L5:
            r5 = r2.getSongId();
            goto L6
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.g
        public void c(KTVMusicInfo r13, String r14, String r15) {
            if (r13 != null) goto L4;
            return;
        L4:
            KTVRoomData r0 = this.a.k().b().a().getCurrentKTVRoomData();
            if (r0 != null) goto L7;
            return;
        L7:
            KTVRoomSongInfo r1 = r0.getCurrentSongInfo();
            if (r1 != null) goto L11;
            return;
        L11:
            if (d.m(this.a).equals(r13.getSongId()) == false) goto L21;
            if (r14.equals("Instrumental") == false) goto L21;
            if (r1.getUid() != com.yy.appbase.account.b.n()) goto L21;
            com.yy.base.featurelog.d.b("FTKTVPanel", "download music success,start play uid: %s", new Object[]{Long.valueOf(r1.getUid())});
            if (this.a.k().b().c().checkInstrumentalVaild(r13) != 2) goto L19;
            this.a.k().b().e().play(d.m(this.a), this.a, 3900 - (System.currentTimeMillis() - d.o(this.a)));
            goto L21
        L19:
            this.a.T(r13.getSongId());
        L21:
            if (p1.G(r1.getResourceId()) == true) goto L23;
            return;
        L23:
            if (r1.getResourceId().equals(r13.getSongId()) == true) goto L25;
            return;
        L25:
            if (r14.equals("lyric") == false) goto L35;
            int r16 = r1.getStatus();
            if (r16 == 1) goto L30;
            if (r16 == 2) goto L30;
            return;
        L30:
            if (d.p(this.a) == null) goto L37;
            com.yy.base.featurelog.d.b("FTKTVPanel", "download mOriginSinger lyric success,start load lyric uid: %s", new Object[]{Long.valueOf(r1.getUid())});
            d.p(this.a).u(r15);
            return;
        L37:
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.g
        public void d(KTVMusicInfo r6, String r7, String r8) {
            Object[] r0 = new Object[3];
            if (r6 != null) goto L5;
            String r1 = "unKnown";
        L6:
            r0[0] = r1;
            r0[1] = r7;
            r0[2] = r8;
            com.yy.base.featurelog.d.a("FTKTVPanel", "download song id: %s,download %s error: %s", r0);
            if ("Instrumental".equals(r7) == false) goto L22;
            if (r6 != null) goto L10;
            return;
        L10:
            KTVRoomData r9 = this.a.k().b().a().getCurrentKTVRoomData();
            if (r9 != null) goto L13;
            return;
        L13:
            KTVRoomSongInfo r10 = r9.getCurrentSongInfo();
            if (r10 != null) goto L17;
            return;
        L17:
            if (d.m(this.a).equals(r6.getSongId()) == true) goto L19;
            return;
        L19:
            if (r10.getUid() != com.yy.appbase.account.b.n()) goto L24;
            com.yy.base.featurelog.d.a("FTKTVPanel", "my song download failed,terminate song", new Object[0]);
            this.a.k().b().a().terminateSong(d.m(this.a), 1, null);
            return;
        L24:
            return;
        L22:
            return;
        L5:
            r1 = r6.getSongId();
            goto L6
        }
    }

    class b implements u<Boolean> {
        final /* synthetic */ FrameLayout a;
        final /* synthetic */ d b;

        b(d r1, FrameLayout r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(Boolean r4) {
            d r0 = this.b;
            d.r(r0, r0.Kb(), r4, this.a);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(Boolean r1) {
            a(r1);
        }
    }

    class c implements h0 {
        final /* synthetic */ d a;

        c(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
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
            d.u(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.videoktv.d$d, reason: collision with other inner class name */
    class C2013d implements com.yy.hiyo.ktvtool.base.callback.e<KTVMusicInfo> {
        final /* synthetic */ KTVRoomSongInfo a;
        final /* synthetic */ d b;

        C2013d(d r1, KTVRoomSongInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.e
        public /* bridge */ /* synthetic */ void a(KTVMusicInfo r1, boolean r2) {
            b(r1, r2);
        }

        public void b(KTVMusicInfo r4, boolean r5) {
            if (this.b.k().b() == null) goto L11;
            String r6 = this.b.k().b().c().getLocalLyricFilePath(r4);
            com.yy.base.featurelog.d.b("FTKTVPanel", "onStart load lyric path: %s", new Object[]{r6});
            if (d.p(this.b) != null) goto L7;
            return;
        L7:
            if (p1.G(r6) == false) goto L9;
            d.p(this.b).u(r6);
        L9:
            d.p(this.b).N(this.b.N(), true ^ d.v(this.b), this.a);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.e
        public void onFail(String r3) {
            com.yy.base.featurelog.d.a("FTKTVPanel", "load lyric failed: %s", new Object[]{r3});
        }
    }

    class e implements com.yy.hiyo.channel.cbase.module.ktv.a<KTVMusicInfo> {
        final /* synthetic */ KTVRoomSongInfo a;
        final /* synthetic */ d b;

        e(d r1, KTVRoomSongInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(KTVMusicInfo r4) {
            String r5 = this.b.k().b().c().getLocalLyricFilePath(r4);
            if (p1.G(r5) == false) goto L8;
            if (d.p(this.b) == null) goto L8;
            d.p(this.b).u(r5);
        L8:
            if (d.p(this.b) == null) goto L11;
            d.p(this.b).N(this.b.N(), false, this.a);
            return;
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.a
        public void onFail(int r2, String r3) {
            com.yy.base.featurelog.d.a("FTKTVPlayer", "load lyric failed: %s", new Object[]{r3});
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.a
        public /* bridge */ /* synthetic */ void onSuccess(KTVMusicInfo r1) {
            a(r1);
        }
    }

    public class f implements com.yy.hiyo.ktvtool.base.inter.operator.b {
        final /* synthetic */ d a;

        public f(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.base.inter.operator.b
        public void b() {
            this.a.A();
        }

        @Override // com.yy.hiyo.ktvtool.base.inter.operator.b
        public void o(com.yy.hiyo.ktvtool.base.callback.a r2) {
            if (r2 == null) goto L5;
            d.w(this.a, r2);
            return;
        }
    }

    public d(FrameLayout r3, e0 r4, com.yy.hiyo.ktvtool.base.common.b r5) {
        super(r5);
        this.i = "";
        this.k = "";
        this.o = new x("VideoKTVPanelPresenter");
        this.q = new com.yy.hiyo.ktvtool.videoktv.c(this);
        this.r = new a(this);
        this.s = new com.yy.base.event.kvo.helper.a(this);
        this.c = r3;
        this.d = r4;
        k().b().e().registerKTVPanelUICallback(this);
        g0();
        k().b().a().registerTerminateSongNotify(this.q);
        this.o.E0(Lifecycle.Event.ON_RESUME);
        VideoKTVLyricViewModel r6 = new VideoKTVLyricViewModel(k());
        this.p = r6;
        r6.w(E()).j(this.o, new b(this, r3));
    }

    private long E() {
        return k().g().getRoomInfo().getOwnerId();
    }

    private void G(com.yy.hiyo.channel.cbase.module.ktv.bean.b r3) {
        if (r3.b() != 0) goto L8;
        VideoKTVPanelManager r0 = this.f;
        if (r0 == null) goto L9;
        r0.D(N(), r3.a());
        return;
    L9:
        return;
    }

    private Boolean I() {
        long r0 = k().g().getRoomInfo().getOwner();
        return this.p.w(r0).f();
    }

    private boolean J() {
        return k().b().getContext().a().getChannel().t3().N();
    }

    private void c0() {
        com.yy.hiyo.ktvtool.base.callback.a r0 = this.t;
        if (r0 == null) goto L5;
        r0.b();
    L5:
        A();
        k().C();
    }

    private void g0() {
        k().b().c().registerKTVDonwloadListener(this.r);
    }

    public static /* synthetic */ void l(d r0, com.yy.hiyo.channel.cbase.module.ktv.bean.b r1) {
        r0.G(r1);
    }

    private void l0() {
        f0 r0 = new f0.e().e(x0.k(R.string.content_multivideo_close_ktv_dialog)).h(x0.k(R.string.dialog_btn_no)).f(x0.k(R.string.dialog_btn_yes)).d(new c(this)).c(true).g(true).a();
        k().b().getContext().a().getDialogLinkManager().x(r0);
    }

    static /* synthetic */ String m(d r0) {
        return r0.i;
    }

    static /* synthetic */ long o(d r2) {
        return r2.j;
    }

    private void o0(KTVRoomSongInfo r6, Boolean r7, FrameLayout r8) {
        int r2 = 0;
        m.l("VideoKTVPanelPresenter", "updateContainerVisible hasLyricPermission %s", new Object[]{r7});
        if (Boolean.TRUE.equals(r7) == true) goto L5;
        r8.setVisibility(8);
        return;
    L5:
        if (N() == false) goto L7;
    L22:
        r8.setVisibility(r2);
        return;
    L7:
        if (K() == true) goto L22;
        if (d7() == true) goto L22;
        if (r6 == null) goto L15;
        if (p1.G(r6.getSongId()) == false) goto L15;
    L16:
        boolean r9 = true;
    L18:
        m.l("VideoKTVPanelPresenter", "updateContainerVisible hasLyricPermission %s, visible %b", new Object[]{r7, Boolean.valueOf(r9)});
        if (r9 == true) goto L22;
        r2 = 8;
    L15:
        if (k8() == true) goto L16;
        r9 = false;
        goto L18
    }

    static /* synthetic */ VideoKTVPanelManager p(d r0) {
        return r0.f;
    }

    static /* synthetic */ void r(d r0, KTVRoomSongInfo r1, Boolean r2, FrameLayout r3) {
        r0.o0(r1, r2, r3);
    }

    static /* synthetic */ void u(d r0) {
        r0.c0();
    }

    static /* synthetic */ boolean v(d r0) {
        return r0.l;
    }

    static /* synthetic */ com.yy.hiyo.ktvtool.base.callback.a w(d r0, com.yy.hiyo.ktvtool.base.callback.a r1) {
        r0.t = r1;
        return r1;
    }

    private void z(int r2, int r3) {
        if (r3 != 1) goto L8;
        VideoKTVPanelManager r4 = this.f;
        if (r4 == null) goto L13;
        r4.C(k().b().a().getCurrentKTVRoomData().getCurrentSongInfo().getStatus(), false);
        return;
    L13:
        return;
    L8:
        if (r3 != 2) goto L15;
        VideoKTVPanelManager r5 = this.f;
        if (r5 == null) goto L16;
        r5.C(k().b().a().getCurrentKTVRoomData().getCurrentSongInfo().getStatus(), true);
        return;
    L16:
        return;
    }

    public void A() {
        VideoKTVPanelManager r0 = this.f;
        if (r0 == null) goto L6;
        r0.l();
        return;
    }

    @Override // com.yy.hiyo.ktvtool.panel.d0
    public void A7() {
        if (k().h().a() == null) goto L6;
        k().h().a().r(1);
        k().h().a().G();
        return;
    }

    void C() {
        k().b().c().unRegisterKTVDonwloadListener(this.r);
        k().b().e().registerKTVPanelUICallback(null);
        k().b().a().unRegisterTerminateSongNotify(this.q);
    }

    public f D() {
        return new f(this);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.base.j
    public /* synthetic */ void D3() {
        i.a(this);
    }

    @Override // com.yy.hiyo.ktvtool.base.common.g, com.yy.hiyo.channel.cbase.module.ktv.base.j
    public void D6() {
        super.D6();
        this.s.a();
        C();
        VideoKTVPanelManager r0 = this.f;
        if (r0 == null) goto L5;
        r0.o();
    L5:
        FrameLayout r1 = this.c;
        if (r1 == null) goto L8;
        r1.removeAllViews();
    L8:
        this.o.E0(Lifecycle.Event.ON_DESTROY);
    }

    public void J0() {
        this.h = k().g().getRoomInfo().isRoomOwner(com.yy.appbase.account.b.n());
        this.g = k().g().getRoomInfo().isOwnerOrMaster(com.yy.appbase.account.b.n());
        VideoKTVPanelManager r0 = new VideoKTVPanelManager(this.c, this.d);
        this.f = r0;
        r0.B(this);
        this.f.L(-1);
        k().b().a().fetchKTVRoomOrderedSongList(null);
        this.s.d(k().b().a().getCurrentKTVRoomData());
        this.s.d(k().b().a().getCurrentKTVRoomData().getCurrentSongInfo());
        com.yy.hiyo.channel.cbase.channelhiido.f.a.z0(o3());
    }

    @Override // com.yy.hiyo.ktvtool.panel.d0
    public void J5() {
        com.yy.base.featurelog.d.b("FTKTVPanel", "clicked pause song", new Object[0]);
        if (N() == false) goto L5;
        k().b().e().pause();
        com.yy.hiyo.channel.cbase.channelhiido.f.a.t0();
    L5:
        VideoKTVPanelManager r1 = this.f;
        if (r1 == null) goto L8;
        r1.v(true);
    L8:
        KTVRoomData r2 = k().b().a().getCurrentKTVRoomData();
        if (r2 != null) goto L11;
        return;
    L11:
        KTVRoomSongInfo r3 = r2.getCurrentSongInfo();
        if (r3 != null) goto L14;
        return;
    L14:
        String r4 = r3.getSongId();
        com.yy.base.featurelog.d.b("FTKTVPanel", "clicked pause song id: %s", new Object[]{r4});
        if (p1.G(r4) == false) goto L18;
        k().b().a().pauseSong(r4, null);
        return;
    }

    public boolean K() {
        return this.h;
    }

    @Override // com.yy.hiyo.ktvtool.panel.d0
    public KTVRoomSongInfo Kb() {
        KTVRoomData r0 = k().b().a().getCurrentKTVRoomData();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getCurrentSongInfo();
    }

    public boolean N() {
        return k().b().a().getCurrentKTVRoomData().getCurrentSongInfo().isSinger();
    }

    @Override // com.yy.hiyo.ktvtool.panel.d0
    public boolean O8() {
        return k().b().getContext().a().getChannel().T2().Fa(com.yy.appbase.account.b.n());
    }

    public void P(KTVRoomSongInfo r5) {
        com.yy.base.featurelog.d.b("FTKTVPanel", "onClear", new Object[0]);
        KTVRoomData r1 = k().b().a().getCurrentKTVRoomData();
        if (p1.E(r5.getSongId()) == false) goto L7;
        VideoKTVPanelManager r0 = this.f;
        if (r0 == null) goto L10;
        r0.K(O8(), r1.hasCloseKTVPolicy());
    L10:
        o0(r5, I(), this.c);
        return;
    L7:
        VideoKTVPanelManager r2 = this.f;
        if (r2 == null) goto L10;
        r2.E(N(), r1.hasSkipSongPolicy(), false, r5);
        goto L10
    }

    public void Q(KTVRoomSongInfo r4) {
        com.yy.base.featurelog.d.b("FTKTVPanel", "onLoading", new Object[0]);
        if (this.f == null) goto L5;
        KTVRoomData r0 = k().b().a().getCurrentKTVRoomData();
        this.f.G(r0.hasCloseKTVPolicy());
    L5:
        if (r4 == null) goto L8;
        k().d(r4.getUid());
        return;
    }

    public void R(KTVRoomSongInfo r5) {
        com.yy.base.featurelog.d.b("FTKTVPanel", "onPause", new Object[0]);
        k().b().e().pause();
        VideoKTVPanelManager r1 = this.f;
        if (r1 == null) goto L6;
        r1.v(true);
        this.f.N(N(), false, r5);
        return;
    }

    public void T(String r4) {
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_can_not_play_song), 0);
        if (k().b().a().getCurrentKTVRoomData() != null) goto L5;
        return;
    L5:
        if (k().b().a().getCurrentKTVRoomData().getCurrentSongInfo() == null) goto L11;
        String r0 = k().b().a().getCurrentKTVRoomData().getCurrentSongInfo().getResourceId();
        if (r0.equals(r4) == false) goto L12;
        k().b().a().terminateSong(r0, 1, null);
        return;
    L12:
        return;
    }

    public void U(KTVRoomSongInfo r5) {
        com.yy.base.featurelog.d.b("FTKTVPanel", "onPrepare", new Object[0]);
        if (p1.E(r5.getSongId()) == false) goto L8;
        if (this.f == null) goto L12;
        KTVRoomData r6 = k().b().a().getCurrentKTVRoomData();
        this.f.K(O8(), r6.hasCloseKTVPolicy());
        return;
    L12:
        return;
    L8:
        if (this.f == null) goto L10;
        KTVRoomData r1 = k().b().a().getCurrentKTVRoomData();
        this.f.E(N(), r1.hasSkipSongPolicy(), false, r5);
    L10:
        k().d(r5.getUid());
        k().C();
    }

    @Override // com.yy.hiyo.ktvtool.panel.d0
    public void Va() {
        com.yy.base.featurelog.d.b("FTKTVPanel", "clicked resume song", new Object[0]);
        if (N() == false) goto L5;
        k().b().e().resume();
        com.yy.hiyo.channel.cbase.channelhiido.f.a.s0();
    L5:
        this.f.v(false);
        KTVRoomData r1 = k().b().a().getCurrentKTVRoomData();
        if (r1 != null) goto L8;
        return;
    L8:
        KTVRoomSongInfo r2 = r1.getCurrentSongInfo();
        if (r2 != null) goto L11;
        return;
    L11:
        String r3 = r2.getSongId();
        com.yy.base.featurelog.d.b("FTKTVPanel", "clicked resume song id: %s", new Object[]{r3});
        if (p1.G(r3) == false) goto L15;
        k().b().a().startSong(r3, null);
        return;
    }

    public void X(KTVRoomSongInfo r5) {
        com.yy.base.featurelog.d.b("FTKTVPanel", "onResume", new Object[0]);
        k().b().e().resume();
        VideoKTVPanelManager r1 = this.f;
        if (r1 == null) goto L11;
        r1.v(false);
        if (this.f.t() == false) goto L7;
        this.f.N(N(), false, r5);
        return;
    L7:
        String r0 = r5.getResourceId();
        if (p1.G(r0) == false) goto L13;
        k().b().d().queryMusic(r0, new e(this, r5));
        return;
    L13:
        return;
    }

    public void Y(KTVRoomSongInfo r4) {
        com.yy.base.featurelog.d.b("FTKTVPanel", "onStart", new Object[0]);
        k().d(r4.getUid());
        o0(r4, this.p.w(E()).f(), this.c);
        String r0 = r4.getResourceId();
        if (p1.G(r0) == false) goto L6;
        k().b().d().getMusicInfo(r0, new C2013d(this, r4));
        return;
    }

    public void Z() {
        com.yy.base.featurelog.d.b("FTKTVPanel", "clicked sing and play song", new Object[0]);
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
        com.yy.base.featurelog.d.b("FTKTVPanel", "network unavailable", new Object[0]);
        h.c(x0.k(R.string.network_error), 0);
        return;
    L6:
        KTVRoomData r1 = k().b().a().getCurrentKTVRoomData();
        if (r1 != null) goto L10;
        com.yy.base.featurelog.d.a("FTKTVPlayer", "play song currentKTVRoomData is null.", new Object[0]);
        return;
    L10:
        KTVRoomSongInfo r3 = r1.getCurrentSongInfo();
        if (r3 != null) goto L14;
        com.yy.base.featurelog.d.a("FTKTVPlayer", "play song currentSongInfo is null.", new Object[0]);
        return;
    L14:
        String r4 = r3.getResourceId();
        if (p1.E(r4) == false) goto L18;
        com.yy.base.featurelog.d.a("FTKTVPlayer", "play song resourceId is null.", new Object[0]);
        return;
    L18:
        this.m = r3.getUid();
        this.i = r4;
        this.j = System.currentTimeMillis();
        this.f.E(N(), r1.hasSkipSongPolicy(), true, r3);
        h0(1);
        k().b().e().play(r4, this, 3900);
    }

    @Override // com.yy.hiyo.ktvtool.base.callback.c
    public void a() {
        com.yy.hiyo.channel.cbase.channelhiido.f.a.v("5");
    }

    @Override // com.yy.hiyo.ktvtool.panel.d0
    public void a6() {
        k().D(this.m);
    }

    @Override // com.yy.hiyo.ktvtool.panel.d0
    public void b() {
        if (k8() == false) goto L5;
        l0();
        return;
    L5:
        c0();
    }

    @Override // com.yy.hiyo.ktvtool.base.callback.c
    public void d() {
        com.yy.hiyo.ktvtool.panel.utils.a.a(this.i, 2);
    }

    @Override // com.yy.hiyo.ktvtool.panel.d0
    public boolean d0() {
        if (k().b().a().getCurrentKTVRoomData().getCurrentSongInfo().getStatus() != 2) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.ktvtool.panel.d0
    public boolean d7() {
        if (k().b().getContext().a().getChannel().x().a1() != null) goto L5;
    L8:
        RoomInfo r0 = k().g().getRoomInfo();
        if (r0.isGroupParty() == false) goto L18;
        if (0 == r0.getShowUid()) goto L18;
        if (com.yy.appbase.account.b.n() != r0.getShowUid()) goto L15;
        return true;
    L15:
        return false;
    L18:
        return K();
    L5:
        if (k().b().getContext().a().getChannel().x().a1().baseInfo.isLoopMicRoom() == false) goto L8;
        return J();
    }

    @Override // com.yy.hiyo.ktvtool.panel.d0
    public boolean e0() {
        return this.g;
    }

    @Override // com.yy.hiyo.ktvtool.base.callback.c
    public void f() {
        com.yy.hiyo.ktvtool.panel.utils.a.a(this.i, 0);
    }

    @Override // com.yy.hiyo.ktvtool.base.callback.c
    public void g() {
        com.yy.base.featurelog.d.a("FTKTVPanel", "play song resource id: %s failed.", new Object[]{this.i});
        com.yy.hiyo.ktvtool.panel.utils.a.a(this.i, 1);
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_can_not_play_song), 0);
    }

    @Override // com.yy.hiyo.ktvtool.panel.d0
    public String getRoomId() {
        return k().g().getRoomId();
    }

    public void h0(int r3) {
        String r0 = com.yy.hiyo.ktvtool.report.a.a;
        if (this.l == true) goto L6;
        r0 = com.yy.hiyo.ktvtool.report.a.b;
    L6:
        if (r3 != 1) goto L9;
        com.yy.hiyo.channel.cbase.channelhiido.f.a.U(this.i, r0);
        return;
    L9:
        if (r3 == 2) goto L11;
        return;
    L11:
        if (this.k.equals(this.i) == true) goto L16;
        com.yy.hiyo.ktvtool.report.a.A(this.i, r0);
        this.k = this.i;
        return;
    }

    @Override // com.yy.hiyo.ktvtool.base.callback.b
    public void i(int r2, int r3) {
        VideoKTVPanelManager r0 = this.f;
        if (r0 == null) goto L6;
        r0.R(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.ktvtool.panel.d0
    public void i7() {
        if (k().h().b() == null) goto L6;
        k().h().b().N();
        return;
    }

    public void j0(com.yy.hiyo.channel.cbase.module.ktv.base.g r1) {
        this.n = r1;
    }

    @Override // com.yy.hiyo.ktvtool.panel.d0
    public boolean k8() {
        if (k().B() != 15) goto L5;
        return true;
    L5:
        return false;
    }

    public void m0(k r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        VideoKTVPanelManager r0 = this.f;
        if (r0 == null) goto L8;
        r0.Q(r2);
        return;
    }

    @Override // com.yy.hiyo.ktvtool.panel.d0
    public boolean o3() {
        if (k().b().a().getCurrentKTVRoomData().getCurrentSongInfo().getStatus() == 1) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // com.yy.hiyo.ktvtool.panel.d0
    public void o6() {
        com.yy.base.featurelog.d.b("FTKTVPanel", "click skip song", new Object[0]);
        KTVRoomData r1 = k().b().a().getCurrentKTVRoomData();
        if (r1 != null) goto L5;
        return;
    L5:
        String r2 = r1.getCurrentSongInfo().getSongId();
        com.yy.base.featurelog.d.b("FTKTVPlayer", "skipSong song id: %s", new Object[]{r2});
        if (p1.G(r2) == false) goto L9;
        k().b().a().terminateSong(r2, 1, null);
        return;
    }

    @Override // com.yy.hiyo.ktvtool.base.callback.b
    public void onAudioPlaySpectrumData(byte[] r1) {
    }

    @KvoMethodAnnotation(name = "songId", sourceClass = KTVRoomSongInfo.class)
    public void onCurrSongIdChanged(com.yy.base.event.kvo.b r7) {
        String r0 = (String) r7.p();
        String r8 = (String) r7.o();
        KTVRoomData r1 = k().b().a().getCurrentKTVRoomData();
        if (r1 != null) goto L5;
        KTVRoomSongInfo r2 = null;
    L7:
        if (r.e(r0) == false) goto L15;
        if (r.e(r8) == true) goto L15;
        if (r2 != null) goto L12;
    L23:
        VideoKTVPanelManager r9 = this.f;
        if (r9 == null) goto L27;
        r9.m(r2);
        return;
    L27:
        return;
    L12:
        if (r2.getUid() != com.yy.appbase.account.b.n()) goto L23;
    L22:
        Z();
    L15:
        if (r.e(r0) == false) goto L17;
    L19:
        if (r2 == null) goto L23;
        if (r2.getUid() != com.yy.appbase.account.b.n()) goto L23;
    L17:
        if (r.e(r8) == false) goto L19;
    L5:
        r2 = r1.getCurrentSongInfo();
        goto L7
    }

    @KvoMethodAnnotation(name = "mPolicy", sourceClass = KTVRoomData.class, thread = 1)
    public void onPolicyChanged(com.yy.base.event.kvo.b r2) {
        z(KTVRoomData.getSelectSongPolicy(((Integer) r2.p()).intValue()), KTVRoomData.getSelectSongPolicy(((Integer) r2.o()).intValue()));
    }

    @KvoMethodAnnotation(name = "status", sourceClass = KTVRoomSongInfo.class)
    public void onSongStatusChanged(com.yy.base.event.kvo.b r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        if (r8.p() != null) goto L6;
        return;
    L6:
        if (r8.o() == null) goto L36;
        int r0 = ((Integer) r8.p()).intValue();
        int r1 = ((Integer) r8.o()).intValue();
        com.yy.base.featurelog.d.b("FTKTVPanel", "old value: %s,new value: %s", new Object[]{Integer.valueOf(r0), Integer.valueOf(r1)});
        if (r1 != (-2)) goto L12;
        this.i = "";
        this.j = 0;
        Q((KTVRoomSongInfo) r8.t());
    L29:
        VideoKTVPanelManager r9 = this.f;
        if (r9 == null) goto L35;
        r9.n(r1);
        return;
    L35:
        return;
    L12:
        if (r1 != (-1)) goto L14;
        P((KTVRoomSongInfo) r8.t());
        goto L29
    L14:
        if (r1 != 0) goto L16;
        U((KTVRoomSongInfo) r8.t());
        goto L29
    L16:
        if (r0 == (-2)) goto L21;
        if (r0 == (-1)) goto L21;
        if (r0 == 0) goto L21;
        if (r0 == 3) goto L21;
    L23:
        if (r0 == 2) goto L25;
        if (r0 == 1) goto L25;
    L27:
        if (r1 != 2) goto L29;
        R((KTVRoomSongInfo) r8.t());
    L25:
        if (r1 != 1) goto L27;
        X((KTVRoomSongInfo) r8.t());
    L21:
        if (r1 != 1) goto L23;
        Y((KTVRoomSongInfo) r8.t());
        goto L29
    }

    @Override // com.yy.hiyo.ktvtool.panel.d0
    public void q(boolean r2) {
        com.yy.hiyo.channel.cbase.module.ktv.base.g r0 = this.n;
        if (r0 == null) goto L6;
        r0.q(r2);
        return;
    }

    public void y(boolean r2) {
        VideoKTVPanelManager r0 = this.f;
        if (r0 == null) goto L6;
        r0.k(r2);
        return;
    }
}
