package com.yy.hiyo.channel.creator.seat.chat;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.creator.seat.chat.page.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a extends PagerAdapter {

    @NotNull
    public static final C1387a o = null;

    @NotNull
    private final List<com.yy.hiyo.channel.creator.seat.chat.b> h;

    @NotNull
    private final Map<Integer, com.yy.hiyo.channel.creator.seat.chat.page.d> i;

    @NotNull
    private final LinkedHashMap<Integer, LinkedList<com.yy.hiyo.channel.creator.seat.chat.page.d>> j;

    @NotNull
    private final List<Integer> k;
    private int l;

    @Nullable
    private com.yy.hiyo.channel.creator.service.d m;

    @NotNull
    private com.yy.hiyo.channel.creator.service.d n;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.creator.seat.chat.a$a, reason: collision with other inner class name */
    public static final class C1387a {
        private C1387a() {
        }

        public /* synthetic */ C1387a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.hiyo.channel.creator.service.d {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.creator.service.d
        public void vd(int r3) {
            com.yy.hiyo.channel.creator.service.d r0 = a.c(this.a);
            if (r0 == null) goto L5;
            r0.vd(r3);
        L5:
            Iterator r1 = a.b(this.a).entrySet().iterator();
        L7:
            if (r1.hasNext() == false) goto L9;
            ((com.yy.hiyo.channel.creator.seat.chat.page.d) ((Map.Entry) r1.next()).getValue()).q2(r3);
            goto L7
        }
    }

    static {
        o = new C1387a(null);
    }

    public a() {
        this.h = new ArrayList();
        LinkedHashMap r0 = new LinkedHashMap();
        this.i = r0;
        this.j = new LinkedHashMap();
        this.k = new ArrayList();
        this.n = new b(this);
        r0.clear();
        f();
        notifyDataSetChanged();
    }

    public static final /* synthetic */ Map b(a r0) {
        return r0.i;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.creator.service.d c(a r0) {
        return r0.m;
    }

    private final void f() {
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = this.k.iterator();
    L4:
        if (r2.hasNext() == false) goto L21;
        int r3 = ((Number) r2.next()).intValue();
        if (r3 == 0) goto L19;
        if (r3 == 1) goto L18;
        if (r3 == 2) goto L18;
        if (r3 == 3) goto L18;
        if (r3 == 4) goto L17;
        if (r3 != 5) goto L4;
    L17:
        r1.add(Integer.valueOf(r3));
    L18:
        int r4 = Integer.valueOf(r3);
    L20:
        r0.add(r4);
        goto L4
    L19:
        r4 = 1;
        goto L20
    L21:
        this.h.clear();
        if ((!r0.isEmpty()) == false) goto L25;
        com.yy.hiyo.channel.creator.seat.chat.b r5 = new com.yy.hiyo.channel.creator.seat.chat.b(0);
        r5.a().addAll(r0);
        this.h.add(r5);
    L25:
        if ((!r1.isEmpty()) == false) goto L40;
        com.yy.hiyo.channel.creator.seat.chat.b r6 = new com.yy.hiyo.channel.creator.seat.chat.b(1);
        r6.a().addAll(r1);
        this.h.add(r6);
        return;
    }

    public final void d(@Nullable com.yy.hiyo.channel.creator.service.d r1) {
        this.m = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r3, int r4, @NotNull Object r5) {
        Intrinsics.checkNotNullParameter(r3, "container");
        Intrinsics.checkNotNullParameter(r5, "obj");
        View r6 = (View) r5;
        r3.removeView(r6);
        if ((r6 instanceof com.yy.hiyo.channel.creator.seat.chat.page.d) == false) goto L9;
        com.yy.hiyo.channel.creator.seat.chat.page.d r7 = (com.yy.hiyo.channel.creator.seat.chat.page.d) r6;
        int r8 = r7.getType();
        LinkedList r0 = this.j.get(Integer.valueOf(r8));
        if (r0 != null) goto L7;
        r0 = new LinkedList();
        Integer r9 = Integer.valueOf(r8);
        this.j.put(r9, (LinkedList<com.yy.hiyo.channel.creator.seat.chat.page.d>) r0);
    L7:
        r0.offer(r6);
        this.i.remove(Integer.valueOf(r7.getType()));
        return;
    }

    public final void e(@NotNull List<Integer> r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "supportList");
        this.k.clear();
        this.k.addAll(r2);
        this.l = r3;
        this.i.clear();
        f();
        notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        m.l("SeatPageAdapter", "tabs.size:" + this.h.size(), new Object[0]);
        return this.h.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int r5) {
        m.l("SeatPageAdapter", "getPageTitle:position:" + r5, new Object[0]);
        if (r5 >= this.h.size()) goto L13;
        if (this.h.get(r5).b() != 0) goto L10;
        m.l("SeatPageAdapter", "getPageTitle:无主持", new Object[0]);
        int r6 = R.string.tv_no_anchor_seat_pattern_select_title;
    L8:
        return x0.k(r6);
    L10:
        if (this.h.get(r5).b() != 1) goto L13;
        m.l("SeatPageAdapter", "getPageTitle:有主持", new Object[0]);
        r6 = R.string.tv_has_anchor_seat_pattern_select_title;
    L13:
        return super.getPageTitle(r5);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "container");
        m.l("SeatPageAdapter", "instantiateItem", new Object[0]);
        com.yy.hiyo.channel.creator.seat.chat.b r7 = this.h.get(r6);
        LinkedList<com.yy.hiyo.channel.creator.seat.chat.page.d> r0 = this.j.get(Integer.valueOf(r7.b()));
        if (r0 == null) goto L5;
        com.yy.hiyo.channel.creator.seat.chat.page.d r1 = r0.poll();
    L6:
        if (r1 == null) goto L8;
    L11:
        r1.q2(this.l);
        View r2 = r1.getView();
        if ((r2.getParent() instanceof ViewGroup) == false) goto L14;
        ViewParent r3 = r2.getParent();
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) r3).removeView(r2);
    L14:
        r5.addView(r2);
        this.i.put(Integer.valueOf(r7.b()), r1);
        return r2;
    L8:
        if (r7.b() != 0) goto L10;
        Context r4 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "container.context");
        r1 = new h(r4, r7, this.n);
        goto L11
    L10:
        Context r8 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "container.context");
        r1 = new com.yy.hiyo.channel.creator.seat.chat.page.c(r8, r7, this.n);
        goto L11
    L5:
        r1 = null;
        goto L6
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "obj");
        return Intrinsics.c(r2, r3);
    }
}
