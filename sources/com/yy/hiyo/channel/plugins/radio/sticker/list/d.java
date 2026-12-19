package com.yy.hiyo.channel.plugins.radio.sticker.list;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.plugins.radio.databinding.j;
import com.yy.weight.DotProgressBar;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class d extends YYConstraintLayout implements com.yy.hiyo.channel.plugins.radio.sticker.list.b {

    @NotNull
    public static final a i = null;

    @Nullable
    private l d;

    @NotNull
    private com.yy.hiyo.channel.plugins.radio.sticker.list.a f;
    private me.drakeet.multitype.f g;

    @NotNull
    private final j h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends RecyclerView.l {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            int r6 = r4.getChildAdapterPosition(r3);
            r2.bottom = w0.d(30.0f);
            if (r6 >= 3) goto L5;
            r2.top = w0.d(20.0f);
        L5:
            int r7 = (a1.f().m() - (w0.d(90.0f) * 3)) / 4;
            int r0 = (r7 * 4) / 3;
            int r8 = r6 % 3;
            int r9 = r8 + 1;
            int r10 = r7 * r9;
            r2.left = r10 - (r8 * r0);
            r2.right = (r0 * r9) - r10;
        }
    }

    public static final class c extends BaseItemBinder.ViewHolder<com.yy.hiyo.channel.plugins.radio.sticker.base.a> {

        @NotNull
        private final RecycleImageView b;

        public c(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
            super(r2);
            View r3 = this.itemView.findViewById(R.id.iv_sticker);
            Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.iv_sticker)");
            this.b = (RecycleImageView) r3;
        }

        @NotNull
        public final RecycleImageView s() {
            return this.b;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.sticker.list.d$d, reason: collision with other inner class name */
    public static final class C1647d extends BaseItemBinder<com.yy.hiyo.channel.plugins.radio.sticker.base.a, c> {
        final /* synthetic */ d b;

        C1647d(d r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(d r0, com.yy.hiyo.channel.plugins.radio.sticker.base.a r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(d r0, com.yy.hiyo.channel.plugins.radio.sticker.base.a r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            d.t3(r0).MG(r1);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((c) r1, (com.yy.hiyo.channel.plugins.radio.sticker.base.a) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.channel.plugins.radio.sticker.base.a r2) {
            r((c) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull c r4, @NotNull final com.yy.hiyo.channel.plugins.radio.sticker.base.a r5) {
            Intrinsics.checkNotNullParameter(r4, "holder");
            Intrinsics.checkNotNullParameter(r5, "item");
            super.l(r4, r5);
            if (r5.c() != 1) goto L5;
            RecycleImageView r0 = r4.s();
            Intrinsics.e(r0);
            String r1 = r5.f();
            int r2 = R.drawable.icon_sticker_inner;
        L6:
            com.yy.base.imageloader.g.R(r0, r1, r2);
            View r6 = r4.itemView;
            final d r3 = this.b;
            r6.setOnClickListener(new com.yy.hiyo.channel.plugins.radio.sticker.list.e(r3, r5));
            return;
        L5:
            r0 = r4.s();
            Intrinsics.e(r0);
            r1 = r5.f();
            r2 = R.drawable.icon_default_sticker;
            goto L6
        }

        @NotNull
        protected c t(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
            Intrinsics.checkNotNullParameter(r4, "inflater");
            Intrinsics.checkNotNullParameter(r5, "parent");
            View r6 = r4.inflate(R.layout.item_sticker, r5, false);
            Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…m_sticker, parent, false)");
            return new c(r6);
        }
    }

    @SourceDebugExtension
    public static final class e extends l.f {
        final /* synthetic */ d a;

        e(d r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable l r3) {
            d.t3(this.a).onPanelHidden();
            DotProgressBar r4 = d.s3(this.a).b;
            Intrinsics.checkNotNullExpressionValue(r4, "binding.loadingView");
            if (r4.getVisibility() == 8) goto L6;
            r4.setVisibility(8);
            return;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void t3(@Nullable l r1) {
            d.t3(this.a).po();
        }
    }

    static {
        i = new a(null);
    }

    public d(@NotNull Context r5, @NotNull g r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "presenter");
        super(r5);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        j r8 = j.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…lStickerBinding::inflate)");
        this.h = r8;
        u3();
        this.f = r6;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r9 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = j.c(r9, this, true);
        goto L7
    }

    public static /* synthetic */ void r3(d r0) {
        w3(r0);
    }

    public static final /* synthetic */ j s3(d r0) {
        return r0.h;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.radio.sticker.list.a t3(d r0) {
        return r0.f;
    }

    private final void u3() {
        this.h.c.setLayoutManager(new GridLayoutManager(getContext(), 3, 1, false));
        this.h.c.addItemDecoration(new b());
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        this.g = r0;
        r0.w(com.yy.hiyo.channel.plugins.radio.sticker.base.a.class, new C1647d(this));
        YYRecyclerView r1 = this.h.c;
        me.drakeet.multitype.f r2 = this.g;
        if (r2 != null) goto L5;
        Intrinsics.x("mAdapter");
        r2 = null;
    L5:
        r1.setAdapter(r2);
    }

    private static final void w3(d r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.v3();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.sticker.list.b
    public void V2(@NotNull List<com.yy.hiyo.channel.plugins.radio.sticker.base.a> r4) {
        Intrinsics.checkNotNullParameter(r4, "list");
        if (r.f(r4) == true) goto L7;
        DotProgressBar r0 = this.h.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.loadingView");
        if (r0.getVisibility() == 8) goto L7;
        r0.setVisibility(8);
    L7:
        me.drakeet.multitype.f r1 = this.g;
        me.drakeet.multitype.f r2 = null;
        if (r1 != null) goto L10;
        Intrinsics.x("mAdapter");
        r1 = null;
    L10:
        r1.y(r4);
        me.drakeet.multitype.f r5 = this.g;
        if (r5 != null) goto L13;
        Intrinsics.x("mAdapter");
    L14:
        r2.notifyDataSetChanged();
        return;
    L13:
        r2 = r5;
        goto L14
    }

    @Override // com.yy.hiyo.channel.plugins.radio.sticker.list.b
    public void a0(@NotNull AbsChannelWindow r4) {
        Intrinsics.checkNotNullParameter(r4, "window");
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        if (this.d != null) goto L5;
        l r1 = new l(getContext());
        this.d = r1;
        Intrinsics.e(r1);
        l r2 = this.d;
        Intrinsics.e(r2);
        r1.setShowAnim(r2.createBottomShowAnimation());
        l r3 = this.d;
        Intrinsics.e(r3);
        l r5 = this.d;
        Intrinsics.e(r5);
        r3.setHideAnim(r5.createBottomHideAnimation());
        l r6 = this.d;
        Intrinsics.e(r6);
        r6.setListener(new e(this));
    L5:
        l r7 = this.d;
        Intrinsics.e(r7);
        r7.setContent(this, r0);
        e0 r8 = r4.getPanelLayer();
        if (r8 == null) goto L8;
        r8.xc(this.d, true);
    L8:
        me.drakeet.multitype.f r9 = this.g;
        if (r9 != null) goto L12;
        Intrinsics.x("mAdapter");
        r9 = null;
    L12:
        if (r.f(r9.s()) == false) goto L17;
        DotProgressBar r10 = this.h.b;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.loadingView");
        if (r10.getVisibility() == 0) goto L18;
        r10.setVisibility(0);
        return;
    L18:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.sticker.list.b
    public void g0() {
        this.h.d.setVisibility(0);
        u.X(new com.yy.hiyo.channel.plugins.radio.sticker.list.c(this), 3000);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void v3() {
        this.h.d.setVisibility(8);
    }
}
