package com.yy.hiyo.bbs.bussiness.musiclist.ui;

import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.bbs.databinding.z;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends BaseItemBinder.ViewHolder<com.yy.hiyo.bbs.bussiness.musiclist.data.c> {

    @NotNull
    private final z b;

    public e(@NotNull z r2) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        super(r2.b());
        this.b = r2;
    }

    @NotNull
    public final z s() {
        return this.b;
    }
}
