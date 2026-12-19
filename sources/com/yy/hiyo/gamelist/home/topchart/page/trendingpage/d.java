package com.yy.hiyo.gamelist.home.topchart.page.trendingpage;

import android.content.Context;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.gamelist.databinding.y;
import com.yy.hiyo.gamelist.home.adapter.item.topchart.e;
import com.yy.hiyo.gamelist.home.adapter.item.topchart.g;
import com.yy.weight.extensions.k;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.RankType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class d extends YYLinearLayout implements com.yy.hiyo.gamelist.home.topchart.page.a {

    @NotNull
    public static final a j = null;

    @NotNull
    private g a;
    private TrendingViewAdapter b;

    @NotNull
    private String c;

    @NotNull
    private final Map<Integer, Long> d;
    private int f;
    private int g;

    @NotNull
    private final y h;

    @NotNull
    private final Runnable i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends RecyclerView.q {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            super.onScrollStateChanged(r2, r3);
            if (r3 != 0) goto L6;
            this.a.t0(false);
            return;
        }
    }

    static {
        j = new a(null);
    }

    public d(@NotNull Context r4, @NotNull g r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "gameRank");
        Intrinsics.checkNotNullParameter(r6, "topEntranceGid");
        super(r4);
        this.d = new LinkedHashMap();
        this.f = -1;
        this.g = -1;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r1 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        y r8 = y.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…dingListBinding::inflate)");
        this.h = r8;
        this.a = r5;
        this.c = r6;
        u();
        this.i = new com.yy.hiyo.gamelist.home.topchart.page.trendingpage.b(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r9 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = y.b(r9, this);
        goto L7
    }

    private final void A(int r6) {
        boolean r1 = false;
        m.l("TrendingPage", "gotoGame position" + r6, new Object[0]);
        com.yy.hiyo.gamelist.home.adapter.item.topchart.a r0 = this.a.f().get(r6);
        if ((r0 instanceof e) == false) goto L22;
        i r2 = (i) ServiceManagerProxy.getService(i.class);
        if (r2 == null) goto L7;
        GameInfo r3 = r2.getGameInfoByGid(((e) r0).b().getGid());
    L9:
        if (r3 == null) goto L15;
        GameDownloadInfo r4 = r3.downloadInfo;
        if (r4 == null) goto L15;
        if (r4.isDownloading() != true) goto L15;
        r1 = true;
    L15:
        if (r1 == false) goto L17;
        r3.downloadInfo.pause();
        return;
    L17:
        Message r5 = Message.obtain();
        e r7 = (e) r0;
        r5.obj = r7.b().getGid();
        com.yy.hiyo.gamelist.base.service.a r8 = (com.yy.hiyo.gamelist.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.a.class);
        if (r8 == null) goto L20;
        Intrinsics.checkNotNullExpressionValue(r5, CrashHianalyticsData.MESSAGE);
        r8.vL(r5);
    L20:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "content_click").p("topentrance_gid", this.c).p("topchart_tab_id", String.valueOf(RankType.RankType_Trending.getValue())).p("gid", r7.b().getGid()).p("row_id", String.valueOf(r6)));
        return;
    L7:
        r3 = null;
        goto L9
    }

    private static final void B(d r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        YYTextView r2 = r1.h.d;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.mTvRankTips");
        k.E(r2);
    }

    public static /* synthetic */ void r(d r0) {
        B(r0);
    }

    public static /* synthetic */ void s(d r0, BaseQuickAdapter r1, View r2, int r3) {
        z(r0, r1, r2, r3);
    }

    private final void u() {
        m.l("TrendingPage", "createView", new Object[0]);
        setOrientation(1);
        setBackgroundColor(-1);
        setPadding(0, CommonExtensionsKt.d(42).intValue(), 0, 0);
        this.h.c.setHasFixedSize(true);
        TrendingViewAdapter r0 = new TrendingViewAdapter(this.a.f());
        this.b = r0;
        r0.setOnItemClickListener(new c(this));
        YYRecyclerView r1 = this.h.c;
        TrendingViewAdapter r2 = this.b;
        TrendingViewAdapter r3 = null;
        if (r2 != null) goto L5;
        Intrinsics.x("mAdapter");
        r2 = null;
    L5:
        r1.setAdapter(r2);
        TrendingViewAdapter r4 = this.b;
        if (r4 != null) goto L8;
        Intrinsics.x("mAdapter");
    L9:
        r3.notifyDataSetChanged();
        this.h.c.addOnScrollListener(new b(this));
        return;
    L8:
        r3 = r4;
        goto L9
    }

    private static final void z(d r0, BaseQuickAdapter r1, View r2, int r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.A(r3);
    }

    public void C(@Nullable String r4) {
        boolean r0 = true;
        if (r4 != null) goto L5;
    L10:
        r0 = false;
    L11:
        if (r0 == false) goto L14;
        YYTextView r1 = this.h.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mTvRankTips");
        k.Y(r1);
        this.h.d.setText(r4);
        postDelayed(this.i, 2000);
        return;
    L14:
        return;
    L5:
        if (r4.length() <= 0) goto L7;
        boolean r2 = true;
    L8:
        if (r2 != true) goto L10;
    L7:
        r2 = false;
        goto L8
    }

    @Override // com.yy.hiyo.gamelist.home.topchart.page.a
    public void clear() {
    }

    @Override // com.yy.hiyo.gamelist.home.topchart.page.a
    public int getType() {
        return this.a.d();
    }

    @Override // com.yy.hiyo.gamelist.home.topchart.page.a
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.gamelist.home.topchart.page.a
    public void j3(@NotNull g r3) {
        Intrinsics.checkNotNullParameter(r3, "tab");
        this.a = r3;
        TrendingViewAdapter r0 = this.b;
        if (r0 != null) goto L5;
        Intrinsics.x("mAdapter");
        r0 = null;
    L5:
        r0.notifyDataSetChanged();
        C(r3.c());
        r3.g(null);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.i);
    }

    @Override // com.yy.hiyo.gamelist.home.topchart.page.a
    public void t0(boolean r8) {
        com.yy.hiyo.gamelist.home.topchart.page.a.C1925a.a(this, r8);
        RecyclerView.m r0 = this.h.c.getLayoutManager();
        if (r0 != null) goto L5;
        return;
    L5:
        if ((r0 instanceof LinearLayoutManager) == true) goto L8;
        return;
    L8:
        if (r8 == false) goto L10;
        this.f = -1;
        this.g = -1;
    L10:
        LinearLayoutManager r1 = (LinearLayoutManager) r0;
        int r9 = r1.findFirstCompletelyVisibleItemPosition();
        int r2 = r1.findLastCompletelyVisibleItemPosition();
        int r3 = this.f;
        if (r3 == (-1)) goto L27;
        int r4 = this.g;
        if (r4 == (-1)) goto L27;
        if ((r9 - r3) <= 0) goto L21;
        if (r9 > r4) goto L27;
        int r5 = r4 + 1;
    L28:
        int r6 = r2;
    L29:
        this.f = r9;
        this.g = r2;
        if (this.a.f().size() <= r6) goto L44;
        if (r5 < 0) goto L45;
        if (r5 > r6) goto L46;
    L33:
        com.yy.hiyo.gamelist.home.adapter.item.topchart.a r10 = this.a.f().get(r5);
        if ((r10 instanceof e) == true) goto L36;
    L40:
        if (r5 == r6) goto L47;
        r5 = r5 + 1;
        goto L33
    L47:
        return;
    L36:
        if (this.d.get(Integer.valueOf(r5)) == null) goto L39;
        long r7 = System.currentTimeMillis();
        Long r11 = this.d.get(Integer.valueOf(r5));
        Intrinsics.e(r11);
        if ((r7 - r11.longValue()) <= 1000) goto L40;
    L39:
        m.l("TrendingPage", "contentEventReport index:" + r5, new Object[0]);
        this.d.put(Integer.valueOf(r5), Long.valueOf(System.currentTimeMillis()));
        e r12 = (e) r10;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "content_show").p("topentrance_gid", this.c).p("topchart_tab_id", String.valueOf(RankType.RankType_Trending.getValue())).p("gid", r12.b().getGid()).p("row_id", String.valueOf(r12.d())).p("if_coin", "2").p("page_level", "2").p("cube_type", "1"));
        goto L40
    L46:
        return;
    L45:
        return;
    L44:
        return;
    L21:
        if ((r3 - r9) <= 0) goto L26;
        if (r3 >= r2) goto L24;
        r6 = r3 - 1;
    L25:
        r5 = r9;
        goto L29
    L24:
        r6 = r2;
        goto L25
    L26:
        return;
    L27:
        r5 = r9;
        goto L28
    }
}
