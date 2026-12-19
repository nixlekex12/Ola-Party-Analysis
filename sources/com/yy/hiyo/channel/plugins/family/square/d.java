package com.yy.hiyo.channel.plugins.family.square;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.DefaultWindow;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class d extends PagerAdapter {

    @NotNull
    private final DefaultWindow h;

    @NotNull
    private List<FamilySquareTab> i;

    @NotNull
    private Map<Integer, FamilySquareTabPage> j;

    public d(@NotNull DefaultWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        this.h = r2;
        this.i = r.m();
        this.j = new LinkedHashMap();
    }

    public final void b(@NotNull List<FamilySquareTab> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r1, "container");
        Intrinsics.checkNotNullParameter(r3, "obj");
        r1.removeView((View) r3);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.i.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int r2) {
        return this.i.get(r2).getName();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "container");
        FamilySquareTabPage r0 = this.j.get(Integer.valueOf(r5));
        if (r0 != null) goto L6;
        Context r1 = r4.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "container.context");
        r0 = new FamilySquareTabPage(r1);
        r0.setData(this.i.get(r5));
        r0.setMWindow$family_release(this.h);
        Integer r6 = Integer.valueOf(r5);
        this.j.put(r6, r0);
    L6:
        if (r0.getParent() != null) goto L8;
    L16:
        r4.addView(r0);
        return r0;
    L8:
        if ((r0.getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r7 = r0.getParent();     // Catch: Exception -> L11
        Intrinsics.f(r7, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L11
        ((ViewGroup) r7).removeView(r0);     // Catch: Exception -> L11
    L11:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L16;
        throw e;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "obj");
        if (r2 != r3) goto L5;
        return true;
    L5:
        return false;
    }
}
