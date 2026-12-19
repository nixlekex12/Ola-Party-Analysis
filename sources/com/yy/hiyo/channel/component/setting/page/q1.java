package com.yy.hiyo.channel.component.setting.page;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.channel.component.setting.adapter.GroupItemListAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class q1 extends YYFrameLayout implements com.yy.hiyo.channel.component.setting.callback.r {

    @NotNull
    private final com.yy.hiyo.channel.component.setting.callback.v a;

    @NotNull
    private final SimpleTitleBar b;

    @NotNull
    private final RecyclerView c;

    @Nullable
    private GroupItemListAdapter<com.yy.hiyo.channel.component.setting.data.m> d;

    public q1(@NotNull Context r2, @NotNull com.yy.hiyo.channel.component.setting.callback.v r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2);
        this.a = r3;
        LayoutInflater.from(r2).inflate(R.layout.layout_channel_selector_page_channel, this);
        View r4 = findViewById(R.id.title_bar);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.title_bar)");
        this.b = (SimpleTitleBar) r4;
        View r5 = findViewById(R.id.selector_recycler_view);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.selector_recycler_view)");
        RecyclerView r6 = (RecyclerView) r5;
        this.c = r6;
        GroupItemListAdapter<com.yy.hiyo.channel.component.setting.data.m> r7 = new GroupItemListAdapter(this);
        this.d = r7;
        r6.setAdapter(r7);
        hc();
    }

    public static /* synthetic */ void gc(q1 r0, View r1) {
        jc(r0, r1);
    }

    private final void hc() {
        this.b.C3(R.drawable.nav_back_black, new p1(this));
    }

    private static final void jc(q1 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.onBack();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public void C5(int r1) {
        com.yy.hiyo.channel.component.setting.callback.r.a.g(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public boolean J() {
        return com.yy.hiyo.channel.component.setting.callback.r.a.d(this);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public void K3(int r2, int r3) {
        if (r2 >= 0) goto L9;
        GroupItemListAdapter<com.yy.hiyo.channel.component.setting.data.m> r4 = this.d;
        if (r4 == null) goto L6;
        int r5 = r4.getItemCount();
    L7:
        if (r2 < r5) goto L9;
        return;
    L6:
        r5 = 0;
    L9:
        GroupItemListAdapter<com.yy.hiyo.channel.component.setting.data.m> r6 = this.d;
        if (r6 == null) goto L19;
        List<T> r7 = r6.r();
        if (r7 == 0) goto L20;
        com.yy.hiyo.channel.component.setting.data.m r8 = (com.yy.hiyo.channel.component.setting.data.m) r7.get(r2);
        if (r8 == null) goto L21;
        com.yy.hiyo.channel.component.setting.data.l r9 = r8.b();
        if (r9 == null) goto L22;
        this.a.a(r9.b(), r2);
        return;
    L22:
        return;
    L21:
        return;
    L20:
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public void Z2(int r1, int r2, boolean r3, @Nullable com.yy.hiyo.channel.component.setting.data.i r4) {
        com.yy.hiyo.channel.component.setting.callback.r.a.h(this, r1, r2, r3, r4);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public void Za(int r1) {
        com.yy.hiyo.channel.component.setting.callback.r.a.f(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public boolean d1(@Nullable Long r1) {
        return com.yy.hiyo.channel.component.setting.callback.r.a.e(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public void ea(int r1, @NotNull View r2) {
        com.yy.hiyo.channel.component.setting.callback.r.a.j(this, r1, r2);
    }

    @Nullable
    public final Object getCurSelectedTag() {
        GroupItemListAdapter<com.yy.hiyo.channel.component.setting.data.m> r0 = this.d;
        if (r0 == null) goto L22;
        Collection r1 = r0.r();
        if (r1 == null) goto L23;
        Iterator r2 = r1.iterator();
    L8:
        if (r2.hasNext() == false) goto L12;
        Object r3 = r2.next();
        if (((com.yy.hiyo.channel.component.setting.data.m) r3).c() == false) goto L8;
    L13:
        com.yy.hiyo.channel.component.setting.data.m r4 = (com.yy.hiyo.channel.component.setting.data.m) r3;
        if (r4 == null) goto L24;
        com.yy.hiyo.channel.component.setting.data.l r5 = r4.b();
        if (r5 != null) goto L18;
        return null;
    L18:
        return r5.b();
    L24:
        return null;
    L12:
        r3 = null;
        goto L13
    L23:
        return null;
    L22:
        return null;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    @NotNull
    public String getCurrentSearchKey() {
        return com.yy.hiyo.channel.component.setting.callback.r.a.a(this);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public int getMyRole() {
        return com.yy.hiyo.channel.component.setting.callback.r.a.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void lc(@NotNull List<com.yy.hiyo.channel.component.setting.data.l> r9, @NotNull Object r10) {
        Intrinsics.checkNotNullParameter(r9, "datas");
        Intrinsics.checkNotNullParameter(r10, "selectTag");
        ArrayList r0 = new ArrayList();
        Iterator<com.yy.hiyo.channel.component.setting.data.l> r11 = r9.iterator();
    L4:
        if (r11.hasNext() == false) goto L6;
        com.yy.hiyo.channel.component.setting.data.l r3 = r11.next();
        r0.add(new com.yy.hiyo.channel.component.setting.data.m(r3, Intrinsics.c(r10, r3.b()), false, 4, null));
        goto L4
    L6:
        GroupItemListAdapter<com.yy.hiyo.channel.component.setting.data.m> r12 = this.d;
        if (r12 == null) goto L11;
        r12.setData(r0);
        return;
    }

    public final void mc(@NotNull List<com.yy.hiyo.channel.component.setting.data.l> r6, @NotNull List<? extends Object> r7) {
        Intrinsics.checkNotNullParameter(r6, "datas");
        Intrinsics.checkNotNullParameter(r7, "selectTags");
        ArrayList r0 = new ArrayList();
        Iterator<com.yy.hiyo.channel.component.setting.data.l> r8 = r6.iterator();
    L4:
        if (r8.hasNext() == false) goto L6;
        com.yy.hiyo.channel.component.setting.data.l r1 = r8.next();
        r0.add(new com.yy.hiyo.channel.component.setting.data.m(r1, r7.contains(r1.b()), true));
        goto L4
    L6:
        GroupItemListAdapter<com.yy.hiyo.channel.component.setting.data.m> r9 = this.d;
        if (r9 == null) goto L11;
        r9.setData(r0);
        return;
    }

    public final void setItemSelected(int r7) {
        GroupItemListAdapter<com.yy.hiyo.channel.component.setting.data.m> r0 = this.d;
        if (r0 == null) goto L20;
        List<T> r1 = r0.r();
        if (r1 == 0) goto L21;
        int r2 = r1.size();
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L13;
        com.yy.hiyo.channel.component.setting.data.m r4 = (com.yy.hiyo.channel.component.setting.data.m) r1.get(r3);
        if (r3 != r7) goto L11;
        boolean r5 = true;
    L12:
        r4.d(r5);
        r3 = r3 + 1;
        goto L7
    L11:
        r5 = false;
        goto L12
    L13:
        GroupItemListAdapter<com.yy.hiyo.channel.component.setting.data.m> r8 = this.d;
        if (r8 == null) goto L22;
        r8.notifyDataSetChanged();
        return;
    L22:
        return;
    L21:
        return;
    }

    public final void setMultiItemSelected(int r4) {
        GroupItemListAdapter<com.yy.hiyo.channel.component.setting.data.m> r0 = this.d;
        com.yy.hiyo.channel.component.setting.data.m r1 = null;
        if (r0 == null) goto L9;
        List<T> r2 = r0.r();
        if (r2 == 0) goto L9;
        com.yy.hiyo.channel.component.setting.data.m r3 = (com.yy.hiyo.channel.component.setting.data.m) r2.get(r4);
        if (r3 == null) goto L9;
        Boolean r5 = Boolean.valueOf(r3.c());
    L10:
        if (r5 == null) goto L23;
        boolean r6 = r5.booleanValue();
        GroupItemListAdapter<com.yy.hiyo.channel.component.setting.data.m> r7 = this.d;
        if (r7 == null) goto L16;
        List<T> r8 = r7.r();
        if (r8 == 0) goto L16;
        r1 = (com.yy.hiyo.channel.component.setting.data.m) r8.get(r4);
    L16:
        if (r1 == null) goto L19;
        r1.d(!r6);
    L19:
        GroupItemListAdapter<com.yy.hiyo.channel.component.setting.data.m> r9 = this.d;
        if (r9 == null) goto L24;
        r9.notifyDataSetChanged();
        return;
    L24:
        return;
    L23:
        return;
    L9:
        r5 = null;
        goto L10
    }

    public final void setTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "title");
        this.b.setLeftTitle(r2);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.r
    public boolean v3() {
        return com.yy.hiyo.channel.component.setting.callback.r.a.c(this);
    }
}
