package com.yy.hiyo.plugintools.calculator.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import com.yy.base.logger.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class g extends PagerAdapter {

    @NotNull
    private static final a l = null;

    @NotNull
    private final Context h;

    @NotNull
    private final com.yy.hiyo.plugintools.calculator.callback.d i;
    private boolean j;

    @NotNull
    private String[] k;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        l = new a(null);
    }

    public g(@NotNull Context r2, @NotNull com.yy.hiyo.plugintools.calculator.callback.d r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "itemCallback");
        this.h = r2;
        this.i = r3;
        this.j = true;
        this.k = new String[0];
    }

    public final void b(@NotNull String[] r2) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        this.k = r2;
        notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r2, int r3, @NotNull Object r4) {
        Intrinsics.checkNotNullParameter(r2, "container");
        Intrinsics.checkNotNullParameter(r4, "obj");
        r2.removeView((View) r4);
        m.l("TabPageAdapter", "destroyItem position " + r3, new Object[0]);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.k.length;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int r2) {
        return this.k[r2];
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "container");
        View r5 = this.i.K2(r4);
        if ((r5.getParent() instanceof ViewGroup) == false) goto L5;
        ViewParent r0 = r5.getParent();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) r0).removeView(r5);
    L5:
        r3.addView(r5);
        return r5;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "obj");
        return Intrinsics.c(r2, r3);
    }
}
