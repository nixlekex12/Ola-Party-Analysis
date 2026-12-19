package com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.FromType;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.bussiness.tag.vh.SquareCopyDiscoveryBannerVH;
import com.yy.hiyo.bbs.databinding.p2;
import com.yy.hiyo.bbs.databinding.t2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import net.ihago.bbs.srv.mgr.TabType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TagTabPage extends YYFrameLayout implements i {

    @NotNull
    private final t2 a;
    private kotlin.jvm.functions.n<? super k, ? super TagBean, ? super Integer, Unit> b;
    public Function2<? super Integer, ? super g0, Unit> c;
    public Function0<Unit> d;
    public Function1<? super k, Unit> f;

    @Nullable
    private TagBean g;

    @NotNull
    private List<Object> h;

    @NotNull
    private final kotlin.j i;
    private boolean j;
    private t k;
    private k l;
    private boolean m;
    private long n;

    @SourceDebugExtension
    public static final class a extends BaseItemBinder<l, g> {
        a() {
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            q((g) r1, (l) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, l r2) {
            q((g) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        protected void q(@NotNull g r2, @NotNull l r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            r2.s().b.setText(r3.a());
        }

        @NotNull
        protected g r(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
            Intrinsics.checkNotNullParameter(r5, "inflater");
            Intrinsics.checkNotNullParameter(r6, "parent");
            Context r7 = r6.getContext();
            Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
            LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
            Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
            p2 r8 = p2.c(r2, r6, false);     // Catch: Exception -> L5
        L7:
            Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
            return new g(r8);
        L5:
            e = move-exception;
            com.yy.framework.extension.c.b.a(r7, e);
            LayoutInflater r9 = LayoutInflater.from(r7);
            Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
            r8 = p2.c(r9, r6, false);
            goto L7
        }
    }

    public static final class b extends BaseItemBinder<f, BaseItemBinder.ViewHolder<f>> {
        final /* synthetic */ TagTabPage b;

        b(TagTabPage r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(TagTabPage r0, View r1) {
            r(r0, r1);
        }

        private static final void r(TagTabPage r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            r0.getOnCreateTagClick().invoke();
            b1.a.A("4");
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return n(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NotNull
        protected BaseItemBinder.ViewHolder<f> n(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            BaseItemBinder.ViewHolder<f> r0 = new BaseItemBinder.ViewHolder(k(r3, r4, R.layout.tag_square_item_create_tag));
            View r5 = r0.itemView;
            final TagTabPage r6 = this.b;
            r5.setOnClickListener(new e0(r6));
            return r0;
        }
    }

    public static final class c extends BaseItemBinder<f0, BaseItemBinder.ViewHolder<f0>> {
        final /* synthetic */ TagTabPage b;

        c(TagTabPage r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            q((BaseItemBinder.ViewHolder) r1, (f0) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return n(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, f0 r2) {
            q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NotNull
        protected BaseItemBinder.ViewHolder<f0> n(@NotNull LayoutInflater r7, @NotNull ViewGroup r8) {
            Intrinsics.checkNotNullParameter(r7, "inflater");
            Intrinsics.checkNotNullParameter(r8, "parent");
            Context r1 = this.b.getContext();
            Intrinsics.checkNotNullExpressionValue(r1, "context");
            return new BaseItemBinder.ViewHolder(new TagSquareTopBanner(r1, null, 0, 6, null));
        }

        protected void q(@NotNull BaseItemBinder.ViewHolder<f0> r2, @NotNull f0 r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            View r4 = r2.itemView;
            Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.TagSquareTopBanner");
            TagSquareTopBanner r5 = (TagSquareTopBanner) r4;
            TagTabPage r0 = this.b;
            r5.setData(r3.a());
            r5.setOnItemClick(r0.getOnBannerClick());
        }
    }

    static final class d implements com.yy.appbase.ui.widget.status.b {
        final /* synthetic */ TagTabPage a;
        final /* synthetic */ k b;

        d(TagTabPage r1, k r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.widget.status.b
        public final void a(int r2) {
            this.a.getOnRetryClick().invoke(this.b);
        }
    }

    public static final class e extends RecyclerView.q {
        final /* synthetic */ TagTabPage a;
        final /* synthetic */ t b;
        final /* synthetic */ k c;

        e(TagTabPage r1, t r2, k r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "recyclerView");
            super.onScrollStateChanged(r3, r4);
            if (r4 != 0) goto L6;
            TagTabPage.wc(this.a, r3, this.b, this.c);
            return;
        }
    }

    @JvmOverloads
    public TagTabPage(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public TagTabPage(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        t2 r8 = t2.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Top…eTagListBinding::inflate)");
        this.a = r8;
        this.h = new ArrayList();
        this.i = kotlin.k.b(new TagTabPage$multiTypeAdapter$2(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = t2.b(r9, this);
        goto L7
    }

    public /* synthetic */ TagTabPage(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ void Ac(TagTabPage r0, TagBean r1) {
        r0.Nc(r1);
    }

    private final List<Object> Bc(List<? extends Object> r4) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        Object r1 = r5.next();
        if ((r1 instanceof TagBean) == false) goto L4;
        r0.add(r1);
        goto L4
    L8:
        return r0;
    }

    private final boolean Cc() {
        t r0 = this.k;
        if (r0 != null) goto L6;
        Intrinsics.x("presenter");
        r0 = null;
    L6:
        if (r0.x().c() != FromType.ADD_TAG_GUIDE) goto L8;
        return true;
    L8:
        return false;
    }

    private final void Ec(me.drakeet.multitype.f r3, final k r4, final boolean r5) {
        r3.w(TagBean.class, new TagTabPage$registerHolder$1(r5, this, r4));
        r3.w(l.class, new a());
        r3.w(f.class, new b(this));
        r3.w(f0.class, new c(this));
        if (r4.e() != TabType.TAB_TYPE_HOT.getValue()) goto L6;
        r3.w(com.yy.hiyo.bbs.bussiness.tag.bean.t.class, SquareCopyDiscoveryBannerVH.d.c());
        return;
    }

    private final void Fc(RecyclerView r4, t r5, k r6) {
        if (this.j == true) goto L5;
        return;
    L5:
        RecyclerView.m r7 = r4.getLayoutManager();
        Intrinsics.f(r7, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager r8 = (LinearLayoutManager) r7;
        Iterator<Integer> r9 = new IntRange(r8.findFirstCompletelyVisibleItemPosition(), r8.findLastCompletelyVisibleItemPosition()).iterator();
    L7:
        if (r9.hasNext() == false) goto L20;
        int r0 = ((kotlin.collections.g0) r9).nextInt();
        List<?> r1 = getMultiTypeAdapter().s();
        Intrinsics.checkNotNullExpressionValue(r1, "multiTypeAdapter.items");
        Object r2 = kotlin.collections.r.k0(r1, r0);
        if ((r2 instanceof TagBean) == true) goto L10;
        if ((r2 instanceof f0) == true) goto L13;
        if ((r2 instanceof f) == false) goto L7;
        b1.a.B("4");
        goto L7
    L13:
        Iterator<T> r3 = ((f0) r2).a().iterator();
    L15:
        if (r3.hasNext() == false) goto L7;
        r5.h9(r6, (g0) r3.next());
        goto L15
    L10:
        r5.Y5(r6, (TagBean) r2, r0);
        goto L7
    }

    private final void Ic() {
        StringBuilder r0 = new StringBuilder();
        r0.append("reportPageShow ");
        k r1 = this.l;
        if (r1 != null) goto L5;
        Intrinsics.x("tabInfo");
        r1 = null;
    L5:
        r0.append(r1);
        r0.append(", ");
        r0.append(this.n);
        r0.append(", ");
        r0.append(this.j);
        r0.append(", ");
        r0.append(this.m);
        com.yy.base.logger.m.b("Bbs.TagSquare.TagTabPage", r0.toString(), new Object[0]);
        if ((System.currentTimeMillis() - this.n) > 2000) goto L8;
        return;
    L8:
        if (this.j == true) goto L10;
        return;
    L10:
        if (this.m == false) goto L15;
        this.n = System.currentTimeMillis();
        postDelayed(new d0(this), 1000);
        return;
    }

    private static final void Jc(TagTabPage r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        YYRecyclerView r0 = r4.a.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.contentList");
        t r1 = r4.k;
        k r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("presenter");
        r1 = null;
    L5:
        k r3 = r4.l;
        if (r3 != null) goto L8;
        Intrinsics.x("tabInfo");
    L9:
        r4.Fc(r0, r1, r2);
        return;
    L8:
        r2 = r3;
        goto L9
    }

    private static final void Mc(final TagTabPage r1, t r2, k r3, com.scwang.smartrefresh.layout.api.i r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$presenter");
        Intrinsics.checkNotNullParameter(r3, "$tabInfo");
        Intrinsics.checkNotNullParameter(r4, "it");
        r2.X9(r3).j(com.yy.hiyo.mvp.base.x.c.a(r1), new com.yy.hiyo.mvp.base.a.i(new TagTabPage$setData$lambda$2$$inlined$observe$1(r1)));
    }

    private final void Nc(TagBean r9) {
        TagBean r0 = this.g;
        this.g = r9;
        Iterator<T> r1 = this.h.iterator();
        int r2 = 0;
    L4:
        if (r1.hasNext() == false) goto L24;
        Object r3 = r1.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L9;
        kotlin.collections.r.v();
    L9:
        if ((r3 instanceof TagBean) == false) goto L23;
        TagBean r5 = (TagBean) r3;
        String r6 = r5.getMId();
        String r7 = null;
        if (r0 == null) goto L13;
        String r8 = r0.getMId();
    L15:
        if (Intrinsics.c(r6, r8) == false) goto L17;
        getMultiTypeAdapter().notifyItemChanged(r2);
    L17:
        String r10 = r5.getMId();
        if (r9 == null) goto L21;
        r7 = r9.getMId();
    L21:
        if (Intrinsics.c(r10, r7) == false) goto L23;
        getMultiTypeAdapter().notifyItemChanged(r2);
        goto L23
    L13:
        r8 = null;
    L23:
        r2 = r4;
        goto L4
    }

    private final void g3(k r2, TagBean r3, int r4) {
        kotlin.jvm.functions.n<? super k, ? super TagBean, ? super Integer, Unit> r0 = this.b;
        if (r0 != null) goto L5;
        Intrinsics.x("itemClickListener");
        r0 = null;
    L5:
        r0.invoke(r2, r3, Integer.valueOf(r4));
    }

    public static /* synthetic */ void gc(TagTabPage r0, t r1, k r2, com.scwang.smartrefresh.layout.api.i r3) {
        Mc(r0, r1, r2, r3);
    }

    private final me.drakeet.multitype.f getMultiTypeAdapter() {
        return (me.drakeet.multitype.f) this.i.getValue();
    }

    public static /* synthetic */ void hc(TagTabPage r0) {
        Jc(r0);
    }

    public static final /* synthetic */ List jc(TagTabPage r0, List r1) {
        return r0.Bc(r1);
    }

    public static final /* synthetic */ List lc(TagTabPage r0) {
        return r0.h;
    }

    public static final /* synthetic */ me.drakeet.multitype.f mc(TagTabPage r0) {
        return r0.getMultiTypeAdapter();
    }

    public static final /* synthetic */ boolean pc(TagTabPage r0) {
        return r0.Cc();
    }

    public static final /* synthetic */ boolean qc(TagTabPage r0) {
        return r0.j;
    }

    public static final /* synthetic */ void uc(TagTabPage r0, k r1, TagBean r2, int r3) {
        r0.g3(r1, r2, r3);
    }

    public static final /* synthetic */ void wc(TagTabPage r0, RecyclerView r1, t r2, k r3) {
        r0.Fc(r1, r2, r3);
    }

    public static final /* synthetic */ void xc(TagTabPage r0) {
        r0.Ic();
    }

    public final void Kc(@NotNull final t r5, @NotNull final k r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r5, "presenter");
        Intrinsics.checkNotNullParameter(r6, "tabInfo");
        this.m = true;
        this.k = r5;
        this.l = r6;
        final long r0 = System.currentTimeMillis();
        Ec(getMultiTypeAdapter(), r6, r7);
        this.a.b.setAdapter(getMultiTypeAdapter());
        r5.Wc(r6).j(com.yy.hiyo.mvp.base.x.c.a(this), new com.yy.hiyo.mvp.base.a.i(new TagTabPage$setData$$inlined$observe$1(this, r0, r6)));
        this.a.b.addOnScrollListener(new e(this, r5, r6));
        this.a.c.R(new c0(this, r5, r6));
    }

    @NotNull
    public final t2 getBinding() {
        return this.a;
    }

    @NotNull
    public final Function2<Integer, g0, Unit> getOnBannerClick() {
        Function2 r0 = this.c;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("onBannerClick");
        return null;
    }

    @NotNull
    public final Function0<Unit> getOnCreateTagClick() {
        Function0<Unit> r0 = this.d;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("onCreateTagClick");
        return null;
    }

    @NotNull
    public final Function1<k, Unit> getOnRetryClick() {
        Function1 r0 = this.f;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("onRetryClick");
        return null;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.i
    @Nullable
    public TagBean getSelectedItem() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        t r0 = this.k;
        if (r0 != null) goto L5;
        Intrinsics.x("presenter");
        r0 = null;
    L5:
        r0.T2().j(com.yy.hiyo.mvp.base.x.c.a(this), new com.yy.hiyo.mvp.base.a.i(new TagTabPage$onAttachedToWindow$$inlined$observe$1(this)));
    }

    public final void onHide() {
        StringBuilder r0 = new StringBuilder();
        r0.append("onHide ");
        k r1 = this.l;
        if (r1 != null) goto L5;
        Intrinsics.x("tabInfo");
        r1 = null;
    L5:
        r0.append(r1);
        com.yy.base.logger.m.b("Bbs.TagSquare.TagTabPage", r0.toString(), new Object[0]);
        this.j = false;
    }

    public final void onShow() {
        StringBuilder r0 = new StringBuilder();
        r0.append("onShow ");
        k r1 = this.l;
        if (r1 != null) goto L5;
        Intrinsics.x("tabInfo");
        r1 = null;
    L5:
        r0.append(r1);
        com.yy.base.logger.m.b("Bbs.TagSquare.TagTabPage", r0.toString(), new Object[0]);
        this.j = true;
        if ((true ^ this.h.isEmpty()) == false) goto L9;
        Ic();
        return;
    }

    public final void setItemClickListener(@NotNull kotlin.jvm.functions.n<? super k, ? super TagBean, ? super Integer, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.b = r2;
    }

    public final void setOnBannerClick(@NotNull Function2<? super Integer, ? super g0, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void setOnCreateTagClick(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void setOnRetryClick(@NotNull Function1<? super k, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }
}
