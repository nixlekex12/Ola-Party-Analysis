package com.yy.hiyo.channel.creator.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.PagerAdapter;
import com.yy.hiyo.channel.creator.bean.f;
import com.yy.hiyo.channel.creator.p;
import com.yy.hiyo.channel.creator.page.CreateChannelPage;
import com.yy.hiyo.channel.creator.page.CreatePartyPage;
import com.yy.hiyo.channel.creator.page.PaidLiveCreatePage;
import com.yy.hiyo.channel.creator.page.ShowCreatePage;
import com.yy.hiyo.channel.creator.page.d0;
import com.yy.hiyo.channel.creator.page.party.PartyCreatePage;
import com.yy.hiyo.channel.creator.page.threedparty.ThreeDPartyCreatePage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class CreateRoomPageAdapter extends PagerAdapter {

    @NotNull
    private final FragmentActivity h;

    @NotNull
    private final p i;

    @NotNull
    private final List<f> j;

    @NotNull
    private final Map<Integer, a> k;

    @NotNull
    private final LinkedHashMap<Integer, LinkedList<a>> l;

    @NotNull
    private final j m;

    public CreateRoomPageAdapter(@NotNull FragmentActivity r2, @NotNull p r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "uiCallback");
        this.h = r2;
        this.i = r3;
        this.j = new ArrayList();
        LinkedHashMap r4 = new LinkedHashMap();
        this.k = r4;
        this.l = new LinkedHashMap();
        this.m = k.b(CreateRoomPageAdapter$createService$2.INSTANCE);
        r4.clear();
        f();
        g();
        notifyDataSetChanged();
    }

    private final void f() {
        this.j.clear();
        List<f> r0 = this.j;
        List<f> r1 = this.i.X8();
        Intrinsics.checkNotNullExpressionValue(r1, "uiCallback.createChannelTabList");
        r0.addAll(r1);
    }

    private final void g() {
        Iterator<f> r0 = this.j.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        f r1 = r0.next();
        LinkedList<a> r2 = this.l.get(Integer.valueOf(r1.b()));
        if (r2 == null) goto L4;
        a r3 = r2.poll();
        if (r3 == null) goto L4;
        r3.va(r1);
        goto L4
    }

    @NotNull
    public final List<f> b() {
        return this.j;
    }

    public final int c(int r6) {
        Iterator<T> r0 = this.j.iterator();
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L12;
        Object r3 = r0.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L9;
        r.v();
    L9:
        if (((f) r3).b() == r6) goto L10;
        r2 = r4;
        goto L4
    L10:
        return r2;
    L12:
        return 0;
    }

    @Nullable
    public final a d(int r2) {
        if (r2 >= 0) goto L4;
        return null;
    L4:
        if (r2 < this.j.size()) goto L6;
        return null;
    L6:
        return e(this.j.get(r2).b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r3, int r4, @NotNull Object r5) {
        Intrinsics.checkNotNullParameter(r3, "container");
        Intrinsics.checkNotNullParameter(r5, "obj");
        View r6 = (View) r5;
        r3.removeView(r6);
        if ((r6 instanceof a) == false) goto L9;
        a r7 = (a) r6;
        int r8 = r7.getType();
        LinkedList r0 = this.l.get(Integer.valueOf(r8));
        if (r0 != null) goto L7;
        r0 = new LinkedList();
        Integer r9 = Integer.valueOf(r8);
        this.l.put(r9, (LinkedList<a>) r0);
    L7:
        r0.offer(r6);
        this.k.remove(Integer.valueOf(r7.getType()));
        r7.clear();
        return;
    }

    @Nullable
    public final a e(int r2) {
        return this.k.get(Integer.valueOf(r2));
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
        return this.j.get(r2).a();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "container");
        f r7 = this.j.get(r6);
        LinkedList<a> r0 = this.l.get(Integer.valueOf(r7.b()));
        if (r0 == null) goto L5;
        a r1 = r0.poll();
    L6:
        if (r1 != null) goto L26;
        int r2 = r7.b();
        if (r2 != 1) goto L10;
        r1 = new CreatePartyPage(this.h, this.i);
        goto L26
    L10:
        if (r2 != 2) goto L12;
        r1 = new d0(this.h, this.i);
        goto L26
    L12:
        if (r2 != 4) goto L14;
        r1 = new CreateChannelPage(this.h, this.i);
        goto L26
    L14:
        if (r2 != 6) goto L16;
        r1 = new PartyCreatePage(this.h, this.i);
        goto L26
    L16:
        if (r2 != 7) goto L18;
        r1 = new ThreeDPartyCreatePage(this.h, this.i);
        goto L26
    L18:
        if (r2 == 8) goto L20;
        r1 = new ShowCreatePage(this.h, this.i);
        goto L26
    L20:
        r1 = new PaidLiveCreatePage(this.h, this.i);
    L26:
        r1.va(r7);
        View r3 = r1.getView();
        if ((r3.getParent() instanceof ViewGroup) == false) goto L29;
        ViewParent r4 = r3.getParent();
        Intrinsics.f(r4, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) r4).removeView(r3);
    L29:
        r5.addView(r3);
        this.k.put(Integer.valueOf(r7.b()), r1);
        return r3;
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
