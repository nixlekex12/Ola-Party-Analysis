package com.yy.hiyo.bbs.bussiness.discovery;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements AdaptiveSlidingTabLayout.a {

    @NotNull
    private final List<AnimatedTabItemView> a;
    private int b;

    @NotNull
    private final List<a> c;

    public h() {
        this.a = new ArrayList();
        this.b = -1;
        a.C1072a r13 = a.g;
        this.c = kotlin.collections.r.r(new a[]{new a(0, r13.c(0), a.C1072a.b(r13, 0, 0, 2, null), 0.0f, 0.0f, 0, 56, null), new a(1, r13.c(1), a.C1072a.b(r13, 1, 0, 2, null), 0.0f, 0.0f, 0, 56, null)});
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    public void a(int r1, int r2) {
        AdaptiveSlidingTabLayout.a.C2728a.b(this, r1, r2);
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    public void b(int r5) {
        int r0 = this.c.size();
        int r1 = this.b;
        boolean r2 = true;
        if (r1 < 0) goto L6;
        if (r1 >= r0) goto L6;
        boolean r3 = true;
    L7:
        if (r3 == false) goto L9;
        this.a.get(r1).Kc();
    L9:
        this.b = r5;
        if (r5 >= 0) goto L12;
    L14:
        r2 = false;
    L15:
        if (r2 == false) goto L18;
        this.a.get(r5).Ic();
        return;
    L18:
        return;
    L12:
        if (r5 >= this.c.size()) goto L14;
    L6:
        r3 = false;
        goto L7
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    @NotNull
    public View c(@NotNull ViewGroup r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "parent");
        Context r7 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
        AnimatedTabItemView r0 = new AnimatedTabItemView(r7);
        r0.setDefaultGlobalNation(false);
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(-2, -2);
        if (r6 != 0) goto L5;
        int r2 = 0;
    L6:
        r1.setMargins(r2, 0, this.c.get(r6).e(), 0);
        r1.gravity = 16;
        r0.setLayoutParams(r1);
        this.a.add(r0);
        r0.setItemConfig(this.c.get(r6));
        return r0;
    L5:
        r2 = this.c.get(r6).e();
        goto L6
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    public void s0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "countryCode");
    }
}
