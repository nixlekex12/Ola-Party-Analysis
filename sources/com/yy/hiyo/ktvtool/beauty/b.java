package com.yy.hiyo.ktvtool.beauty;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.config.ad;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.module.radio.beauty.h;
import com.yy.hiyo.channel.cbase.module.radio.beauty.i;
import com.yy.hiyo.videoeffect.widget.InheritedSeekBar;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class b extends YYConstraintLayout implements i, com.yy.hiyo.channel.cbase.module.radio.beauty.g {

    @Nullable
    private final e0 d;

    @Nullable
    private l f;
    private boolean g;
    private int h;

    @NotNull
    private me.drakeet.multitype.f i;

    @Nullable
    private h j;

    @Nullable
    private com.yy.hiyo.channel.cbase.module.radio.beauty.f k;

    @Nullable
    private Function1<? super Boolean, Unit> l;

    @NotNull
    private RecyclerView.p m;

    @NotNull
    private List<View> n;
    private boolean o;
    private boolean p;
    private boolean q;
    private boolean r;
    private int s;

    @NotNull
    private final com.yy.hiyo.ktvtool.databinding.i t;

    public static final class a extends com.yy.appbase.callback.h {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.h, android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(@Nullable SeekBar r1, int r2, boolean r3) {
            super.onProgressChanged(r1, r2, r3);
            com.yy.hiyo.channel.cbase.module.radio.beauty.f r4 = b.t3(this.a);
            if (r4 == null) goto L5;
            r4.p1(r2, true);
        L5:
            b.B3(this.a, true);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.beauty.b$b, reason: collision with other inner class name */
    public static final class C1984b extends com.yy.appbase.callback.h {
        final /* synthetic */ b a;

        C1984b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.h, android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(@Nullable SeekBar r1, int r2, boolean r3) {
            super.onProgressChanged(r1, r2, r3);
            com.yy.hiyo.channel.cbase.module.radio.beauty.f r4 = b.t3(this.a);
            if (r4 == null) goto L5;
            r4.q1(r2, true);
        L5:
            b.C3(this.a, true);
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
            if (r5 == null) goto L5;
            r5.a(b.u3(this.a), r3, true);
        L5:
            b.z3(this.a, true);
        }
    }

    public static final class d extends RecyclerView.v {
        d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public boolean onInterceptTouchEvent(@NotNull RecyclerView r2, @NotNull MotionEvent r3) {
            Intrinsics.checkNotNullParameter(r2, "rv");
            Intrinsics.checkNotNullParameter(r3, "e");
            return true;
        }
    }

    public static final class e extends BaseItemBinder<com.yy.hiyo.videoeffect.orangefilter.data.c, com.yy.hiyo.videoeffect.orangefilter.view.f> {
        final /* synthetic */ b b;

        e(b r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(b r0, com.yy.hiyo.videoeffect.orangefilter.data.c r1, com.yy.hiyo.videoeffect.orangefilter.view.f r2, View r3) {
            s(r0, r1, r2, r3);
        }

        private static final void s(b r0, com.yy.hiyo.videoeffect.orangefilter.data.c r1, com.yy.hiyo.videoeffect.orangefilter.view.f r2, View r3) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            Intrinsics.checkNotNullParameter(r2, "$holder");
            b.D3(r0, r1.b());
            h r4 = b.v3(r0);
            if (r4 == null) goto L5;
            r4.c(r1);
        L5:
            b.s3(r0).f.setEnabled(true);
            b.w3(r0, true);
            b.y3(r0, r2.getAdapterPosition());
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

        protected void r(@NotNull final com.yy.hiyo.videoeffect.orangefilter.view.f r3, @NotNull final com.yy.hiyo.videoeffect.orangefilter.data.c r4) {
            Intrinsics.checkNotNullParameter(r3, "holder");
            Intrinsics.checkNotNullParameter(r4, "item");
            super.l(r3, r4);
            final b r0 = this.b;
            r3.u(new com.yy.hiyo.ktvtool.beauty.c(r0, r4, r3));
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

    public static final class f extends BaseItemBinder<com.yy.hiyo.videoeffect.orangefilter.data.d, com.yy.hiyo.videoeffect.orangefilter.view.e> {
        final /* synthetic */ b b;

        f(b r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(b r0, com.yy.hiyo.videoeffect.orangefilter.view.e r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(b r1, com.yy.hiyo.videoeffect.orangefilter.view.e r2, View r3) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$holder");
            b.D3(r1, -1);
            h r4 = b.v3(r1);
            if (r4 == null) goto L5;
            r4.b();
        L5:
            b.s3(r1).f.setEnabled(false);
            b.w3(r1, true);
            b.y3(r1, r2.getAdapterPosition());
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

        protected void r(@NotNull final com.yy.hiyo.videoeffect.orangefilter.view.e r2, @NotNull com.yy.hiyo.videoeffect.orangefilter.data.d r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            final b r4 = this.b;
            r2.u(new com.yy.hiyo.ktvtool.beauty.d(r4, r2));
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

    public static final class g extends RecyclerView.l {
        private final int a;

        g() {
            this.a = w0.d(20.0f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            if (com.yy.base.utils.e0.i() == false) goto L10;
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

    public b(@NotNull Context r3, @Nullable e0 r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        this.d = r4;
        this.h = -1;
        this.i = new me.drakeet.multitype.f();
        this.m = new d();
        this.n = new ArrayList();
        this.s = -1;
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.ktvtool.databinding.i r7 = com.yy.hiyo.ktvtool.databinding.i.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…utyPanelBinding::inflate)");
        this.t = r7;
        setBackgroundColor(com.yy.base.utils.i.e("#F2272735"));
        setPadding(0, 0, 0, w0.d(10.0f));
        setAlpha(0.98f);
        H3();
        setClickable(true);
        setFocusable(true);
        L3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.ktvtool.databinding.i.b(r8, this);
        goto L7
    }

    public static final /* synthetic */ void B3(b r0, boolean r1) {
        r0.o = r1;
    }

    public static final /* synthetic */ void C3(b r0, boolean r1) {
        r0.p = r1;
    }

    public static final /* synthetic */ void D3(b r0, int r1) {
        r0.h = r1;
    }

    private final void H3() {
        this.t.j.setOnSeekBarChangeListener(new a(this));
        this.t.l.setOnSeekBarChangeListener(new C1984b(this));
        this.t.f.setOnSeekBarChangeListener(new c(this));
        if (Build.VERSION.SDK_INT > 22) goto L31;
        InheritedSeekBar r0 = this.t.f;
        ViewGroup.LayoutParams r1 = null;
        if (r0 == null) goto L7;
        ViewGroup.LayoutParams r2 = r0.getLayoutParams();
    L9:
        if (r2 == null) goto L14;
        r2.height = -2;
        InheritedSeekBar r3 = this.t.f;
        if (r3 == null) goto L14;
        r3.setLayoutParams(r2);
    L14:
        InheritedSeekBar r4 = this.t.j;
        if (r4 == null) goto L17;
        ViewGroup.LayoutParams r5 = r4.getLayoutParams();
    L18:
        if (r5 == null) goto L23;
        r5.height = -2;
        InheritedSeekBar r6 = this.t.j;
        if (r6 == null) goto L23;
        r6.setLayoutParams(r5);
    L23:
        InheritedSeekBar r7 = this.t.l;
        if (r7 == null) goto L26;
        r1 = r7.getLayoutParams();
    L26:
        if (r1 == null) goto L31;
        r1.height = -2;
        InheritedSeekBar r8 = this.t.l;
        if (r8 == null) goto L31;
        r8.setLayoutParams(r1);
        goto L31
    L17:
        r5 = null;
        goto L18
    L7:
        r2 = null;
    L31:
        this.t.n.setOnCheckedChangeListener(new com.yy.hiyo.ktvtool.beauty.a(this));
    }

    private static final void J3(b r0, CompoundButton r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.setPanelEnable(r2);
        Function1<? super Boolean, Unit> r3 = r0.l;
        if (r3 == null) goto L6;
        Unit r4 = r3.invoke(Boolean.valueOf(r2));
        return;
    }

    private final void L3() {
        if (ad.b.a() == false) goto L5;
        List<View> r0 = this.n;
        YYImageView r1 = this.t.i;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.skinIv");
        r0.add(r1);
        List<View> r2 = this.n;
        InheritedSeekBar r3 = this.t.j;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.skinSb");
        r2.add(r3);
        List<View> r4 = this.n;
        YYImageView r5 = this.t.k;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.thinIv");
        r4.add(r5);
        List<View> r6 = this.n;
        InheritedSeekBar r7 = this.t.l;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.thinSb");
        r6.add(r7);
    L6:
        List<View> r8 = this.n;
        YYImageView r9 = this.t.c;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.filterIv");
        r8.add(r9);
        List<View> r10 = this.n;
        InheritedSeekBar r11 = this.t.f;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.filterSb");
        r10.add(r11);
        List<View> r12 = this.n;
        RecycleImageView r13 = this.t.g;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.filterUnableIcon");
        r12.add(r13);
        List<View> r14 = this.n;
        YYView r15 = this.t.h;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.filterUnableSeek");
        r14.add(r15);
        return;
    L5:
        this.t.i.setVisibility(8);
        this.t.j.setVisibility(8);
        this.t.k.setVisibility(8);
        this.t.l.setVisibility(8);
        goto L6
    }

    private final void M3() {
        if (this.g == true) goto L6;
        this.g = true;
        this.i.w(com.yy.hiyo.videoeffect.orangefilter.data.c.class, new e(this));
        this.i.w(com.yy.hiyo.videoeffect.orangefilter.data.d.class, new f(this));
        this.t.d.addItemDecoration(new g());
        LinearLayoutManager r0 = new LinearLayoutManager(getContext(), 0, false);
        this.t.d.setLayoutManager(r0);
        this.t.d.setAdapter(this.i);
        return;
    }

    private final void N3(boolean r2) {
        this.t.n.setChecked(r2);
        setPanelEnable(r2);
    }

    private final void O3() {
        boolean r1 = false;
        this.t.d.setVisibility(0);
        if (this.h <= 0) goto L5;
        r1 = true;
    L5:
        setFilterEnable(r1);
        P3();
    }

    private final void P3() {
        M3();
        h r0 = this.j;
        if (r0 == null) goto L6;
        r0.e();
        return;
    }

    private final void R3() {
        if (this.o == false) goto L6;
        RoomTrack.INSTANCE.onKtvBeautyModified();
    L6:
        if (this.p == false) goto L9;
        RoomTrack.INSTANCE.onKtvThinModified();
    L9:
        if (this.q == false) goto L12;
        RoomTrack.INSTANCE.onKtvFilterDragged();
    L12:
        if (this.r == false) goto L14;
        RoomTrack.INSTANCE.onKtvFilterClicked(this.s);
    L14:
        m.l("KtvBeautyPanel", "draggedSkin " + this.o + ", draggedThin " + this.p + ", draggedFilter " + this.q + ", clickedFilter " + this.r + ", clickedPosition " + this.s, new Object[0]);
        this.o = false;
        this.p = false;
        this.q = false;
        this.r = false;
        this.s = -1;
    }

    public static /* synthetic */ void r3(b r0, CompoundButton r1, boolean r2) {
        J3(r0, r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.ktvtool.databinding.i s3(b r0) {
        return r0.t;
    }

    private final void setFilterEnable(boolean r5) {
        if (r5 == false) goto L5;
        RecycleImageView r6 = this.t.g;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.filterUnableIcon");
        k.E(r6);
        YYView r7 = this.t.h;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.filterUnableSeek");
        k.E(r7);
        YYImageView r8 = this.t.c;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.filterIv");
        k.Y(r8);
        InheritedSeekBar r9 = this.t.f;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.filterSb");
        k.Y(r9);
        return;
    L5:
        RecycleImageView r10 = this.t.g;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.filterUnableIcon");
        k.Y(r10);
        YYView r11 = this.t.h;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.filterUnableSeek");
        k.Y(r11);
        YYImageView r12 = this.t.c;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.filterIv");
        k.J(r12);
        InheritedSeekBar r13 = this.t.f;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.filterSb");
        k.J(r13);
    }

    private final void setPanelEnable(boolean r4) {
        if (r4 == false) goto L8;
        Iterator<T> r5 = this.n.iterator();
    L4:
        float r1 = 1.0f;
        if (r5.hasNext() == false) goto L7;
        View r0 = (View) r5.next();
        r0.setEnabled(true);
        r0.setAlpha(1.0f);
        goto L4
    L7:
        this.t.d.removeOnItemTouchListener(this.m);
    L13:
        this.t.d.setAlpha(r1);
        return;
    L8:
        Iterator<T> r6 = this.n.iterator();
    L9:
        r1 = 0.3f;
        if (r6.hasNext() == false) goto L12;
        View r2 = (View) r6.next();
        r2.setEnabled(false);
        r2.setAlpha(0.3f);
        goto L9
    L12:
        this.t.d.removeOnItemTouchListener(this.m);
        this.t.d.addOnItemTouchListener(this.m);
        goto L13
    }

    public static final /* synthetic */ com.yy.hiyo.channel.cbase.module.radio.beauty.f t3(b r0) {
        return r0.k;
    }

    public static final /* synthetic */ int u3(b r0) {
        return r0.h;
    }

    public static final /* synthetic */ h v3(b r0) {
        return r0.j;
    }

    public static final /* synthetic */ void w3(b r0, boolean r1) {
        r0.r = r1;
    }

    public static final /* synthetic */ void y3(b r0, int r1) {
        r0.s = r1;
    }

    public static final /* synthetic */ void z3(b r0, boolean r1) {
        r0.q = r1;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.beauty.i
    public void F(int r4) {
        boolean r0 = true;
        setFilterEnable(true);
        if (r4 < 0) goto L6;
        if (r4 >= 100) goto L6;
    L7:
        if (r0 == false) goto L9;
        this.t.f.setProgress(r4);
    L10:
        this.q = false;
        return;
    L9:
        this.t.f.setProgress(100);
    L6:
        r0 = false;
        goto L7
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.beauty.i
    public void H(int r1, boolean r2) {
        this.i.notifyItemChanged(r1);
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.beauty.i
    public void J2(@NotNull List<Object> r3) {
        Intrinsics.checkNotNullParameter(r3, "itemList");
        this.i.y(r3);
        this.i.notifyDataSetChanged();
        Iterator<Object> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        Object r0 = r4.next();
        if ((r0 instanceof com.yy.hiyo.videoeffect.orangefilter.data.c) == false) goto L4;
        com.yy.hiyo.videoeffect.orangefilter.data.c r1 = (com.yy.hiyo.videoeffect.orangefilter.data.c) r0;
        if (r1.d() == false) goto L4;
        this.h = r1.b();
        goto L4
    }

    public final void K3() {
        l r0 = this.f;
        if (r0 == null) goto L9;
        e0 r1 = this.d;
        if (r1 == null) goto L7;
        r1.jc(r0, true);
    L7:
        this.f = null;
        return;
    }

    public final void Q3(boolean r4) {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        if (this.f != null) goto L5;
        l r1 = new l(getContext());
        this.f = r1;
        Intrinsics.e(r1);
        l r2 = this.f;
        Intrinsics.e(r2);
        r1.setShowAnim(r2.createBottomShowAnimation());
        l r3 = this.f;
        Intrinsics.e(r3);
        l r5 = this.f;
        Intrinsics.e(r5);
        r3.setHideAnim(r5.createBottomHideAnimation());
    L5:
        l r6 = this.f;
        Intrinsics.e(r6);
        r6.setContent(this, r0);
        e0 r7 = this.d;
        if (r7 == null) goto L8;
        r7.xc(this.f, true);
    L8:
        O3();
        N3(r4);
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.beauty.i
    public void a2() {
        setFilterEnable(false);
    }

    @Nullable
    public final Function1<Boolean, Unit> getOnCheckedChangeListener() {
        return this.l;
    }

    @Nullable
    public final e0 getPanelLayer() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        R3();
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.beauty.g
    public void p2(int r1, int r2, int r3) {
        this.t.j.setProgress(r1);
        this.t.l.setProgress(r2);
        this.o = false;
        this.p = false;
    }

    public final void setOnCheckedChangeListener(@Nullable Function1<? super Boolean, Unit> r1) {
        this.l = r1;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.beauty.g
    public void setPresenter(@NotNull com.yy.hiyo.channel.cbase.module.radio.beauty.f r2) {
        Intrinsics.checkNotNullParameter(r2, "iBeautyPresenter");
        this.k = r2;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.beauty.i
    public void setPresenter(@NotNull h r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.j = r2;
    }
}
