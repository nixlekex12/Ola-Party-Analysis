package com.yy.hiyo.channel.plugins.multivideo.view;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends RecyclerView.a0 {

    @NotNull
    private final com.yy.hiyo.channel.plugins.multivideo.databinding.i b;

    public d(@NotNull com.yy.hiyo.channel.plugins.multivideo.databinding.i r2) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        super(r2.b());
        this.b = r2;
    }

    @NotNull
    public final com.yy.hiyo.channel.plugins.multivideo.databinding.i s() {
        return this.b;
    }
}
