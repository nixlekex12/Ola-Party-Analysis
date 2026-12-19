package com.yy.hiyo.channel.plugins.multivideo.mask;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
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
public final class MultiVideoMaskPanelView extends YYFrameLayout {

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
    private final com.yy.hiyo.channel.plugins.multivideo.databinding.e g;

    public interface a {
        void a(@NotNull com.yy.hiyo.videoeffect.orangefilter.data.b r1);

        void b();

        void c();
    }

    public static final class b extends BaseItemBinder<com.yy.hiyo.videoeffect.orangefilter.data.a, com.yy.hiyo.channel.plugins.multivideo.mask.item.a> {
        final /* synthetic */ MultiVideoMaskPanelView b;

        b(MultiVideoMaskPanelView r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(MultiVideoMaskPanelView r0, View r1) {
            s(r0, r1);
        }

        private static final void s(MultiVideoMaskPanelView r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            MultiVideoMaskPanelView.mc(r0).d.smoothScrollToPosition(0);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.channel.plugins.multivideo.mask.item.a) r1, (com.yy.hiyo.videoeffect.orangefilter.data.a) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.videoeffect.orangefilter.data.a r2) {
            r((com.yy.hiyo.channel.plugins.multivideo.mask.item.a) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.channel.plugins.multivideo.mask.item.a r2, @NotNull com.yy.hiyo.videoeffect.orangefilter.data.a r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            final MultiVideoMaskPanelView r4 = this.b;
            r2.u(new com.yy.hiyo.channel.plugins.multivideo.mask.d(r4));
        }

        @NotNull
        protected com.yy.hiyo.channel.plugins.multivideo.mask.item.a t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.item_close_mask_circle);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…t.item_close_mask_circle)");
            return new com.yy.hiyo.channel.plugins.multivideo.mask.item.a(r5);
        }
    }

    public static final class c extends BaseItemBinder<com.yy.hiyo.videoeffect.orangefilter.data.b, com.yy.hiyo.channel.plugins.multivideo.mask.item.b> {
        final /* synthetic */ MultiVideoMaskPanelView b;

        c(MultiVideoMaskPanelView r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(MultiVideoMaskPanelView r0, com.yy.hiyo.videoeffect.orangefilter.data.b r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(MultiVideoMaskPanelView r0, com.yy.hiyo.videoeffect.orangefilter.data.b r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            MultiVideoMaskPanelView.mc(r0).d.smoothScrollToPosition(MultiVideoMaskPanelView.lc(r0, r1));
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.channel.plugins.multivideo.mask.item.b) r1, (com.yy.hiyo.videoeffect.orangefilter.data.b) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.videoeffect.orangefilter.data.b r2) {
            r((com.yy.hiyo.channel.plugins.multivideo.mask.item.b) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.channel.plugins.multivideo.mask.item.b r3, @NotNull final com.yy.hiyo.videoeffect.orangefilter.data.b r4) {
            Intrinsics.checkNotNullParameter(r3, "holder");
            Intrinsics.checkNotNullParameter(r4, "item");
            super.l(r3, r4);
            final MultiVideoMaskPanelView r0 = this.b;
            r3.u(new com.yy.hiyo.channel.plugins.multivideo.mask.e(r0, r4));
        }

        @NotNull
        protected com.yy.hiyo.channel.plugins.multivideo.mask.item.b t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.item_mask_circle);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,….layout.item_mask_circle)");
            return new com.yy.hiyo.channel.plugins.multivideo.mask.item.b(r5);
        }
    }

    public static final class d extends RecyclerView.q {
        final /* synthetic */ MultiVideoMaskPanelView a;

        d(MultiVideoMaskPanelView r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "recyclerView");
            super.onScrollStateChanged(r3, r4);
            if (r4 != 0) goto L6;
            m.l("MultiVideoMaskPanelView", "idle=" + MultiVideoMaskPanelView.qc(this.a).r(), new Object[0]);
            MultiVideoMaskPanelView r5 = this.a;
            MultiVideoMaskPanelView.wc(r5, MultiVideoMaskPanelView.qc(r5).r());
            u.Z(MultiVideoMaskPanelView.pc(this.a));
            u.X(MultiVideoMaskPanelView.pc(this.a), 600);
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

    public MultiVideoMaskPanelView(@Nullable Context r4) {
        super(r4);
        this.a = new me.drakeet.multitype.f();
        this.d = new GalleryLayoutManager(0);
        this.f = k.b(new MultiVideoMaskPanelView$mItemClickRunnable$2(this));
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.multivideo.databinding.e r6 = com.yy.hiyo.channel.plugins.multivideo.databinding.e.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…MaskViewBinding::inflate)");
        this.g = r6;
        setLayoutParams(new FrameLayout.LayoutParams(-1, w0.d(130.0f)));
        Ac();
        r6.b.setOnClickListener(new com.yy.hiyo.channel.plugins.multivideo.mask.b(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = com.yy.hiyo.channel.plugins.multivideo.databinding.e.b(r7, this);
        goto L7
    }

    public MultiVideoMaskPanelView(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        this.a = new me.drakeet.multitype.f();
        this.d = new GalleryLayoutManager(0);
        this.f = k.b(new MultiVideoMaskPanelView$mItemClickRunnable$2(this));
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.multivideo.databinding.e r7 = com.yy.hiyo.channel.plugins.multivideo.databinding.e.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…MaskViewBinding::inflate)");
        this.g = r7;
        setLayoutParams(new FrameLayout.LayoutParams(-1, w0.d(130.0f)));
        Ac();
        r7.b.setOnClickListener(new com.yy.hiyo.channel.plugins.multivideo.mask.b(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.multivideo.databinding.e.b(r8, this);
        goto L7
    }

    public MultiVideoMaskPanelView(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        this.a = new me.drakeet.multitype.f();
        this.d = new GalleryLayoutManager(0);
        this.f = k.b(new MultiVideoMaskPanelView$mItemClickRunnable$2(this));
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.multivideo.databinding.e r7 = com.yy.hiyo.channel.plugins.multivideo.databinding.e.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…MaskViewBinding::inflate)");
        this.g = r7;
        setLayoutParams(new FrameLayout.LayoutParams(-1, w0.d(130.0f)));
        Ac();
        r7.b.setOnClickListener(new com.yy.hiyo.channel.plugins.multivideo.mask.b(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.multivideo.databinding.e.b(r8, this);
        goto L7
    }

    private final void Ac() {
        this.a.w(com.yy.hiyo.videoeffect.orangefilter.data.a.class, new b(this));
        this.a.w(com.yy.hiyo.videoeffect.orangefilter.data.b.class, new c(this));
        this.d.d(this.g.d, 0);
        this.d.x(new g());
        this.g.d.setAdapter(this.a);
        this.g.d.addOnScrollListener(new d(this));
        this.g.d.addItemDecoration(new e());
        Cc(true);
    }

    private final int Bc() {
        int r0 = getMultiVideoSp().getInt("mask_id", -1);
        if (r0 == (-1)) goto L23;
        List<?> r2 = this.a.s();
        Intrinsics.checkNotNullExpressionValue(r2, "mAdapter.items");
        Iterator<T> r3 = r2.iterator();
        int r4 = 0;
    L6:
        if (r3.hasNext() == false) goto L23;
        Object r5 = r3.next();
        int r6 = r4 + 1;
        if (r4 >= 0) goto L11;
        r.v();
    L11:
        if ((r5 instanceof com.yy.hiyo.videoeffect.orangefilter.data.b) == false) goto L13;
        com.yy.hiyo.videoeffect.orangefilter.data.b r7 = (com.yy.hiyo.videoeffect.orangefilter.data.b) r5;
    L14:
        if (r7 != null) goto L16;
    L18:
        boolean r8 = false;
    L19:
        if (r8 == true) goto L20;
        r4 = r6;
        goto L6
    L20:
        this.g.d.smoothScrollToPosition(r4);
        return r4;
    L16:
        if (r7.c() != r0) goto L18;
        r8 = true;
        goto L19
    L13:
        r7 = null;
    L23:
        this.g.d.smoothScrollToPosition(1);
        return 1;
    }

    public static /* synthetic */ void gc(MultiVideoMaskPanelView r0, View r1) {
        jc(r0, r1);
    }

    private final Runnable getMItemClickRunnable() {
        return (Runnable) this.f.getValue();
    }

    private final SharedPreferences getMultiVideoSp() {
        return com.yy.hiyo.voice.base.channelvoice.c.a.a();
    }

    public static /* synthetic */ void hc(MultiVideoMaskPanelView r0) {
        setMaskList$lambda$1(r0);
    }

    private static final void jc(MultiVideoMaskPanelView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.b;
        if (r2 == null) goto L6;
        r2.b();
        return;
    }

    public static final /* synthetic */ int lc(MultiVideoMaskPanelView r0, com.yy.hiyo.videoeffect.orangefilter.data.b r1) {
        return r0.xc(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.multivideo.databinding.e mc(MultiVideoMaskPanelView r0) {
        return r0.g;
    }

    public static final /* synthetic */ Runnable pc(MultiVideoMaskPanelView r0) {
        return r0.getMItemClickRunnable();
    }

    public static final /* synthetic */ GalleryLayoutManager qc(MultiVideoMaskPanelView r0) {
        return r0.d;
    }

    private static final void setMaskList$lambda$1(MultiVideoMaskPanelView r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.c = r2.Bc();
        u.Z(r2.getMItemClickRunnable());
        u.X(r2.getMItemClickRunnable(), 600);
    }

    public static final /* synthetic */ int uc(MultiVideoMaskPanelView r0) {
        return r0.c;
    }

    public static final /* synthetic */ void wc(MultiVideoMaskPanelView r0, int r1) {
        r0.c = r1;
    }

    private final int xc(com.yy.hiyo.videoeffect.orangefilter.data.b r7) {
        List<?> r0 = this.a.s();
        Intrinsics.checkNotNullExpressionValue(r0, "mAdapter.items");
        Iterator<T> r1 = r0.iterator();
        int r2 = 0;
    L4:
        if (r1.hasNext() == false) goto L21;
        Object r3 = r1.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L9;
        r.v();
    L9:
        if ((r3 instanceof com.yy.hiyo.videoeffect.orangefilter.data.b) == false) goto L11;
        com.yy.hiyo.videoeffect.orangefilter.data.b r5 = (com.yy.hiyo.videoeffect.orangefilter.data.b) r3;
    L12:
        if (r5 != null) goto L14;
    L16:
        boolean r6 = false;
    L17:
        if (r6 == true) goto L18;
        r2 = r4;
        goto L4
    L18:
        this.g.d.smoothScrollToPosition(r2);
        return r2;
    L14:
        if (r5.c() != r7.c()) goto L16;
        r6 = true;
        goto L17
    L11:
        r5 = null;
        goto L12
    L21:
        return 0;
    }

    public final void Cc(boolean r3) {
        DotProgressBar r0 = this.g.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mMaskLoadingView");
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

    public final void setMAdapter(@NotNull me.drakeet.multitype.f r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void setMItemClickListener(@Nullable a r1) {
        this.b = r1;
    }

    public final void setMaskList(@NotNull List<Object> r3) {
        Intrinsics.checkNotNullParameter(r3, "list");
        this.a.y(r3);
        this.a.notifyDataSetChanged();
        Cc(false);
        u.X(new com.yy.hiyo.channel.plugins.multivideo.mask.c(this), 400);
    }

    public final void u2(int r1) {
        this.a.notifyDataSetChanged();
    }
}
