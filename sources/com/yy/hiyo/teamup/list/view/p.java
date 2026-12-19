package com.yy.hiyo.teamup.list.view;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;
import com.yy.hiyo.teamup.list.bean.TeamUpFilter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class p extends PopupWindow implements com.yy.hiyo.teamup.list.c, com.yy.hiyo.teamup.list.d {

    @NotNull
    private final YYLinearLayout a;

    @NotNull
    private final d b;

    @Nullable
    private com.yy.hiyo.teamup.list.d c;

    public p(@NotNull Context r5, int r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r6, r7);
        YYLinearLayout r8 = new YYLinearLayout(r5);
        this.a = r8;
        d r9 = new d(r5, R.layout.layout_filter_popwindowl, 1);
        this.b = r9;
        r8.setOrientation(1);
        r8.addView(r9, -1, w0.d(370.0f));
        YYView r0 = new YYView(r5);
        r0.setBackgroundColor(1291845632);
        setBackgroundDrawable(new ColorDrawable(0));
        r8.addView(r0, -1, 0);
        ViewGroup.LayoutParams r10 = r0.getLayoutParams();
        Intrinsics.f(r10, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) r10).weight = 1.0f;
        r0.setOnClickListener(new o(this));
        setAnimationStyle(0);
        setContentView(r8);
        setOutsideTouchable(true);
        setFocusable(true);
        r9.setDismissCallback(this);
        r9.setClickListener(this);
        r9.setFilterData(((com.yy.hiyo.teamup.list.base.b) ServiceManagerProxy.getService(com.yy.hiyo.teamup.list.base.b.class)).a().getFilter());
        r9.D3();
    }

    public static /* synthetic */ void b(p r0, View r1) {
        c(r0, r1);
    }

    private static final void c(p r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.dismiss();
    }

    @Override // com.yy.hiyo.teamup.list.d
    public void a(@NotNull TeamUpFilter r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        ((com.yy.hiyo.teamup.list.base.b) ServiceManagerProxy.getService(com.yy.hiyo.teamup.list.base.b.class)).a().setFilter(r2);
        com.yy.hiyo.teamup.list.d r0 = this.c;
        if (r0 == null) goto L5;
        r0.a(r2);
    L5:
        dismiss();
    }

    public final void d(@Nullable com.yy.hiyo.teamup.list.d r1) {
        this.c = r1;
    }

    public final void e(@NotNull PopupWindow.OnDismissListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        setOnDismissListener(r2);
    }

    @Override // com.yy.hiyo.teamup.list.c
    public void onDismiss() {
        dismiss();
    }
}
