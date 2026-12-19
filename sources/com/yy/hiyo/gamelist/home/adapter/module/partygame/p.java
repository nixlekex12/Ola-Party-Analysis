package com.yy.hiyo.gamelist.home.adapter.module.partygame;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import com.yy.base.utils.r;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.partygame.PartyGameItemData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class p extends PagerAdapter {

    @NotNull
    private final List<AItemData> h;

    @NotNull
    private final Map<Integer, c> i;

    @Nullable
    private a j;

    public interface a {
        void a();
    }

    public p() {
        this.h = new ArrayList();
        this.i = new LinkedHashMap();
    }

    public final void b() {
    }

    @NotNull
    public final List<AItemData> c() {
        return this.h;
    }

    @Nullable
    public final c d(int r3) {
        if (r.g(this.i) == false) goto L7;
        com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "getPage is null", new Object[0]);
        return null;
    L7:
        return this.i.get(Integer.valueOf(r3));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r2, int r3, @NotNull Object r4) {
        Intrinsics.checkNotNullParameter(r2, "container");
        Intrinsics.checkNotNullParameter(r4, "obj");
        if ((r4 instanceof View) == false) goto L5;
        r2.removeView((View) r4);
    L5:
        r2.removeView((View) r4);
        this.i.remove(Integer.valueOf(r3));
    }

    public final void e(int r2) {
        c r3 = this.i.get(Integer.valueOf(r2));
        if (r3 == null) goto L6;
        r3.pause();
        return;
    }

    public final void f(@Nullable List<AItemData> r2) {
        this.h.clear();
        if (r2 == null) goto L5;
        this.h.addAll(r2);
    L5:
        notifyDataSetChanged();
    }

    public final void g(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.j = r2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.h.size();
    }

    public final void h() {
        int r0 = this.i.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        c r2 = this.i.get(Integer.valueOf(r1));
        if (r2 == null) goto L7;
        r2.M();
    L7:
        r1 = r1 + 1;
        goto L3
    }

    public final void i() {
        b();
        int r0 = this.i.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        c r2 = this.i.get(Integer.valueOf(r1));
        if (r2 == null) goto L7;
        r2.stopAnimation();
    L7:
        r1 = r1 + 1;
        goto L3
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "container");
        AItemData r0 = this.h.get(r6);
        Context r2 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "container.context");
        PartyGamePage r1 = new PartyGamePage(r2);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.gamelist.home.adapter.item.partygame.PartyGameItemData");
        r1.bd((PartyGameItemData) r0);
        View r3 = r1.getView();
        if ((r3.getParent() instanceof ViewGroup) == false) goto L5;
        ViewParent r4 = r3.getParent();
        Intrinsics.f(r4, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) r4).removeView(r3);
    L5:
        r5.addView(r3);
        Integer r7 = Integer.valueOf(r6);
        this.i.put(r7, r1);
        if (this.i.size() != getCount()) goto L10;
        a r8 = this.j;
        if (r8 == null) goto L10;
        r8.a();
    L10:
        return r3;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "obj");
        return Intrinsics.c(r2, r3);
    }
}
