package com.yy.hiyo.user.profile.widget.oftenplaylayout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.yy.appbase.data.GameHistoryBean;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class OftenPlayLayout extends YYFrameLayout {

    @NotNull
    private final com.yy.hiyo.user.databinding.j a;

    @NotNull
    private final List<Object> b;

    @NotNull
    private final com.yy.appbase.ui.adapter.d c;
    private int d;

    public OftenPlayLayout(@NotNull Context r6, @Nullable AttributeSet r7) {
        Intrinsics.checkNotNullParameter(r6, "context");
        super(r6, r7);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.user.databinding.j r10 = com.yy.hiyo.user.databinding.j.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Lay…meInfoV2Binding::inflate)");
        this.a = r10;
        ArrayList r11 = new ArrayList();
        this.b = r11;
        com.yy.appbase.ui.adapter.d r0 = new com.yy.appbase.ui.adapter.d(r11);
        this.c = r0;
        this.d = 1;
        GridLayoutManager r1 = new GridLayoutManager(getContext(), 2, 1, false);
        r1.t(new f(this));
        r0.w(GameHistoryBean.class, e.f.a());
        r0.w(TeamUpGameInfoBean.class, i.f.a());
        r0.w(a.class, c.c.a());
        r10.b.setAdapter(r0);
        r10.b.setLayoutManager(r1);
        r10.b.setNestedScrollingEnabled(false);
        r10.b.setHasFixedSize(false);
        r10.b.addItemDecoration(new g(this));
        setClickable(true);
        setFocusable(true);
        setBackgroundColor(-1);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r12 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r10 = com.yy.hiyo.user.databinding.j.b(r12, this);
        goto L7
    }

    public OftenPlayLayout(@NotNull Context r5, @Nullable AttributeSet r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5, r6, r7);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.user.databinding.j r10 = com.yy.hiyo.user.databinding.j.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Lay…meInfoV2Binding::inflate)");
        this.a = r10;
        ArrayList r11 = new ArrayList();
        this.b = r11;
        com.yy.appbase.ui.adapter.d r12 = new com.yy.appbase.ui.adapter.d(r11);
        this.c = r12;
        this.d = 1;
        GridLayoutManager r0 = new GridLayoutManager(getContext(), 2, 1, false);
        r0.t(new f(this));
        r12.w(GameHistoryBean.class, e.f.a());
        r12.w(TeamUpGameInfoBean.class, i.f.a());
        r12.w(a.class, c.c.a());
        r10.b.setAdapter(r12);
        r10.b.setLayoutManager(r0);
        r10.b.setNestedScrollingEnabled(false);
        r10.b.setHasFixedSize(false);
        r10.b.addItemDecoration(new g(this));
        setClickable(true);
        setFocusable(true);
        setBackgroundColor(-1);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r13 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r10 = com.yy.hiyo.user.databinding.j.b(r13, this);
        goto L7
    }

    public static final /* synthetic */ com.yy.appbase.ui.adapter.d gc(OftenPlayLayout r0) {
        return r0.c;
    }

    public static final /* synthetic */ int hc(OftenPlayLayout r0) {
        return r0.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void jc(@NotNull List<? extends GameHistoryBean> r1, long r2) {
        Intrinsics.checkNotNullParameter(r1, "list");
        this.b.clear();
        this.b.addAll(r1);
        this.c.notifyDataSetChanged();
    }

    public final void lc(@NotNull List<TeamUpGameInfoBean> r4) {
        Intrinsics.checkNotNullParameter(r4, "gameList");
        Iterator r5 = r.D0(r4).iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        TeamUpGameInfoBean r0 = (TeamUpGameInfoBean) r5.next();
        if (this.b.size() < 4) goto L8;
        r.J(this.b);
    L8:
        this.b.add(0, r0);
        goto L4
    L9:
        this.c.notifyDataSetChanged();
    }

    public final void setMoreClick(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.a.c.setOnClickListener(r2);
    }

    public final void setOnItemClickListener(@NotNull BaseQuickAdapter.OnItemClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
    }
}
