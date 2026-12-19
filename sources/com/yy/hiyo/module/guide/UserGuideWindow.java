package com.yy.hiyo.module.guide;

import android.annotation.SuppressLint;
import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
public final class UserGuideWindow extends DefaultWindow {

    @NotNull
    private final Context a;

    public UserGuideWindow(@NotNull Context r2, @Nullable g0 r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        super(r2, r3, "UserGuideWindow");
        this.a = r2;
        getBaseLayer().addView(new UserGuidePage(getContext()));
    }

    @NotNull
    public final Context getMContext() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return false;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }
}
