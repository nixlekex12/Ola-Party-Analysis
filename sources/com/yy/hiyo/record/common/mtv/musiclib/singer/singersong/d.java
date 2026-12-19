package com.yy.hiyo.record.common.mtv.musiclib.singer.singersong;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.i;
import com.scwang.smartrefresh.layout.listener.e;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.network.g;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import com.yy.hiyo.record.common.mtv.musiclib.widget.MusicLibMusicHolder;
import com.yy.hiyo.record.common.music.b0;
import com.yy.hiyo.record.data.MusicInfo;
import java.util.ArrayList;
import java.util.List;
import me.drakeet.multitype.f;
import net.ihago.ktv.api.search.Singer;
import net.ihago.ktv.api.search.SingerType;

/* JADX INFO: loaded from: classes9.dex */
public class d extends com.yy.hiyo.record.common.mtv.musiclib.widget.b implements View.OnClickListener, MusicLibMusicHolder.b, com.yy.hiyo.record.common.music.b {
    private Singer g;
    private YYImageView h;
    private RecyclerView i;
    private List<MusicInfo> j;
    private f k;
    private SmartRefreshLayout l;
    private CommonStatusLayout m;
    private com.yy.hiyo.record.common.mtv.musiclib.a n;
    private com.yy.hiyo.record.common.mtv.musiclib.data.a o;
    private boolean p;
    private int q;
    private MusicInfo r;

    class a implements e {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.scwang.smartrefresh.layout.listener.b
        public void d(@NonNull i r2) {
            if (d.C3(this.a) == false) goto L5;
            d.H3(this.a, false);
            return;
        L5:
            d.J3(this.a).r();
        }

        @Override // com.scwang.smartrefresh.layout.listener.d
        public void v0(@NonNull i r2) {
            d.H3(this.a, true);
        }
    }

    class b extends BaseItemBinder<MusicInfo, MusicLibMusicHolder> {
        final /* synthetic */ d b;

        b(d r1) {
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
            return new MusicLibMusicHolder(k(r3, r4, R.layout.layout_musiclib_song_item), this.b, 103);
        }
    }

    class c implements com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a<com.yy.hiyo.record.common.mtv.musiclib.data.c.h> {
        final /* synthetic */ d a;

        c(d r1) {
            this.a = r1;
        }

        public void a(@NonNull com.yy.hiyo.record.common.mtv.musiclib.data.c.h r3) {
            d.D3(this.a, r3.a);
            d.K3(this.a, r3.b);
        }

        @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a
        public void onError(int r1, String r2) {
            d.L3(this.a).showError();
            d.J3(this.a).w();
            d.J3(this.a).r();
        }

        @Override // com.yy.hiyo.record.common.mtv.musiclib.data.a.InterfaceC2258a
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull com.yy.hiyo.record.common.mtv.musiclib.data.c.h r1) {
            a(r1);
        }
    }

    public d(Context r2, com.yy.hiyo.record.common.mtv.musiclib.data.a r3, Singer r4, int r5) {
        super(r2);
        ArrayList r6 = new ArrayList();
        this.j = r6;
        this.k = new f(r6);
        this.p = true;
        this.r = null;
        this.o = r3;
        this.g = r4;
        this.q = r5;
        M3();
    }

    public static /* synthetic */ void B3(d r0, int r1) {
        r0.S3(r1);
    }

    static /* synthetic */ boolean C3(d r0) {
        return r0.p;
    }

    static /* synthetic */ boolean D3(d r0, boolean r1) {
        r0.p = r1;
        return r1;
    }

    static /* synthetic */ void H3(d r0, boolean r1) {
        r0.N3(r1);
    }

    static /* synthetic */ SmartRefreshLayout J3(d r0) {
        return r0.l;
    }

    static /* synthetic */ void K3(d r0, List r1) {
        r0.V3(r1);
    }

    static /* synthetic */ CommonStatusLayout L3(d r0) {
        return r0.m;
    }

    private void M3() {
        View.inflate(getContext(), R.layout.layout_musiclib_singers_song, this);
        ((YYTextView) findViewById(R.id.tv_title)).setText(this.g.singer_name);
        YYImageView r0 = (YYImageView) findViewById(R.id.iv_close);
        this.h = r0;
        r0.setOnClickListener(this);
        findViewById(R.id.ll_container).setOnClickListener(this);
        this.l = (SmartRefreshLayout) findViewById(R.id.srl_refresh);
        CommonStatusLayout r1 = (CommonStatusLayout) findViewById(R.id.statuslayout);
        this.m = r1;
        r1.showLoading();
        RecyclerView r2 = (RecyclerView) findViewById(R.id.rv_list);
        this.i = r2;
        r2.setLayoutManager(new LinearLayoutManager(getContext()));
        P3();
        this.i.setAdapter(this.k);
        N3(true);
        this.l.U(new a(this));
        b0.a.w(this);
    }

    private void N3(boolean r5) {
        this.o.b(this.g.singer_id.longValue(), r5, new c(this));
    }

    private int O3(String r3) {
        int r0 = 0;
    L4:
        if (r0 >= this.j.size()) goto L9;
        if (this.j.get(r0).getSongId().equals(r3) == true) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        return r0;
    L9:
        return -1;
    }

    private void P3() {
        this.k.w(MusicInfo.class, new b(this));
    }

    private /* synthetic */ void Q3(int r3) {
        this.k.notifyItemChanged(r3, "FRESH");
    }

    private /* synthetic */ void R3(int r3) {
        this.k.notifyItemChanged(r3, "FRESH");
    }

    private /* synthetic */ void S3(int r3) {
        this.k.notifyItemChanged(r3, "FRESH");
    }

    private void T3(MusicInfo r3) {
        r3.setPlayState(3);
        r3.setRequested(false);
        b0.a.C();
        this.r = null;
        int r4 = O3(r3.getSongId());
        if (r4 < 0) goto L6;
        this.k.notifyItemChanged(r4, "FRESH");
        return;
    }

    private void V3(List<MusicInfo> r2) {
        this.m.hideAllStatus();
        if (r2 != null) goto L5;
    L8:
        this.m.showNoData();
    L9:
        this.l.w();
        this.l.r();
        return;
    L5:
        if (r2.isEmpty() == true) goto L8;
        this.j.clear();
        this.j.addAll(r2);
        this.k.notifyDataSetChanged();
        goto L9
    }

    public static /* synthetic */ void y3(d r0, int r1) {
        r0.Q3(r1);
    }

    public static /* synthetic */ void z3(d r0, int r1) {
        r0.R3(r1);
    }

    @Override // com.yy.hiyo.record.common.music.b
    public void I7() {
        MusicInfo r0 = this.r;
        if (r0 == null) goto L8;
        r0.setPlayState(2);
        this.r.setRequested(true);
        final int r1 = O3(this.r.getSongId());
        if (r1 < 0) goto L9;
        u.W(new com.yy.hiyo.record.common.mtv.musiclib.singer.singersong.a(this, r1));
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.widget.b, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.record.common.music.b
    public void k3() {
        MusicInfo r0 = this.r;
        if (r0 == null) goto L8;
        r0.setPlayState(3);
        this.r.setRequested(false);
        b0.a.C();
        final int r1 = O3(this.r.getSongId());
        if (r1 < 0) goto L9;
        u.W(new com.yy.hiyo.record.common.mtv.musiclib.singer.singersong.b(this, r1));
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.widget.MusicLibMusicHolder.b
    public void m(MusicInfo r3) {
        if (com.yy.base.utils.xml.a.e(500) == false) goto L5;
        return;
    L5:
        b0.a.C();
        com.yy.hiyo.record.common.mtv.musiclib.a r0 = this.n;
        if (r0 == null) goto L9;
        r0.l(r3, "singersong");
    L9:
        if (this.q != SingerType.kSingerTypeMale.getValue()) goto L12;
        String r1 = "5";
    L18:
        com.yy.hiyo.videorecord.utils.a.a.m(r3.getSongId(), r1);
        return;
    L12:
        if (this.q != SingerType.kSingerTypeFemale.getValue()) goto L15;
        r1 = "6";
        goto L18
    L15:
        if (this.q != SingerType.kSingerTypeBand.getValue()) goto L17;
        r1 = "7";
        goto L18
    L17:
        r1 = "4";
        goto L18
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.widget.MusicLibMusicHolder.b
    public void n(MusicInfo r7) {
        if (r7 == null) goto L32;
        if (r.e(r7.getAudioUrl()) == true) goto L32;
        if (r7.getPlayState() == 3) goto L10;
    L29:
        T3(r7);
        return;
    L10:
        if (this.r == null) goto L15;
        if (r7.getSongId() == this.r.getSongId()) goto L29;
    L15:
        if (g.N(com.yy.base.g.b) == true) goto L18;
        ToastUtils.l(com.yy.base.g.b, R.string.network_error);
        return;
    L18:
        MusicInfo r1 = this.r;
        if (r1 == null) goto L21;
        T3(r1);
    L21:
        this.r = r7;
        r7.setPlayState(1);
        r7.setRequested(true);
        if (w1.j0(r7.getDownloadLocalUrl()) == false) goto L24;
        r7.setLocalPath(r7.getDownloadLocalUrl());
        b0 r2 = b0.a;
        String r3 = r7.getLocalPath();
    L25:
        r2.u(r3);
        int r4 = O3(r7.getSongId());
        if (r4 < 0) goto L28;
        this.k.notifyItemChanged(r4, "FRESH");
        return;
    L28:
        this.r = null;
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

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (r2.getId() != R.id.iv_close) goto L6;
        this.h.setEnabled(false);
        u3();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b0.a.F(this);
        m.l("KTVSingerSongView", "singersong deathwindow ", new Object[0]);
    }

    public void setOnSelectSongListener(com.yy.hiyo.record.common.mtv.musiclib.a r1) {
        this.n = r1;
    }

    @Override // com.yy.hiyo.record.common.music.b
    public void xa() {
        MusicInfo r0 = this.r;
        if (r0 == null) goto L8;
        r0.setPlayState(3);
        this.r.setRequested(false);
        b0.a.C();
        final int r1 = O3(this.r.getSongId());
        if (r1 < 0) goto L9;
        u.W(new com.yy.hiyo.record.common.mtv.musiclib.singer.singersong.c(this, r1));
        return;
    L9:
        return;
    }
}
