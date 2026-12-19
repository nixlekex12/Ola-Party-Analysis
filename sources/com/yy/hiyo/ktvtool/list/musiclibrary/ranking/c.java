package com.yy.hiyo.ktvtool.list.musiclibrary.ranking;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.i;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import com.yy.hiyo.ktvtool.databinding.n;
import com.yy.hiyo.ktvtool.list.musiclibrary.view.KTVMusicItemAdapter;
import com.yy.hiyo.ktvtool.model.songList.KTVMusicListProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ktv.api.search.Get3DSongListRes;
import net.ihago.ktv.api.search.ItemRecord;
import net.ihago.ktv.api.search.RankingType;
import net.ihago.ktv.api.search.Song;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class c extends YYConstraintLayout implements com.yy.hiyo.ktvtool.list.musiclibrary.ranking.a, KTVMusicItemAdapter.e {

    @NotNull
    private final com.yy.hiyo.ktvtool.base.common.b d;

    @NotNull
    private final n f;

    @NotNull
    private final RecyclerView g;

    @NotNull
    private final SmartRefreshLayout h;

    @NotNull
    private final CommonStatusLayout i;

    @Nullable
    private KTVMusicItemAdapter j;

    @Nullable
    private com.yy.hiyo.ktvtool.list.musiclibrary.b k;
    private boolean l;

    @NotNull
    private final RankingType m;

    @NotNull
    private final com.yy.base.event.kvo.helper.a n;

    @NotNull
    private String o;

    public static final class a implements com.yy.hiyo.ktvtool.base.callback.d<Get3DSongListRes> {
        final /* synthetic */ c a;
        final /* synthetic */ boolean b;

        a(c r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@NotNull Get3DSongListRes r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
            c r0 = this.a;
            String r1 = r5.cursor;
            Intrinsics.checkNotNullExpressionValue(r1, "data.cursor");
            c.w3(r0, r1);
            c.u3(this.a).Q(!r5.has_next.booleanValue());
            ArrayList r2 = new ArrayList();
            if (r.f(r5.song_lists) == true) goto L14;
            Iterator<ItemRecord> r6 = r5.song_lists.iterator();
        L6:
            if (r6.hasNext() == false) goto L14;
            ItemRecord r3 = r6.next();
            if (r3 == null) goto L10;
            Song r4 = r3.song;
        L11:
            if (r4 == null) goto L6;
            KTVMusicInfo r7 = KTVMusicInfo.convertTo(r3.song);
            r7.setRequested(this.a.getKtvHandler().b().a().isMySong(r7.getSongId()));
            r2.add(r7);
            goto L6
        L10:
            r4 = null;
        L14:
            if (this.b == false) goto L16;
            c.y3(this.a, r2);
            return;
        L16:
            ArrayList r8 = new ArrayList();
            KTVMusicItemAdapter r9 = c.t3(this.a);
            Intrinsics.e(r9);
            List<KTVMusicInfo> r10 = r9.getData();
            Intrinsics.checkNotNullExpressionValue(r10, "mAdapter!!.data");
            r8.addAll(r10);
            r8.addAll(r2);
            c.y3(this.a, r8);
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r1, @Nullable String r2) {
            if (this.b == false) goto L5;
            c.v3(this.a).showError();
            c.u3(this.a).w();
            return;
        L5:
            c.u3(this.a).r();
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(Get3DSongListRes r1) {
            a(r1);
        }
    }

    public static final class b implements com.scwang.smartrefresh.layout.listener.e {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // com.scwang.smartrefresh.layout.listener.b
        public void d(@NotNull i r2) {
            Intrinsics.checkNotNullParameter(r2, "refreshLayout");
            c.s3(this.a, false);
        }

        @Override // com.scwang.smartrefresh.layout.listener.d
        public void v0(@NotNull i r2) {
            Intrinsics.checkNotNullParameter(r2, "refreshLayout");
            c.s3(this.a, true);
        }
    }

    public c(@NotNull Context r4, @NotNull com.yy.hiyo.ktvtool.base.common.b r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "ktvHandler");
        super(r4);
        this.d = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        n r7 = n.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, tru…eChannelBinding::inflate)");
        this.f = r7;
        YYRecyclerView r0 = r7.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.rvList");
        this.g = r0;
        SmartRefreshLayout r2 = r7.d;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.srlRefresh");
        this.h = r2;
        CommonStatusLayout r8 = r7.f;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.statuslayout");
        this.i = r8;
        this.l = true;
        this.m = RankingType.kRankingWeek;
        this.n = new com.yy.base.event.kvo.helper.a(this);
        this.o = "";
        z3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = n.c(r9, this, true);
        goto L7
    }

    private final void B3(boolean r4) {
        m.l("lzw-tag", "fetchRankingList isRefresh = " + r4, new Object[0]);
        if (r4 == false) goto L5;
        this.o = "";
    L5:
        this.d.b().d().fetchNewSongList(this.o, new a(this, r4));
    }

    private final void C3() {
        this.g.setLayoutManager(new LinearLayoutManager(getContext()));
        KTVMusicItemAdapter r0 = new KTVMusicItemAdapter(getContext(), 6);
        this.j = r0;
        Intrinsics.e(r0);
        r0.t(this);
        this.g.setAdapter(this.j);
    }

    private static final void D3(c r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        KTVMusicItemAdapter r2 = r1.j;
        Intrinsics.e(r2);
        r2.notifyDataSetChanged();
    }

    private final void H3() {
        this.h.U(new b(this));
    }

    private final void J3(List<? extends KTVMusicInfo> r2) {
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
        KTVMusicItemAdapter r0 = this.j;
        Intrinsics.e(r0);
        r0.setData(r2);
        goto L9
    }

    public static /* synthetic */ void r3(c r0) {
        D3(r0);
    }

    public static final /* synthetic */ void s3(c r0, boolean r1) {
        r0.B3(r1);
    }

    public static final /* synthetic */ KTVMusicItemAdapter t3(c r0) {
        return r0.j;
    }

    public static final /* synthetic */ SmartRefreshLayout u3(c r0) {
        return r0.h;
    }

    public static final /* synthetic */ CommonStatusLayout v3(c r0) {
        return r0.i;
    }

    public static final /* synthetic */ void w3(c r0, String r1) {
        r0.o = r1;
    }

    public static final /* synthetic */ void y3(c r0, List r1) {
        r0.J3(r1);
    }

    private final void z3() {
        H3();
        C3();
        this.i.showLoading();
        B3(true);
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.ranking.a
    public void A0() {
        com.yy.base.event.kvo.helper.a r0 = this.n;
        com.yy.hiyo.ktvtool.base.inter.list.a r1 = this.d.b().d();
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.ktvtool.model.songList.KTVMusicListProvider");
        r0.d((KTVMusicListProvider) r1);
        com.yy.hiyo.ktvtool.report.a.D();
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.ranking.a
    public void J0() {
        this.n.a();
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.view.KTVMusicItemAdapter.e
    public void e3(@NotNull KTVMusicInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "song");
        com.yy.hiyo.ktvtool.list.musiclibrary.b r0 = this.k;
        if (r0 == null) goto L16;
        RankingType r1 = this.m;
        if (r1 != RankingType.kRankingAll) goto L8;
        String r2 = "8";
    L14:
        Intrinsics.e(r0);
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

    @NotNull
    public final com.yy.hiyo.ktvtool.base.common.b getKtvHandler() {
        return this.d;
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.ranking.a
    @NotNull
    public String getPageTitle() {
        String r0 = x0.k(R.string.ktv_new_song_tab);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.ktv_new_song_tab)");
        return r0;
    }

    @Override // com.yy.hiyo.ktvtool.list.musiclibrary.ranking.a
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "rankingDataChanged", sourceClass = KTVMusicListProvider.class)
    public final void onRankingChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        if (r2.i() == false) goto L6;
        return;
    L6:
        if (u.O() == false) goto L8;
        KTVMusicItemAdapter r3 = this.j;
        Intrinsics.e(r3);
        r3.notifyDataSetChanged();
        return;
    L8:
        u.W(new com.yy.hiyo.ktvtool.list.musiclibrary.ranking.b(this));
    }

    public final void setOnSelectSongListener(@Nullable com.yy.hiyo.ktvtool.list.musiclibrary.b r1) {
        this.k = r1;
    }
}
