package com.yy.framework.core.ui.recyclerview;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a<T> extends RecyclerView.a0 {
    public a(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
    }

    public void s() {
    }

    public void t() {
    }

    public void u() {
    }

    public abstract void v(int r1, T r2);
}
