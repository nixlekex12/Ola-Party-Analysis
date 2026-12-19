package com.yy.appbase.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class FixedConstraintLayout extends YYConstraintLayout {
    public FixedConstraintLayout(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
    }

    public FixedConstraintLayout(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void addView(@Nullable View r5, int r6, @Nullable ViewGroup.LayoutParams r7) {
        boolean r1 = false;
        if (g.f == false) goto L9;
        StringBuilder r0 = new StringBuilder();
        r0.append("child: ");
        r0.append(r5);
        r0.append(" , childId: ");
        if (r5 == null) goto L7;
        Integer r2 = Integer.valueOf(r5.getId());
    L8:
        r0.append(r2);
        r0.append(" , index: ");
        r0.append(r6);
        m.l("CustomConstraintLayout", r0.toString(), new Object[0]);
        goto L9
    L7:
        r2 = null;
    L9:
        if (r5 != null) goto L11;
    L13:
        if (r1 == false) goto L15;
        r5.setId(ViewCompat.n());
    L15:
        super.addView(r5, r6, r7);
        return;
    L11:
        if (r5.getId() != (-1)) goto L13;
        r1 = true;
        goto L13
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
