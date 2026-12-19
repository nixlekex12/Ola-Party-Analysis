package com.yy.hiyo.pk.video.business.invite.ui.view.award;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.channel.base.alphaplayer.CommonEffectsPlayer;
import com.yy.hiyo.pk.video.data.entity.d;
import com.yy.hiyo.pk.video.data.entity.k;
import com.yy.hiyo.pk.video.data.entity.n;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.pksys.StageLv;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class c extends PagerAdapter {

    @NotNull
    private final Context h;

    @NotNull
    private final List<WeakReference<CommonEffectsPlayer>> i;

    @NotNull
    private final String j;

    @NotNull
    private final Map<Integer, ViewGroup> k;

    @NotNull
    private final List<n> l;

    @Nullable
    private d m;

    @NotNull
    private final a n;

    public static final class a implements com.yy.hiyo.pk.video.business.invite.vh.a {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.pk.video.business.invite.vh.a
        @Nullable
        public StageLv a() {
            d r0 = c.b(this.a);
            if (r0 != null) goto L7;
            return null;
        L7:
            return r0.b();
        }
    }

    public c(@NotNull Context r2, @NotNull List<WeakReference<CommonEffectsPlayer>> r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "cacheViews");
        this.h = r2;
        this.i = r3;
        this.j = "PkAwardTabPagerAdapter";
        this.k = new LinkedHashMap();
        this.l = new ArrayList();
        this.n = new a(this);
    }

    public static final /* synthetic */ d b(c r0) {
        return r0.m;
    }

    @NotNull
    public final List<n> c() {
        return this.l;
    }

    @NotNull
    public final ViewGroup d(int r4) {
        Map<Integer, ViewGroup> r0 = this.k;
        Integer r5 = Integer.valueOf(r4);
        ViewGroup r1 = r0.get(r5);
        if (r1 != null) goto L6;
        r1 = new YYFrameLayout(this.h);
        r0.put(r5, r1);
    L6:
        return r1;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r2, int r3, @NotNull Object r4) {
        Intrinsics.checkNotNullParameter(r2, "container");
        Intrinsics.checkNotNullParameter(r4, "view");
        if ((r4 instanceof View) == false) goto L5;
        r2.removeView((View) r4);
    L5:
        m.l(this.j, "destroyItem:" + r3, new Object[0]);
    }

    public final void e(int r13) {
        if (r13 >= 0) goto L4;
        return;
    L4:
        m.l(this.j, "onTabViewSelected " + r13, new Object[0]);
        n r0 = (n) r.k0(this.l, r13);
        ViewGroup r14 = d(r13);
        View r1 = r14.getChildAt(0);
        if (r0 == null) goto L7;
        long r2 = r0.b();
    L9:
        if ((r1 instanceof ViewGroup) == true) goto L16;
        r14.removeAllViews();
        Context r6 = r14.getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "holder.context");
        com.yy.hiyo.pk.video.business.invite.ui.view.award.a r3 = new com.yy.hiyo.pk.video.business.invite.ui.view.award.a(r6, this.n, this.i, null, 8, null);
        r14.addView(r3, -1, -1);
        if (r0 == null) goto L21;
        List<k> r15 = r0.a();
        if (r15 == null) goto L22;
    L14:
        r3.b(r2, r15);
        return;
    L22:
        return;
    L21:
        return;
    L16:
        if ((r1 instanceof com.yy.hiyo.pk.video.business.invite.ui.view.award.a) == false) goto L24;
        if (r0 == null) goto L25;
        r15 = r0.a();
        if (r15 == null) goto L26;
        r3 = (com.yy.hiyo.pk.video.business.invite.ui.view.award.a) r1;
        goto L14
    L26:
        return;
    L25:
        return;
    L24:
        return;
    L7:
        r2 = 0;
        goto L9
    }

    public final void f(@NotNull List<n> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.l.clear();
        this.l.addAll(r2);
        notifyDataSetChanged();
    }

    public final void g(@NotNull d r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        this.m = r2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.l.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "container");
        if (this.l.isEmpty() == false) goto L5;
        m.d(this.j, "instantiateItem :" + r6 + ", tabs Empty! ", new Object[0]);
    L5:
        ViewGroup r0 = d(r6);
        if (r0.getParent() != null) goto L8;
    L16:
        r5.addView(r0, -1, -1);
        m.l(this.j, "instantiateItem:" + r6, new Object[0]);
        return r0;
    L8:
        if ((r0.getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r2 = r0.getParent();     // Catch: Exception -> L11
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L11
        ((ViewGroup) r2).removeView(r0);     // Catch: Exception -> L11
    L11:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L16;
        throw e;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "target");
        return Intrinsics.c(r2, r3);
    }
}
