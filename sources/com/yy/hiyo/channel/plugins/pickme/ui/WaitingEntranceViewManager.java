package com.yy.hiyo.channel.plugins.pickme.ui;

import android.content.Context;
import android.widget.RelativeLayout;
import com.yy.hiyo.channel.plugins.pickme.ui.view.PickMeWaitingView;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class WaitingEntranceViewManager implements com.yy.hiyo.channel.plugins.pickme.ui.base.j {

    @NotNull
    private final YYPlaceHolderView a;
    private int b;

    @Nullable
    private PickMeWaitingView c;

    @Nullable
    private com.yy.hiyo.channel.plugins.pickme.ui.base.i d;

    public WaitingEntranceViewManager(@NotNull YYPlaceHolderView r2) {
        Intrinsics.checkNotNullParameter(r2, "viewContainer");
        this.a = r2;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.pickme.ui.base.i e(WaitingEntranceViewManager r0) {
        return r0.d;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.j
    public void a(int r2) {
        this.b = r2;
        PickMeWaitingView r0 = this.c;
        if (r0 == null) goto L6;
        r0.jc(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.j
    public void b() {
        PickMeWaitingView r0 = this.c;
        if (r0 != null) goto L5;
        Boolean r1 = null;
    L11:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L13;
        return;
    L13:
        PickMeWaitingView r2 = this.c;
        if (r2 == null) goto L17;
        com.yy.weight.extensions.k.E(r2);
        return;
    L17:
        return;
    L5:
        if (r0.getVisibility() != 8) goto L7;
        boolean r3 = true;
    L8:
        r1 = Boolean.valueOf(r3);
        goto L11
    L7:
        r3 = false;
        goto L8
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.j
    public void c(@NotNull com.yy.hiyo.channel.plugins.pickme.ui.base.i r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.d = r2;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.j
    public void d() {
        PickMeWaitingView r0 = this.c;
        if (r0 != null) goto L5;
        Boolean r1 = null;
    L11:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L13;
        return;
    L13:
        PickMeWaitingView r2 = this.c;
        if (r2 != null) goto L19;
        Context r3 = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "viewContainer.context");
        this.c = new PickMeWaitingView(r3, null, 2, null);
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(-2, -2);
        PickMeWaitingView r5 = this.c;
        Intrinsics.e(r5);
        r5.setLayoutParams(r4);
        com.yy.weight.extensions.k.k(r5, 0, new WaitingEntranceViewManager$showView$1$1(this), 1, null);
        if (this.a.f() == true) goto L18;
        this.a.c(r5);
        return;
    L18:
        com.yy.base.logger.m.d("WaitingEntranceViewManager", "viewContainer.isInflated error!", new Object[0]);
        return;
    L19:
        if (r2 == null) goto L24;
        com.yy.weight.extensions.k.Y(r2);
        return;
    L24:
        return;
    L5:
        if (r0.getVisibility() != 0) goto L7;
        boolean r6 = true;
    L8:
        r1 = Boolean.valueOf(r6);
        goto L11
    L7:
        r6 = false;
        goto L8
    }
}
