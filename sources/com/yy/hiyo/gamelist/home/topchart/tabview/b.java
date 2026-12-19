package com.yy.hiyo.gamelist.home.topchart.tabview;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.viewpager.widget.ViewPager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.framework.extension.c;
import com.yy.hiyo.gamelist.databinding.c0;
import com.yy.hiyo.gamelist.home.adapter.item.topchart.g;
import com.yy.hiyo.gamelist.home.topchart.d;
import com.yy.weight.tablayout.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.RankType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class b extends CommonStatusLayout implements ViewPager.OnPageChangeListener, e {

    @NotNull
    public static final a g = null;

    @NotNull
    private final Context a;

    @NotNull
    private List<g> b;

    @NotNull
    private final com.yy.hiyo.gamelist.home.topchart.page.b c;

    @Nullable
    private final d d;

    @NotNull
    private final c0 f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public b(@NotNull Context r3, @NotNull String r4, @NotNull d r5) {
        Intrinsics.checkNotNullParameter(r3, "mContext");
        Intrinsics.checkNotNullParameter(r4, "topEntranceGid");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r3);
        this.a = r3;
        this.b = new ArrayList();
        this.c = new com.yy.hiyo.gamelist.home.topchart.page.b(r3, r4);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        c0 r8 = c0.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…tTabViewBinding::inflate)");
        this.f = r8;
        this.d = r5;
        r8.c.setAdapter(this.c);
        r8.c.addOnPageChangeListener(this);
        r8.b.setViewPager(r8.c);
        r8.b.setOnTabSelectListener(this);
        return;
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = c0.b(r9, this);
        goto L7
    }

    public static /* synthetic */ void gc(b r0) {
        mc(r0);
    }

    private final void hc() {
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (((g) r1).e() == false) goto L4;
    L10:
        if (((g) r1) != null) goto L16;
        z.i().l(y.a(com.yy.hiyo.gamelist.base.constants.a.a.b()));
        return;
    L16:
        return;
    L8:
        r1 = null;
        goto L10
    }

    private static final void mc(b r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.gamelist.home.topchart.page.a r2 = r1.c.b(0);
        if (r2 == null) goto L6;
        r2.t0(true);
        return;
    }

    @Override // com.yy.weight.tablayout.e
    public void H7(int r1) {
    }

    @Override // com.yy.weight.tablayout.e
    public /* synthetic */ boolean M0(int r1) {
        return com.yy.weight.tablayout.d.a(this, r1);
    }

    public final int getCurrentPagePosition() {
        return this.f.c.getCurrentItem();
    }

    @NotNull
    public final Context getMContext() {
        return this.a;
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void jc() {
        com.yy.hiyo.gamelist.home.topchart.page.a r0 = this.c.b(this.f.c.getCurrentItem());
        if (r0 == null) goto L6;
        r0.t0(true);
        return;
    }

    public final void lc() {
        u.r(new com.yy.hiyo.gamelist.home.topchart.tabview.a(this), 500);
    }

    @Override // com.yy.weight.tablayout.e
    public void o4(int r2) {
        d r0 = this.d;
        if (r0 == null) goto L6;
        r0.Ni(r2);
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int r1) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int r1, float r2, int r3) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int r3) {
        d r0 = this.d;
        if (r0 == null) goto L5;
        r0.Ha(r3);
    L5:
        com.yy.hiyo.gamelist.home.topchart.page.a r1 = this.c.b(r3);
        if (r1 == null) goto L8;
        r1.t0(true);
    L8:
        this.f.b.o(r3);
        g r4 = this.b.get(r3);
        r4.h(false);
        int r2 = r4.d();
        if (r2 != RankType.RankType_Trending.getValue()) goto L13;
        long r5 = r4.a();
        String r6 = "home_game_rank_trending_ts";
    L11:
        d1.x(r6, r5);
    L15:
        hc();
        return;
    L13:
        if (r2 != RankType.RankType_Latest.getValue()) goto L15;
        r5 = r4.a();
        r6 = "home_game_rank_latest_ts";
        goto L11
    }

    public final void setData(@NotNull List<g> r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        List<g> r5 = r.X0(r4);
        this.b = r5;
        Iterator<g> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L12;
        g r0 = r6.next();
        if (r0.f().size() <= 0) goto L11;
        if (r0.d() == RankType.RankType_Trending.getValue()) goto L4;
        if (r0.d() == RankType.RankType_Latest.getValue()) goto L4;
    L11:
        r6.remove();
        goto L4
    L12:
        this.c.c(this.b);
        this.f.b.r();
        int r1 = 0;
        Iterator<T> r7 = this.b.iterator();
    L14:
        if (r7.hasNext() == false) goto L24;
        Object r2 = r7.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L18;
        r.v();
    L18:
        g r8 = (g) r2;
        if (r1 <= 0) goto L23;
        if (r8.e() == false) goto L23;
        this.f.b.A(r1);
    L23:
        r1 = r3;
        goto L14
    L24:
        hc();
    }
}
