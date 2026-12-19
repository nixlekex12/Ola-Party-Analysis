package com.yy.hiyo.ktvtool.list.musiclibrary;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.w1;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomData;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.ktvtool.list.musiclibrary.history.KTVHistoryPresenter;
import com.yy.hiyo.ktvtool.list.musiclibrary.ranking.KTVRankingPresenter;
import com.yy.hiyo.ktvtool.list.musiclibrary.singers.KTVSingersPresenter;
import com.yy.hiyo.ktvtool.model.room.KTVRoomServices;
import com.yy.hiyo.ktvtool.model.songList.KTVMusicListProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.ktv.api.search.ErrCode;
import net.ihago.ktv.api.search.Get3DSongListRes;

/* JADX INFO: loaded from: classes8.dex */
public class e extends com.yy.hiyo.ktvtool.base.common.g implements com.yy.hiyo.ktvtool.list.musiclibrary.c, com.yy.hiyo.ktvtool.list.musiclibrary.b {
    public static int p;
    private e0 c;
    private KTVMusicInfo d;
    private j f;
    private com.yy.hiyo.ktvtool.list.musiclibrary.d g;
    private KTVSingersPresenter h;
    private KTVRankingPresenter i;
    private KTVHistoryPresenter j;
    private List<com.yy.hiyo.ktvtool.list.musiclibrary.a> k;
    private boolean l;
    private long m;
    private final com.yy.base.event.kvo.helper.a n;
    private h o;

    class a implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ e b;

        a(e r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.l(this.b) == null) goto L6;
            e.l(this.b).V6(this.a.size());
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ e b;

        b(e r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.l(this.b) == null) goto L6;
            e.l(this.b).N6(this.a, true);
            return;
        }
    }

    class c implements com.yy.hiyo.ktvtool.base.callback.d<com.yy.hiyo.ktvtool.base.bean.h> {
        final /* synthetic */ boolean a;
        final /* synthetic */ e b;

        class a implements com.yy.hiyo.ktvtool.base.callback.d<Get3DSongListRes> {
            final /* synthetic */ com.yy.hiyo.ktvtool.base.bean.h a;
            final /* synthetic */ c b;

            a(c r1, com.yy.hiyo.ktvtool.base.bean.h r2) {
                this.b = r1;
                this.a = r2;
            }

            public void a(@NonNull Get3DSongListRes r4) {
                e.p(this.b.b, r4.nearest_song_unix.longValue());
                if (e.l(this.b.b) == null) goto L6;
                e.l(this.b.b).N6(this.a.b, this.b.a);
                return;
            }

            @Override // com.yy.hiyo.ktvtool.base.callback.d
            public void onError(int r3, String r4) {
                e.p(this.b.b, 0);
                if (e.l(this.b.b) == null) goto L6;
                e.l(this.b.b).N6(this.a.b, this.b.a);
                return;
            }

            @Override // com.yy.hiyo.ktvtool.base.callback.d
            public /* bridge */ /* synthetic */ void onSuccess(@NonNull Get3DSongListRes r1) {
                a(r1);
            }
        }

        c(e r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(@NonNull com.yy.hiyo.ktvtool.base.bean.h r3) {
            e.o(this.b, r3.a);
            if (e.l(this.b) == null) goto L6;
            this.b.k().b().d().fetchNewSongList("", new a(this, r3));
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r1, String r2) {
            if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
            com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull com.yy.hiyo.ktvtool.base.bean.h r1) {
            a(r1);
        }
    }

    class d implements com.yy.hiyo.channel.cbase.module.ktv.a<Boolean> {
        final /* synthetic */ KTVMusicInfo a;
        final /* synthetic */ String b;
        final /* synthetic */ e c;

        d(e r1, KTVMusicInfo r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public void a(Boolean r4) {
            if (e.l(this.c) == null) goto L5;
            e.l(this.c).hideLoading();
            com.yy.hiyo.ktvtool.report.a.s(this.a.getSongId(), this.b, "1", "");
        L5:
            e.u(this.c, null);
            this.a.setRequested(true);
            this.c.k().b().d().setMusicRequestStatus(this.a.getSongId(), true);
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.a
        public void onFail(int r3, String r4) {
            if (e.l(this.c) == null) goto L5;
            e.l(this.c).hideLoading();
        L5:
            e.u(this.c, null);
            if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L9;
            com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        L9:
            if (r3 != ErrCode.kErrNotFound.getValue()) goto L15;
            com.yy.appbase.ui.toast.h.g(x0.k(R.string.tips_song_not_exist), 0);
            if (e.l(this.c) == null) goto L19;
            String r5 = this.a.getSongId();
            String r6 = this.b;
            String r0 = "5";
        L13:
            com.yy.hiyo.ktvtool.report.a.s(r5, r6, "1", r0);
            return;
        L19:
            return;
        L15:
            if (r3 != ErrCode.kErrSongStatusDiscontinued.getValue()) goto L21;
            com.yy.appbase.ui.toast.h.g(x0.k(R.string.tips_song_removed), 0);
            if (e.l(this.c) == null) goto L22;
            r5 = this.a.getSongId();
            r6 = this.b;
            r0 = "6";
            goto L13
        L22:
            return;
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.a
        public /* bridge */ /* synthetic */ void onSuccess(Boolean r1) {
            a(r1);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.list.musiclibrary.e$e, reason: collision with other inner class name */
    class C1988e implements i {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.hiyo.channel.cbase.module.ktv.a b;
        final /* synthetic */ e c;

        /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.list.musiclibrary.e$e$a */
        class a implements com.yy.hiyo.channel.cbase.module.ktv.a<Boolean> {
            final /* synthetic */ C1988e a;

            a(C1988e r1) {
                this.a = r1;
            }

            public void a(Boolean r3) {
                com.yy.hiyo.channel.cbase.module.ktv.a r0 = this.a.b;
                if (r0 == null) goto L6;
                r0.onSuccess(r3);
            L6:
                if (this.a.c.k() != null) goto L8;
                return;
            L8:
                if (this.a.c.k().b() == null) goto L12;
                this.a.c.k().b().d().setMusicRequestStatus(this.a.a, true);
                return;
            }

            @Override // com.yy.hiyo.channel.cbase.module.ktv.a
            public void onFail(int r2, String r3) {
                com.yy.hiyo.channel.cbase.module.ktv.a r0 = this.a.b;
                if (r0 == null) goto L6;
                r0.onFail(r2, r3);
                return;
            }

            @Override // com.yy.hiyo.channel.cbase.module.ktv.a
            public /* bridge */ /* synthetic */ void onSuccess(Boolean r1) {
                a(r1);
            }
        }

        C1988e(e r1, String r2, com.yy.hiyo.channel.cbase.module.ktv.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.ktvtool.list.musiclibrary.e.i
        public void onSuccess() {
            if (this.c.k() != null) goto L5;
        L9:
            com.yy.base.featurelog.d.b("FTKTVBase", "addSongFromChat data=null", new Object[0]);
            return;
        L5:
            if (this.c.k().b() == null) goto L9;
            this.c.k().b().a().addSong(this.a, new a(this));
        }
    }

    class f implements Runnable {
        final /* synthetic */ e a;

        f(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.appbase.ui.toast.h.g(x0.k(R.string.select_song_must_inseat), 0);
            if (e.v(this.a) == null) goto L6;
            e.v(this.a).a();
            return;
        }
    }

    class g implements com.yy.base.callback.a {
        final /* synthetic */ Runnable a;
        final /* synthetic */ i b;
        final /* synthetic */ e c;

        g(e r1, Runnable r2, i r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.base.callback.a
        public void onResponse(Object r2) {
            if (r2 != null) goto L4;
        L11:
            this.a.run();
            return;
        L4:
            if ((r2 instanceof w1) == true) goto L6;
        L8:
            i r3 = this.b;
            if (r3 == null) goto L13;
            r3.onSuccess();
            return;
        L13:
            return;
        L6:
            if (((w1) r2).b() >= 0) goto L8;
            goto L8
        }
    }

    class h implements Runnable {
        boolean a;
        String b;
        final /* synthetic */ e c;

        h(e r1) {
            this.c = r1;
            this.b = "1";
        }

        public void a() {
            this.a = false;
            e.u(this.c, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == true) goto L5;
        L7:
            e r0 = this.c;
            e.A(r0, e.r(r0), this.b);
            a();
            return;
        L5:
            if (e.z(this.c) == null) goto L7;
            e.z(this.c).G();
            goto L7
        }
    }

    private interface i {
        void onSuccess();
    }

    public class j implements com.yy.hiyo.ktvtool.base.inter.operator.a {
        final /* synthetic */ e a;

        public j(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.base.inter.operator.a
        public void G() {
            e.v(this.a).a = true;
            if (e.w(this.a) == true) goto L6;
            return;
        L6:
            if (e.l(this.a) != null) goto L8;
            e.m(this.a, new com.yy.hiyo.ktvtool.list.musiclibrary.view.c(e.y(this.a)));
            e.l(this.a).setPresenter(this.a);
        L8:
            e.l(this.a).show();
            e.v(this.a).a();
        }

        @Override // com.yy.hiyo.ktvtool.base.inter.operator.a
        public void k() {
            if (e.l(this.a) == null) goto L6;
            e.l(this.a).hide();
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.inter.operator.a
        public void r(int r1) {
            e.p = r1;
        }
    }

    public e(e0 r1, @NonNull com.yy.hiyo.ktvtool.base.common.b r2) {
        super(r2);
        this.k = new ArrayList();
        this.n = new com.yy.base.event.kvo.helper.a(this);
        this.o = new h(this);
        this.c = r1;
        this.f = new j(this);
    }

    static /* synthetic */ void A(e r0, KTVMusicInfo r1, String r2) {
        r0.K(r1, r2);
    }

    private void D(int r2, int r3) {
        if (r2 == 1) goto L5;
        return;
    L5:
        if (r3 != 2) goto L9;
        this.o.run();
        return;
    }

    private boolean E() {
        return G(null);
    }

    private boolean G(i r5) {
        if (k().b().a().hasWhiteRoomConfig() == false) goto L6;
        return true;
    L6:
        if (k().b().a().getCurrentKTVRoomData().getSelectSongPolicy() == 1) goto L8;
    L22:
        h r0 = this.o;
        if (r0 == null) goto L25;
        r0.a();
    L25:
        if (r5 == null) goto L27;
        r5.onSuccess();
    L27:
        return true;
    L8:
        if (k().b().getContext().b().getSeatData().isInSeat(com.yy.appbase.account.b.n()) == true) goto L22;
        if (k().b().getContext().b().getGameInfo().getMode() != 15) goto L13;
        return true;
    L13:
        if (k().b().getContext().b().getSeatData().isSeatFullWithLocked() == false) goto L18;
        com.yy.appbase.ui.toast.h.g(x0.k(R.string.select_song_must_inseat), 0);
        h r6 = this.o;
        if (r6 == null) goto L17;
        r6.a();
    L17:
        return false;
    L18:
        f r1 = new f(this);
        if (k().h().c() == null) goto L21;
        k().h().c().u().a(com.yy.hiyo.mvp.base.callback.c.d(this, new g(this, r1, r5)));
    L21:
        return false;
    }

    private void K(KTVMusicInfo r6, String r7) {
        com.yy.base.featurelog.d.b("FTKTVList", "requestMusic, musicInfo : %s", new Object[]{r6});
        if (r6 != null) goto L5;
        return;
    L5:
        if (k().b().a().isMySong(r6.getSongId()) == true) goto L24;
        if (k().b().a().canAddSong() == true) goto L19;
        com.yy.appbase.ui.toast.h.g(x0.k(R.string.tips_request_song_reach_limit), 0);
        if (this.g != null) goto L11;
        return;
    L11:
        if (k().b().a().getMySongList().size() < 25) goto L14;
        String r0 = "3";
    L17:
        com.yy.hiyo.ktvtool.report.a.s(r6.getSongId(), r7, "2", r0);
        return;
    L14:
        if (k().b().a().getKTVRoomSongInfoList().size() < 50) goto L16;
        r0 = "2";
        goto L17
    L16:
        r0 = "";
        goto L17
    L19:
        com.yy.hiyo.ktvtool.list.musiclibrary.d r1 = this.g;
        if (r1 == null) goto L22;
        r1.showLoading();
    L22:
        m.l("KTVAddSong", "start add song current time: %s", new Object[]{Long.valueOf(System.currentTimeMillis())});
        k().b().a().addSong(r6.getSongId(), new d(this, r6, r7));
        return;
    L24:
        if (this.g == null) goto L30;
        com.yy.hiyo.ktvtool.report.a.s(r6.getSongId(), r7, "2", "8");
        return;
    }

    static /* synthetic */ com.yy.hiyo.ktvtool.list.musiclibrary.d l(e r0) {
        return r0.g;
    }

    static /* synthetic */ com.yy.hiyo.ktvtool.list.musiclibrary.d m(e r0, com.yy.hiyo.ktvtool.list.musiclibrary.d r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ boolean o(e r0, boolean r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ long p(e r0, long r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ KTVMusicInfo r(e r0) {
        return r0.d;
    }

    static /* synthetic */ KTVMusicInfo u(e r0, KTVMusicInfo r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ h v(e r0) {
        return r0.o;
    }

    static /* synthetic */ boolean w(e r0) {
        return r0.E();
    }

    static /* synthetic */ e0 y(e r0) {
        return r0.c;
    }

    static /* synthetic */ j z(e r0) {
        return r0.f;
    }

    public void C(com.yy.hiyo.ktvtool.list.musiclibrary.a r2) {
        this.k.add(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.base.j
    public void D3() {
        this.n.a();
        this.n.d(k().b().a().getCurrentKTVRoomData());
    }

    @Override // com.yy.hiyo.ktvtool.base.common.g, com.yy.hiyo.channel.cbase.module.ktv.base.j
    public void D6() {
        super.D6();
        this.n.a();
        com.yy.hiyo.ktvtool.list.musiclibrary.d r0 = this.g;
        if (r0 == null) goto L5;
        r0.hide();
    L5:
        this.c = null;
        this.g = null;
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.c
    public boolean F() {
        return this.l;
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.c
    public boolean G0() {
        if (k().g().getRoomGame().isKtv3D() == true) goto L5;
        return false;
    L5:
        if (this.m <= 0) goto L11;
        long r2 = d1.n("key_latest_update_ktv_lib_time", 0);
        if (this.m <= r2) goto L12;
        return true;
    L12:
        return false;
    L11:
        return false;
    }

    public j I() {
        return this.f;
    }

    public void J(com.yy.hiyo.ktvtool.list.musiclibrary.a r2) {
        this.k.remove(r2);
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.c
    public boolean K5() {
        return k().g().getRoomGame().isKtv3D();
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.c
    public boolean Q0(String r3, com.yy.hiyo.channel.cbase.module.ktv.a r4) {
        boolean r5 = G(new C1988e(this, r3, r4));
        com.yy.base.featurelog.d.b("FTKTVBase", "addSongFromChat songId:%s, checkSelectSongPlicy:%s", new Object[]{r3, Boolean.valueOf(r5)});
        return r5;
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.base.j
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.module.ktv.base.c Rc() {
        return I();
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.c
    public void U5() {
        v.r().e(com.yy.framework.core.d.OPEN_SEARCH_SONG_WINDOW, k());
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.c
    public void ab(KTVMusicInfo r4, String r5) {
        if (k().g().getSeatData().isInSeat(com.yy.appbase.account.b.n()) == false) goto L5;
    L8:
        this.d = r4;
        this.o.b = r5;
        if (E() == false) goto L12;
        K(r4, r5);
        return;
    L12:
        if (this.g == null) goto L17;
        if (r4 == null) goto L18;
        com.yy.hiyo.ktvtool.report.a.s(r4.getSongId(), r5, "2", "4");
        return;
    L18:
        return;
    L17:
        return;
    L5:
        if (k().b().a().hasWhiteRoomConfig() == true) goto L8;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tip_multi_video_no_inseat_click_song), 0);
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.c
    public void ba(Context r3, ViewGroup r4) {
        if (this.j != null) goto L5;
        KTVHistoryPresenter r0 = new KTVHistoryPresenter(r3, k(), r4);
        this.j = r0;
        r0.Ye(this);
        this.k.add(this.j);
    L5:
        this.j.showView();
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.c
    public void c6(Context r3, ViewGroup r4) {
        if (this.i != null) goto L5;
        KTVRankingPresenter r0 = new KTVRankingPresenter(r3, k(), r4);
        this.i = r0;
        r0.Xe(this);
        this.k.add(this.i);
    L5:
        this.i.Ye(G0());
        if (G0() == false) goto L11;
        d1.x("key_latest_update_ktv_lib_time", this.m);
        com.yy.hiyo.ktvtool.list.musiclibrary.d r5 = this.g;
        if (r5 == null) goto L11;
        r5.H2();
    L11:
        if (p != 0) goto L13;
        com.yy.hiyo.ktvtool.report.a.I();
        return;
    L13:
        com.yy.hiyo.channel.cbase.channelhiido.f.a.d0();
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.b
    public void h(KTVMusicInfo r1, String r2) {
        ab(r1, r2);
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.c
    public void na(boolean r3) {
        k().b().d().getPagingMusicList(r3, new c(this, r3));
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.c
    public void o1() {
        com.yy.hiyo.ktvtool.list.musiclibrary.d r0 = this.g;
        if (r0 == null) goto L5;
        r0.hide();
    L5:
        k().h().b().N();
    }

    @KvoMethodAnnotation(name = "libraryDataChanged", sourceClass = KTVMusicListProvider.class)
    public void onLibraryChanged(com.yy.base.event.kvo.b r5) {
        List<KTVMusicInfo> r6 = ((KTVMusicListProvider) r5.t()).getLibraryList();
        Object[] r1 = new Object[1];
        if (r6 != null) goto L5;
        int r3 = 0;
    L6:
        r1[0] = Integer.valueOf(r3);
        com.yy.base.featurelog.d.b("FTKTVList", "onLibraryChanged, size = %s", r1);
        if (u.O() == false) goto L11;
        com.yy.hiyo.ktvtool.list.musiclibrary.d r2 = this.g;
        if (r2 == null) goto L13;
        r2.N6(r6, true);
        return;
    L13:
        return;
    L11:
        u.W(new b(this, r6));
        return;
    L5:
        r3 = r6.size();
        goto L6
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.c
    public void onPanelHidden() {
        Iterator r0 = new ArrayList(this.k).iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        com.yy.hiyo.ktvtool.list.musiclibrary.a r1 = (com.yy.hiyo.ktvtool.list.musiclibrary.a) r0.next();
        if (r1 == null) goto L4;
        r1.rb();
        goto L4
    }

    @KvoMethodAnnotation(name = "mPolicy", sourceClass = KTVRoomData.class, thread = 1)
    public void onPolicyChanged(com.yy.base.event.kvo.b r2) {
        D(KTVRoomData.getSelectSongPolicy(((Integer) r2.p()).intValue()), KTVRoomData.getSelectSongPolicy(((Integer) r2.o()).intValue()));
    }

    @KvoMethodAnnotation(name = "mKTVRoomSongInfoList", sourceClass = KTVRoomServices.class)
    public void onSongListChanged(com.yy.base.event.kvo.b r4) {
        List<KTVRoomSongInfo> r5 = ((KTVRoomServices) r4.t()).getKTVRoomSongInfoList();
        Object[] r0 = new Object[1];
        if (r5 != null) goto L5;
        int r2 = 0;
    L6:
        r0[0] = Integer.valueOf(r2);
        com.yy.base.featurelog.d.b("FTKTVList_KTVLibraryPresenter", "onSongListChanged, size = %s", r0);
        if (u.O() == false) goto L11;
        com.yy.hiyo.ktvtool.list.musiclibrary.d r1 = this.g;
        if (r1 == null) goto L13;
        r1.V6(r5.size());
        return;
    L13:
        return;
    L11:
        u.W(new a(this, r5));
        return;
    L5:
        r2 = r5.size();
        goto L6
    }

    @Override // com.yy.appbase.basecontract.a
    public void start() {
        com.yy.base.featurelog.d.b("FTKTVList_KTVLibraryPresenter", "start", new Object[0]);
        na(true);
        this.n.d((KTVMusicListProvider) k().b().d());
        this.n.d((KTVRoomServices) k().b().a());
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.c
    public void stop() {
        com.yy.base.featurelog.d.b("FTKTVList_KTVLibraryPresenter", "stop", new Object[0]);
        this.n.b(KTVMusicListProvider.class.getName());
        this.n.b(KTVRoomServices.class.getName());
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.c
    public void w2(Context r3, ViewGroup r4) {
        if (this.h != null) goto L5;
        KTVSingersPresenter r0 = new KTVSingersPresenter(r3, k(), r4);
        this.h = r0;
        r0.bf(this);
        this.k.add(this.h);
    L5:
        this.h.showView();
        if (p != 0) goto L8;
        com.yy.hiyo.ktvtool.report.a.Q();
        return;
    L8:
        com.yy.hiyo.channel.cbase.channelhiido.f.a.A0();
    }
}
