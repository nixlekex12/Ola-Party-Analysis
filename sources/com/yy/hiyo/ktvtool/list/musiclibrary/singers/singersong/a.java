package com.yy.hiyo.ktvtool.list.musiclibrary.singers.singersong;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.i;
import com.scwang.smartrefresh.layout.listener.e;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import com.yy.hiyo.ktvtool.base.bean.h;
import com.yy.hiyo.ktvtool.base.callback.d;
import com.yy.hiyo.ktvtool.list.musiclibrary.view.KTVMusicItemAdapter;
import com.yy.hiyo.ktvtool.model.songList.KTVMusicListProvider;
import java.util.List;
import net.ihago.ktv.api.search.Singer;

/* JADX INFO: loaded from: classes8.dex */
public class a extends com.yy.hiyo.channel.component.base.ui.widget.a implements View.OnClickListener, KTVMusicItemAdapter.e {
    private Singer g;
    private YYImageView h;
    private RecyclerView i;
    private KTVMusicItemAdapter j;
    private SmartRefreshLayout k;
    private CommonStatusLayout l;
    private com.yy.hiyo.ktvtool.list.musiclibrary.b m;
    private com.yy.hiyo.ktvtool.base.common.b n;
    private boolean o;
    private int p;
    private final com.yy.base.event.kvo.helper.a q;

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.list.musiclibrary.singers.singersong.a$a, reason: collision with other inner class name */
    class C1990a implements e {
        final /* synthetic */ a a;

        C1990a(a r1) {
            this.a = r1;
        }

        @Override // com.scwang.smartrefresh.layout.listener.b
        public void d(@NonNull i r2) {
            if (a.v3(this.a) == false) goto L5;
            a.y3(this.a, false);
            return;
        L5:
            a.z3(this.a).r();
        }

        @Override // com.scwang.smartrefresh.layout.listener.d
        public void v0(@NonNull i r2) {
            a.y3(this.a, true);
        }
    }

    class b implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ a b;

        b(a r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.B3(this.b, this.a);
        }
    }

    class c implements d<h> {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        public void a(@NonNull h r3) {
            a.w3(this.a, r3.a);
            a.B3(this.a, r3.b);
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r1, String r2) {
            a.C3(this.a).showError();
            a.z3(this.a).w();
            a.z3(this.a).r();
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull h r1) {
            a(r1);
        }
    }

    public a(Context r1, com.yy.hiyo.ktvtool.base.common.b r2, Singer r3, int r4) {
        super(r1);
        this.o = true;
        this.q = new com.yy.base.event.kvo.helper.a(this);
        this.n = r2;
        this.g = r3;
        this.p = r4;
        D3();
    }

    static /* synthetic */ void B3(a r0, List r1) {
        r0.J3(r1);
    }

    static /* synthetic */ CommonStatusLayout C3(a r0) {
        return r0.l;
    }

    private void D3() {
        View.inflate(this.d, R.layout.layout_singers_song_channel, this);
        ((YYTextView) findViewById(R.id.tv_title)).setText(this.g.singer_name);
        YYImageView r0 = (YYImageView) findViewById(R.id.iv_close);
        this.h = r0;
        r0.setOnClickListener(this);
        findViewById(R.id.ll_container).setOnClickListener(this);
        this.k = (SmartRefreshLayout) findViewById(R.id.srl_refresh);
        CommonStatusLayout r1 = (CommonStatusLayout) findViewById(R.id.statuslayout);
        this.l = r1;
        r1.showLoading();
        RecyclerView r2 = (RecyclerView) findViewById(R.id.rv_list);
        this.i = r2;
        r2.setLayoutManager(new LinearLayoutManager(getContext()));
        KTVMusicItemAdapter r3 = new KTVMusicItemAdapter(getContext(), 4);
        this.j = r3;
        r3.t(this);
        this.i.setAdapter(this.j);
        H3(true);
        this.k.U(new C1990a(this));
    }

    private void H3(boolean r5) {
        this.n.b().d().getSingerSongList(this.g.singer_id.longValue(), r5, new c(this));
    }

    private void J3(List<KTVMusicInfo> r2) {
        this.l.hideAllStatus();
        if (r2 != null) goto L5;
    L8:
        this.l.showNoData();
    L9:
        this.k.w();
        this.k.r();
        return;
    L5:
        if (r2.isEmpty() == true) goto L8;
        this.j.setData(r2);
        goto L9
    }

    static /* synthetic */ boolean v3(a r0) {
        return r0.o;
    }

    static /* synthetic */ boolean w3(a r0, boolean r1) {
        r0.o = r1;
        return r1;
    }

    static /* synthetic */ void y3(a r0, boolean r1) {
        r0.H3(r1);
    }

    static /* synthetic */ SmartRefreshLayout z3(a r0) {
        return r0.k;
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.view.KTVMusicItemAdapter.e
    public void e3(KTVMusicInfo r4) {
        com.yy.hiyo.ktvtool.list.musiclibrary.b r0 = this.m;
        if (r0 == null) goto L19;
        int r1 = this.p;
        if (r1 != 1) goto L8;
        String r2 = "4";
    L17:
        r0.h(r4, r2);
        return;
    L8:
        if (r1 != 2) goto L11;
        r2 = "6";
        goto L17
    L11:
        if (r1 != 3) goto L14;
        r2 = "5";
        goto L17
    L14:
        if (r1 != 4) goto L16;
        r2 = "7";
        goto L17
    L16:
        r2 = "";
        goto L17
    }

    @Override // com.yy.hiyo.channel.component.base.ui.widget.a, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.q.d((KTVMusicListProvider) this.n.b().d());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (r2.getId() != R.id.iv_close) goto L6;
        this.h.setEnabled(false);
        t3();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.q.a();
    }

    @KvoMethodAnnotation(name = "singerSongDataChanged", sourceClass = KTVMusicListProvider.class)
    public void onSingerSongChanged(com.yy.base.event.kvo.b r4) {
        if (r4.i() == false) goto L5;
        return;
    L5:
        List<KTVMusicInfo> r5 = ((KTVMusicListProvider) r4.t()).getSingerSongList();
        Object[] r0 = new Object[1];
        if (r5 != null) goto L8;
        int r2 = 0;
    L9:
        r0[0] = Integer.valueOf(r2);
        com.yy.base.featurelog.d.b("FTKTVList", "onSingerSongChanged, size = %s", r0);
        if (u.O() == false) goto L12;
        J3(r5);
        return;
    L12:
        u.W(new b(this, r5));
        return;
    L8:
        r2 = r5.size();
        goto L9
    }

    public void setOnSelectSongListener(com.yy.hiyo.ktvtool.list.musiclibrary.b r1) {
        this.m = r1;
    }
}
