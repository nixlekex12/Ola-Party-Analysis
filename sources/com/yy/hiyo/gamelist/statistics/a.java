package com.yy.hiyo.gamelist.statistics;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends e {
    private final boolean a;

    public a(boolean r1) {
        this.a = r1;
    }

    @Override // com.yy.hiyo.gamelist.statistics.e
    public void d(@NotNull RecyclerView r3) {
        Intrinsics.checkNotNullParameter(r3, "recyclerView");
        d.a.b(r3, this.a);
    }
}
