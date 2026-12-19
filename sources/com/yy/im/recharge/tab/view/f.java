package com.yy.im.recharge.tab.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.im.databinding.p;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class f extends YYLinearLayout {

    @Nullable
    private l a;
    private me.drakeet.multitype.f b;

    @NotNull
    private List<Object> c;

    @NotNull
    private final p d;

    @NotNull
    private com.yy.im.recharge.tab.listener.a f;

    public static final class a extends BaseItemBinder<com.yy.im.recharge.tab.entity.b, e> {
        final /* synthetic */ f b;

        a(f r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            q((e) r1, (com.yy.im.recharge.tab.entity.b) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.im.recharge.tab.entity.b r2) {
            q((e) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        protected void q(@NotNull e r2, @NotNull com.yy.im.recharge.tab.entity.b r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            r2.v(f.r(this.b));
        }

        @NotNull
        protected e r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_bottom_menu_item);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,….layout_bottom_menu_item)");
            return new e(r5);
        }
    }

    public static final class b implements com.yy.im.recharge.tab.listener.a {
        b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.im.recharge.tab.listener.a
        public <T> void a(T r2, int r3) {
            if ((r2 instanceof com.yy.im.recharge.tab.entity.b) == false) goto L10;
            c0 r4 = ServiceManagerProxy.d();
            if (r4 == null) goto L11;
            i0 r5 = (i0) r4.U(i0.class);
            if (r5 == null) goto L12;
            r5.nO(((com.yy.im.recharge.tab.entity.b) r2).b());
            return;
        L12:
            return;
        L11:
            return;
        }
    }

    public static final class c extends l.f {
        c() {
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable l r1) {
            super.o9(r1);
        }
    }

    public f(@Nullable Context r5) {
        super(r5);
        this.c = new ArrayList();
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        p r7 = p.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…MenuViewBinding::inflate)");
        this.d = r7;
        s();
        this.f = new b();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = p.c(r8, this, true);
        goto L7
    }

    public static final /* synthetic */ com.yy.im.recharge.tab.listener.a r(f r0) {
        return r0.f;
    }

    private final void s() {
        this.d.b.setLayoutManager(new LinearLayoutManager(getContext()));
        this.d.b.setHasFixedSize(true);
        i r0 = new i(getContext(), 1);
        r0.setDrawable(x0.e(R.drawable.shape_divider_eeeeee_1));
        this.d.b.addItemDecoration(r0);
        me.drakeet.multitype.f r1 = new me.drakeet.multitype.f();
        this.b = r1;
        r1.y(this.c);
        me.drakeet.multitype.f r2 = this.b;
        me.drakeet.multitype.f r3 = null;
        if (r2 != null) goto L5;
        Intrinsics.x("mAdapter");
        r2 = null;
    L5:
        r2.w(com.yy.im.recharge.tab.entity.b.class, new a(this));
        YYRecyclerView r4 = this.d.b;
        me.drakeet.multitype.f r5 = this.b;
        if (r5 != null) goto L8;
        Intrinsics.x("mAdapter");
    L9:
        r4.setAdapter(r3);
        return;
    L8:
        r3 = r5;
        goto L9
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull List<com.yy.im.recharge.tab.entity.b> r2) {
        Intrinsics.checkNotNullParameter(r2, "datas");
        this.c.clear();
        this.c.addAll(r2);
        me.drakeet.multitype.f r3 = this.b;
        if (r3 != null) goto L5;
        Intrinsics.x("mAdapter");
        r3 = null;
    L5:
        r3.notifyDataSetChanged();
    }

    public final void u(@Nullable DefaultWindow r5, int r6) {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(w0.d(140.0f), -2);
        r0.leftMargin = r6 - w0.d(70.0f);
        r0.addRule(12);
        r0.bottomMargin = w0.d(50.0f);
        if (this.a != null) goto L5;
        this.a = new l(getContext());
        AlphaAnimation r7 = new AlphaAnimation(0.0f, 1.0f);
        AlphaAnimation r3 = new AlphaAnimation(1.0f, 0.0f);
        r7.setDuration(0);
        r3.setDuration(0);
        l r1 = this.a;
        Intrinsics.e(r1);
        r1.setShowAnim(r7);
        l r8 = this.a;
        Intrinsics.e(r8);
        r8.setHideAnim(r3);
        l r9 = this.a;
        Intrinsics.e(r9);
        r9.setListener(new c());
    L5:
        l r10 = this.a;
        Intrinsics.e(r10);
        r10.setContent(this, r0);
        if (r5 == null) goto L11;
        e0 r11 = r5.getPanelLayer();
        if (r11 == null) goto L12;
        r11.xc(this.a, true);
        return;
    L12:
        return;
    }
}
