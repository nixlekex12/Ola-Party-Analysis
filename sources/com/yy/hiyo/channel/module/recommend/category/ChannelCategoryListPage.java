package com.yy.hiyo.channel.module.recommend.category;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.module.recommend.base.bean.s;
import com.yy.hiyo.channel.module.recommend.base.bean.x0;
import com.yy.hiyo.channel.module.recommend.base.bean.y0;
import com.yy.hiyo.channel.module.recommend.base.bean.z0;
import com.yy.hiyo.channel.module.recommend.databinding.y1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.room.api.rrec.ECategory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ChannelCategoryListPage extends YYFrameLayout implements com.yy.appbase.common.event.b {
    private final int a;

    @NotNull
    private final String b;

    @NotNull
    private final j c;

    @NotNull
    private final y1 d;

    @NotNull
    private final List<Object> f;

    @NotNull
    private final me.drakeet.multitype.f g;

    @Nullable
    private GridLayoutManager h;

    @NotNull
    private final Map<Integer, Long> i;
    private int j;
    private int k;

    @NotNull
    private final kotlin.j l;

    public static final class a extends GridLayoutManager.b {
        final /* synthetic */ ChannelCategoryListPage a;

        a(ChannelCategoryListPage r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r2) {
            return ChannelCategoryListPage.pc(this.a, r2);
        }
    }

    public static final class b extends RecyclerView.l {
        private final int a;
        private final int b;
        private final int c;
        final /* synthetic */ ChannelCategoryListPage d;

        b(ChannelCategoryListPage r1) {
            this.d = r1;
            this.a = w0.d(5.0f);
            this.b = w0.d(10.0f);
            this.c = w0.d(15.0f);
        }

        private final int b(int r5, int r6) {
            Object r0 = ChannelCategoryListPage.wc(this.d).get(r5);
            boolean r3 = true;
            if (r5 != r.o(ChannelCategoryListPage.wc(this.d))) goto L6;
        L4:
            boolean r7 = true;
        L13:
            if ((r0 instanceof com.yy.appbase.recommend.bean.d) == false) goto L15;
            boolean r8 = true;
        L16:
            if (r8 == false) goto L18;
            boolean r9 = true;
        L19:
            if (r9 == false) goto L21;
            boolean r10 = true;
        L22:
            if (r10 == false) goto L24;
            boolean r11 = true;
        L25:
            if (r11 == true) goto L28;
            r3 = r0 instanceof s;
        L28:
            if (r7 == false) goto L32;
            if (r3 == true) goto L32;
            return 0;
        L32:
            return this.b;
        L24:
            r11 = r0 instanceof com.yy.hiyo.channel.module.recommend.base.bean.r;
            goto L25
        L21:
            r10 = r0 instanceof z0;
            goto L22
        L18:
            r9 = r0 instanceof com.yy.appbase.recommend.bean.a;
            goto L19
        L15:
            r8 = r0 instanceof com.yy.appbase.recommend.bean.g;
            goto L16
        L6:
            if (r5 != (r.o(ChannelCategoryListPage.wc(this.d)) - 1)) goto L11;
            if (r6 != 0) goto L11;
            ChannelCategoryListPage r12 = this.d;
            if (ChannelCategoryListPage.pc(r12, r.o(ChannelCategoryListPage.wc(r12))) == 1) goto L4;
        L11:
            r7 = false;
            goto L13
        }

        private final int d(int r4, int r5) {
            Object r6 = ChannelCategoryListPage.wc(this.d).get(r4);
            boolean r1 = true;
            if (r4 == 0) goto L8;
            if (r4 == 1) goto L7;
        L5:
            boolean r7 = false;
        L10:
            if ((r6 instanceof com.yy.appbase.recommend.bean.d) == false) goto L12;
            boolean r2 = true;
        L13:
            if (r2 == false) goto L15;
            boolean r3 = true;
        L16:
            if (r3 == false) goto L18;
            boolean r8 = true;
        L19:
            if (r8 == false) goto L21;
            boolean r9 = true;
        L22:
            if (r9 == false) goto L24;
            boolean r10 = true;
        L25:
            if (r10 == true) goto L28;
            r1 = r6 instanceof x0;
        L28:
            if (r1 == false) goto L32;
            if (r7 == true) goto L31;
            return 0;
        L31:
            return this.c;
        L32:
            return 0;
        L24:
            r10 = r6 instanceof s;
            goto L25
        L21:
            r9 = r6 instanceof com.yy.hiyo.channel.module.recommend.base.bean.r;
            goto L22
        L18:
            r8 = r6 instanceof z0;
            goto L19
        L15:
            r3 = r6 instanceof com.yy.appbase.recommend.bean.a;
            goto L16
        L12:
            r2 = r6 instanceof com.yy.appbase.recommend.bean.g;
            goto L13
        L7:
            if (ChannelCategoryListPage.pc(this.d, 0) == 2) goto L5;
        L8:
            r7 = true;
            goto L10
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r3, @NotNull View r4, @NotNull RecyclerView r5, @NotNull RecyclerView.x r6) {
            Intrinsics.checkNotNullParameter(r3, "outRect");
            Intrinsics.checkNotNullParameter(r4, "view");
            Intrinsics.checkNotNullParameter(r5, "parent");
            Intrinsics.checkNotNullParameter(r6, "state");
            int r7 = r5.getChildAdapterPosition(r4);
            RecyclerView.a0 r8 = r5.getChildViewHolder(r4);
            if ((r8 instanceof com.yy.hiyo.channel.module.recommend.partymaster.viewholder.e) == false) goto L5;
            return;
        L5:
            if ((r8 instanceof com.yy.hiyo.channel.module.recommend.partymaster.viewholder.i) == true) goto L24;
            ViewGroup.LayoutParams r9 = r4.getLayoutParams();
            Intrinsics.f(r9, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
            int r10 = ((GridLayoutManager.LayoutParams) r9).c();
            int r11 = d(r7, r10);
            int r0 = b(r7, r10);
            if (ChannelCategoryListPage.pc(this.d, r7) == 1) goto L10;
            r3.set(0, r11, 0, r0);
            return;
        L10:
            if (e0.i() == false) goto L15;
            if (r10 == 0) goto L14;
            if (r10 != 1) goto L25;
        L18:
            int r12 = this.c;
            int r13 = this.a;
        L19:
            r3.set(r12, r11, r13, r0);
            return;
        L25:
            return;
        L14:
            r12 = this.a;
            r13 = this.c;
            goto L19
        L15:
            if (r10 == 0) goto L18;
            if (r10 == 1) goto L14;
            return;
        }
    }

    public static final class c extends RecyclerView.q {
        final /* synthetic */ ChannelCategoryListPage a;

        c(ChannelCategoryListPage r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            super.onScrollStateChanged(ChannelCategoryListPage.uc(this.a).h, r3);
            if (r3 != 0) goto L6;
            ChannelCategoryListPage.qc(this.a, false);
            return;
        }
    }

    public ChannelCategoryListPage(@NotNull Context r4, int r5, @NotNull String r6, @NotNull j r7) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r6, "topEntranceGid");
        Intrinsics.checkNotNullParameter(r7, "callBack");
        super(r4);
        this.a = r5;
        this.b = r6;
        this.c = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        y1 r10 = y1.c(r9, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(\n        …inding::inflate\n        )");
        this.d = r10;
        ArrayList r11 = new ArrayList();
        this.f = r11;
        me.drakeet.multitype.f r12 = new me.drakeet.multitype.f(r11);
        this.g = r12;
        this.i = new LinkedHashMap();
        this.j = -1;
        this.k = -1;
        this.l = k.b(new ChannelCategoryListPage$thisEventHandlerProvider$2(this));
        Ic();
        Ec();
        Fc();
        GridLayoutManager r13 = new GridLayoutManager(r4, 2);
        r13.t(new a(this));
        this.h = r13;
        r10.h.setLayoutManager(r13);
        r10.h.addItemDecoration(new b(this));
        r12.w(com.yy.appbase.recommend.bean.g.class, com.yy.hiyo.channel.module.recommend.v2.viewholder.h.r.a(getThisEventHandlerProvider()));
        r10.h.setAdapter(r12);
        r10.h.addOnScrollListener(new c(this));
        r10.i.R(new e(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r14 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        r10 = y1.c(r14, this, true);
        goto L7
    }

    private final void Ac(boolean r7) {
        GridLayoutManager r0 = this.h;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r7 == false) goto L8;
        this.j = -1;
        this.k = -1;
    L8:
        if (r0 == null) goto L10;
        int r8 = r0.findFirstCompletelyVisibleItemPosition();
    L11:
        GridLayoutManager r1 = this.h;
        if (r1 == null) goto L14;
        int r2 = r1.findLastCompletelyVisibleItemPosition();
    L15:
        int r3 = this.j;
        if (r3 == (-1)) goto L32;
        int r4 = this.k;
        if (r4 == (-1)) goto L32;
        if ((r8 - r3) <= 0) goto L26;
        if (r8 > r4) goto L32;
        int r5 = r4 + 1;
    L33:
        int r6 = r2;
    L34:
        this.j = r8;
        this.k = r2;
        if (this.f.size() <= r6) goto L54;
        if (r6 < r5) goto L56;
        if (r5 < 0) goto L57;
        if (r5 <= r6) goto L40;
        return;
    L40:
        if (this.i.get(Integer.valueOf(r5)) == null) goto L43;
        long r9 = System.currentTimeMillis();
        Long r10 = this.i.get(Integer.valueOf(r5));
        Intrinsics.e(r10);
        if ((r9 - r10.longValue()) > 1000) goto L43;
    L52:
        if (r5 == r6) goto L59;
        r5 = r5 + 1;
        goto L40
    L59:
        return;
    L43:
        this.i.put(Integer.valueOf(r5), Long.valueOf(System.currentTimeMillis()));
        com.yy.yylite.commonbase.hiido.a r11 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "content_show").p("page_level", "2").p("topentrance_gid", this.b);
        Object r12 = this.f.get(r5);
        if ((r12 instanceof com.yy.appbase.recommend.bean.c) == false) goto L46;
        com.yy.appbase.recommend.bean.c r13 = (com.yy.appbase.recommend.bean.c) r12;
    L47:
        if (r13 == null) goto L50;
        String r14 = r13.getId();
        if (r14 == null) goto L50;
    L51:
        com.yy.yylite.commonbase.hiido.i.O(r11.p("gid", r14).p("row_id", String.valueOf(r5 / 2)));
    L50:
        r14 = "";
        goto L51
    L46:
        r13 = null;
        goto L47
    L57:
        return;
    L56:
        return;
    L54:
        return;
    L26:
        if ((r3 - r8) <= 0) goto L31;
        if (r3 >= r2) goto L29;
        r6 = r3 - 1;
    L30:
        r5 = r8;
        goto L34
    L29:
        r6 = r2;
        goto L30
    L31:
        return;
    L32:
        r5 = r8;
        goto L33
    L14:
        r2 = -1;
        goto L15
    L10:
        r8 = -1;
        goto L11
    }

    private static final void Cc(ChannelCategoryListPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Ac(true);
    }

    private final void Ec() {
        this.d.m.setBackground(com.yy.base.utils.x0.e(R.drawable.channel_category_dark_bg));
        this.d.d.setBackground(com.yy.base.utils.x0.e(R.drawable.channel_category_bg_gradient));
        this.d.n.setBackgroundResource(R.color.color_2c0054);
        this.d.l.setTextColor(com.yy.base.utils.x0.b(R.color.white));
    }

    private final void Fc() {
        if (this.a != ECategory.EKTV.getValue()) goto L7;
        this.d.l.setText(com.yy.base.utils.x0.k(R.string.title_category_ktv_party));
        this.d.j.setText(com.yy.base.utils.x0.k(R.string.title_category_ktv_party));
        YYTextView r0 = this.d.g;
        int r1 = R.string.tips_category_ktv_party;
    L5:
        r0.setText(com.yy.base.utils.x0.k(r1));
        return;
    L7:
        if (this.a != ECategory.EPickMe.getValue()) goto L10;
        this.d.l.setText(com.yy.base.utils.x0.k(R.string.title_category_pickme_party));
        this.d.j.setText(com.yy.base.utils.x0.k(R.string.title_category_pickme_party));
        r0 = this.d.g;
        r1 = R.string.tips_category_pickme_party;
        goto L5
    L10:
        if (this.a != ECategory.ERadioVideo.getValue()) goto L13;
        this.d.l.setText(com.yy.base.utils.x0.k(R.string.title_category_radio_video_party));
        this.d.j.setText(com.yy.base.utils.x0.k(R.string.title_category_radio_video_party));
        r0 = this.d.g;
        r1 = R.string.tips_category_radio_video_party;
        goto L5
    }

    private final void Ic() {
        Context r0 = getContext();
        if ((r0 instanceof AppCompatActivity) == false) goto L5;
        AppCompatActivity r1 = (AppCompatActivity) r0;
    L6:
        if (r1 == null) goto L8;
        r1.setSupportActionBar(this.d.k);
    L8:
        this.d.b.addOnOffsetChangedListener(new f(this));
        this.d.f.setTitle("");
        this.d.k.setTitle("");
        this.d.c.setOnClickListener(new g(this));
        YYTextView r2 = this.d.j;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.titleTv");
        com.yy.weight.extensions.k.D(r2, FontUtils.FontType.HagoTitle);
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void Jc(ChannelCategoryListPage r4, AppBarLayout r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r5 == null) goto L9;
        float r7 = Math.abs(r6 * 1.0f) / r5.getTotalScrollRange();
        r4.d.n.setAlpha(r7);
        float r0 = 1 - r7;
        r4.d.j.setAlpha(r0);
        r4.d.g.setAlpha(r0);
        double r8 = r7;
        YYTextView r9 = r4.d.l;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.topBarTitleTv");
        if (r8 <= 0.8d) goto L7;
        com.yy.weight.extensions.k.Y(r9);
        return;
    L7:
        com.yy.weight.extensions.k.E(r9);
        return;
    }

    private static final void Kc(ChannelCategoryListPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.onBack();
    }

    public static /* synthetic */ void gc(ChannelCategoryListPage r0, View r1) {
        Kc(r0, r1);
    }

    private final ChannelCategoryListPage$thisEventHandlerProvider$2.a getThisEventHandlerProvider() {
        return (ChannelCategoryListPage$thisEventHandlerProvider$2.a) this.l.getValue();
    }

    public static /* synthetic */ void hc(ChannelCategoryListPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        mc(r0, r1);
    }

    public static /* synthetic */ void jc(ChannelCategoryListPage r0, AppBarLayout r1, int r2) {
        Jc(r0, r1, r2);
    }

    public static /* synthetic */ void lc(ChannelCategoryListPage r0) {
        Cc(r0);
    }

    private static final void mc(ChannelCategoryListPage r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.c.h();
    }

    public static final /* synthetic */ int pc(ChannelCategoryListPage r0, int r1) {
        return r0.xc(r1);
    }

    public static final /* synthetic */ void qc(ChannelCategoryListPage r0, boolean r1) {
        r0.Ac(r1);
    }

    public static final /* synthetic */ y1 uc(ChannelCategoryListPage r0) {
        return r0.d;
    }

    public static final /* synthetic */ List wc(ChannelCategoryListPage r0) {
        return r0.f;
    }

    private final int xc(int r3) {
        if (r3 >= 0) goto L4;
        return 0;
    L4:
        if (r3 > r.o(this.f)) goto L23;
        Object r4 = this.f.get(r3);
        if ((r4 instanceof com.yy.appbase.recommend.bean.d) == false) goto L9;
        boolean r0 = true;
    L10:
        if (r0 == false) goto L12;
        boolean r1 = true;
    L13:
        if (r1 == false) goto L15;
        boolean r5 = true;
    L16:
        if (r5 == true) goto L22;
        return 2;
    L22:
        return 1;
    L15:
        r5 = r4 instanceof y0;
        goto L16
    L12:
        r1 = r4 instanceof com.yy.hiyo.channel.module.recommend.base.bean.r;
        goto L13
    L9:
        r0 = r4 instanceof com.yy.appbase.recommend.bean.g;
        goto L10
    L23:
        return 0;
    }

    public final void Bc() {
        u.r(new h(this), 500);
    }

    public final void Mc(@NotNull List<? extends com.yy.appbase.recommend.bean.c> r3) {
        Intrinsics.checkNotNullParameter(r3, "dataList");
        if ((!r3.isEmpty()) == false) goto L5;
        this.f.addAll(r3);
        this.g.notifyItemInserted(this.f.size() - r3.size());
        this.d.i.r();
        return;
    L5:
        this.d.i.v();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.appbase.common.event.b
    public void ne(@NotNull com.yy.appbase.common.event.a r4, @Nullable Map<String, ? extends Object> r5) {
        Intrinsics.checkNotNullParameter(r4, "event");
        if ((r4 instanceof com.yy.appbase.recommend.common.c) == false) goto L6;
        com.yy.appbase.recommend.common.c r6 = (com.yy.appbase.recommend.common.c) r4;
        this.c.rA(r6.a());
        int r7 = this.f.indexOf(r6.a());
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "content_click").p("page_level", "2").p("topentrance_gid", this.b).p("gid", r6.a().getId()).p("row_id", String.valueOf(r7 / 2)));
        return;
    }

    public final void setData(@NotNull List<? extends com.yy.appbase.recommend.bean.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "dataList");
        if ((!r2.isEmpty()) == false) goto L6;
        this.f.clear();
        this.f.addAll(r2);
        this.g.notifyDataSetChanged();
        return;
    }
}
