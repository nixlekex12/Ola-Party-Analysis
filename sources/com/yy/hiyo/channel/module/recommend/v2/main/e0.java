package com.yy.hiyo.channel.module.recommend.v2.main;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.hiyo.apm.pagespeed.PageSpeedMonitor;
import com.yy.hiyo.channel.module.recommend.v2.specialtab.event.EventTabPage;
import com.yy.hiyo.channel.module.recommend.v2.specialtab.mychannel.MyChannelListPage;
import com.yy.hiyo.channel.module.recommend.v2.specialtab.square.SquareTabPage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class e0 extends PagerAdapter {

    @NotNull
    private final com.yy.hiyo.mvp.base.h h;
    private boolean i;
    private final int j;

    @NotNull
    private final List<com.yy.appbase.recommend.bean.p> k;

    @NotNull
    private final Map<Integer, com.yy.hiyo.channel.module.recommend.v2.base.a> l;

    @NotNull
    private final LinkedHashMap<Integer, LinkedList<com.yy.hiyo.channel.module.recommend.v2.base.a>> m;

    public e0(@NotNull com.yy.hiyo.mvp.base.h r2, boolean r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        this.h = r2;
        this.i = r3;
        this.j = r4;
        this.k = new ArrayList();
        this.l = new LinkedHashMap();
        this.m = new LinkedHashMap();
    }

    @Nullable
    public final com.yy.hiyo.channel.module.recommend.v2.base.a b(int r2) {
        return this.l.get(Integer.valueOf(r2));
    }

    public final void c(@NotNull List<com.yy.appbase.recommend.bean.p> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.l.clear();
        this.k.clear();
        this.k.addAll(r2);
        notifyDataSetChanged();
    }

    public final void destroy() {
        this.k.clear();
        notifyDataSetChanged();
        Iterator<Map.Entry<Integer, com.yy.hiyo.channel.module.recommend.v2.base.a>> r0 = this.l.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        com.yy.hiyo.channel.module.recommend.v2.base.a r1 = r0.next().getValue();
        if (r1 == null) goto L4;
        r1.destroy();
        goto L4
    L8:
        this.l.clear();
        this.m.clear();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r4, int r5, @NotNull Object r6) {
        Intrinsics.checkNotNullParameter(r4, "container");
        Intrinsics.checkNotNullParameter(r6, "obj");
        View r7 = (View) r6;
        r4.removeView(r7);
        Object r8 = r7.getTag(R.id.party_tab_page_tag);
        if ((r8 instanceof com.yy.hiyo.channel.module.recommend.v2.base.a) == false) goto L11;
        com.yy.hiyo.channel.module.recommend.v2.base.a r9 = (com.yy.hiyo.channel.module.recommend.v2.base.a) r8;
        com.yy.appbase.recommend.bean.p r0 = r9.getTab();
        if (r0 == null) goto L10;
        LinkedList r1 = this.m.get(Integer.valueOf(r0.q()));
        if (r1 != null) goto L9;
        r1 = new LinkedList();
        this.m.put(Integer.valueOf(r0.q()), (LinkedList<com.yy.hiyo.channel.module.recommend.v2.base.a>) r1);
    L9:
        r1.offer(r8);
    L10:
        r9.clear();
    L11:
        this.l.remove(Integer.valueOf(r5));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.k.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int r2) {
        return this.k.get(r2).l();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r8, int r9) {
        Intrinsics.checkNotNullParameter(r8, "container");
        com.yy.appbase.recommend.bean.p r0 = this.k.get(r9);
        LinkedList<com.yy.hiyo.channel.module.recommend.v2.base.a> r1 = this.m.get(Integer.valueOf(r0.q()));
        if (r1 == null) goto L5;
        com.yy.hiyo.channel.module.recommend.v2.base.a r2 = r1.poll();
    L6:
        PageSpeedMonitor r3 = PageSpeedMonitor.a;
        r3.b("party_" + r0.p() + '_' + r0.n());
        com.yy.hiyo.channel.module.recommend.v2.base.a r4 = r2;
        if (r2 != null) goto L22;
        int r5 = r0.q();
        if (r5 != 3) goto L11;
        r4 = new MyChannelListPage(this.h.getContext());
        goto L22
    L11:
        if (r5 != 4) goto L13;
        r4 = new SquareTabPage(this.h.getContext());
        goto L22
    L13:
        if (r5 == 15) goto L19;
        ChannelListTabPage r6 = new ChannelListTabPage(this.h.getContext(), this.j);
        r6.setRefreshEnable(this.i);
        if (r0.q() != 12) goto L17;
        boolean r7 = true;
    L18:
        r6.setMultiVideo(r7);
        r4 = r6;
        goto L22
    L17:
        r7 = false;
        goto L18
    L19:
        r4 = new EventTabPage(this.h.getContext());
    L22:
        r4.Ba(r0, this.h);
        r3.a("party_" + r0.p() + '_' + r0.n());
        View r10 = r4.getView();
        r10.setTag(R.id.party_tab_page_tag, r4);
        if ((r10.getParent() instanceof ViewGroup) == false) goto L25;
        ViewParent r11 = r10.getParent();
        Intrinsics.f(r11, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) r11).removeView(r10);
    L25:
        r8.addView(r10);
        this.l.put(Integer.valueOf(r9), r4);
        return r10;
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
