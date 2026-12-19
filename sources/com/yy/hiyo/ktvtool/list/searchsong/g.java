package com.yy.hiyo.ktvtool.list.searchsong;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.w1;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.ktvtool.model.room.KTVRoomServices;
import com.yy.hiyo.ktvtool.model.songList.KTVMusicListProvider;
import java.util.List;
import net.ihago.ktv.api.search.ErrCode;
import net.ihago.ktv.api.search.SearchType;

/* JADX INFO: loaded from: classes8.dex */
public class g extends com.yy.hiyo.ktvtool.base.common.g implements com.yy.hiyo.ktvtool.list.searchsong.c, k.b {
    private Context c;
    private com.yy.hiyo.ktvtool.list.searchsong.d d;
    private boolean f;
    private k g;
    private boolean h;
    private boolean i;
    private final com.yy.base.event.kvo.helper.a j;

    class a implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ g b;

        a(g r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.l(this.b) == null) goto L6;
            g.l(this.b).C8(this.a.size());
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ g b;

        b(g r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.l(this.b) == null) goto L6;
            g.l(this.b).h6(this.a, true, false);
            return;
        }
    }

    class c implements com.yy.hiyo.ktvtool.base.callback.d<com.yy.hiyo.ktvtool.base.bean.h> {
        final /* synthetic */ boolean a;
        final /* synthetic */ g b;

        c(g r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(@NonNull com.yy.hiyo.ktvtool.base.bean.h r5) {
            g.m(this.b, r5.a);
            g.o(this.b, r5.c);
            if (g.l(this.b) == null) goto L6;
            g.l(this.b).I(r5.b, this.a, r5.c);
        L6:
            if (g.l(this.b) == null) goto L14;
            if (this.a == false) goto L14;
            g.l(this.b).hideLoading();
            if (r.f(r5.b) == false) goto L12;
            g.l(this.b).q0();
            goto L14
        L12:
            g.l(this.b).hideNoData();
        L14:
            if (this.a == false) goto L17;
            com.yy.hiyo.ktvtool.report.a.L("1");
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r1, String r2) {
            if (com.yy.base.utils.network.g.N(g.p(this.b)) == true) goto L5;
            com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        L5:
            g.l(this.b).hideLoading();
            if (this.a == false) goto L9;
            com.yy.hiyo.ktvtool.report.a.L("2");
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull com.yy.hiyo.ktvtool.base.bean.h r1) {
            a(r1);
        }
    }

    class d implements com.yy.base.callback.a {
        final /* synthetic */ KTVMusicInfo a;
        final /* synthetic */ g b;

        d(g r1, KTVMusicInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.base.callback.a
        public void onResponse(Object r2) {
            if (r2 != null) goto L4;
        L9:
            com.yy.appbase.ui.toast.h.g(x0.k(R.string.select_song_must_inseat), 0);
            return;
        L4:
            if ((r2 instanceof w1) == true) goto L6;
        L8:
            g.r(this.b, this.a);
            return;
        L6:
            if (((w1) r2).b() >= 0) goto L8;
            goto L8
        }
    }

    class e implements com.yy.hiyo.channel.cbase.module.ktv.a<Boolean> {
        final /* synthetic */ KTVMusicInfo a;
        final /* synthetic */ g b;

        e(g r1, KTVMusicInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(Boolean r4) {
            if (g.l(this.b) == null) goto L5;
            g.l(this.b).hideLoading();
        L5:
            this.b.k().b().d().setMusicRequestStatus(this.a.getSongId(), true);
            com.yy.hiyo.ktvtool.report.a.s(this.a.getSongId(), this.b.u(), "1", "");
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.a
        public void onFail(int r3, String r4) {
            if (g.l(this.b) == null) goto L6;
            g.l(this.b).hideLoading();
        L6:
            if (com.yy.base.utils.network.g.N(g.p(this.b)) == true) goto L9;
            com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        L9:
            if (r3 != ErrCode.kErrNotFound.getValue()) goto L13;
            com.yy.appbase.ui.toast.h.g(x0.k(R.string.tips_song_not_exist), 0);
            String r5 = this.a.getSongId();
            String r6 = this.b.u();
            String r0 = "5";
        L11:
            com.yy.hiyo.ktvtool.report.a.s(r5, r6, "2", r0);
            return;
        L13:
            if (r3 != ErrCode.kErrSongStatusDiscontinued.getValue()) goto L16;
            com.yy.appbase.ui.toast.h.g(x0.k(R.string.tips_song_removed), 0);
            r5 = this.a.getSongId();
            r6 = this.b.u();
            r0 = "6";
            goto L11
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.a
        public /* bridge */ /* synthetic */ void onSuccess(Boolean r1) {
            a(r1);
        }
    }

    class f implements com.yy.hiyo.channel.cbase.module.ktv.a<List<KTVMusicInfo>> {
        final /* synthetic */ g a;

        f(g r1) {
            this.a = r1;
        }

        public void a(List<KTVMusicInfo> r2) {
            if (g.l(this.a) == null) goto L6;
            g.l(this.a).F0(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.a
        public void onFail(int r1, String r2) {
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.a
        public /* bridge */ /* synthetic */ void onSuccess(List<KTVMusicInfo> r1) {
            a(r1);
        }
    }

    public g(Context r1, com.yy.hiyo.ktvtool.list.searchsong.d r2, com.yy.hiyo.ktvtool.base.common.b r3) {
        super(r3);
        this.j = new com.yy.base.event.kvo.helper.a(this);
        this.d = r2;
        this.c = r1;
        k r4 = new k(Looper.getMainLooper());
        this.g = r4;
        r4.c(this);
    }

    static /* synthetic */ com.yy.hiyo.ktvtool.list.searchsong.d l(g r0) {
        return r0.d;
    }

    static /* synthetic */ boolean m(g r0, boolean r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ boolean o(g r0, boolean r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ Context p(g r0) {
        return r0.c;
    }

    static /* synthetic */ void r(g r0, KTVMusicInfo r1) {
        r0.y(r1);
    }

    private void v() {
        List<String> r0 = k().b().d().getSearchHistory();
        com.yy.hiyo.ktvtool.list.searchsong.d r1 = this.d;
        if (r1 == null) goto L6;
        r1.L0(r0);
        return;
    }

    private void y(KTVMusicInfo r5) {
        com.yy.base.featurelog.d.b("FTKTVList_KTVSearchPresenter", "requestMusic, musicInfo : %s", new Object[]{r5});
        if (r5 != null) goto L5;
        return;
    L5:
        if (k().b().a().isMySong(r5.getSongId()) == false) goto L7;
        com.yy.hiyo.ktvtool.report.a.s(r5.getSongId(), u(), "2", "8");
        return;
    L7:
        if (k().b().a().canAddSong() == true) goto L17;
        com.yy.appbase.ui.toast.h.g(x0.k(R.string.tips_request_song_reach_limit), 0);
        if (k().b().a().getMySongList().size() < 25) goto L12;
        String r0 = "3";
    L15:
        com.yy.hiyo.ktvtool.report.a.s(r5.getSongId(), u(), "2", r0);
        return;
    L12:
        if (k().b().a().getKTVRoomSongInfoList().size() < 50) goto L14;
        r0 = "2";
        goto L15
    L14:
        r0 = "";
        goto L15
    L17:
        com.yy.hiyo.ktvtool.list.searchsong.d r1 = this.d;
        if (r1 == null) goto L20;
        r1.showLoading();
    L20:
        k().b().a().addSong(r5.getSongId(), new e(this, r5));
    }

    @Override // com.yy.hiyo.ktvtool.list.searchsong.c
    public boolean F() {
        return this.f;
    }

    @Override // com.yy.hiyo.ktvtool.list.searchsong.k.b
    public void M(String r1) {
        w(r1);
    }

    @Override // com.yy.hiyo.ktvtool.list.searchsong.c
    public void a0(String r2) {
        k r0 = this.g;
        if (r0 == null) goto L6;
        r0.b(r2);
        return;
    }

    @Override // com.yy.hiyo.ktvtool.list.searchsong.c
    public void clearSearchHistory() {
        k().b().d().clearSearchHistory();
        v();
    }

    @Override // com.yy.hiyo.ktvtool.list.searchsong.c
    public void n() {
        k().b().d().clearSearchResult();
        v.r().a(com.yy.framework.core.d.CLOSE_SEARCH_SONG_WINDOW);
    }

    @Override // com.yy.hiyo.ktvtool.list.searchsong.c
    public void o1() {
        n();
        k().h().a().k();
        k().h().b().N();
    }

    @KvoMethodAnnotation(name = "searchDataChanged", sourceClass = KTVMusicListProvider.class)
    public void onSearchResultChanged(com.yy.base.event.kvo.b r6) {
        List<KTVMusicInfo> r7 = ((KTVMusicListProvider) r6.t()).getSearchResult();
        Object[] r1 = new Object[1];
        if (r7 != null) goto L5;
        int r3 = 0;
    L6:
        r1[0] = Integer.valueOf(r3);
        com.yy.base.featurelog.d.b("FTKTVList", "onSearchResultChanged, size = %s", r1);
        if (u.O() == false) goto L11;
        com.yy.hiyo.ktvtool.list.searchsong.d r2 = this.d;
        if (r2 == null) goto L13;
        r2.h6(r7, true, false);
        return;
    L13:
        return;
    L11:
        u.W(new b(this, r7));
        return;
    L5:
        r3 = r7.size();
        goto L6
    }

    @KvoMethodAnnotation(name = "mKTVRoomSongInfoList", sourceClass = KTVRoomServices.class)
    public void onSongListChanged(com.yy.base.event.kvo.b r4) {
        List<KTVRoomSongInfo> r5 = ((KTVRoomServices) r4.t()).getKTVRoomSongInfoList();
        Object[] r0 = new Object[1];
        if (r5 != null) goto L5;
        int r2 = 0;
    L6:
        r0[0] = Integer.valueOf(r2);
        com.yy.base.featurelog.d.b("FTKTVList_KTVSearchPresenter", "onSongListChanged, size = %s", r0);
        if (u.O() == false) goto L11;
        com.yy.hiyo.ktvtool.list.searchsong.d r1 = this.d;
        if (r1 == null) goto L13;
        r1.C8(r5.size());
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

    @Override // com.yy.hiyo.ktvtool.list.searchsong.c
    public void r0(String r3, boolean r4, SearchType r5) {
        k().b().d().searchMusic(r4, r3, r5, new c(this, r4));
    }

    @Override // com.yy.appbase.basecontract.a
    public void start() {
        v();
        this.j.d((KTVMusicListProvider) k().b().d());
        this.j.d((KTVRoomServices) k().b().a());
    }

    @Override // com.yy.hiyo.ktvtool.list.searchsong.c
    public void stop() {
        this.j.b(KTVRoomServices.class.getName());
        this.j.b(KTVMusicListProvider.class.getName());
    }

    public String u() {
        if (this.i == false) goto L5;
        int r0 = 12;
    L7:
        return String.valueOf(r0);
    L5:
        r0 = 3;
        goto L7
    }

    @Override // com.yy.hiyo.ktvtool.list.searchsong.c
    public boolean u0() {
        return this.h;
    }

    public void w(String r4) {
        k().b().d().directlySearch(r4, "", new f(this));
    }

    @Override // com.yy.hiyo.ktvtool.list.searchsong.c
    public void wa(KTVMusicInfo r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (k().b().a().hasWhiteRoomConfig() == false) goto L9;
        y(r4);
        return;
    L9:
        if (k().b().a().getCurrentKTVRoomData().getSelectSongPolicy() == 1) goto L11;
    L18:
        y(r4);
        return;
    L11:
        if (k().b().getContext().b().getSeatData().isInSeat(com.yy.appbase.account.b.n()) == true) goto L18;
        if (k().b().getContext().b().getSeatData().isSeatFullWithLocked() == false) goto L16;
        com.yy.appbase.ui.toast.h.g(x0.k(R.string.select_song_must_inseat), 0);
        com.yy.hiyo.ktvtool.report.a.s(r4.getSongId(), u(), "2", "4");
        return;
    L16:
        if (k().h().c() == null) goto L21;
        k().h().c().u().a(new d(this, r4));
        return;
    }

    @Override // com.yy.hiyo.ktvtool.list.searchsong.c
    public void z1(boolean r1) {
        this.h = r1;
    }
}
