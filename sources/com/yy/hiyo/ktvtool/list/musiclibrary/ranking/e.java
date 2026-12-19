package com.yy.hiyo.ktvtool.list.musiclibrary.ranking;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.i;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import com.yy.hiyo.ktvtool.base.bean.KTVRankingInfo;
import com.yy.hiyo.ktvtool.base.bean.h;
import com.yy.hiyo.ktvtool.list.musiclibrary.view.KTVMusicItemAdapter;
import com.yy.hiyo.ktvtool.model.songList.KTVMusicListProvider;
import java.util.List;
import net.ihago.ktv.api.search.RankingType;

/* JADX INFO: loaded from: classes8.dex */
public class e extends YYConstraintLayout implements KTVMusicItemAdapter.e, com.yy.hiyo.ktvtool.list.musiclibrary.ranking.a {
    private Context d;
    private RecyclerView f;
    private KTVMusicItemAdapter g;
    private SmartRefreshLayout h;
    private CommonStatusLayout i;
    private com.yy.hiyo.ktvtool.list.musiclibrary.b j;
    private com.yy.hiyo.ktvtool.base.common.b k;
    private boolean l;
    private RankingType m;
    private final com.yy.base.event.kvo.helper.a n;

    class a implements com.scwang.smartrefresh.layout.listener.e {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // com.scwang.smartrefresh.layout.listener.b
        public void d(@NonNull i r2) {
            if (e.r3(this.a) == false) goto L5;
            e.t3(this.a, false);
            return;
        L5:
            e.u3(this.a).r();
        }

        @Override // com.scwang.smartrefresh.layout.listener.d
        public void v0(@NonNull i r2) {
            e.t3(this.a, true);
        }
    }

    class b implements Runnable {
        final /* synthetic */ KTVRankingInfo a;
        final /* synthetic */ e b;

        b(e r1, KTVRankingInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.v3(this.b, this.a.getRankingList());
        }
    }

    class c implements com.yy.hiyo.ktvtool.base.callback.d<h> {
        final /* synthetic */ e a;

        c(e r1) {
            this.a = r1;
        }

        public void a(@NonNull h r3) {
            e.s3(this.a, r3.a);
            e.v3(this.a, r3.b);
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r1, String r2) {
            e.w3(this.a).showError();
            e.u3(this.a).w();
            e.u3(this.a).r();
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull h r1) {
            a(r1);
        }
    }

    public e(Context r2, com.yy.hiyo.ktvtool.base.common.b r3, RankingType r4) {
        super(r2);
        this.l = true;
        this.n = new com.yy.base.event.kvo.helper.a(this);
        this.d = r2;
        this.m = r4;
        this.k = r3;
        y3();
    }

    private void B3(List<KTVMusicInfo> r2) {
        this.i.hideAllStatus();
        if (r2 != null) goto L5;
    L8:
        this.i.showNoData();
    L9:
        this.h.w();
        this.h.r();
        return;
    L5:
        if (r2.isEmpty() == true) goto L8;
        this.g.setData(r2);
        goto L9
    }

    static /* synthetic */ boolean r3(e r0) {
        return r0.l;
    }

    static /* synthetic */ boolean s3(e r0, boolean r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ void t3(e r0, boolean r1) {
        r0.z3(r1);
    }

    static /* synthetic */ SmartRefreshLayout u3(e r0) {
        return r0.h;
    }

    static /* synthetic */ void v3(e r0, List r1) {
        r0.B3(r1);
    }

    static /* synthetic */ CommonStatusLayout w3(e r0) {
        return r0.i;
    }

    private void y3() {
        View.inflate(this.d, R.layout.layout_ranking_page_channel, this);
        this.h = (SmartRefreshLayout) findViewById(R.id.srl_refresh);
        CommonStatusLayout r0 = (CommonStatusLayout) findViewById(R.id.statuslayout);
        this.i = r0;
        r0.showLoading();
        RecyclerView r1 = (RecyclerView) findViewById(R.id.rv_list);
        this.f = r1;
        r1.setLayoutManager(new LinearLayoutManager(getContext()));
        KTVMusicItemAdapter r2 = new KTVMusicItemAdapter(getContext(), 5);
        this.g = r2;
        r2.t(this);
        this.f.setAdapter(this.g);
        z3(true);
        this.h.U(new a(this));
    }

    private void z3(boolean r4) {
        this.k.b().d().getRankingList(this.m, r4, new c(this));
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.ranking.a
    public void A0() {
        this.n.d((KTVMusicListProvider) this.k.b().d());
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.ranking.a
    public void J0() {
        this.n.a();
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.view.KTVMusicItemAdapter.e
    public void e3(KTVMusicInfo r4) {
        com.yy.hiyo.ktvtool.list.musiclibrary.b r0 = this.j;
        if (r0 == null) goto L16;
        RankingType r1 = this.m;
        if (r1 != RankingType.kRankingAll) goto L8;
        String r2 = "8";
    L14:
        r0.h(r4, r2);
        return;
    L8:
        if (r1 != RankingType.kRankingWeek) goto L11;
        r2 = "10";
        goto L14
    L11:
        if (r1 != RankingType.kRankingMonth) goto L13;
        r2 = "11";
        goto L14
    L13:
        r2 = "";
        goto L14
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.ranking.a
    public String getPageTitle() {
        int r0 = R.string.btn_ktv_ranking_tab1;
        String r1 = x0.k(R.string.btn_ktv_ranking_tab1);
        RankingType r2 = this.m;
        if (r2 != RankingType.kRankingWeek) goto L6;
    L11:
        return x0.k(r0);
    L6:
        if (r2 != RankingType.kRankingMonth) goto L9;
        r0 = R.string.btn_ktv_ranking_tab2;
        goto L11
    L9:
        if (r2 != RankingType.kRankingAll) goto L12;
        r0 = R.string.btn_ktv_ranking_tab3;
        goto L11
    L12:
        return r1;
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.ranking.a
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "rankingDataChanged", sourceClass = KTVMusicListProvider.class)
    public void onRankingChanged(com.yy.base.event.kvo.b r4) {
        if (r4.i() == false) goto L5;
        return;
    L5:
        KTVRankingInfo r5 = ((KTVMusicListProvider) r4.t()).getRankingDataMap().get(Integer.valueOf(this.m.getValue()));
        Object[] r0 = new Object[1];
        if (r5 != null) goto L8;
        int r2 = 0;
    L9:
        r0[0] = Integer.valueOf(r2);
        com.yy.base.featurelog.d.b("FTKTVList", "onRankingChanged, size = %s", r0);
        if (u.O() == false) goto L12;
        B3(r5.getRankingList());
        return;
    L12:
        u.W(new b(this, r5));
        return;
    L8:
        r2 = r5.getRankingList().size();
        goto L9
    }

    public void setOnSelectSongListener(com.yy.hiyo.ktvtool.list.musiclibrary.b r1) {
        this.j = r1;
    }
}
