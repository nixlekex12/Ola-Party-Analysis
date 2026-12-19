package com.yy.hiyo.gamelist.statistics;

import androidx.recyclerview.widget.RecyclerView;
import com.yy.hiyo.gamelist.home.statistics.h;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    @NotNull
    public static final d a = null;

    static {
        a = new d();
    }

    private d() {
    }

    public final void a(@NotNull RecyclerView r2) {
        Intrinsics.checkNotNullParameter(r2, "recyclerView");
        h.f.D(r2);
    }

    public final void b(@NotNull RecyclerView r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "recyclerView");
        h.f.K(r2, r3);
    }
}
