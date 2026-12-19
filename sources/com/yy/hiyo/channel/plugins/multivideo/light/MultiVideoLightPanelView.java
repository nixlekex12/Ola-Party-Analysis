package com.yy.hiyo.channel.plugins.multivideo.light;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.config.x7;
import com.yy.appbase.unifyconfig.config.z6;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.cbase.widget.GalleryLayoutManager;
import com.yy.weight.DotProgressBar;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MultiVideoLightPanelView extends YYFrameLayout {

    @NotNull
    private me.drakeet.multitype.f a;

    @Nullable
    private a b;
    private int c;

    @NotNull
    private final GalleryLayoutManager d;

    @NotNull
    private final j f;

    @NotNull
    private final com.yy.hiyo.channel.plugins.multivideo.databinding.c g;

    public interface a {
        void b();

        void c();

        void d(@NotNull x7 r1);
    }

    public static final class b extends BaseItemBinder<com.yy.hiyo.channel.plugins.multivideo.light.item.c, com.yy.hiyo.channel.plugins.multivideo.light.item.a> {
        final /* synthetic */ MultiVideoLightPanelView b;

        b(MultiVideoLightPanelView r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(MultiVideoLightPanelView r0, View r1) {
            s(r0, r1);
        }

        private static final void s(MultiVideoLightPanelView r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            MultiVideoLightPanelView.mc(r0).d.smoothScrollToPosition(0);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.channel.plugins.multivideo.light.item.a) r1, (com.yy.hiyo.channel.plugins.multivideo.light.item.c) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.channel.plugins.multivideo.light.item.c r2) {
            r((com.yy.hiyo.channel.plugins.multivideo.light.item.a) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.channel.plugins.multivideo.light.item.a r2, @NotNull com.yy.hiyo.channel.plugins.multivideo.light.item.c r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            final MultiVideoLightPanelView r4 = this.b;
            r2.u(new g(r4));
        }

        @NotNull
        protected com.yy.hiyo.channel.plugins.multivideo.light.item.a t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.item_close_light_circle);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,….item_close_light_circle)");
            return new com.yy.hiyo.channel.plugins.multivideo.light.item.a(r5);
        }
    }

    public static final class c extends BaseItemBinder<x7, com.yy.hiyo.channel.plugins.multivideo.light.item.b> {
        final /* synthetic */ MultiVideoLightPanelView b;

        c(MultiVideoLightPanelView r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(MultiVideoLightPanelView r0, x7 r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(MultiVideoLightPanelView r0, x7 r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            MultiVideoLightPanelView.mc(r0).d.smoothScrollToPosition(MultiVideoLightPanelView.lc(r0, r1));
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.channel.plugins.multivideo.light.item.b) r1, (x7) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, x7 r2) {
            r((com.yy.hiyo.channel.plugins.multivideo.light.item.b) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.channel.plugins.multivideo.light.item.b r3, @NotNull final x7 r4) {
            Intrinsics.checkNotNullParameter(r3, "holder");
            Intrinsics.checkNotNullParameter(r4, "item");
            super.l(r3, r4);
            final MultiVideoLightPanelView r0 = this.b;
            r3.u(new h(r0, r4));
        }

        @NotNull
        protected com.yy.hiyo.channel.plugins.multivideo.light.item.b t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.item_light_circle);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…layout.item_light_circle)");
            return new com.yy.hiyo.channel.plugins.multivideo.light.item.b(r5);
        }
    }

    public static final class d extends RecyclerView.q {
        final /* synthetic */ MultiVideoLightPanelView a;

        d(MultiVideoLightPanelView r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "recyclerView");
            super.onScrollStateChanged(r3, r4);
            if (r4 != 0) goto L6;
            m.l("MultiVideoLightPanelView", "idle=" + MultiVideoLightPanelView.qc(this.a).r(), new Object[0]);
            MultiVideoLightPanelView r5 = this.a;
            MultiVideoLightPanelView.wc(r5, MultiVideoLightPanelView.qc(r5).r());
            u.Z(MultiVideoLightPanelView.pc(this.a));
            u.X(MultiVideoLightPanelView.pc(this.a), 600);
            return;
        }
    }

    public static final class e extends RecyclerView.l {
        private final int a;

        e() {
            this.a = w0.d(7.5f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            int r6 = this.a;
            r2.set(r6, 0, r6, 0);
        }
    }

    public MultiVideoLightPanelView(@Nullable Context r4) {
        super(r4);
        this.a = new me.drakeet.multitype.f();
        this.d = new GalleryLayoutManager(0);
        this.f = k.b(new MultiVideoLightPanelView$mItemClickRunnable$2(this));
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.multivideo.databinding.c r6 = com.yy.hiyo.channel.plugins.multivideo.databinding.c.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…ightViewBinding::inflate)");
        this.g = r6;
        setLayoutParams(new FrameLayout.LayoutParams(-1, w0.d(130.0f)));
        Ac();
        r6.b.setOnClickListener(new com.yy.hiyo.channel.plugins.multivideo.light.e(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = com.yy.hiyo.channel.plugins.multivideo.databinding.c.b(r7, this);
        goto L7
    }

    public MultiVideoLightPanelView(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        this.a = new me.drakeet.multitype.f();
        this.d = new GalleryLayoutManager(0);
        this.f = k.b(new MultiVideoLightPanelView$mItemClickRunnable$2(this));
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.multivideo.databinding.c r7 = com.yy.hiyo.channel.plugins.multivideo.databinding.c.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ightViewBinding::inflate)");
        this.g = r7;
        setLayoutParams(new FrameLayout.LayoutParams(-1, w0.d(130.0f)));
        Ac();
        r7.b.setOnClickListener(new com.yy.hiyo.channel.plugins.multivideo.light.e(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.multivideo.databinding.c.b(r8, this);
        goto L7
    }

    public MultiVideoLightPanelView(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        this.a = new me.drakeet.multitype.f();
        this.d = new GalleryLayoutManager(0);
        this.f = k.b(new MultiVideoLightPanelView$mItemClickRunnable$2(this));
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.multivideo.databinding.c r7 = com.yy.hiyo.channel.plugins.multivideo.databinding.c.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ightViewBinding::inflate)");
        this.g = r7;
        setLayoutParams(new FrameLayout.LayoutParams(-1, w0.d(130.0f)));
        Ac();
        r7.b.setOnClickListener(new com.yy.hiyo.channel.plugins.multivideo.light.e(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.multivideo.databinding.c.b(r8, this);
        goto L7
    }

    private final void Ac() {
        this.a.w(com.yy.hiyo.channel.plugins.multivideo.light.item.c.class, new b(this));
        this.a.w(x7.class, new c(this));
        this.d.d(this.g.d, 0);
        this.d.x(new com.yy.hiyo.channel.plugins.multivideo.mask.g());
        this.g.d.setAdapter(this.a);
        this.g.d.addOnScrollListener(new d(this));
        this.g.d.addItemDecoration(new e());
        Bc(true);
    }

    public static /* synthetic */ void gc(MultiVideoLightPanelView r0) {
        setLightList$lambda$1(r0);
    }

    private final Runnable getMItemClickRunnable() {
        return (Runnable) this.f.getValue();
    }

    public static /* synthetic */ void hc(MultiVideoLightPanelView r0, View r1) {
        jc(r0, r1);
    }

    private static final void jc(MultiVideoLightPanelView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.b;
        if (r2 == null) goto L6;
        r2.b();
        return;
    }

    public static final /* synthetic */ int lc(MultiVideoLightPanelView r0, x7 r1) {
        return r0.xc(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.multivideo.databinding.c mc(MultiVideoLightPanelView r0) {
        return r0.g;
    }

    public static final /* synthetic */ Runnable pc(MultiVideoLightPanelView r0) {
        return r0.getMItemClickRunnable();
    }

    public static final /* synthetic */ GalleryLayoutManager qc(MultiVideoLightPanelView r0) {
        return r0.d;
    }

    private static final void setLightList$lambda$1(MultiVideoLightPanelView r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        u.Z(r2.getMItemClickRunnable());
        u.X(r2.getMItemClickRunnable(), 600);
    }

    public static final /* synthetic */ int uc(MultiVideoLightPanelView r0) {
        return r0.c;
    }

    public static final /* synthetic */ void wc(MultiVideoLightPanelView r0, int r1) {
        r0.c = r1;
    }

    private final int xc(x7 r8) {
        List<?> r0 = this.a.s();
        Intrinsics.checkNotNullExpressionValue(r0, "mAdapter.items");
        Iterator<T> r1 = r0.iterator();
        int r2 = 0;
    L4:
        if (r1.hasNext() == false) goto L25;
        Object r3 = r1.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L8;
        r.v();
    L8:
        String r6 = null;
        if ((r3 instanceof x7) == false) goto L11;
        x7 r5 = (x7) r3;
    L12:
        if (r5 == null) goto L16;
        z6 r7 = r5.a();
        if (r7 == null) goto L16;
        String r9 = r7.b();
    L17:
        z6 r10 = r8.a();
        if (r10 == null) goto L21;
        r6 = r10.b();
    L21:
        if (Intrinsics.c(r9, r6) == true) goto L22;
        r2 = r4;
        goto L4
    L22:
        this.g.d.smoothScrollToPosition(r2);
        return r2;
    L16:
        r9 = null;
        goto L17
    L11:
        r5 = null;
        goto L12
    L25:
        return 0;
    }

    public final void Bc(boolean r3) {
        DotProgressBar r0 = this.g.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mLightLoadingView");
        if (r3 == false) goto L8;
        if (r0.getVisibility() == 0) goto L11;
        r0.setVisibility(0);
        return;
    L11:
        return;
    L8:
        if (r0.getVisibility() == 8) goto L13;
        r0.setVisibility(8);
        return;
    }

    @NotNull
    public final me.drakeet.multitype.f getMAdapter() {
        return this.a;
    }

    @Nullable
    public final a getMItemClickListener() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u.Z(getMItemClickRunnable());
    }

    public final void setLightList(@NotNull List<Object> r3) {
        Intrinsics.checkNotNullParameter(r3, "list");
        this.a.y(r3);
        this.a.notifyDataSetChanged();
        Bc(false);
        u.X(new f(this), 400);
    }

    public final void setMAdapter(@NotNull me.drakeet.multitype.f r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void setMItemClickListener(@Nullable a r1) {
        this.b = r1;
    }
}
