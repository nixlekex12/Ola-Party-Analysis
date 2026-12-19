package com.yy.hiyo.wallet.prop.common.pannel.ui.holder;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class c extends RecyclerView.a0 {

    @NotNull
    private final View b;
    private final int c;

    public c(@NotNull View r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        super(r2);
        this.b = r2;
        this.c = r3;
    }

    public abstract void s(@Nullable com.yy.hiyo.wallet.prop.common.pannel.bean.c r1, @Nullable String r2, @Nullable com.yy.hiyo.wallet.prop.common.pannel.c r3, @Nullable String r4, @Nullable com.yy.hiyo.wallet.prop.common.pannel.adapter.iadapter.a r5, int r6, @Nullable com.yy.hiyo.wallet.prop.common.pannel.b r7);

    public final int t() {
        return this.c;
    }
}
