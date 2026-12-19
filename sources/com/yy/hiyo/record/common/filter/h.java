package com.yy.hiyo.record.common.filter;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import androidx.lifecycle.t;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.util.u;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.mvp.base.x;
import com.yy.hiyo.videoeffect.widget.InheritedSeekBar;
import com.yy.hiyo.videorecord.databinding.m;
import com.yy.weight.DotProgressBar;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class h extends YYConstraintLayout {

    @NotNull
    private final FilterPresenter d;

    @NotNull
    private final ArrayList<Object> f;

    @Nullable
    private l g;

    @NotNull
    private final me.drakeet.multitype.f h;

    @NotNull
    private String i;

    @NotNull
    private final m j;

    public static final class a extends BaseItemBinder<com.yy.hiyo.record.data.b, com.yy.hiyo.record.common.filter.a> {
        final /* synthetic */ h b;

        a(h r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(h r0, com.yy.hiyo.record.data.b r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(h r0, com.yy.hiyo.record.data.b r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            r0.getMPresenter().qf(r1);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.record.common.filter.a) r1, (com.yy.hiyo.record.data.b) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.record.data.b r2) {
            r((com.yy.hiyo.record.common.filter.a) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.record.common.filter.a r3, @NotNull final com.yy.hiyo.record.data.b r4) {
            Intrinsics.checkNotNullParameter(r3, "holder");
            Intrinsics.checkNotNullParameter(r4, "item");
            super.l(r3, r4);
            final h r0 = this.b;
            r3.u(new g(r0, r4));
        }

        @NotNull
        protected com.yy.hiyo.record.common.filter.a t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_filter_item_view);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,….layout_filter_item_view)");
            return new com.yy.hiyo.record.common.filter.a(r5);
        }
    }

    public static final class b extends BaseItemBinder<com.yy.hiyo.record.data.f, com.yy.hiyo.record.common.filter.b> {
        final /* synthetic */ h b;

        b(h r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(h r0, com.yy.hiyo.record.data.f r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(h r0, com.yy.hiyo.record.data.f r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            r0.getMPresenter().qf(r1);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.record.common.filter.b) r1, (com.yy.hiyo.record.data.f) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.record.data.f r2) {
            r((com.yy.hiyo.record.common.filter.b) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.record.common.filter.b r3, @NotNull final com.yy.hiyo.record.data.f r4) {
            Intrinsics.checkNotNullParameter(r3, "holder");
            Intrinsics.checkNotNullParameter(r4, "item");
            super.l(r3, r4);
            final h r0 = this.b;
            r3.u(new i(r0, r4));
        }

        @NotNull
        protected com.yy.hiyo.record.common.filter.b t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_filter_item_view);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,….layout_filter_item_view)");
            return new com.yy.hiyo.record.common.filter.b(r5);
        }
    }

    public static final class c implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ h a;

        c(h r1) {
            this.a = r1;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(@Nullable SeekBar r1, int r2, boolean r3) {
            if (r3 == false) goto L5;
            this.a.getMPresenter().tf(r2);
            return;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(@Nullable SeekBar r1) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(@Nullable SeekBar r1) {
        }
    }

    public static final class d extends l.f {
        d() {
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable l r1) {
            super.o9(r1);
        }
    }

    public h(@NotNull Context r4, @NotNull FilterPresenter r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "mPresenter");
        super(r4);
        this.d = r5;
        ArrayList<Object> r6 = new ArrayList();
        this.f = r6;
        this.h = new me.drakeet.multitype.f(r6);
        this.i = "0";
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        m r9 = m.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…terPanelBinding::inflate)");
        this.j = r9;
        w3();
        v3();
        z3();
        this.d.jf();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = m.b(r10, this);
        goto L7
    }

    private static final void B3(h r8, com.yy.hiyo.record.data.a r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (u.j(r8) == false) goto L5;
        return;
    L5:
        long r0 = r9.b();
        if (r0 != 6) goto L9;
        DotProgressBar r10 = r8.j.h;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.loadingView");
        k.Y(r10);
        YYTextView r11 = r8.j.g;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.loadFailedTextView");
        k.E(r11);
        YYRecyclerView r12 = r8.j.b;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.filterRecyclerView");
        k.E(r12);
        return;
    L9:
        if (r0 != 4) goto L12;
        YYRecyclerView r13 = r8.j.b;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.filterRecyclerView");
        k.Y(r13);
        DotProgressBar r14 = r8.j.h;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.loadingView");
        k.E(r14);
        r8.H3(r8.d.ef());
        return;
    L12:
        if (r0 != 5) goto L21;
        DotProgressBar r1 = r8.j.h;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.loadingView");
        k.E(r1);
        YYTextView r2 = r8.j.g;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.loadFailedTextView");
        k.Y(r2);
        YYRecyclerView r3 = r8.j.b;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.filterRecyclerView");
        k.E(r3);
        int r4 = r9.c();
        YYTextView r15 = r8.j.g;
        if (r4 <= 0) goto L16;
        int r16 = r9.c();
    L17:
        r15.setText(r16);
        return;
    L16:
        r16 = R.string.tips_loading_fail;
        goto L17
    }

    private static final void C3(h r1, Integer r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (u.j(r1) == false) goto L5;
        return;
    L5:
        me.drakeet.multitype.f r3 = r1.h;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r3.notifyItemChanged(r2.intValue(), 1);
    }

    private static final void D3(h r1, com.yy.hiyo.record.data.h r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (u.j(r1) == false) goto L5;
        return;
    L5:
        r1.J3(r2 instanceof com.yy.hiyo.record.data.f);
    }

    private final void H3(List<? extends com.yy.hiyo.record.data.h> r2) {
        this.f.clear();
        this.f.addAll(r2);
        this.h.notifyDataSetChanged();
    }

    private final void J3(boolean r4) {
        if (r4 == false) goto L5;
        RecycleImageView r5 = this.j.d;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.filterUnableIcon");
        k.E(r5);
        YYView r6 = this.j.f;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.filterUnableSeek");
        k.E(r6);
        View r7 = this.j.c;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.filterSb");
    L6:
        k.Y(r7);
        return;
    L5:
        InheritedSeekBar r8 = this.j.c;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.filterSb");
        k.J(r8);
        RecycleImageView r9 = this.j.d;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.filterUnableIcon");
        k.Y(r9);
        r7 = this.j.f;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.filterUnableSeek");
        goto L6
    }

    public static /* synthetic */ void r3(h r0, Integer r1) {
        C3(r0, r1);
    }

    public static /* synthetic */ void s3(h r0, View r1) {
        y3(r0, r1);
    }

    public static /* synthetic */ void t3(h r0, com.yy.hiyo.record.data.h r1) {
        D3(r0, r1);
    }

    public static /* synthetic */ void u3(h r0, com.yy.hiyo.record.data.a r1) {
        B3(r0, r1);
    }

    private final void v3() {
        this.h.w(com.yy.hiyo.record.data.b.class, new a(this));
        this.h.w(com.yy.hiyo.record.data.f.class, new b(this));
        this.j.b.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.j.b.setAdapter(this.h);
    }

    private final void w3() {
        setBackgroundColor(x0.b(R.color.record_panel_bg));
        this.j.g.setOnClickListener(new com.yy.hiyo.record.common.filter.c(this));
        if (Build.VERSION.SDK_INT > 22) goto L5;
        ViewGroup.LayoutParams r0 = this.j.c.getLayoutParams();
        r0.height = -2;
        this.j.c.setLayoutParams(r0);
    L5:
        this.j.c.setOnSeekBarChangeListener(new c(this));
        this.j.c.setMax(100);
        J3(false);
    }

    private static final void y3(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.jf();
    }

    private final void z3() {
        t<com.yy.hiyo.record.data.a> r0 = this.d.ff();
        x.a r1 = x.c;
        r0.j(r1.a(this), new com.yy.hiyo.record.common.filter.d(this));
        this.d.m793if().j(r1.a(this), new e(this));
        this.d.bf().j(r1.a(this), new f(this));
        InheritedSeekBar r2 = this.j.c;
        Integer r3 = this.d.df().f();
        if (r3 != null) goto L5;
        int r4 = 0;
    L6:
        r2.setProgress(r4);
        return;
    L5:
        r4 = r3.intValue();
        goto L6
    }

    @NotNull
    public final FilterPresenter getMPresenter() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setPageSource(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "source");
        this.i = r2;
    }

    public final void x(@NotNull DefaultWindow r6) {
        Intrinsics.checkNotNullParameter(r6, "window");
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, w0.d(180.0f));
        r0.addRule(12);
        if (this.g != null) goto L5;
        l r1 = new l(getContext());
        this.g = r1;
        Intrinsics.e(r1);
        l r2 = this.g;
        Intrinsics.e(r2);
        r1.setShowAnim(r2.createBottomShowAnimation());
        l r3 = this.g;
        Intrinsics.e(r3);
        l r4 = this.g;
        Intrinsics.e(r4);
        r3.setHideAnim(r4.createBottomHideAnimation());
        l r5 = this.g;
        Intrinsics.e(r5);
        r5.setListener(new d());
    L5:
        l r7 = this.g;
        Intrinsics.e(r7);
        r7.setContent(this, r0);
        r6.getPanelLayer().xc(this.g, true);
        if (Intrinsics.c(this.i, "6") == false) goto L9;
        com.yy.hiyo.videorecord.utils.b.a.b("group_mask_pg_show", r.r(new Pair[]{new Pair("mask_mode", String.valueOf(this.d.gf()))}));
        return;
    }
}
