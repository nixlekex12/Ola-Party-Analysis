package com.yy.hiyo.ktvtool.ktvplayer;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class KTVPlayerWindow extends DefaultWindow {

    @NotNull
    private final Context a;

    @Nullable
    private final a b;

    @Nullable
    private d c;

    public KTVPlayerWindow(@NotNull Context r2, @Nullable a r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        super(r2, r3, "KTVPlayerWindow");
        this.a = r2;
        this.b = r3;
        this.c = new d(r2, r3);
        getBaseLayer().addView(this.c);
    }

    @Nullable
    public final d getPage() {
        return this.c;
    }
}
