package com.yy.hiyo.bbs.home.second;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FollowingActiveHeaderDetailWindow extends DefaultWindow {

    @NotNull
    private final Context a;

    public FollowingActiveHeaderDetailWindow(@NotNull Context r2, @Nullable g0 r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        super(r2, r3, "FollowingActiveHeaderDetailWindow");
        this.a = r2;
        getBaseLayer().addView(new FollowingActiveHeaderDetailPage(getContext()));
    }

    @NotNull
    public final Context getMContext() {
        return this.a;
    }
}
