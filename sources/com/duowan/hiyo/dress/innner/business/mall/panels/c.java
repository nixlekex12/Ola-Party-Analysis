package com.duowan.hiyo.dress.innner.business.mall.panels;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.duowan.hiyo.dress.innner.business.mall.IMallLayoutBehavior;
import com.duowan.hiyo.dress.innner.service.SelectState;
import com.duowan.hiyo.dress.innner.service.TopMallTab;
import com.duowan.hiyo.dress.innner.service.WardrobeTab;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.w0;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class c implements AdaptiveSlidingTabLayout.a {

    @NotNull
    private final Function2<Integer, Integer, Unit> a;
    public IMallLayoutBehavior b;

    @Nullable
    private List<? extends TopMallTab> c;

    @NotNull
    private final Map<Integer, d> d;

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull Function2<? super Integer, ? super Integer, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "onTabChangeListener");
        this.a = r2;
        this.d = new LinkedHashMap();
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    public void a(int r4, int r5) {
        this.a.invoke(Integer.valueOf(r4), Integer.valueOf(r5));
        List<? extends TopMallTab> r6 = this.c;
        if (r6 == null) goto L10;
        Iterator<T> r7 = r6.iterator();
    L6:
        if (r7.hasNext() == false) goto L10;
        TopMallTab r0 = (TopMallTab) r7.next();
        SelectState r1 = d().a().a(r0).getSelect();
        if (r1.getSelected() == false) goto L6;
        r1.setSelected(false);
    L10:
        List<? extends TopMallTab> r8 = this.c;
        if (r8 == null) goto L15;
        TopMallTab r9 = (TopMallTab) r.k0(r8, r4);
        if (r9 == null) goto L15;
        d().a().a(r9).getSelect().setSelected(true);
    L15:
        List<? extends TopMallTab> r10 = this.c;
        if (r10 == null) goto L29;
        TopMallTab r11 = (TopMallTab) r.k0(r10, r4);
        if (r11 != null) goto L20;
        return;
    L20:
        if ((r11 instanceof WardrobeTab) == false) goto L22;
        com.duowan.hiyo.dress.innner.business.hiido.e.a.y0(d().e(), r11.getKey());
        return;
    L22:
        com.duowan.hiyo.dress.innner.business.hiido.e.a.D(d().e(), r11.getKey(), r4, ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).sN().b());
        return;
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    public void b(int r1) {
        AdaptiveSlidingTabLayout.a.C2728a.a(this, r1);
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    @NotNull
    public View c(@NotNull ViewGroup r11, int r12) {
        Intrinsics.checkNotNullParameter(r11, "parent");
        List<? extends TopMallTab> r0 = this.c;
        Intrinsics.e(r0);
        TopMallTab r1 = r0.get(r12);
        Map<Integer, d> r2 = this.d;
        Integer r3 = Integer.valueOf(r12);
        d r4 = r2.get(r3);
        if (r4 != null) goto L13;
        Context r5 = r11.getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "parent.context");
        r4 = new d(r5, null, d(), 2, null);
        LinearLayout.LayoutParams r13 = new LinearLayout.LayoutParams(-2, -2);
        if (r12 != 0) goto L7;
        float r6 = 3;
    L8:
        int r7 = w0.d(r6);
        int r8 = r12 + 1;
        List<? extends TopMallTab> r9 = this.c;
        Intrinsics.e(r9);
        if (r8 != r9.size()) goto L11;
        int r10 = w0.d(3);
    L12:
        r13.setMargins(r7, 0, r10, 0);
        r13.gravity = 16;
        r4.setLayoutParams(r13);
        this.d.put(Integer.valueOf(r12), r4);
        r2.put(r3, r4);
        goto L13
    L11:
        r10 = 0;
        goto L12
    L7:
        r6 = 0;
    L13:
        d r14 = r4;
        r14.setData(r1);
        return r14;
    }

    @NotNull
    public final IMallLayoutBehavior d() {
        IMallLayoutBehavior r0 = this.b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("behavior");
        return null;
    }

    @Nullable
    public final d e(int r2) {
        if (r2 >= 0) goto L4;
        return null;
    L4:
        if (r2 <= this.d.size()) goto L6;
        return null;
    L6:
        return this.d.get(Integer.valueOf(r2));
    }

    @Nullable
    public final List<TopMallTab> f() {
        return this.c;
    }

    public final void g(@NotNull IMallLayoutBehavior r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void h(@Nullable List<? extends TopMallTab> r1) {
        this.c = r1;
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    public void s0(@NotNull String r1) {
        AdaptiveSlidingTabLayout.a.C2728a.c(this, r1);
    }
}
