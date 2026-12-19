package com.yy.hiyo.channel.cbase.module.radio.beauty;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.lifecycle.t;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.util.u;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.videoeffect.widget.InheritedSeekBar;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class b extends YYConstraintLayout implements View.OnClickListener, i, g {

    @Nullable
    private final DefaultWindow d;

    @NotNull
    private final com.yy.hiyo.channel.cbase.databinding.a f;

    @Nullable
    private l g;

    @NotNull
    private final t<Integer> h;
    private boolean i;
    private int j;
    private boolean k;

    @NotNull
    private me.drakeet.multitype.f l;

    @Nullable
    private h m;

    @Nullable
    private com.yy.hiyo.channel.cbase.module.radio.beauty.f n;
    private boolean o;

    public static final class a extends com.yy.appbase.callback.h {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.h, android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(@Nullable SeekBar r1, int r2, boolean r3) {
            super.onProgressChanged(r1, r2, r3);
            com.yy.hiyo.channel.cbase.module.radio.beauty.f r4 = b.t3(this.a);
            if (r4 == null) goto L6;
            r4.p1(r2, true);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.cbase.module.radio.beauty.b$b, reason: collision with other inner class name */
    public static final class C1233b extends com.yy.appbase.callback.h {
        final /* synthetic */ b a;

        C1233b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.h, android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(@Nullable SeekBar r1, int r2, boolean r3) {
            super.onProgressChanged(r1, r2, r3);
            com.yy.hiyo.channel.cbase.module.radio.beauty.f r4 = b.t3(this.a);
            if (r4 == null) goto L6;
            r4.q1(r2, true);
            return;
        }
    }

    public static final class c extends com.yy.appbase.callback.h {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.h, android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(@Nullable SeekBar r2, int r3, boolean r4) {
            super.onProgressChanged(r2, r3, r4);
            h r5 = b.v3(this.a);
            if (r5 == null) goto L6;
            r5.a(b.u3(this.a), r3, true);
            return;
        }
    }

    public static final class d extends BaseItemBinder<com.yy.hiyo.videoeffect.orangefilter.data.c, com.yy.hiyo.videoeffect.orangefilter.view.f> {
        final /* synthetic */ b b;

        d(b r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(b r0, com.yy.hiyo.videoeffect.orangefilter.data.c r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(b r1, com.yy.hiyo.videoeffect.orangefilter.data.c r2, View r3) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$item");
            b.y3(r1, true);
            b.w3(r1, r2.b());
            h r0 = b.v3(r1);
            if (r0 == null) goto L5;
            r0.c(r2);
        L5:
            b.s3(r1).g.setEnabled(true);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.videoeffect.orangefilter.view.f) r1, (com.yy.hiyo.videoeffect.orangefilter.data.c) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.videoeffect.orangefilter.data.c r2) {
            r((com.yy.hiyo.videoeffect.orangefilter.view.f) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.videoeffect.orangefilter.view.f r3, @NotNull final com.yy.hiyo.videoeffect.orangefilter.data.c r4) {
            Intrinsics.checkNotNullParameter(r3, "holder");
            Intrinsics.checkNotNullParameter(r4, "item");
            super.l(r3, r4);
            final b r0 = this.b;
            r3.u(new com.yy.hiyo.channel.cbase.module.radio.beauty.c(r0, r4));
        }

        @NotNull
        protected com.yy.hiyo.videoeffect.orangefilter.view.f t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_orange_filter_item);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…ayout_orange_filter_item)");
            return new com.yy.hiyo.videoeffect.orangefilter.view.f(r5);
        }
    }

    public static final class e extends BaseItemBinder<com.yy.hiyo.videoeffect.orangefilter.data.d, com.yy.hiyo.videoeffect.orangefilter.view.e> {
        final /* synthetic */ b b;

        e(b r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(b r0, View r1) {
            s(r0, r1);
        }

        private static final void s(b r1, View r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            b.y3(r1, false);
            b.w3(r1, -1);
            h r0 = b.v3(r1);
            if (r0 == null) goto L5;
            r0.b();
        L5:
            b.s3(r1).g.setEnabled(false);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.videoeffect.orangefilter.view.e) r1, (com.yy.hiyo.videoeffect.orangefilter.data.d) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.videoeffect.orangefilter.data.d r2) {
            r((com.yy.hiyo.videoeffect.orangefilter.view.e) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.videoeffect.orangefilter.view.e r2, @NotNull com.yy.hiyo.videoeffect.orangefilter.data.d r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            final b r4 = this.b;
            r2.u(new com.yy.hiyo.channel.cbase.module.radio.beauty.d(r4));
        }

        @NotNull
        protected com.yy.hiyo.videoeffect.orangefilter.view.e t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.item_none_filter);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,….layout.item_none_filter)");
            return new com.yy.hiyo.videoeffect.orangefilter.view.e(r5);
        }
    }

    public static final class f extends RecyclerView.l {
        private final int a;

        f() {
            this.a = w0.d(20.0f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            if (e0.i() == false) goto L10;
            RecyclerView.Adapter r6 = r4.getAdapter();
            if (r6 != null) goto L7;
            return;
        L7:
            if (r4.getChildAdapterPosition(r3) == (r6.getItemCount() - 1)) goto L11;
        L12:
            r2.set(0, 0, this.a, 0);
            return;
        L11:
            int r7 = this.a;
            r2.set(r7, 0, r7, 0);
            return;
        L10:
            if (r4.getChildAdapterPosition(r3) != 0) goto L12;
            goto L11
        }
    }

    public b(@NotNull Context r3, @Nullable DefaultWindow r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        this.d = r4;
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.cbase.databinding.a r7 = com.yy.hiyo.channel.cbase.databinding.a.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…omBeautyBinding::inflate)");
        this.f = r7;
        this.h = new t();
        this.j = -1;
        this.l = new me.drakeet.multitype.f();
        setAlpha(0.98f);
        z3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.cbase.databinding.a.b(r8, this);
        goto L7
    }

    private final void B3() {
        if (this.i == true) goto L6;
        this.i = true;
        this.l.w(com.yy.hiyo.videoeffect.orangefilter.data.c.class, new d(this));
        this.l.w(com.yy.hiyo.videoeffect.orangefilter.data.d.class, new e(this));
        this.f.f.addItemDecoration(new f());
        LinearLayoutManager r0 = new LinearLayoutManager(getContext(), 0, false);
        this.f.f.setLayoutManager(r0);
        this.f.f.setAdapter(this.l);
        return;
    }

    private final void C3() {
        com.yy.hiyo.mvp.base.a.c(this.h, this, new com.yy.hiyo.channel.cbase.module.radio.beauty.a(this));
    }

    private static final void D3(b r8, Integer r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (r9 == null) goto L18;
        if (r9.intValue() != 1) goto L18;
        if (u.j(r8) == false) goto L10;
        return;
    L10:
        r8.f.d.setTextColor(x0.b(R.color.white));
        r8.f.h.setTextColor(x0.b(R.color.color_white_50));
        r8.f.h.getPaint().setFakeBoldText(false);
        r8.f.d.getPaint().setFakeBoldText(true);
        r8.f.f.setVisibility(8);
        r8.f.c.setVisibility(0);
        InheritedSeekBar r10 = r8.f.g;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.filterSb");
        if (r10.getVisibility() == 8) goto L13;
        r10.setVisibility(8);
    L13:
        Group r11 = r8.f.k;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.filterUnableView");
        if (r11.getVisibility() == 8) goto L16;
        r11.setVisibility(8);
    L16:
        com.yy.hiyo.channel.cbase.channelhiido.f.a.s();
        return;
    L18:
        if (r9 != null) goto L21;
        return;
    L21:
        if (r9.intValue() == 2) goto L23;
        return;
    L23:
        if (u.j(r8) == false) goto L25;
        return;
    L25:
        r8.f.d.setTextColor(x0.b(R.color.color_white_50));
        r8.f.h.setTextColor(x0.b(R.color.white));
        r8.f.h.getPaint().setFakeBoldText(true);
        r8.f.d.getPaint().setFakeBoldText(false);
        r8.f.f.setVisibility(0);
        r8.f.c.setVisibility(8);
        if (r8.o == true) goto L28;
    L41:
        r8.J3();
        return;
    L28:
        if (r8.j <= 0) goto L35;
        InheritedSeekBar r12 = r8.f.g;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.filterSb");
        if (r12.getVisibility() == 0) goto L32;
        r12.setVisibility(0);
    L32:
        Group r13 = r8.f.k;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.filterUnableView");
        if (r13.getVisibility() == 8) goto L41;
        r13.setVisibility(8);
        goto L41
    L35:
        InheritedSeekBar r14 = r8.f.g;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.filterSb");
        if (r14.getVisibility() == 8) goto L38;
        r14.setVisibility(8);
    L38:
        Group r15 = r8.f.k;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.filterUnableView");
        if (r15.getVisibility() == 0) goto L41;
        r15.setVisibility(0);
        goto L41
    }

    private final void H3() {
        if (this.o == false) goto L5;
        ViewGroup.LayoutParams r0 = this.f.f.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r1 = (ConstraintLayout.LayoutParams) r0;
        float r2 = 70.0f;
    L6:
        ((ViewGroup.MarginLayoutParams) r1).topMargin = w0.d(r2);
        this.f.f.setLayoutParams(r1);
        return;
    L5:
        ViewGroup.LayoutParams r3 = this.f.f.getLayoutParams();
        Intrinsics.f(r3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        r1 = (ConstraintLayout.LayoutParams) r3;
        r2 = 45.0f;
        goto L6
    }

    private final void J3() {
        B3();
        h r0 = this.m;
        if (r0 == null) goto L6;
        r0.e();
        return;
    }

    public static /* synthetic */ void r3(b r0, Integer r1) {
        D3(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.cbase.databinding.a s3(b r0) {
        return r0.f;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.cbase.module.radio.beauty.f t3(b r0) {
        return r0.n;
    }

    public static final /* synthetic */ int u3(b r0) {
        return r0.j;
    }

    public static final /* synthetic */ h v3(b r0) {
        return r0.m;
    }

    public static final /* synthetic */ void w3(b r0, int r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void y3(b r0, boolean r1) {
        r0.k = r1;
    }

    private final void z3() {
        this.f.h.setOnClickListener(this);
        this.f.d.setOnClickListener(this);
        this.f.m.setOnSeekBarChangeListener(new a(this));
        this.f.o.setOnSeekBarChangeListener(new C1233b(this));
        this.f.g.setOnSeekBarChangeListener(new c(this));
        this.o = true;
        H3();
        if (Build.VERSION.SDK_INT > 22) goto L32;
        InheritedSeekBar r0 = this.f.g;
        ViewGroup.LayoutParams r1 = null;
        if (r0 == null) goto L7;
        ViewGroup.LayoutParams r2 = r0.getLayoutParams();
    L9:
        if (r2 == null) goto L14;
        r2.height = -2;
        InheritedSeekBar r3 = this.f.g;
        if (r3 == null) goto L14;
        r3.setLayoutParams(r2);
    L14:
        InheritedSeekBar r4 = this.f.m;
        if (r4 == null) goto L17;
        ViewGroup.LayoutParams r5 = r4.getLayoutParams();
    L18:
        if (r5 == null) goto L23;
        r5.height = -2;
        InheritedSeekBar r6 = this.f.m;
        if (r6 == null) goto L23;
        r6.setLayoutParams(r5);
    L23:
        InheritedSeekBar r7 = this.f.o;
        if (r7 == null) goto L26;
        r1 = r7.getLayoutParams();
    L26:
        if (r1 == null) goto L33;
        r1.height = -2;
        InheritedSeekBar r8 = this.f.o;
        if (r8 == null) goto L34;
        r8.setLayoutParams(r1);
        return;
    L34:
        return;
    L33:
        return;
    L17:
        r5 = null;
        goto L18
    L7:
        r2 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.beauty.i
    public void F(int r4) {
        if (this.o == true) goto L5;
        return;
    L5:
        Group r0 = this.f.k;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.filterUnableView");
        if (r0.getVisibility() == 8) goto L8;
        r0.setVisibility(8);
    L8:
        InheritedSeekBar r1 = this.f.g;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.filterSb");
        boolean r2 = false;
        if (r1.getVisibility() == 0) goto L12;
        r1.setVisibility(0);
    L12:
        if (r4 < 0) goto L15;
        if (r4 >= 100) goto L15;
        r2 = true;
    L15:
        if (r2 == false) goto L17;
        this.f.g.setProgress(r4);
        return;
    L17:
        this.f.g.setProgress(100);
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.beauty.i
    public void H(int r1, boolean r2) {
        this.l.notifyItemChanged(r1);
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.beauty.i
    public void J2(@NotNull List<Object> r3) {
        Intrinsics.checkNotNullParameter(r3, "itemList");
        this.l.y(r3);
        this.l.notifyDataSetChanged();
        Iterator<Object> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        Object r0 = r4.next();
        if ((r0 instanceof com.yy.hiyo.videoeffect.orangefilter.data.c) == false) goto L4;
        com.yy.hiyo.videoeffect.orangefilter.data.c r1 = (com.yy.hiyo.videoeffect.orangefilter.data.c) r0;
        if (r1.d() == false) goto L4;
        this.j = r1.b();
        goto L4
    }

    public final void K3() {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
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
    L5:
        l r5 = this.g;
        Intrinsics.e(r5);
        r5.setContent(this, r0);
        DefaultWindow r6 = this.d;
        if (r6 == null) goto L10;
        com.yy.framework.core.ui.e0 r7 = r6.getPanelLayer();
        if (r7 == null) goto L10;
        r7.xc(this.g, true);
    L10:
        C3();
        this.h.n(1);
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.beauty.i
    public void a2() {
        if (this.o == true) goto L5;
        return;
    L5:
        Group r0 = this.f.k;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.filterUnableView");
        if (r0.getVisibility() == 0) goto L8;
        r0.setVisibility(0);
    L8:
        InheritedSeekBar r1 = this.f.g;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.filterSb");
        if (r1.getVisibility() == 8) goto L12;
        r1.setVisibility(8);
        return;
    }

    @Nullable
    public final DefaultWindow getMWindow() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r3) {
        if (r3 == null) goto L4;
        Integer r4 = Integer.valueOf(r3.getId());
    L6:
        if (r4 == null) goto L13;
        if (r4.intValue() != R.id.faceTabTv) goto L13;
        t<Integer> r5 = this.h;
        int r0 = 1;
    L11:
        r5.n(Integer.valueOf(r0));
        return;
    L13:
        if (r4 != null) goto L16;
        return;
    L16:
        if (r4.intValue() != R.id.filterTabTv) goto L19;
        r5 = this.h;
        r0 = 2;
        goto L11
    L19:
        return;
    L4:
        r4 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.beauty.g
    public void p2(int r1, int r2, int r3) {
        this.f.m.setProgress(r1);
        this.f.o.setProgress(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.beauty.g
    public void setPresenter(@NotNull com.yy.hiyo.channel.cbase.module.radio.beauty.f r2) {
        Intrinsics.checkNotNullParameter(r2, "iBeautyPresenter");
        this.n = r2;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.beauty.i
    public void setPresenter(@NotNull h r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.m = r2;
    }
}
