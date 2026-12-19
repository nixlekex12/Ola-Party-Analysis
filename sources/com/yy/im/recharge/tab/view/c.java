package com.yy.im.recharge.tab.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import com.yy.im.databinding.q;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class c extends YYLinearLayout {
    private me.drakeet.multitype.f a;

    @NotNull
    private List<Object> b;
    private int c;

    @Nullable
    private f d;

    @NotNull
    private final q f;

    @NotNull
    private com.yy.im.recharge.tab.listener.a g;

    public static final class a extends BaseItemBinder<com.yy.im.recharge.tab.entity.a, com.yy.im.recharge.tab.view.b> {
        final /* synthetic */ c b;

        a(c r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            q((com.yy.im.recharge.tab.view.b) r1, (com.yy.im.recharge.tab.entity.a) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.im.recharge.tab.entity.a r2) {
            q((com.yy.im.recharge.tab.view.b) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        protected void q(@NotNull com.yy.im.recharge.tab.view.b r2, @NotNull com.yy.im.recharge.tab.entity.a r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            r2.v(c.r(this.b));
        }

        @NotNull
        protected com.yy.im.recharge.tab.view.b r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_bottom_tab_item);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…t.layout_bottom_tab_item)");
            com.yy.im.recharge.tab.view.b r0 = new com.yy.im.recharge.tab.view.b(r5);
            ViewGroup.LayoutParams r6 = r0.itemView.getLayoutParams();
            r6.width = c.u(this.b);
            return r0;
        }
    }

    public static final class b implements com.yy.im.recharge.tab.listener.a {
        final /* synthetic */ c a;
        final /* synthetic */ Context b;
        final /* synthetic */ DefaultWindow c;

        b(c r1, Context r2, DefaultWindow r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.im.recharge.tab.listener.a
        public <T> void a(T r6, int r7) {
            if ((r6 instanceof com.yy.im.recharge.tab.entity.a) == false) goto L27;
            com.yy.im.recharge.tab.entity.a r8 = (com.yy.im.recharge.tab.entity.a) r6;
            List<com.yy.im.recharge.tab.entity.b> r0 = r8.a();
            if (r0 != null) goto L7;
        L10:
            boolean r1 = true;
        L11:
            if (r1 == false) goto L18;
            c0 r9 = ServiceManagerProxy.d();
            if (r9 == null) goto L28;
            i0 r10 = (i0) r9.U(i0.class);
            if (r10 == null) goto L29;
            r10.nO(r8.c());
            return;
        L29:
            return;
        L28:
            return;
        L18:
            if (c.s(this.a) != null) goto L20;
            c.z(this.a, new f(this.b));
        L20:
            f r2 = c.s(this.a);
            if (r2 == null) goto L23;
            List<com.yy.im.recharge.tab.entity.b> r11 = r8.a();
            Intrinsics.e(r11);
            r2.setData(r11);
        L23:
            f r12 = c.s(this.a);
            if (r12 == null) goto L31;
            r12.u(this.c, (int) ((((double) r7) + 0.5d) * ((double) c.u(this.a))));
            return;
        L31:
            return;
        L7:
            if (r0.isEmpty() == true) goto L10;
            r1 = false;
            goto L11
        }
    }

    public c(@Nullable Context r6, @Nullable DefaultWindow r7) {
        super(r6);
        this.b = new ArrayList();
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        LayoutInflater r3 = LayoutInflater.from(r1);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L5
        q r0 = q.c(r3, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(this, Lay…mTabViewBinding::inflate)");
        this.f = r0;
        A();
        this.g = new b(this, r6, r7);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r2 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");
        r0 = q.c(r2, this, true);
        goto L7
    }

    private final void A() {
        this.f.b.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.f.b.setHasFixedSize(true);
        i r0 = new i(getContext(), 0);
        r0.setDrawable(x0.e(R.drawable.shape_divider_eeeeee));
        this.f.b.addItemDecoration(r0);
        me.drakeet.multitype.f r1 = new me.drakeet.multitype.f();
        this.a = r1;
        r1.y(this.b);
        me.drakeet.multitype.f r2 = this.a;
        me.drakeet.multitype.f r3 = null;
        if (r2 != null) goto L5;
        Intrinsics.x("mAdapter");
        r2 = null;
    L5:
        r2.w(com.yy.im.recharge.tab.entity.a.class, new a(this));
        YYRecyclerView r4 = this.f.b;
        me.drakeet.multitype.f r5 = this.a;
        if (r5 != null) goto L8;
        Intrinsics.x("mAdapter");
    L9:
        r4.setAdapter(r3);
        return;
    L8:
        r3 = r5;
        goto L9
    }

    public static final /* synthetic */ com.yy.im.recharge.tab.listener.a r(c r0) {
        return r0.g;
    }

    public static final /* synthetic */ f s(c r0) {
        return r0.d;
    }

    public static final /* synthetic */ int u(c r0) {
        return r0.c;
    }

    public static final /* synthetic */ void z(c r0, f r1) {
        r0.d = r1;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull List<com.yy.im.recharge.tab.entity.a> r3) {
        Intrinsics.checkNotNullParameter(r3, "datas");
        if (r3.isEmpty() == false) goto L5;
        return;
    L5:
        this.c = w0.i() / r3.size();
        this.b.clear();
        this.b.addAll(r3);
        me.drakeet.multitype.f r4 = this.a;
        if (r4 != null) goto L8;
        Intrinsics.x("mAdapter");
        r4 = null;
    L8:
        r4.notifyDataSetChanged();
    }
}
