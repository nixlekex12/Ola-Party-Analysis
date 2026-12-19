package com.yy.hiyo.channel.module.recommend.v3.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements AdaptiveSlidingTabLayout.a {

    @NotNull
    private final List<a> a;
    private final boolean b;

    @NotNull
    private final List<AnimatedTabItemView> c;
    private int d;

    public g(@NotNull List<a> r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "tabs");
        this.a = r2;
        this.b = r3;
        this.c = new ArrayList();
        this.d = -1;
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    public void a(int r1, int r2) {
        AdaptiveSlidingTabLayout.a.C2728a.b(this, r1, r2);
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    public void b(int r5) {
        int r0 = this.c.size();
        int r1 = this.d;
        boolean r2 = true;
        if (r1 < 0) goto L6;
        if (r1 >= r0) goto L6;
        boolean r3 = true;
    L7:
        if (r3 == false) goto L9;
        this.c.get(r1).Sc();
    L9:
        this.d = r5;
        if (r5 >= 0) goto L12;
    L14:
        r2 = false;
    L15:
        if (r2 == false) goto L18;
        this.c.get(r5).Mc();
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
        r0.setDefaultGlobalNation(this.b);
        LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams(-2, -2);
        if (r6 != 0) goto L5;
        int r2 = 0;
    L6:
        r8.setMargins(r2, 0, this.a.get(r6).d(), 0);
        r8.gravity = 16;
        r0.setLayoutParams(r8);
        this.c.add(r0);
        r0.setItemConfig(this.a.get(r6));
        return r0;
    L5:
        r2 = this.a.get(r6).d();
        goto L6
    }

    public final void d() {
        com.yy.base.logger.m.l("PartyTabAdapter", "destroy!", new Object[0]);
        List<AnimatedTabItemView> r0 = this.c;
        if (r0 == null) goto L6;
        r0.clear();
        return;
    }

    public final void e(boolean r4) {
        int r0 = this.c.size();
        int r1 = this.d;
        boolean r2 = false;
        if (r1 < 0) goto L6;
        if (r1 >= r0) goto L6;
        r2 = true;
    L6:
        if (r2 == true) goto L8;
        return;
    L8:
        if (r4 == false) goto L10;
        this.c.get(r1).Ec();
        return;
    L10:
        this.c.get(r1).wc();
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    public void s0(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "countryCode");
        this.c.get(this.d).s0(r3);
    }
}
