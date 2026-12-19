package com.yy.hiyo.bbs.me;

import android.annotation.SuppressLint;
import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
public final class MeSquareWindow extends DefaultWindow {

    @NotNull
    private final Context a;

    @NotNull
    private final p b;

    public MeSquareWindow(@NotNull Context r2, @Nullable g0 r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        super(r2, r3, "MeSquareWindow");
        this.a = r2;
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        p r6 = new p(r5, r4);
        this.b = r6;
        getBaseLayer().addView(r6);
    }

    @NotNull
    public final Context getMContext() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        this.b.onHide();
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        this.b.onShow();
    }
}
