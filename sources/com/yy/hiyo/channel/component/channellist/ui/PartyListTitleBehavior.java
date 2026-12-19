package com.yy.hiyo.channel.component.channellist.ui;

import android.view.View;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class PartyListTitleBehavior extends CoordinatorLayout.Behavior<View> {

    @NotNull
    private final Function1<Float, Unit> a;
    private float b;

    /* JADX WARN: Multi-variable type inference failed */
    public PartyListTitleBehavior(@NotNull Function1<? super Float, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "cb");
        this.a = r2;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean layoutDependsOn(@NotNull CoordinatorLayout r2, @NotNull View r3, @NotNull View r4) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "child");
        Intrinsics.checkNotNullParameter(r4, "dependency");
        return r4 instanceof FrameLayout;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onDependentViewChanged(@NotNull CoordinatorLayout r3, @NotNull View r4, @NotNull View r5) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        Intrinsics.checkNotNullParameter(r4, "child");
        Intrinsics.checkNotNullParameter(r5, "dependency");
        if (this.b != 0.0f) goto L5;
        boolean r6 = true;
    L6:
        if (r6 == false) goto L8;
        this.b = r5.getY() - r4.getHeight();
    L8:
        float r7 = r5.getY() / this.b;
        if (r7 >= 0.2f) goto L11;
        this.a.invoke(Float.valueOf(1 - (r7 / 0.2f)));
    L11:
        return true;
    L5:
        r6 = false;
        goto L6
    }
}
