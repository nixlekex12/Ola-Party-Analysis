package com.yy.hiyo.gamelist.main;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.yy.base.logger.m;
import com.yy.base.utils.w0;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class g implements AdaptiveSlidingTabLayout.a {

    @NotNull
    private final List<Pair<com.yy.hiyo.gamelist.base.service.e, h>> a;

    @NotNull
    private final List<SlideTabView> b;
    private int c;

    /* JADX WARN: Multi-variable type inference failed */
    public g(@NotNull Context r9, @NotNull List<? extends Pair<com.yy.hiyo.gamelist.base.service.e, ? extends h>> r10) {
        Intrinsics.checkNotNullParameter(r9, "context");
        Intrinsics.checkNotNullParameter(r10, "tabs");
        this.a = r10;
        ArrayList r0 = new ArrayList(r.w(r10, 10));
        Iterator r11 = r10.iterator();
        int r1 = 0;
    L4:
        if (r11.hasNext() == false) goto L17;
        Object r2 = r11.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L8;
        r.v();
    L8:
        SlideTabView r4 = new SlideTabView(r9, (com.yy.hiyo.gamelist.base.service.e) ((Pair) r2).getFirst());
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(-2, -2);
        if (r1 != 0) goto L13;
        r5.setMarginStart(w0.d(15));
        float r6 = 5;
    L11:
        r5.setMarginEnd(w0.d(r6));
        r4.setLayoutParams(r5);
        r0.add(r4);
        r1 = r3;
        goto L4
    L13:
        if (r1 != (this.a.size() - 1)) goto L15;
        r5.setMarginStart(w0.d(5));
        r6 = 15;
        goto L11
    L15:
        r6 = 5;
        r5.setMarginStart(w0.d(r6));
        goto L11
    L17:
        this.b = r0;
        this.c = -1;
    }

    private final void d() {
        if (this.b.isEmpty() == false) goto L5;
        return;
    L5:
        int r1 = 0;
        Iterator<T> r0 = this.b.iterator();
    L7:
        if (r0.hasNext() == false) goto L9;
        r1 = r1 + ((SlideTabView) r0.next()).hc();
        goto L7
    L9:
        float r2 = 10;
        int r3 = Math.max((((w0.i() - r1) - ((this.b.size() * w0.d(r2)) + w0.d(20))) / this.b.size()) / 2, w0.d(r2)) * 2;
        Iterator<T> r4 = this.b.iterator();
    L11:
        if (r4.hasNext() == false) goto L13;
        ((SlideTabView) r4.next()).pc(r3);
        goto L11
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    public void a(int r1, int r2) {
        AdaptiveSlidingTabLayout.a.C2728a.b(this, r1, r2);
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    public void b(int r5) {
        AdaptiveSlidingTabLayout.a.C2728a.a(this, r5);
        m.l("HomeGameTab.GameListMainPage", "onTabViewSelected lastIndex " + this.c + ", position=" + r5 + ", tabs.size " + this.a.size(), new Object[0]);
        SlideTabView r0 = (SlideTabView) r.k0(this.b, this.c);
        if (r0 == null) goto L5;
        r0.mc(false);
    L5:
        this.b.get(r5).mc(true);
        Pair r1 = (Pair) r.k0(this.a, this.c);
        if (r1 == null) goto L8;
        ((com.yy.hiyo.gamelist.base.service.e) r1.getFirst()).g(false);
        ((h) r1.getSecond()).onTabHide(true);
    L8:
        Pair r2 = (Pair) r.k0(this.a, r5);
        if (r2 == null) goto L11;
        ((com.yy.hiyo.gamelist.base.service.e) r2.getFirst()).g(true);
        ((h) r2.getSecond()).onTabShow(true);
    L11:
        this.c = r5;
        d();
        Pair r6 = (Pair) r.k0(this.a, r5);
        if (r6 == null) goto L17;
        com.yy.hiyo.gamelist.base.service.e r7 = (com.yy.hiyo.gamelist.base.service.e) r6.getFirst();
        if (r7 == null) goto L18;
        com.yy.hiyo.gamelist.main.hiido.a.a.c(r7);
        return;
    L18:
        return;
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    @NotNull
    public View c(@NotNull ViewGroup r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        return this.b.get(r3);
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    public void s0(@NotNull String r1) {
        AdaptiveSlidingTabLayout.a.C2728a.c(this, r1);
    }
}
