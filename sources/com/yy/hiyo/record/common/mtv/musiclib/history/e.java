package com.yy.hiyo.record.common.mtv.musiclib.history;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.hiyo.mvp.base.g;
import com.yy.hiyo.record.common.mtv.musiclib.widget.MusicLibMusicHolder;
import com.yy.hiyo.record.common.music.b0;
import com.yy.hiyo.record.data.MusicInfo;
import java.util.ArrayList;
import java.util.List;
import me.drakeet.multitype.f;

/* JADX INFO: loaded from: classes9.dex */
public class e extends YYConstraintLayout implements g, View.OnClickListener, MusicLibMusicHolder.b, com.yy.hiyo.record.common.music.b {
    private com.yy.hiyo.record.common.mtv.musiclib.history.a d;
    private YYImageView f;
    private RecyclerView g;
    private CommonStatusLayout h;
    private List<MusicInfo> i;
    private f j;
    private com.yy.hiyo.record.common.mtv.musiclib.a k;
    private com.yy.hiyo.record.common.mtv.musiclib.panel.c l;
    private MusicInfo m;

    class a extends BaseItemBinder<MusicInfo, MusicLibMusicHolder> {
        final /* synthetic */ e b;

        a(e r1) {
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
            return new MusicLibMusicHolder(k(r3, r4, R.layout.layout_musiclib_song_item), this.b, 100);
        }
    }

    public e(Context r2) {
        super(r2);
        ArrayList r3 = new ArrayList();
        this.i = r3;
        this.j = new f(r3);
        this.m = null;
        u3();
    }

    private /* synthetic */ void B3(int r3) {
        this.j.notifyItemChanged(r3, "FRESH");
    }

    private /* synthetic */ void C3(int r3) {
        this.j.notifyItemChanged(r3, "FRESH");
    }

    private void D3(MusicInfo r3) {
        r3.setPlayState(3);
        r3.setRequested(false);
        b0.a.C();
        this.m = null;
        int r4 = v3(r3.getSongId());
        if (r4 < 0) goto L6;
        this.j.notifyItemChanged(r4, "FRESH");
        return;
    }

    public static /* synthetic */ void r3(e r0, int r1) {
        r0.z3(r1);
    }

    public static /* synthetic */ void s3(e r0, int r1) {
        r0.C3(r1);
    }

    public static /* synthetic */ void t3(e r0, int r1) {
        r0.B3(r1);
    }

    private void u3() {
        View.inflate(getContext(), R.layout.layout_history_musiclib, this);
        ((YYTextView) findViewById(R.id.tv_title)).setText(x0.k(R.string.title_ktv_record));
        this.f = (YYImageView) findViewById(R.id.iv_close);
        findViewById(R.id.ll_container).setOnClickListener(this);
        this.f.setOnClickListener(this);
        y3();
        b0.a.w(this);
        com.yy.hiyo.videorecord.utils.a.a.n("2");
    }

    private int v3(String r3) {
        int r0 = 0;
    L4:
        if (r0 >= this.i.size()) goto L9;
        if (this.i.get(r0).getSongId().equals(r3) == true) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        return r0;
    L9:
        return -1;
    }

    private void w3() {
        this.j.w(MusicInfo.class, new a(this));
    }

    private void y3() {
        LinearLayoutManager r0 = new LinearLayoutManager(getContext());
        this.g = (RecyclerView) findViewById(R.id.rv_song_history);
        this.h = (CommonStatusLayout) findViewById(R.id.csl_status);
        w3();
        this.g.setLayoutManager(r0);
        this.g.setAdapter(this.j);
        this.h.showNoData(R.drawable.icon_default_no_data, x0.k(R.string.short_tips_no_song), null);
    }

    private /* synthetic */ void z3(int r3) {
        this.j.notifyItemChanged(r3, "FRESH");
    }

    public void H3(List<MusicInfo> r5) {
        if (r.f(r5) == false) goto L5;
        this.h.showNoData(R.drawable.icon_default_no_data, x0.k(R.string.short_tips_no_song), null);
    L6:
        this.i.clear();
        this.i.addAll(r5);
        this.j.notifyDataSetChanged();
        return;
    L5:
        this.h.hideNoData();
        goto L6
    }

    @Override // com.yy.hiyo.record.common.music.b
    public void I7() {
        MusicInfo r0 = this.m;
        if (r0 == null) goto L8;
        r0.setPlayState(2);
        this.m.setRequested(true);
        final int r1 = v3(this.m.getSongId());
        if (r1 < 0) goto L9;
        u.W(new d(this, r1));
        return;
    L9:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.record.common.music.b
    public void k3() {
        MusicInfo r0 = this.m;
        if (r0 == null) goto L8;
        r0.setPlayState(3);
        this.m.setRequested(false);
        b0.a.C();
        final int r1 = v3(this.m.getSongId());
        if (r1 < 0) goto L9;
        u.W(new b(this, r1));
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
        com.yy.hiyo.record.common.mtv.musiclib.a r0 = this.k;
        if (r0 == null) goto L8;
        r0.l(r3, "singersong");
    L8:
        com.yy.hiyo.videorecord.utils.a.a.m(r3.getSongId(), "2");
    }

    @Override // com.yy.hiyo.record.common.mtv.musiclib.widget.MusicLibMusicHolder.b
    public void n(MusicInfo r7) {
        if (r7 == null) goto L32;
        if (r.e(r7.getAudioUrl()) == true) goto L32;
        if (r7.getPlayState() == 3) goto L10;
    L29:
        D3(r7);
        return;
    L10:
        if (this.m == null) goto L15;
        if (r7.getSongId() == this.m.getSongId()) goto L29;
    L15:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L18;
        ToastUtils.l(com.yy.base.g.b, R.string.network_error);
        return;
    L18:
        MusicInfo r1 = this.m;
        if (r1 == null) goto L21;
        D3(r1);
    L21:
        this.m = r7;
        r7.setPlayState(1);
        r7.setRequested(true);
        if (w1.j0(r7.getDownloadLocalUrl()) == false) goto L24;
        r7.setLocalPath(r7.getDownloadLocalUrl());
        b0 r2 = b0.a;
        String r3 = r7.getLocalPath();
    L25:
        r2.u(r3);
        int r4 = v3(r7.getSongId());
        if (r4 < 0) goto L28;
        this.j.notifyItemChanged(r4, "FRESH");
        return;
    L28:
        this.m = null;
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
        if (r2.getId() != R.id.iv_close) goto L8;
        this.f.setEnabled(false);
        com.yy.hiyo.record.common.mtv.musiclib.panel.c r3 = this.l;
        if (r3 == null) goto L9;
        r3.exit();
        return;
    L9:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b0.a.F(this);
        m.l("MusicLibHistoryView", "historyView deathwindow ", new Object[0]);
    }

    public void setOnSelectSongListener(com.yy.hiyo.record.common.mtv.musiclib.a r1) {
        this.k = r1;
    }

    public void setPanelUICallBack(com.yy.hiyo.record.common.mtv.musiclib.panel.c r1) {
        this.l = r1;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((com.yy.hiyo.record.common.mtv.musiclib.history.a) r1);
    }

    public void setPresenter(com.yy.hiyo.record.common.mtv.musiclib.history.a r1) {
        this.d = r1;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.record.common.music.b
    public void xa() {
        MusicInfo r0 = this.m;
        if (r0 == null) goto L8;
        r0.setPlayState(3);
        this.m.setRequested(false);
        b0.a.C();
        final int r1 = v3(this.m.getSongId());
        if (r1 < 0) goto L9;
        u.W(new c(this, r1));
        return;
    L9:
        return;
    }
}
