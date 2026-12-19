package com.duowan.hiyo.dress.innner.business.history;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.duowan.hiyo.dress.databinding.w1;
import com.duowan.hiyo.dress.innner.service.o;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.scwang.smartrefresh.layout.api.i;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.logger.m;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.weight.extensions.k;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import net.ihago.money.api.dressup.DressLog;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public class ShoppingHistoryPage extends l {

    @NotNull
    private final w1 a;
    private final long b;

    @NotNull
    private Page c;

    @NotNull
    private final List<com.duowan.hiyo.dress.innner.business.history.a> d;

    public static final class a implements com.scwang.smartrefresh.layout.listener.e {
        final /* synthetic */ ShoppingHistoryPage a;

        a(ShoppingHistoryPage r1) {
            this.a = r1;
        }

        @Override // com.scwang.smartrefresh.layout.listener.b
        public void d(@NotNull i r2) {
            Intrinsics.checkNotNullParameter(r2, "refreshLayout");
            this.a.n0();
        }

        @Override // com.scwang.smartrefresh.layout.listener.d
        public void v0(@NotNull i r2) {
            Intrinsics.checkNotNullParameter(r2, "refreshLayout");
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ ShoppingHistoryPage a;
        final /* synthetic */ Ref$BooleanRef b;

        public b(ShoppingHistoryPage r1, Ref$BooleanRef r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (ShoppingHistoryPage.Z(this.a).isEmpty() == true) goto L5;
            return;
        L5:
            if (this.b.element == false) goto L9;
            ShoppingHistoryPage.b0(this.a).f.showLoading();
            return;
        }
    }

    public ShoppingHistoryPage(@NotNull Context r9) {
        Intrinsics.checkNotNullParameter(r9, "context");
        super(r9);
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        LayoutInflater r2 = LayoutInflater.from(r10);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        w1 r11 = w1.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(this, Lay…gHistoryBinding::inflate)");
        this.a = r11;
        this.b = 50;
        this.c = new Page(0L, 0L, 50L, 0L);
        this.d = new ArrayList();
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, w0.f() - 370);
        r0.addRule(12);
        setContent(r11.b(), r0);
        showBlackMask(true);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        r11.d.setOnClickListener(new c());
        r11.f.setOnClickListener(new d());
        r11.c.L(false);
        r11.c.U(new a(this));
        j0();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r12 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r11 = w1.c(r12, this, true);
        goto L7
    }

    public static /* synthetic */ void U(View r0) {
        W(r0);
    }

    public static /* synthetic */ void V(View r0) {
        X(r0);
    }

    private static final void W(View r0) {
    }

    private static final void X(View r0) {
    }

    public static final /* synthetic */ void Y(ShoppingHistoryPage r0) {
        r0.g0();
    }

    public static final /* synthetic */ List Z(ShoppingHistoryPage r0) {
        return r0.d;
    }

    public static final /* synthetic */ w1 b0(ShoppingHistoryPage r0) {
        return r0.a;
    }

    public static final /* synthetic */ void c0(ShoppingHistoryPage r0, List r1, List r2) {
        r0.i0(r1, r2);
    }

    public static final /* synthetic */ void d0(ShoppingHistoryPage r0, Page r1) {
        r0.c = r1;
    }

    private final void f0(List<com.duowan.hiyo.dress.innner.business.history.a> r5) {
        int r0 = this.d.size();
        this.d.addAll(r5);
        RecyclerView.Adapter r1 = this.a.b.getAdapter();
        if (r1 == null) goto L6;
        r1.notifyItemRangeInserted(r0, r5.size());
    L6:
        if (this.d.isEmpty() == false) goto L8;
        this.a.f.showNoData();
    L9:
        long r2 = this.d.size();
        Long r6 = this.c.total;
        Intrinsics.checkNotNullExpressionValue(r6, "page.total");
        if (r2 < r6.longValue()) goto L13;
        h0(false);
        return;
    L13:
        return;
    L8:
        this.a.f.showContent();
        goto L9
    }

    private final void g0() {
        hide(isShowing());
    }

    private final void i0(List<CommodityItem> r8, List<DressLog> r9) {
        LinkedHashMap r2 = new LinkedHashMap(kotlin.ranges.l.c(j0.d(r.w(r8, 10)), 16));
        Iterator<T> r10 = r8.iterator();
    L4:
        if (r10.hasNext() == false) goto L6;
        Object r1 = r10.next();
        r2.put(((CommodityItem) r1).getIdKey(), r1);
        goto L4
    L6:
        ArrayList r11 = new ArrayList(r.w(r9, 10));
        Iterator<T> r12 = r9.iterator();
    L8:
        if (r12.hasNext() == false) goto L13;
        DressLog r0 = (DressLog) r12.next();
        com.duowan.hiyo.dress.innner.business.history.a r3 = new com.duowan.hiyo.dress.innner.business.history.a();
        r3.d(r0);
        Long r4 = r0.dress.id;
        Intrinsics.checkNotNullExpressionValue(r4, "it.dress.id");
        long r5 = r4.longValue();
        Integer r6 = r0.dress.category;
        Intrinsics.checkNotNullExpressionValue(r6, "it.dress.category");
        com.duowan.hiyo.dress.innner.service.c r7 = new com.duowan.hiyo.dress.innner.service.c(r5, r6.intValue());
        r3.e((CommodityItem) r2.get(r7));
        if (r3.c() != null) goto L12;
        m.d("ShoppingHistoryPage", "loadData id: " + r7 + ", commodity is null", new Object[0]);
    L12:
        r11.add(r3);
        goto L8
    L13:
        this.a.f.hideLoading();
        f0(r11);
        m0();
    }

    private final void j0() {
        k0(true);
    }

    private final void k0(final boolean r6) {
        final Ref$BooleanRef r0 = new Ref$BooleanRef();
        if (r6 == false) goto L5;
        CommonStatusLayout r1 = this.a.f;
        Intrinsics.checkNotNullExpressionValue(r1, "vb.statusLayout");
        r1.postDelayed(new b(this, r0), 500);
    L5:
        o r2 = (o) ServiceManagerProxy.getService(o.class);
        final com.duowan.hiyo.virtualmall.resource.b r3 = (com.duowan.hiyo.virtualmall.resource.b) ServiceManagerProxy.getService(com.duowan.hiyo.virtualmall.resource.b.class);
        r2.Lf(this.c, new ShoppingHistoryPage$loadData$2(r0, this, r3, r6));
    }

    public final void destroy() {
        g0();
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void h0(boolean r2) {
        this.a.c.K(r2);
    }

    public final void m0() {
        this.a.c.r();
    }

    public final void n0() {
        k0(false);
    }

    public final void o0(@NotNull e0 r2) {
        Intrinsics.checkNotNullParameter(r2, "layer");
        if (isShowing() == false) goto L5;
        return;
    L5:
        r2.Ac(this, true);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onShown() {
        super.onShown();
        k.k(this, 0, new AnonymousClass1(this), 1, null);
        com.duowan.hiyo.dress.innner.business.hiido.e.a.k0("goods_history_panel_show", j0.e(kotlin.o.a("gid", ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).sN().b())));
        f r0 = new f();
        e.a(r0, com.duowan.hiyo.dress.innner.business.history.a.class, AnonymousClass2.INSTANCE);
        r0.y(this.d);
        this.a.b.setAdapter(r0);
    }
}
