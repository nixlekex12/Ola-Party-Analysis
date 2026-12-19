package com.yy.hiyo.gamelist.home.topchart.page;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.gamelist.home.adapter.item.topchart.g;
import com.yy.hiyo.gamelist.home.topchart.page.latestpage.f;
import com.yy.hiyo.gamelist.home.topchart.page.trendingpage.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.RankType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends PagerAdapter {

    @NotNull
    private final Context h;

    @NotNull
    private final String i;

    @NotNull
    private final List<g> j;

    @NotNull
    private final Map<Integer, a> k;

    @NotNull
    private final LinkedHashMap<Integer, LinkedList<a>> l;

    public b(@NotNull Context r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "topEntranceGid");
        this.h = r2;
        this.i = r3;
        this.j = new ArrayList();
        this.k = new LinkedHashMap();
        this.l = new LinkedHashMap();
    }

    @Nullable
    public final a b(int r2) {
        return this.k.get(Integer.valueOf(r2));
    }

    public final void c(@NotNull List<g> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.k.clear();
        this.j.clear();
        this.j.addAll(r2);
        notifyDataSetChanged();
        d();
    }

    public final void d() {
        Iterator<g> r0 = this.j.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        g r1 = r0.next();
        LinkedList<a> r2 = this.l.get(Integer.valueOf(r1.d()));
        if (r2 == null) goto L4;
        a r3 = r2.poll();
        if (r3 == null) goto L4;
        r3.j3(r1);
        goto L4
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r4, int r5, @NotNull Object r6) {
        Intrinsics.checkNotNullParameter(r4, "container");
        Intrinsics.checkNotNullParameter(r6, "obj");
        View r7 = (View) r6;
        r4.removeView(r7);
        if ((r7 instanceof a) == false) goto L8;
        a r8 = (a) r7;
        int r0 = r8.getType();
        LinkedList r1 = this.l.get(Integer.valueOf(r0));
        if (r1 != null) goto L7;
        r1 = new LinkedList();
        Integer r2 = Integer.valueOf(r0);
        this.l.put(r2, (LinkedList<a>) r1);
    L7:
        r1.offer(r7);
        r8.clear();
    L8:
        this.k.remove(Integer.valueOf(r5));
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
        return this.j.get(r2).b();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "container");
        g r0 = this.j.get(r6);
        LinkedList<a> r1 = this.l.get(Integer.valueOf(r0.d()));
        if (r1 == null) goto L5;
        a r2 = r1.poll();
    L6:
        if (r2 != null) goto L14;
        int r3 = r0.d();
        if (r3 != RankType.RankType_Trending.getValue()) goto L11;
        r2 = new d(this.h, r0, this.i);
        goto L14
    L11:
        if (r3 != RankType.RankType_Latest.getValue()) goto L13;
        r2 = new f(this.h, r0, this.i);
        goto L14
    L13:
        r2 = new com.yy.hiyo.gamelist.home.topchart.page.otherpage.a(this.h, r0);
    L14:
        r2.j3(r0);
        View r4 = r2.getView();
        if ((r4.getParent() instanceof ViewGroup) == false) goto L17;
        ViewParent r7 = r4.getParent();
        Intrinsics.f(r7, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) r7).removeView(r4);
    L17:
        r5.addView(r4);
        Integer r8 = Integer.valueOf(r6);
        this.k.put(r8, r2);
        return r4;
    L5:
        r2 = null;
        goto L6
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "obj");
        return Intrinsics.c(r2, r3);
    }
}
