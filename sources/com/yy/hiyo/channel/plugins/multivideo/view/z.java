package com.yy.hiyo.channel.plugins.multivideo.view;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class z extends RecyclerView.a0 {

    @NotNull
    private final com.yy.hiyo.channel.plugins.multivideo.databinding.f b;

    public z(@NotNull com.yy.hiyo.channel.plugins.multivideo.databinding.f r2) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        super(r2.b());
        this.b = r2;
    }

    @NotNull
    public final com.yy.hiyo.channel.plugins.multivideo.databinding.f s() {
        return this.b;
    }
}
