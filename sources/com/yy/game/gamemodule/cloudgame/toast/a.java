package com.yy.game.gamemodule.cloudgame.toast;

import android.content.Context;
import android.view.ViewGroup;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends YYFrameLayout {
    private boolean a;
    public b b;

    public a(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setPaddingRelative(0, w0.d(20.0f), 0, 0);
    }

    @NotNull
    public final b getCallback() {
        b r0 = this.b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("callback");
        return null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setCallback(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void setShowing(boolean r1) {
        this.a = r1;
    }
}
