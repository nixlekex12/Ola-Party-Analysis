package com.yy.hiyo.ktvtool.list.songlist;

import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.toast.h;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.cbase.module.ktv.base.i;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.ktvtool.model.room.KTVRoomServices;
import java.util.ArrayList;
import java.util.List;
import net.ihago.ktv.api.biz.KaraokeSongDragSortRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class g extends com.yy.hiyo.ktvtool.base.common.g implements com.yy.hiyo.ktvtool.list.songlist.a {
    private e0 c;
    private c d;
    public com.yy.hiyo.ktvtool.list.songlist.b f;
    private final com.yy.base.event.kvo.helper.a g;

    class a implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ g b;

        a(g r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.ktvtool.list.songlist.b r0 = this.b.f;
            if (r0 == null) goto L6;
            r0.ja(this.a);
            return;
        }
    }

    class b implements com.yy.hiyo.ktvtool.base.callback.d<KaraokeSongDragSortRes> {
        final /* synthetic */ g a;

        b(g r1) {
            this.a = r1;
        }

        public void a(@NonNull @NotNull KaraokeSongDragSortRes r1) {
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r2, String r3) {
            ToastUtils.m(com.yy.base.g.b, R.string.ktv_sort_song_error, 0);
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull @NotNull KaraokeSongDragSortRes r1) {
            a(r1);
        }
    }

    public class c implements com.yy.hiyo.ktvtool.base.inter.operator.c {
        private Boolean a;
        final /* synthetic */ g b;

        public c(g r1) {
            this.b = r1;
        }

        @Override // com.yy.hiyo.ktvtool.base.inter.operator.c
        public void N() {
            g r0 = this.b;
            if (r0.f != null) goto L5;
            r0.f = new f(g.l(this.b), this.b.k());
            g r1 = this.b;
            r1.f.setPresenter(r1);
        L5:
            this.b.f.show();
            Boolean r2 = this.a;
            if (r2 != null) goto L8;
        L10:
            this.a = Boolean.valueOf(this.b.k().g().isKTVPlayManager(com.yy.appbase.account.b.n()));
            return;
        L8:
            if (r2.equals(Boolean.valueOf(this.b.k().g().isKTVPlayManager(com.yy.appbase.account.b.n()))) == true) goto L10;
            this.b.f.F4();
            goto L10
        }
    }

    public g(e0 r1, @NonNull com.yy.hiyo.ktvtool.base.common.b r2) {
        super(r2);
        this.g = new com.yy.base.event.kvo.helper.a(this);
        this.c = r1;
        this.d = new c(this);
    }

    static /* synthetic */ e0 l(g r0) {
        return r0.c;
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.base.j
    public /* synthetic */ void D3() {
        i.a(this);
    }

    @Override // com.yy.hiyo.ktvtool.base.common.g, com.yy.hiyo.channel.cbase.module.ktv.base.j
    public void D6() {
        super.D6();
        this.g.a();
        this.f = null;
        this.c = null;
    }

    @Override // com.yy.hiyo.ktvtool.list.songlist.a
    public void Qc(String r4, String r5) {
        com.yy.hiyo.ktvtool.service.c.n().z(k().g().getRoomId(), r4, r5, new b(this));
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.base.j
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.module.ktv.base.c Rc() {
        return m();
    }

    @Override // com.yy.hiyo.ktvtool.list.songlist.a
    public void Z5(KTVRoomSongInfo r6) {
        com.yy.base.featurelog.d.b("FTKTVList", "deleteSong, songInfo : %s", new Object[]{r6});
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
        h.c(x0.k(R.string.network_error), 0);
        return;
    L6:
        if (r6 == null) goto L23;
        k().b().a().deleteSong(r6.getSongId(), null);
        if (k().g().getRoomInfo().getOwnerId() != com.yy.appbase.account.b.n()) goto L13;
        if (r6.getUid() != com.yy.appbase.account.b.n()) goto L13;
        com.yy.hiyo.ktvtool.report.a.U("1&2");
    L13:
        if (k().g().getRoomInfo().getOwnerId() != com.yy.appbase.account.b.n()) goto L18;
        if (r6.getUid() == com.yy.appbase.account.b.n()) goto L18;
        com.yy.hiyo.ktvtool.report.a.U("1");
    L18:
        if (k().g().getRoomInfo().getOwnerId() != com.yy.appbase.account.b.n()) goto L20;
        return;
    L20:
        if (r6.getUid() != com.yy.appbase.account.b.n()) goto L25;
        com.yy.hiyo.ktvtool.report.a.U("2");
        return;
    L25:
        return;
    }

    @Override // com.yy.hiyo.ktvtool.list.songlist.a
    public void k5(KTVRoomSongInfo r5) {
        com.yy.base.featurelog.d.b("FTKTVList", "setTopSong, songInfo : %s", new Object[]{r5});
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
        h.c(x0.k(R.string.network_error), 0);
        return;
    L6:
        if (r5 == null) goto L9;
        k().b().a().setSongTop(r5.getSongId(), null);
        return;
    }

    @Override // com.yy.hiyo.ktvtool.list.songlist.a
    public boolean lb() {
        return k().g().isKTVPlayManager(com.yy.appbase.account.b.n());
    }

    public com.yy.hiyo.ktvtool.base.inter.operator.c m() {
        return this.d;
    }

    @KvoMethodAnnotation(name = "mKTVRoomSongInfoList", sourceClass = KTVRoomServices.class)
    public void onSongListChanged(com.yy.base.event.kvo.b r5) {
        List<KTVRoomSongInfo> r6 = ((KTVRoomServices) r5.t()).getKTVRoomSongInfoList();
        Object[] r0 = new Object[1];
        int r1 = 0;
        if (r6 != null) goto L5;
        int r2 = 0;
    L6:
        r0[0] = Integer.valueOf(r2);
        com.yy.base.featurelog.d.b("FTKTVList_KTVSongListPresenter", "onSongListChanged, size = %s", r0);
        ArrayList r3 = new ArrayList();
    L8:
        if (r1 >= r6.size()) goto L11;
        KTVRoomSongInfo r4 = r6.get(r1);
        r4.setPosition(r1);
        r3.add(KTVRoomSongInfo.clone(r4));
        r1 = r1 + 1;
        goto L8
    L11:
        if (u.O() == false) goto L15;
        com.yy.hiyo.ktvtool.list.songlist.b r7 = this.f;
        if (r7 == null) goto L18;
        r7.ja(r3);
        return;
    L18:
        return;
    L15:
        u.W(new a(this, r3));
        return;
    L5:
        r2 = r6.size();
        goto L6
    }

    @Override // com.yy.appbase.basecontract.a
    public void start() {
        com.yy.base.featurelog.d.b("FTKTVList_KTVSongListPresenter", "start", new Object[0]);
        this.g.d((KTVRoomServices) k().b().a());
    }

    @Override // com.yy.hiyo.ktvtool.list.songlist.a
    public void stop() {
        com.yy.base.featurelog.d.b("FTKTVList_KTVSongListPresenter", "stop", new Object[0]);
        this.g.b(KTVRoomServices.class.getName());
    }

    @Override // com.yy.hiyo.ktvtool.list.songlist.a
    public void ud() {
        com.yy.hiyo.ktvtool.list.songlist.b r0 = this.f;
        if (r0 == null) goto L5;
        r0.hide();
    L5:
        k().h().a().G();
    }
}
