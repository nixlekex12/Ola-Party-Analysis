package com.yy.hiyo.record.common.mtv.musiclib.rank;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.location.LocationRequest;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.i;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import com.yy.hiyo.record.common.mtv.musiclib.widget.MusicLibMusicHolder;
import com.yy.hiyo.record.common.music.b0;
import com.yy.hiyo.record.data.MusicInfo;
import java.util.ArrayList;
import java.util.List;
import net.ihago.ktv.api.search.RankingType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class e extends YYConstraintLayout implements MusicLibMusicHolder.b {
    private Context d;
    private RecyclerView f;
    private List<MusicInfo> g;
    private me.drakeet.multitype.f h;
    private SmartRefreshLayout i;
    private CommonStatusLayout j;
    private com.yy.hiyo.record.common.mtv.musiclib.a k;
    private com.yy.hiyo.record.common.mtv.musiclib.data.a l;
    private boolean m;
    private RankingType n;
    private MusicInfo o;

    class a implements com.scwang.smartrefresh.layout.listener.e {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // com.scwang.smartrefresh.layout.listener.b
        public void d(@NonNull i r2) {
            if (e.u3(this.a) == false) goto L5;
            e.w3(this.a, false);
            return;
        L5:
            e.y3(this.a).r();
            e.y3(this.a).Q(true);
        }

        @Override // com.scwang.smartrefresh.layout.listener.d
        public void v0(@NonNull i r2) {
            e.w3(this.a, true);
        }
    }

    class b extends BaseItemBinder<MusicInfo, MusicLibMusicHolder> {
        final /* synthetic */ e b;

        b(e r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        protected /* bridge */ /* synthetic */ void d(@NonNull RecyclerView.a0 r1, @NonNull Object r2) {
            q((MusicLibMusicHolder) r1, (MusicInfo) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        protected /* bridge */ /* synthetic */ void l(@NonNull BaseItemBinder.ViewHolder r1, @NonNull MusicInfo r2) {
            q((MusicLibMusicHolder) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return r(r1, r2);
        }

        protected void q(@NonNull MusicLibMusicHolder r1, @NonNull MusicInfo r2) {
            super.l(r1, r2);
        }

        @NonNull
        protected MusicLibMusicHolder r(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            return new MusicLibMusicHolder(k(r3, r4, R.layout.layout_musiclib_song_item), this.b, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        }
    }

    class c implements com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<com.yy.hiyo.record.common.mtv.musiclib.data.c.h> {
        final /* synthetic */ boolean a;
        final /* synthetic */ e b;

        c(e r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(@NonNull com.yy.hiyo.record.common.mtv.musiclib.data.c.h r3) {
            e.v3(this.b, r3.a);
            if (e.u3(this.b) == true) goto L5;
        L7:
            e.z3(this.b, r3.b);
            return;
        L5:
            if (this.a == false) goto L7;
            e.y3(this.b).Q(false);
            goto L7
        }

        @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a
        public void onError(int r1, String r2) {
            e.B3(this.b).showError();
            e.y3(this.b).w();
            e.y3(this.b).r();
        }

        @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull com.yy.hiyo.record.common.mtv.musiclib.data.c.h r1) {
            a(r1);
        }
    }

    public e(Context r3, com.yy.hiyo.record.common.mtv.musiclib.data.a r4, RankingType r5) {
        super(r3);
        ArrayList r0 = new ArrayList();
        this.g = r0;
        this.h = new me.drakeet.multitype.f(r0);
        this.m = true;
        this.o = null;
        this.d = r3;
        this.n = r5;
        this.l = r4;
        C3();
    }

    static /* synthetic */ CommonStatusLayout B3(e r0) {
        return r0.j;
    }

    private void C3() {
        View.inflate(this.d, R.layout.layout_musiclib_ranking_page, this);
        this.i = (SmartRefreshLayout) findViewById(R.id.srl_refresh);
        CommonStatusLayout r0 = (CommonStatusLayout) findViewById(R.id.statuslayout);
        this.j = r0;
        r0.showLoading();
        RecyclerView r1 = (RecyclerView) findViewById(R.id.rv_list);
        this.f = r1;
        r1.setLayoutManager(new LinearLayoutManager(getContext()));
        J3();
        this.f.setAdapter(this.h);
        D3(true);
        this.i.U(new a(this));
    }

    private void D3(boolean r4) {
        m.l("MusicLibRankingPage", "fetchRankingList  " + this.n, new Object[0]);
        this.l.d(this.n, r4, new c(this, r4));
    }

    private int H3(String r3) {
        int r0 = 0;
    L4:
        if (r0 >= this.g.size()) goto L9;
        if (this.g.get(r0).getSongId().equals(r3) == true) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        return r0;
    L9:
        return -1;
    }

    private void J3() {
        this.h.w(MusicInfo.class, new b(this));
    }

    private /* synthetic */ void K3(int r3) {
        this.h.notifyItemChanged(r3, "FRESH");
    }

    private /* synthetic */ void L3(int r3) {
        this.h.notifyItemChanged(r3, "FRESH");
    }

    private /* synthetic */ void M3(int r3) {
        this.h.notifyItemChanged(r3, "FRESH");
    }

    private void O3(MusicInfo r3) {
        r3.setPlayState(3);
        r3.setRequested(false);
        b0.a.C();
        this.o = null;
        int r4 = H3(r3.getSongId());
        if (r4 < 0) goto L6;
        this.h.notifyItemChanged(r4, "FRESH");
        return;
    }

    private void P3(List<MusicInfo> r2) {
        this.j.hideAllStatus();
        if (r2 != null) goto L5;
    L8:
        this.j.showNoData();
    L9:
        this.i.w();
        this.i.r();
        return;
    L5:
        if (r2.isEmpty() == true) goto L8;
        this.g.clear();
        this.g.addAll(r2);
        this.h.notifyDataSetChanged();
        goto L9
    }

    public static /* synthetic */ void r3(e r0, int r1) {
        r0.K3(r1);
    }

    public static /* synthetic */ void s3(e r0, int r1) {
        r0.M3(r1);
    }

    public static /* synthetic */ void t3(e r0, int r1) {
        r0.L3(r1);
    }

    static /* synthetic */ boolean u3(e r0) {
        return r0.m;
    }

    static /* synthetic */ boolean v3(e r0, boolean r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ void w3(e r0, boolean r1) {
        r0.D3(r1);
    }

    static /* synthetic */ SmartRefreshLayout y3(e r0) {
        return r0.i;
    }

    static /* synthetic */ void z3(e r0, List r1) {
        r0.P3(r1);
    }

    public void I7() {
        MusicInfo r0 = this.o;
        if (r0 == null) goto L8;
        r0.setPlayState(2);
        this.o.setRequested(true);
        final int r1 = H3(this.o.getSongId());
        if (r1 < 0) goto L9;
        u.W(new com.yy.hiyo.record.common.mtv.musiclib.rank.b(this, r1));
        return;
    L9:
        return;
    }

    public void N3() {
        RankingType r0 = this.n;
        if (r0 != RankingType.kRankingWeek) goto L6;
        String r1 = "10";
    L9:
        com.yy.hiyo.videorecord.utils.a.a.n(r1);
        return;
    L6:
        if (r0 != RankingType.kRankingMonth) goto L8;
        r1 = "11";
        goto L9
    L8:
        r1 = "8";
        goto L9
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void k3() {
        MusicInfo r0 = this.o;
        if (r0 == null) goto L8;
        r0.setPlayState(3);
        this.o.setRequested(false);
        b0.a.C();
        final int r1 = H3(this.o.getSongId());
        if (r1 < 0) goto L9;
        u.W(new d(this, r1));
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.widget.MusicLibMusicHolder.b
    public void m(@NotNull MusicInfo r3) {
        if (com.yy.base.utils.xml.a.e(500) == false) goto L5;
        return;
    L5:
        b0.a.C();
        com.yy.hiyo.record.common.mtv.musiclib.a r0 = this.k;
        if (r0 == null) goto L8;
        r0.l(r3, this.n.name());
    L8:
        RankingType r1 = this.n;
        if (r1 != RankingType.kRankingWeek) goto L12;
        String r2 = "10";
    L15:
        com.yy.hiyo.videorecord.utils.a.a.m(r3.getSongId(), r2);
        return;
    L12:
        if (r1 != RankingType.kRankingMonth) goto L14;
        r2 = "11";
        goto L15
    L14:
        r2 = "8";
        goto L15
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.widget.MusicLibMusicHolder.b
    public void n(MusicInfo r7) {
        if (r7 == null) goto L32;
        if (r.e(r7.getAudioUrl()) == true) goto L32;
        if (r7.getPlayState() == 3) goto L10;
    L29:
        O3(r7);
        return;
    L10:
        if (this.o == null) goto L15;
        if (r7.getSongId() == this.o.getSongId()) goto L29;
    L15:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L18;
        ToastUtils.l(com.yy.base.g.b, R.string.network_error);
        return;
    L18:
        MusicInfo r1 = this.o;
        if (r1 == null) goto L21;
        O3(r1);
    L21:
        this.o = r7;
        r7.setPlayState(1);
        r7.setRequested(true);
        if (w1.j0(r7.getDownloadLocalUrl()) == false) goto L24;
        r7.setLocalPath(r7.getDownloadLocalUrl());
        b0 r2 = b0.a;
        String r3 = r7.getLocalPath();
    L25:
        r2.u(r3);
        int r4 = H3(r7.getSongId());
        if (r4 < 0) goto L28;
        this.h.notifyItemChanged(r4, "FRESH");
        return;
    L28:
        this.o = null;
        r7.setPlayState(3);
        r7.setRequested(false);
        return;
    L24:
        r2 = b0.a;
        r3 = r7.getAudioUrl();
    L32:
        if (com.yy.base.g.f == false) goto L37;
        ToastUtils.q(com.yy.base.g.b, "下载地址为空", 0);
        return;
    }

    public void setOnSelectSongListener(com.yy.hiyo.record.common.mtv.musiclib.a r1) {
        this.k = r1;
    }

    public void xa() {
        MusicInfo r0 = this.o;
        if (r0 == null) goto L8;
        r0.setPlayState(3);
        this.o.setRequested(false);
        b0.a.C();
        final int r1 = H3(this.o.getSongId());
        if (r1 < 0) goto L9;
        u.W(new com.yy.hiyo.record.common.mtv.musiclib.rank.c(this, r1));
        return;
    L9:
        return;
    }
}
