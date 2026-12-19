package com.yy.hiyo.bbs.bussiness.suggest;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.bbs.base.bean.q0;
import com.yy.hiyo.bbs.databinding.r3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class SuggestUserPageWindow extends DefaultWindow {

    @NotNull
    public static final a h = null;

    @Nullable
    private Context a;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.suggest.a b;

    @NotNull
    private final r3 c;
    private View d;
    private me.drakeet.multitype.f f;

    @NotNull
    private List<q0> g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends BaseItemBinder<q0, com.yy.hiyo.bbs.bussiness.suggest.holder.a> {
        final /* synthetic */ SuggestUserPageWindow b;

        b(SuggestUserPageWindow r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(SuggestUserPageWindow r0, q0 r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(SuggestUserPageWindow r0, q0 r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            com.yy.hiyo.bbs.bussiness.suggest.a r3 = r0.getMCallback();
            if (r3 == null) goto L6;
            r3.I2(r1.h());
            return;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.bbs.bussiness.suggest.holder.a) r1, (q0) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, q0 r2) {
            r((com.yy.hiyo.bbs.bussiness.suggest.holder.a) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.bbs.bussiness.suggest.holder.a r3, @NotNull final q0 r4) {
            Intrinsics.checkNotNullParameter(r3, "holder");
            Intrinsics.checkNotNullParameter(r4, "item");
            super.l(r3, r4);
            View r5 = r3.itemView;
            final SuggestUserPageWindow r0 = this.b;
            r5.setOnClickListener(new l(r0, r4));
        }

        @NotNull
        protected com.yy.hiyo.bbs.bussiness.suggest.holder.a t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.item_suggest_user_page_holder);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…suggest_user_page_holder)");
            return new com.yy.hiyo.bbs.bussiness.suggest.holder.a(r5);
        }
    }

    static {
        h = new a(null);
    }

    public SuggestUserPageWindow(@Nullable Context r2, @Nullable com.yy.hiyo.bbs.bussiness.suggest.a r3, @Nullable String r4) {
        super(r2, r3, r4);
        this.a = r2;
        this.b = r3;
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        r3 r7 = r3.c(r6);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(WindowSug…UserPageBinding::inflate)");
        this.c = r7;
        this.g = new ArrayList();
        Ac();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = r3.c(r8);
        goto L7
    }

    public /* synthetic */ SuggestUserPageWindow(Context r1, com.yy.hiyo.bbs.bussiness.suggest.a r2, String r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = "SuggestUserPage";
    L5:
        this(r1, r2, r3);
    }

    private final void Ac() {
        YYLinearLayout r0 = this.c.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        this.d = r0;
        Fc();
        this.c.d.setLayoutManager(new LinearLayoutManager(getContext()));
        this.c.d.setHasFixedSize(true);
        me.drakeet.multitype.f r1 = new me.drakeet.multitype.f();
        this.f = r1;
        r1.y(this.g);
        me.drakeet.multitype.f r2 = this.f;
        View r3 = null;
        if (r2 != null) goto L5;
        Intrinsics.x("mAdapter");
        r2 = null;
    L5:
        r2.w(q0.class, new b(this));
        YYRecyclerView r4 = this.c.d;
        me.drakeet.multitype.f r5 = this.f;
        if (r5 != null) goto L8;
        Intrinsics.x("mAdapter");
        r5 = null;
    L8:
        r4.setAdapter(r5);
        this.c.b.L(false);
        this.c.b.R(new i(this));
        this.c.c.setOnStatusClickListener(new j(this));
        ViewGroup r6 = getBaseLayer();
        View r7 = this.d;
        if (r7 != null) goto L11;
        Intrinsics.x("mRootView");
    L12:
        r6.addView(r3);
        this.c.c.showLoading();
        return;
    L11:
        r3 = r7;
        goto L12
    }

    private static final void Bc(SuggestUserPageWindow r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        com.yy.hiyo.bbs.bussiness.suggest.a r3 = r1.b;
        if (r3 == null) goto L6;
        r3.loadMore();
        return;
    }

    private static final void Cc(SuggestUserPageWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.c.showLoading();
        com.yy.hiyo.bbs.bussiness.suggest.a r2 = r0.b;
        if (r2 == null) goto L6;
        r2.refresh();
        return;
    }

    private final void Fc() {
        this.c.f.setLeftTitle(x0.k(R.string.title_suggest_for_you));
        this.c.f.C3(R.drawable.icon_nav_back, new k(this));
    }

    private static final void Ic(SuggestUserPageWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.bbs.bussiness.suggest.a r2 = r0.b;
        if (r2 == null) goto L6;
        r2.onBack();
        return;
    }

    public static /* synthetic */ void uc(SuggestUserPageWindow r0, com.scwang.smartrefresh.layout.api.i r1) {
        Bc(r0, r1);
    }

    public static /* synthetic */ void wc(SuggestUserPageWindow r0, View r1) {
        Cc(r0, r1);
    }

    public static /* synthetic */ void xc(SuggestUserPageWindow r0, View r1) {
        Ic(r0, r1);
    }

    public final void Ec() {
        this.c.b.v();
    }

    public final void Jc(@NotNull List<q0> r6) {
        Intrinsics.checkNotNullParameter(r6, "datas");
        if ((!r6.isEmpty()) == false) goto L14;
        this.g.addAll(r6);
        List<q0> r7 = this.g;
        HashSet r0 = new HashSet();
        ArrayList r1 = new ArrayList();
        Iterator<T> r8 = r7.iterator();
    L6:
        if (r8.hasNext() == false) goto L10;
        Object r2 = r8.next();
        if (r0.add(Long.valueOf(((q0) r2).h())) == false) goto L6;
        r1.add(r2);
        goto L6
    L10:
        this.g.clear();
        this.g.addAll(r1);
        me.drakeet.multitype.f r9 = this.f;
        if (r9 != null) goto L13;
        Intrinsics.x("mAdapter");
        r9 = null;
    L13:
        r9.notifyDataSetChanged();
    L14:
        this.c.b.r();
    }

    @Nullable
    public final com.yy.hiyo.bbs.bussiness.suggest.a getMCallback() {
        return this.b;
    }

    @Nullable
    public final Context getMContext() {
        return this.a;
    }

    public final void setData(@NotNull List<q0> r7) {
        Intrinsics.checkNotNullParameter(r7, "datas");
        this.c.c.hideAllStatus();
        if ((!r7.isEmpty()) == false) goto L14;
        this.g.clear();
        List<q0> r0 = this.g;
        HashSet r1 = new HashSet();
        ArrayList r2 = new ArrayList();
        Iterator<T> r8 = r7.iterator();
    L6:
        if (r8.hasNext() == false) goto L10;
        Object r3 = r8.next();
        if (r1.add(Long.valueOf(((q0) r3).h())) == false) goto L6;
        r2.add(r3);
        goto L6
    L10:
        r0.addAll(r2);
        me.drakeet.multitype.f r9 = this.f;
        if (r9 != null) goto L13;
        Intrinsics.x("mAdapter");
        r9 = null;
    L13:
        r9.notifyDataSetChanged();
        return;
    L14:
        showError();
    }

    public final void setMCallback(@Nullable com.yy.hiyo.bbs.bussiness.suggest.a r1) {
        this.b = r1;
    }

    public final void setMContext(@Nullable Context r1) {
        this.a = r1;
    }

    public final void showError() {
        this.c.c.showError();
    }
}
