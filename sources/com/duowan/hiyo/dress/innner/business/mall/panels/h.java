package com.duowan.hiyo.dress.innner.business.mall.panels;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.duowan.hiyo.dress.innner.business.mall.IMallLayoutBehavior;
import com.duowan.hiyo.dress.innner.service.SubMallTab;
import com.yy.base.utils.w0;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class h implements AdaptiveSlidingTabLayout.a {

    @NotNull
    private final IMallLayoutBehavior a;

    @NotNull
    private final Function1<Integer, Unit> b;

    @Nullable
    private List<SubMallTab> c;

    @NotNull
    private final Map<Integer, i> d;

    /* JADX WARN: Multi-variable type inference failed */
    public h(@NotNull IMallLayoutBehavior r2, @NotNull Function1<? super Integer, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "behavior");
        Intrinsics.checkNotNullParameter(r3, "onTabChangeListener");
        this.a = r2;
        this.b = r3;
        this.d = new LinkedHashMap();
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    public void a(int r1, int r2) {
        this.b.invoke(Integer.valueOf(r1));
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    public void b(int r1) {
        AdaptiveSlidingTabLayout.a.C2728a.a(this, r1);
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    @NotNull
    public View c(@NotNull ViewGroup r11, int r12) {
        Intrinsics.checkNotNullParameter(r11, "parent");
        List<SubMallTab> r0 = this.c;
        if (r0 == null) goto L5;
        SubMallTab r1 = (SubMallTab) r.k0(r0, r12);
    L6:
        Map<Integer, i> r2 = this.d;
        Integer r3 = Integer.valueOf(r12);
        i r4 = r2.get(r3);
        if (r4 != null) goto L13;
        Context r5 = r11.getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "parent.context");
        r4 = new i(r5, null, this.a, 2, null);
        LinearLayout.LayoutParams r13 = new LinearLayout.LayoutParams(-2, -2);
        if (r12 != 0) goto L11;
        int r6 = w0.d(5);
    L12:
        r13.setMargins(r6, 0, 0, 0);
        r13.gravity = 16;
        r4.setLayoutParams(r13);
        this.d.put(Integer.valueOf(r12), r4);
        r2.put(r3, r4);
        goto L13
    L11:
        r6 = 0;
    L13:
        i r7 = r4;
        r7.setData(r1);
        return r7;
    L5:
        r1 = null;
        goto L6
    }

    public final void d(@Nullable List<SubMallTab> r1) {
        this.c = r1;
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    public void s0(@NotNull String r1) {
        AdaptiveSlidingTabLayout.a.C2728a.c(this, r1);
    }
}
