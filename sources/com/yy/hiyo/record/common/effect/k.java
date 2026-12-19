package com.yy.hiyo.record.common.effect;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.lifecycle.t;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.util.u;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.mvp.base.x;
import com.yy.weight.DotProgressBar;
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
public final class k extends YYFrameLayout {

    @NotNull
    private final ExpressionPresenter a;

    @NotNull
    private final ArrayList<Object> b;

    @Nullable
    private com.yy.framework.core.ui.l c;

    @NotNull
    private final me.drakeet.multitype.f d;

    @NotNull
    private String f;

    @NotNull
    private final com.yy.hiyo.videorecord.databinding.l g;

    public static final class a extends BaseItemBinder<com.yy.hiyo.record.data.b, com.yy.hiyo.record.common.effect.a> {
        final /* synthetic */ k b;

        a(k r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(k r0, com.yy.hiyo.record.data.b r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(k r0, com.yy.hiyo.record.data.b r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            r0.getMPresenter().vf(r1);
            com.yy.hiyo.videorecord.utils.a.a.h("mask_cancel_click", r0.getMPresenter().nf());
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.record.common.effect.a) r1, (com.yy.hiyo.record.data.b) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.record.data.b r2) {
            r((com.yy.hiyo.record.common.effect.a) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.record.common.effect.a r3, @NotNull final com.yy.hiyo.record.data.b r4) {
            Intrinsics.checkNotNullParameter(r3, "holder");
            Intrinsics.checkNotNullParameter(r4, "item");
            super.l(r3, r4);
            final k r0 = this.b;
            r3.u(new j(r0, r4));
        }

        @NotNull
        protected com.yy.hiyo.record.common.effect.a t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.item_close_mask);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…R.layout.item_close_mask)");
            return new com.yy.hiyo.record.common.effect.a(r5);
        }
    }

    public static final class b extends BaseItemBinder<com.yy.hiyo.record.data.d, com.yy.hiyo.record.common.effect.b> {
        final /* synthetic */ k b;

        b(k r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(k r0, com.yy.hiyo.record.data.d r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(k r3, com.yy.hiyo.record.data.d r4, View r5) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            Intrinsics.checkNotNullParameter(r4, "$item");
            r3.getMPresenter().vf(r4);
            if (Intrinsics.c(k.lc(r3), "6") == false) goto L5;
            com.yy.hiyo.videorecord.utils.b.a.b("group_mask_add_click", r.r(new Pair[]{new Pair("mask_id", String.valueOf(r4.f().id))}));
            return;
        L5:
            com.yy.hiyo.videorecord.utils.a.a.k("mask_download_click", r3.getMPresenter().nf(), String.valueOf(r4.f().id));
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.record.common.effect.b) r1, (com.yy.hiyo.record.data.d) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.record.data.d r2) {
            r((com.yy.hiyo.record.common.effect.b) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.record.common.effect.b r3, @NotNull final com.yy.hiyo.record.data.d r4) {
            Intrinsics.checkNotNullParameter(r3, "holder");
            Intrinsics.checkNotNullParameter(r4, "item");
            super.l(r3, r4);
            final k r0 = this.b;
            r3.u(new l(r0, r4));
        }

        @NotNull
        protected com.yy.hiyo.record.common.effect.b t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.item_mask);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater, parent, layout.item_mask)");
            return new com.yy.hiyo.record.common.effect.b(r5);
        }
    }

    public static final class c extends com.yy.framework.core.ui.l.f {
        c() {
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable com.yy.framework.core.ui.l r1) {
            super.o9(r1);
        }
    }

    public k(@NotNull Context r4, @NotNull ExpressionPresenter r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "mPresenter");
        super(r4);
        this.a = r5;
        ArrayList<Object> r6 = new ArrayList();
        this.b = r6;
        this.d = new me.drakeet.multitype.f(r6);
        this.f = "0";
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.videorecord.databinding.l r9 = com.yy.hiyo.videorecord.databinding.l.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…ionPanelBinding::inflate)");
        this.g = r9;
        initView();
        mc();
        qc();
        this.a.pf();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = com.yy.hiyo.videorecord.databinding.l.b(r10, this);
        goto L7
    }

    public static /* synthetic */ void gc(k r0, com.yy.hiyo.record.data.a r1) {
        uc(r0, r1);
    }

    public static /* synthetic */ void hc(k r0, Integer r1) {
        wc(r0, r1);
    }

    private final void initView() {
        setBackgroundColor(x0.b(R.color.record_panel_bg));
        this.g.c.setOnClickListener(new g(this));
    }

    public static /* synthetic */ void jc(k r0, View r1) {
        pc(r0, r1);
    }

    public static final /* synthetic */ String lc(k r0) {
        return r0.f;
    }

    private final void mc() {
        this.d.w(com.yy.hiyo.record.data.b.class, new a(this));
        this.d.w(com.yy.hiyo.record.data.d.class, new b(this));
        this.g.b.addItemDecoration(new com.yy.hiyo.videorecord.view.i(5, 6));
        this.g.b.setLayoutManager(new GridLayoutManager(getContext(), 5));
        this.g.b.setAdapter(this.d);
    }

    private static final void pc(k r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.pf();
    }

    private final void qc() {
        t<com.yy.hiyo.record.data.a> r0 = this.a.kf();
        x.a r1 = x.c;
        r0.j(r1.a(this), new h(this));
        this.a.mf().j(r1.a(this), new i(this));
    }

    private static final void uc(k r8, com.yy.hiyo.record.data.a r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (u.j(r8) == false) goto L5;
        return;
    L5:
        long r0 = r9.b();
        if (r0 != 6) goto L9;
        DotProgressBar r10 = r8.g.d;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.loadingView");
        com.yy.weight.extensions.k.Y(r10);
        YYTextView r11 = r8.g.c;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.loadFailedTextView");
        com.yy.weight.extensions.k.E(r11);
        YYRecyclerView r12 = r8.g.b;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.expressionRecyclerView");
        com.yy.weight.extensions.k.E(r12);
        return;
    L9:
        if (r0 != 4) goto L12;
        YYRecyclerView r13 = r8.g.b;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.expressionRecyclerView");
        com.yy.weight.extensions.k.Y(r13);
        DotProgressBar r14 = r8.g.d;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.loadingView");
        com.yy.weight.extensions.k.E(r14);
        r8.xc(r8.a.jf());
        return;
    L12:
        if (r0 != 5) goto L21;
        DotProgressBar r1 = r8.g.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.loadingView");
        com.yy.weight.extensions.k.E(r1);
        YYTextView r2 = r8.g.c;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.loadFailedTextView");
        com.yy.weight.extensions.k.Y(r2);
        YYRecyclerView r3 = r8.g.b;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.expressionRecyclerView");
        com.yy.weight.extensions.k.E(r3);
        int r4 = r9.c();
        YYTextView r15 = r8.g.c;
        if (r4 <= 0) goto L16;
        int r16 = r9.c();
    L17:
        r15.setText(r16);
        return;
    L16:
        r16 = R.string.tips_loading_fail;
        goto L17
    }

    private static final void wc(k r1, Integer r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        me.drakeet.multitype.f r3 = r1.d;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r3.notifyItemChanged(r2.intValue(), 1);
    }

    private final void xc(List<? extends com.yy.hiyo.record.data.h> r2) {
        this.b.clear();
        this.b.addAll(r2);
        this.d.notifyDataSetChanged();
    }

    public final void Ac(@NotNull DefaultWindow r6) {
        Intrinsics.checkNotNullParameter(r6, "window");
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, w0.d(200.0f));
        r0.addRule(12);
        if (this.c != null) goto L5;
        com.yy.framework.core.ui.l r1 = new com.yy.framework.core.ui.l(getContext());
        this.c = r1;
        Intrinsics.e(r1);
        com.yy.framework.core.ui.l r2 = this.c;
        Intrinsics.e(r2);
        r1.setShowAnim(r2.createBottomShowAnimation());
        com.yy.framework.core.ui.l r3 = this.c;
        Intrinsics.e(r3);
        com.yy.framework.core.ui.l r4 = this.c;
        Intrinsics.e(r4);
        r3.setHideAnim(r4.createBottomHideAnimation());
        com.yy.framework.core.ui.l r5 = this.c;
        Intrinsics.e(r5);
        r5.setListener(new c());
    L5:
        com.yy.framework.core.ui.l r7 = this.c;
        Intrinsics.e(r7);
        r7.setContent(this, r0);
        r6.getPanelLayer().xc(this.c, true);
        if (Intrinsics.c(this.f, "6") == false) goto L8;
        com.yy.hiyo.videorecord.utils.b.a.b("group_mask_pg_show", r.r(new Pair[]{new Pair("mask_mode", this.a.nf())}));
        return;
    L8:
        com.yy.hiyo.videorecord.utils.a.a.h("mask_pg_show", this.a.nf());
    }

    @NotNull
    public final ExpressionPresenter getMPresenter() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setPageSource(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "source");
        this.f = r2;
    }
}
