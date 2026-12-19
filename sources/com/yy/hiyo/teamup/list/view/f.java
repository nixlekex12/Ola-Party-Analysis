package com.yy.hiyo.teamup.list.view;

import android.content.Context;
import android.widget.RelativeLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.teamup.list.bean.TeamUpFilter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class f extends com.yy.appbase.ui.panel.a implements com.yy.hiyo.teamup.list.c {

    @Nullable
    private DefaultWindow a;

    @NotNull
    private final d b;

    @Nullable
    private com.yy.hiyo.teamup.list.d c;

    public f(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        super(r8);
        d r0 = new d(r8, 0, 0, 6, null);
        this.b = r0;
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(-1, CommonExtensionsKt.d(420).intValue());
        r0.setDismissCallback(this);
        r9.addRule(12);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        setContent(r0, r9);
    }

    public final void U(@NotNull DefaultWindow r2, @NotNull TeamUpFilter r3) {
        Intrinsics.checkNotNullParameter(r2, "window");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        this.a = r2;
        this.b.setFilterData(r3);
        this.b.D3();
        e0 r4 = r2.getPanelLayer();
        if (r4 == null) goto L6;
        r4.xc(this, true);
        return;
    }

    @Nullable
    public final com.yy.hiyo.teamup.list.d getClickListener() {
        return this.c;
    }

    @Override // com.yy.appbase.ui.panel.a, com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.teamup.list.c
    public void onDismiss() {
        t(this.a);
    }

    public final void setClickListener(@Nullable com.yy.hiyo.teamup.list.d r2) {
        this.b.setClickListener(r2);
        this.c = r2;
    }

    public final void t(@Nullable DefaultWindow r2) {
        if (r2 == null) goto L7;
        e0 r3 = r2.getPanelLayer();
        if (r3 == null) goto L8;
        r3.jc(this, true);
        return;
    L8:
        return;
    }
}
