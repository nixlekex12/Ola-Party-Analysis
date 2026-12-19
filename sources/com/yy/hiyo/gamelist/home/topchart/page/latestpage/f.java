package com.yy.hiyo.gamelist.home.topchart.page.latestpage;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.yylite.commonbase.hiido.i;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.RankType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends YYConstraintLayout implements com.yy.hiyo.gamelist.home.topchart.page.a {

    @NotNull
    public static final a m = null;

    @NotNull
    private static final String n = null;

    @NotNull
    private final Context d;

    @NotNull
    private com.yy.hiyo.gamelist.home.adapter.item.topchart.g f;
    private RecyclerView g;

    @NotNull
    private me.drakeet.multitype.f h;

    @NotNull
    private String i;

    @NotNull
    private final Map<Integer, Long> j;
    private int k;
    private int l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends GridLayoutManager.b {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r2) {
            if (f.r3(this.a).f().size() > r2) goto L5;
        L9:
            return 1;
        L5:
            if ((f.r3(this.a).f().get(r2) instanceof com.yy.hiyo.gamelist.home.adapter.item.topchart.b) == false) goto L7;
        L8:
            return 2;
        L7:
            if ((f.r3(this.a).f().get(r2) instanceof com.yy.hiyo.gamelist.home.adapter.item.topchart.c) == false) goto L9;
            goto L8
        }
    }

    public static final class c extends RecyclerView.l {
        private final int a;
        private final int b;
        private final int c;
        final /* synthetic */ f d;

        c(f r1) {
            this.d = r1;
            this.a = w0.d(5.0f);
            this.b = w0.d(10.0f);
            this.c = w0.d(15.0f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            int r6 = r4.getChildAdapterPosition(r3);
            ViewGroup.LayoutParams r7 = r3.getLayoutParams();
            Intrinsics.f(r7, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
            int r8 = ((GridLayoutManager.LayoutParams) r7).c();
            if (r6 < f.r3(this.d).f().size()) goto L6;
            return;
        L6:
            if ((f.r3(this.d).f().get(r6) instanceof com.yy.hiyo.gamelist.home.adapter.item.topchart.d) == false) goto L21;
            boolean r9 = e0.i();
            if (r8 != 0) goto L15;
            if (r9 == false) goto L11;
            int r10 = this.a;
        L12:
            if (r9 == false) goto L14;
        L13:
            int r11 = this.c;
        L20:
            r2.set(r10, 0, r11, 0);
            return;
        L14:
            r11 = this.a;
            goto L20
        L11:
            r10 = this.c;
            goto L12
        L15:
            if (r9 == false) goto L17;
            r10 = this.c;
        L18:
            if (r9 == false) goto L13;
        L17:
            r10 = this.a;
            goto L18
        L21:
            r2.set(0, 0, 0, 0);
        }
    }

    public static final class d extends RecyclerView.q {
        final /* synthetic */ f a;

        d(f r1) {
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

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(@NotNull RecyclerView r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            super.onScrolled(r2, r3, r4);
        }
    }

    static {
        m = new a(null);
        n = "LatestPage";
    }

    public f(@NotNull Context r2, @NotNull com.yy.hiyo.gamelist.home.adapter.item.topchart.g r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "gameRank");
        Intrinsics.checkNotNullParameter(r4, "topEntranceGid");
        super(r2);
        this.j = new LinkedHashMap();
        this.k = -1;
        this.l = -1;
        this.d = r2;
        this.f = r3;
        this.i = r4;
        this.h = new me.drakeet.multitype.f(r3.f());
        s3();
    }

    public static final /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.topchart.g r3(f r0) {
        return r0.f;
    }

    private final void s3() {
        m.l(n, "createView", new Object[0]);
        View.inflate(this.d, R.layout.layout_home_page_top_charts_latest_list, this);
        YYRecyclerView r0 = new YYRecyclerView(this.d, "LatestPage");
        this.g = r0;
        r0.setBackgroundColor(x0.b(R.color.transparent));
        RecyclerView r1 = this.g;
        RecyclerView r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("mLatestlListView");
        r1 = null;
    L5:
        r1.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        CommonStatusLayout r3 = (CommonStatusLayout) findViewById(R.id.csl_status);
        RecyclerView r4 = this.g;
        if (r4 != null) goto L8;
        Intrinsics.x("mLatestlListView");
        r4 = null;
    L8:
        r3.addView(r4);
        RecyclerView r5 = this.g;
        if (r5 != null) goto L11;
        Intrinsics.x("mLatestlListView");
        r5 = null;
    L11:
        GridLayoutManager r6 = new GridLayoutManager(this.d, 2);
        r6.t(new b(this));
        r5.setLayoutManager(r6);
        this.h.w(com.yy.hiyo.gamelist.home.adapter.item.topchart.b.class, com.yy.hiyo.gamelist.home.topchart.page.latestpage.c.k.a(this.i));
        this.h.w(com.yy.hiyo.gamelist.home.adapter.item.topchart.c.class, g.g.a());
        this.h.w(com.yy.hiyo.gamelist.home.adapter.item.topchart.d.class, e.z.a(this.i));
        RecyclerView r7 = this.g;
        if (r7 != null) goto L14;
        Intrinsics.x("mLatestlListView");
        r7 = null;
    L14:
        r7.setAdapter(this.h);
        RecyclerView r8 = this.g;
        if (r8 != null) goto L17;
        Intrinsics.x("mLatestlListView");
        r8 = null;
    L17:
        r8.addItemDecoration(new c(this));
        RecyclerView r9 = this.g;
        if (r9 != null) goto L20;
        Intrinsics.x("mLatestlListView");
    L21:
        r2.addOnScrollListener(new d(this));
        return;
    L20:
        r2 = r9;
        goto L21
    }

    @Override // com.yy.hiyo.gamelist.home.topchart.page.a
    public void clear() {
    }

    @Override // com.yy.hiyo.gamelist.home.topchart.page.a
    public int getType() {
        return this.f.d();
    }

    @Override // com.yy.hiyo.gamelist.home.topchart.page.a
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.gamelist.home.topchart.page.a
    public void j3(@NotNull com.yy.hiyo.gamelist.home.adapter.item.topchart.g r2) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        this.f = r2;
        this.h.notifyDataSetChanged();
    }

    @Override // com.yy.hiyo.gamelist.home.topchart.page.a
    public void t0(boolean r8) {
        RecyclerView r0 = this.g;
        if (r0 != null) goto L5;
        Intrinsics.x("mLatestlListView");
        r0 = null;
    L5:
        RecyclerView.m r1 = r0.getLayoutManager();
        if (r1 != null) goto L8;
        return;
    L8:
        if ((r1 instanceof GridLayoutManager) == true) goto L11;
        return;
    L11:
        if (r8 == false) goto L13;
        this.k = -1;
        this.l = -1;
    L13:
        GridLayoutManager r2 = (GridLayoutManager) r1;
        int r9 = r2.findFirstCompletelyVisibleItemPosition();
        int r3 = r2.findLastCompletelyVisibleItemPosition();
        int r4 = this.k;
        if (r4 == (-1)) goto L30;
        int r5 = this.l;
        if (r5 == (-1)) goto L30;
        if ((r9 - r4) <= 0) goto L24;
        if (r9 > r5) goto L30;
        int r6 = r5 + 1;
    L31:
        int r7 = r3;
    L32:
        this.k = r9;
        this.l = r3;
        if (this.f.f().size() <= r7) goto L51;
        if (r6 < 0) goto L52;
        if (r6 > r7) goto L53;
    L36:
        com.yy.hiyo.gamelist.home.adapter.item.topchart.a r10 = this.f.f().get(r6);
        if ((r10 instanceof com.yy.hiyo.gamelist.home.adapter.item.topchart.e) == true) goto L39;
    L47:
        if (r6 == r7) goto L54;
        r6 = r6 + 1;
        goto L36
    L54:
        return;
    L39:
        if (this.j.get(Integer.valueOf(r6)) == null) goto L42;
        long r11 = System.currentTimeMillis();
        Long r12 = this.j.get(Integer.valueOf(r6));
        Intrinsics.e(r12);
        if ((r11 - r12.longValue()) <= 1000) goto L47;
    L42:
        m.l(n, "contentEventReport index:" + r6, new Object[0]);
        this.j.put(Integer.valueOf(r6), Long.valueOf(System.currentTimeMillis()));
        if ((r10 instanceof com.yy.hiyo.gamelist.home.adapter.item.topchart.b) == false) goto L45;
        String r13 = "6";
    L46:
        com.yy.hiyo.gamelist.home.adapter.item.topchart.e r14 = (com.yy.hiyo.gamelist.home.adapter.item.topchart.e) r10;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "content_show").p("topentrance_gid", this.i).p("topchart_tab_id", String.valueOf(RankType.RankType_Latest.getValue())).p("gid", r14.b().getGid()).p("row_id", String.valueOf(r14.d())).p("if_coin", "2").p("page_level", "2").p("cube_type", r13));
        goto L47
    L45:
        r13 = "1";
        goto L46
    L53:
        return;
    L52:
        return;
    L51:
        return;
    L24:
        if ((r4 - r9) <= 0) goto L29;
        if (r4 >= r3) goto L27;
        r7 = r4 - 1;
    L28:
        r6 = r9;
        goto L32
    L27:
        r7 = r3;
        goto L28
    L29:
        return;
    L30:
        r6 = r9;
        goto L31
    }
}
