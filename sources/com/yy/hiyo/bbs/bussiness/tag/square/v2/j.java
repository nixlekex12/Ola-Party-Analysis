package com.yy.hiyo.bbs.bussiness.tag.square.v2;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.bbs.base.bean.a1;
import com.yy.hiyo.bbs.bussiness.tag.square.l1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends PagerAdapter {

    @NotNull
    private final com.yy.hiyo.mvp.base.h h;

    @NotNull
    private final h i;

    @NotNull
    private final List<a1> j;

    @NotNull
    private final Map<Integer, i> k;

    @NotNull
    private final LinkedList<i> l;

    public j(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull h r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "dataRepository");
        this.h = r2;
        this.i = r3;
        this.j = new ArrayList();
        this.k = new LinkedHashMap();
        this.l = new LinkedList();
    }

    @NotNull
    public final List<a1> b() {
        return this.j;
    }

    @NotNull
    public final a1 c(int r2) {
        return this.j.get(r2);
    }

    @Nullable
    public final i d(int r2) {
        return this.k.get(Integer.valueOf(r2));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r2, int r3, @NotNull Object r4) {
        Intrinsics.checkNotNullParameter(r2, "container");
        Intrinsics.checkNotNullParameter(r4, "obj");
        View r5 = (View) r4;
        r2.removeView(r5);
        if ((r5 instanceof i) == false) goto L5;
        ((i) r5).hc();
        this.l.offer((i) r5);
    L5:
        this.k.remove(Integer.valueOf(r3));
    }

    public final void e(@NotNull List<a1> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.k.clear();
        this.j.clear();
        this.j.addAll(r2);
        notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.j.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int r2) {
        return this.j.get(r2).c();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "container");
        a1 r0 = this.j.get(r6);
        i r1 = this.l.poll();
        if (r1 != null) goto L6;
        r1 = new i(this.h.getContext());
    L6:
        if ((r1.getParent() instanceof ViewGroup) == false) goto L8;
        ViewParent r2 = r1.getParent();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) r2).removeView(r1);
    L8:
        l1 r3 = this.i.Oc(r0);
        r5.addView(r1);
        r1.lc(r3);
        Integer r7 = Integer.valueOf(r6);
        this.k.put(r7, r1);
        return r1;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "obj");
        return Intrinsics.c(r2, r3);
    }
}
