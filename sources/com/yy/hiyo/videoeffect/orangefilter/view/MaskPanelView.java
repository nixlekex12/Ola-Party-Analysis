package com.yy.hiyo.videoeffect.orangefilter.view;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import com.yy.weight.DotProgressBar;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class MaskPanelView extends YYFrameLayout {

    @NotNull
    private me.drakeet.multitype.f a;

    @Nullable
    private a b;

    @NotNull
    private final com.yy.hiyo.videoeffect.base.databinding.a c;

    public interface a {
        void a(@NotNull com.yy.hiyo.videoeffect.orangefilter.data.b r1);

        void c();
    }

    public static final class b extends BaseItemBinder<com.yy.hiyo.videoeffect.orangefilter.data.a, com.yy.hiyo.videoeffect.orangefilter.view.a> {
        final /* synthetic */ MaskPanelView b;

        b(MaskPanelView r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(MaskPanelView r0, View r1) {
            s(r0, r1);
        }

        private static final void s(MaskPanelView r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            a r2 = r0.getMItemClickListener();
            if (r2 == null) goto L6;
            r2.c();
            return;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.videoeffect.orangefilter.view.a) r1, (com.yy.hiyo.videoeffect.orangefilter.data.a) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.videoeffect.orangefilter.data.a r2) {
            r((com.yy.hiyo.videoeffect.orangefilter.view.a) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.videoeffect.orangefilter.view.a r2, @NotNull com.yy.hiyo.videoeffect.orangefilter.data.a r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            final MaskPanelView r4 = this.b;
            r2.u(new com.yy.hiyo.videoeffect.orangefilter.view.c(r4));
        }

        @NotNull
        protected com.yy.hiyo.videoeffect.orangefilter.view.a t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.item_close_mask);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…R.layout.item_close_mask)");
            return new com.yy.hiyo.videoeffect.orangefilter.view.a(r5);
        }
    }

    public static final class c extends BaseItemBinder<com.yy.hiyo.videoeffect.orangefilter.data.b, com.yy.hiyo.videoeffect.orangefilter.view.b> {
        final /* synthetic */ MaskPanelView b;

        c(MaskPanelView r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(MaskPanelView r0, com.yy.hiyo.videoeffect.orangefilter.data.b r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(MaskPanelView r0, com.yy.hiyo.videoeffect.orangefilter.data.b r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            a r3 = r0.getMItemClickListener();
            if (r3 == null) goto L6;
            r3.a(r1);
            return;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.videoeffect.orangefilter.view.b) r1, (com.yy.hiyo.videoeffect.orangefilter.data.b) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.videoeffect.orangefilter.data.b r2) {
            r((com.yy.hiyo.videoeffect.orangefilter.view.b) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.videoeffect.orangefilter.view.b r3, @NotNull final com.yy.hiyo.videoeffect.orangefilter.data.b r4) {
            Intrinsics.checkNotNullParameter(r3, "holder");
            Intrinsics.checkNotNullParameter(r4, "item");
            super.l(r3, r4);
            final MaskPanelView r0 = this.b;
            r3.u(new d(r0, r4));
        }

        @NotNull
        protected com.yy.hiyo.videoeffect.orangefilter.view.b t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.item_mask);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…rent, R.layout.item_mask)");
            return new com.yy.hiyo.videoeffect.orangefilter.view.b(r5);
        }
    }

    public MaskPanelView(@Nullable Context r4) {
        super(r4);
        this.a = new me.drakeet.multitype.f();
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.videoeffect.base.databinding.a r6 = com.yy.hiyo.videoeffect.base.databinding.a.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…askPanelBinding::inflate)");
        this.c = r6;
        setLayoutParams(new ViewGroup.LayoutParams(-1, w0.d(210.0f)));
        setBackgroundColor(Color.parseColor("#f3272735"));
        gc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = com.yy.hiyo.videoeffect.base.databinding.a.b(r7, this);
        goto L7
    }

    public MaskPanelView(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        this.a = new me.drakeet.multitype.f();
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.videoeffect.base.databinding.a r7 = com.yy.hiyo.videoeffect.base.databinding.a.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…askPanelBinding::inflate)");
        this.c = r7;
        setLayoutParams(new ViewGroup.LayoutParams(-1, w0.d(210.0f)));
        setBackgroundColor(Color.parseColor("#f3272735"));
        gc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.videoeffect.base.databinding.a.b(r8, this);
        goto L7
    }

    public MaskPanelView(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        this.a = new me.drakeet.multitype.f();
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.videoeffect.base.databinding.a r7 = com.yy.hiyo.videoeffect.base.databinding.a.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…askPanelBinding::inflate)");
        this.c = r7;
        setLayoutParams(new ViewGroup.LayoutParams(-1, w0.d(210.0f)));
        setBackgroundColor(Color.parseColor("#f3272735"));
        gc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.videoeffect.base.databinding.a.b(r8, this);
        goto L7
    }

    private final void gc() {
        this.a.w(com.yy.hiyo.videoeffect.orangefilter.data.a.class, new b(this));
        this.a.w(com.yy.hiyo.videoeffect.orangefilter.data.b.class, new c(this));
        GridLayoutManager r0 = new GridLayoutManager(getContext(), 5);
        this.c.c.setLayoutManager(r0);
        this.c.c.setAdapter(this.a);
        hc(true);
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

    public final void hc(boolean r3) {
        DotProgressBar r0 = this.c.b;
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

    public final void setMAdapter(@NotNull me.drakeet.multitype.f r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void setMItemClickListener(@Nullable a r1) {
        this.b = r1;
    }

    public final void setMaskList(@NotNull List<Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.a.y(r2);
        this.a.notifyDataSetChanged();
        hc(false);
    }

    public final void u2(int r2) {
        this.a.notifyItemChanged(r2);
    }
}
