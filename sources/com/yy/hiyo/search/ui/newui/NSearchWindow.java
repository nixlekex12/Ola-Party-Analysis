package com.yy.hiyo.search.ui.newui;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class NSearchWindow extends DefaultWindow {
    public NSearchWindow(@NotNull Context r2, @Nullable com.yy.framework.core.ui.g0 r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r4, "defaultKeywords");
        super(r2, r3, "NSearchWindow");
        getBaseLayer().addView(new f1(r2, r4));
    }
}
