package com.yy.hiyo.relation.addfriend.detail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.live.party.R;
import com.yy.appbase.common.helper.i;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class h extends ConstraintLayout implements com.yy.appbase.common.helper.c {

    @Nullable
    private final a a;
    private final int b;
    private me.drakeet.multitype.f c;

    @NotNull
    private List<Object> d;

    @NotNull
    private final com.yy.appbase.common.helper.f f;

    @NotNull
    private final List<Integer> g;

    @NotNull
    private final com.yy.hiyo.relation.databinding.e h;

    public h(@NotNull Context r5, @Nullable a r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        this.a = r6;
        this.b = r7;
        this.d = new ArrayList();
        this.f = new com.yy.appbase.common.helper.f(0, 1, null);
        this.g = new ArrayList();
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.relation.databinding.e r10 = com.yy.hiyo.relation.databinding.e.c(r9, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, ImL…tailPageBinding::inflate)");
        this.h = r10;
        r3();
        this.f.d(this);
        com.yy.appbase.common.helper.f r11 = this.f;
        YYRecyclerView r12 = r10.c;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.mRecyclerView");
        r11.m(r12);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r13 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r10 = com.yy.hiyo.relation.databinding.e.c(r13, this, true);
        goto L7
    }

    public static /* synthetic */ void p3(h r0, View r1) {
        s3(r0, r1);
    }

    private final void r3() {
        this.h.c.setLayoutManager(new LinearLayoutManager(getContext()));
        this.h.c.setHasFixedSize(true);
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        this.c = r0;
        r0.y(this.d);
        me.drakeet.multitype.f r1 = this.c;
        me.drakeet.multitype.f r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("mAdapter");
        r1 = null;
    L5:
        r1.w(com.yy.hiyo.relation.addfriend.detail.bean.a.class, com.yy.hiyo.relation.addfriend.detail.vh.c.j.a(this.b));
        YYRecyclerView r3 = this.h.c;
        me.drakeet.multitype.f r4 = this.c;
        if (r4 != null) goto L8;
        Intrinsics.x("mAdapter");
    L9:
        r3.setAdapter(r2);
        this.h.f.C3(R.drawable.icon_nav_back, new g(this));
        int r5 = this.b;
        if (r5 != 1) goto L12;
        SimpleTitleBar r6 = this.h.f;
        int r7 = R.string.friend_contact_text;
    L19:
        r6.setLeftTitle(x0.k(r7));
        return;
    L12:
        if (r5 != 2) goto L14;
        r6 = this.h.f;
        r7 = R.string.fb_friends;
        goto L19
    L14:
        if (r5 != 3) goto L21;
        r6 = this.h.f;
        r7 = R.string.zalo_friend_text;
        goto L19
    L21:
        return;
    L8:
        r2 = r4;
        goto L9
    }

    private static final void s3(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.a;
        if (r2 == null) goto L6;
        r2.onBack();
        return;
    }

    @Override // com.yy.appbase.common.helper.c
    public void E3(int r2, @NotNull i r3) {
        Intrinsics.checkNotNullParameter(r3, "info");
        if (this.g.contains(Integer.valueOf(r2)) == true) goto L6;
        this.g.add(Integer.valueOf(r2));
        return;
    }

    public final int getDataSize() {
        return this.d.size();
    }

    public final int getShowLength() {
        return this.g.size();
    }

    @NotNull
    public final View getTitleBar() {
        SimpleTitleBar r0 = this.h.f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.titleBar");
        return r0;
    }

    public final void onPageHide() {
        this.f.u();
    }

    public final void onPageShow() {
        this.f.t();
    }

    public final void setData(@Nullable List<com.yy.hiyo.relation.addfriend.detail.bean.a> r5) {
        this.f.r();
        if (r5 != null) goto L5;
    L8:
        boolean r2 = true;
    L10:
        if (r2 == true) goto L15;
        YYTextView r3 = this.h.b;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.mCountTv");
        k.Y(r3);
        this.d.clear();
        this.d.addAll(r5);
        me.drakeet.multitype.f r4 = this.c;
        if (r4 != null) goto L14;
        Intrinsics.x("mAdapter");
        r4 = null;
    L14:
        r4.notifyDataSetChanged();
        this.h.b.setText(x0.l(R.string.title_friends_added, new Object[]{Integer.valueOf(r5.size())}));
        return;
    L15:
        this.h.d.showNoData();
        YYTextView r6 = this.h.b;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.mCountTv");
        k.J(r6);
        return;
    L5:
        if (r5.isEmpty() == true) goto L8;
        r2 = false;
        goto L10
    }
}
