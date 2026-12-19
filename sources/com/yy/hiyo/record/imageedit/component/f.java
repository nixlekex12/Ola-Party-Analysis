package com.yy.hiyo.record.imageedit.component;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.SeekBar;
import androidx.lifecycle.t;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;
import com.yy.hiyo.record.common.filter.FilterPresenter;
import com.yy.hiyo.videoeffect.widget.InheritedSeekBar;
import com.yy.weight.DotProgressBar;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class f extends com.yy.hiyo.record.imageedit.component.a {

    @NotNull
    public static final a r = null;

    @NotNull
    private final ArrayList<Object> g;

    @NotNull
    private final me.drakeet.multitype.f h;

    @Nullable
    private InheritedSeekBar i;

    @Nullable
    private CheckBox j;

    @Nullable
    private RecycleImageView k;

    @Nullable
    private YYView l;

    @Nullable
    private RecyclerView m;

    @Nullable
    private DotProgressBar n;

    @Nullable
    private YYTextView o;

    @Nullable
    private View p;

    @Nullable
    private FilterPresenter q;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends BaseItemBinder<com.yy.hiyo.record.data.b, com.yy.hiyo.record.common.filter.a> {
        final /* synthetic */ f b;

        b(f r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(f r0, com.yy.hiyo.record.data.b r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(f r0, com.yy.hiyo.record.data.b r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            FilterPresenter r3 = r0.p();
            Intrinsics.e(r3);
            r3.qf(r1);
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
            final f r0 = this.b;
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

    public static final class c extends BaseItemBinder<com.yy.hiyo.record.data.f, com.yy.hiyo.record.common.filter.b> {
        final /* synthetic */ f b;

        c(f r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(f r0, com.yy.hiyo.record.data.f r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(f r0, com.yy.hiyo.record.data.f r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            FilterPresenter r3 = r0.p();
            Intrinsics.e(r3);
            r3.qf(r1);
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
            final f r0 = this.b;
            r3.u(new h(r0, r4));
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

    public static final class d implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ f a;

        d(f r1) {
            this.a = r1;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(@Nullable SeekBar r1, int r2, boolean r3) {
            if (r3 == false) goto L5;
            FilterPresenter r4 = this.a.p();
            Intrinsics.e(r4);
            r4.tf(r2);
            return;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(@Nullable SeekBar r1) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(@Nullable SeekBar r1) {
        }
    }

    static {
        r = new a(null);
    }

    public f() {
        ArrayList<Object> r0 = new ArrayList();
        this.g = r0;
        this.h = new me.drakeet.multitype.f(r0);
    }

    public static /* synthetic */ void k(f r0, View r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void l(f r0, com.yy.hiyo.record.data.a r1) {
        r(r0, r1);
    }

    public static /* synthetic */ void m(f r0, Integer r1) {
        s(r0, r1);
    }

    public static /* synthetic */ void n(f r0, com.yy.hiyo.record.data.h r1) {
        t(r0, r1);
    }

    private final void q() {
        this.h.w(com.yy.hiyo.record.data.b.class, new b(this));
        this.h.w(com.yy.hiyo.record.data.f.class, new c(this));
        RecyclerView r0 = this.m;
        Intrinsics.e(r0);
        r0.setLayoutManager(new LinearLayoutManager(b(), 0, false));
        RecyclerView r1 = this.m;
        Intrinsics.e(r1);
        r1.setAdapter(this.h);
    }

    private static final void r(f r5, com.yy.hiyo.record.data.a r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        long r0 = r6.b();
        if (r0 != 6) goto L6;
        DotProgressBar r7 = r5.n;
        Intrinsics.e(r7);
        com.yy.weight.extensions.k.Y(r7);
        YYTextView r8 = r5.o;
        Intrinsics.e(r8);
        com.yy.weight.extensions.k.E(r8);
        RecyclerView r9 = r5.m;
        Intrinsics.e(r9);
        com.yy.weight.extensions.k.E(r9);
        return;
    L6:
        if (r0 != 4) goto L9;
        RecyclerView r10 = r5.m;
        Intrinsics.e(r10);
        com.yy.weight.extensions.k.Y(r10);
        DotProgressBar r11 = r5.n;
        Intrinsics.e(r11);
        com.yy.weight.extensions.k.E(r11);
        FilterPresenter r12 = r5.q;
        Intrinsics.e(r12);
        r5.w(r12.ef());
        return;
    L9:
        if (r0 != 5) goto L18;
        DotProgressBar r1 = r5.n;
        Intrinsics.e(r1);
        com.yy.weight.extensions.k.E(r1);
        YYTextView r2 = r5.o;
        Intrinsics.e(r2);
        com.yy.weight.extensions.k.Y(r2);
        RecyclerView r3 = r5.m;
        Intrinsics.e(r3);
        com.yy.weight.extensions.k.E(r3);
        int r4 = r6.c();
        YYTextView r13 = r5.o;
        Intrinsics.e(r13);
        if (r4 <= 0) goto L13;
        int r14 = r6.c();
    L14:
        r13.setText(r14);
        return;
    L13:
        r14 = R.string.tips_loading_fail;
        goto L14
    }

    private static final void s(f r1, Integer r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        me.drakeet.multitype.f r3 = r1.h;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r3.notifyItemChanged(r2.intValue(), 1);
    }

    private static final void t(f r1, com.yy.hiyo.record.data.h r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.x(r2 instanceof com.yy.hiyo.record.data.f);
    }

    private final void u() {
        YYTextView r0 = this.o;
        Intrinsics.e(r0);
        r0.setOnClickListener(new e(this));
        if (Build.VERSION.SDK_INT > 22) goto L5;
        InheritedSeekBar r1 = this.i;
        Intrinsics.e(r1);
        ViewGroup.LayoutParams r2 = r1.getLayoutParams();
        r2.height = -2;
        InheritedSeekBar r3 = this.i;
        Intrinsics.e(r3);
        r3.setLayoutParams(r2);
    L5:
        InheritedSeekBar r4 = this.i;
        Intrinsics.e(r4);
        r4.setOnSeekBarChangeListener(new d(this));
        InheritedSeekBar r5 = this.i;
        Intrinsics.e(r5);
        r5.setMax(100);
        x(false);
    }

    private static final void v(f r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        FilterPresenter r2 = r0.q;
        Intrinsics.e(r2);
        r2.jf();
    }

    private final void w(List<? extends com.yy.hiyo.record.data.h> r2) {
        this.g.clear();
        this.g.addAll(r2);
        this.h.notifyDataSetChanged();
    }

    private final void x(boolean r1) {
        if (r1 == false) goto L4;
        RecycleImageView r2 = this.k;
        Intrinsics.e(r2);
        com.yy.weight.extensions.k.E(r2);
        YYView r3 = this.l;
        Intrinsics.e(r3);
        com.yy.weight.extensions.k.E(r3);
        View r4 = this.i;
    L5:
        Intrinsics.e(r4);
        com.yy.weight.extensions.k.Y(r4);
        return;
    L4:
        InheritedSeekBar r5 = this.i;
        Intrinsics.e(r5);
        com.yy.weight.extensions.k.J(r5);
        RecycleImageView r6 = this.k;
        Intrinsics.e(r6);
        com.yy.weight.extensions.k.Y(r6);
        r4 = this.l;
        goto L5
    }

    @Override // com.yy.hiyo.record.imageedit.component.a
    @NotNull
    public String c() {
        return "FilterComponent";
    }

    @Override // com.yy.hiyo.record.imageedit.component.a
    public void g() {
        com.yy.hiyo.mvp.base.h r0 = e();
        Intrinsics.e(r0);
        this.q = (FilterPresenter) r0.getPresenter(FilterPresenter.class);
        ViewGroup r1 = d();
        Intrinsics.e(r1);
        this.p = r1.findViewById(R.id.filter_layout);
        ViewGroup r2 = d();
        Intrinsics.e(r2);
        this.i = (InheritedSeekBar) r2.findViewById(R.id.filterSb);
        ViewGroup r3 = d();
        Intrinsics.e(r3);
        this.j = (CheckBox) r3.findViewById(R.id.check_all);
        ViewGroup r4 = d();
        Intrinsics.e(r4);
        this.k = (RecycleImageView) r4.findViewById(R.id.filterUnableIcon);
        ViewGroup r5 = d();
        Intrinsics.e(r5);
        this.l = (YYView) r5.findViewById(R.id.filterUnableSeek);
        ViewGroup r6 = d();
        Intrinsics.e(r6);
        this.m = (RecyclerView) r6.findViewById(R.id.filterRecyclerView);
        ViewGroup r7 = d();
        Intrinsics.e(r7);
        this.n = (DotProgressBar) r7.findViewById(R.id.loadingView);
        ViewGroup r8 = d();
        Intrinsics.e(r8);
        this.o = (YYTextView) r8.findViewById(R.id.loadFailedTextView);
        u();
        q();
    }

    @Override // com.yy.hiyo.record.imageedit.component.a
    public void h() {
        FilterPresenter r0 = this.q;
        Intrinsics.e(r0);
        t<com.yy.hiyo.record.data.a> r1 = r0.ff();
        com.yy.hiyo.mvp.base.h r2 = e();
        Intrinsics.e(r2);
        r1.j(r2, new com.yy.hiyo.record.imageedit.component.b(this));
        FilterPresenter r3 = this.q;
        Intrinsics.e(r3);
        t<Integer> r4 = r3.m793if();
        com.yy.hiyo.mvp.base.h r5 = e();
        Intrinsics.e(r5);
        r4.j(r5, new com.yy.hiyo.record.imageedit.component.c(this));
        FilterPresenter r6 = this.q;
        Intrinsics.e(r6);
        t<com.yy.hiyo.record.data.h> r7 = r6.bf();
        com.yy.hiyo.mvp.base.h r8 = e();
        Intrinsics.e(r8);
        r7.j(r8, new com.yy.hiyo.record.imageedit.component.d(this));
        InheritedSeekBar r9 = this.i;
        Intrinsics.e(r9);
        FilterPresenter r10 = this.q;
        Intrinsics.e(r10);
        Integer r11 = r10.df().f();
        if (r11 != null) goto L5;
        int r12 = 0;
    L6:
        r9.setProgress(r12);
        FilterPresenter r13 = this.q;
        Intrinsics.e(r13);
        r13.jf();
        return;
    L5:
        r12 = r11.intValue();
        goto L6
    }

    @Override // com.yy.hiyo.record.imageedit.component.a
    public void j() {
        super.j();
    }

    public final void o(int r2) {
        if (r2 > 1) goto L5;
        return;
    L5:
        if (com.yy.base.g.a() == 1) goto L9;
        View r3 = this.p;
        Intrinsics.e(r3);
        ViewGroup.LayoutParams r4 = r3.getLayoutParams();
        r4.height = w0.d(200.0f);
        View r0 = this.p;
        Intrinsics.e(r0);
        r0.setLayoutParams(r4);
        return;
    }

    @Nullable
    public final FilterPresenter p() {
        return this.q;
    }
}
