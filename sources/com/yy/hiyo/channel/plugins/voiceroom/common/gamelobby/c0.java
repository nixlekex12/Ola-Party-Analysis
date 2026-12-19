package com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c0 extends RecyclerView.l {
    private final int a;
    private final int b;

    public c0() {
        this.a = w0.d(8.0f);
        this.b = w0.d(16.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
        Intrinsics.checkNotNullParameter(r2, "outRect");
        Intrinsics.checkNotNullParameter(r3, "view");
        Intrinsics.checkNotNullParameter(r4, "parent");
        Intrinsics.checkNotNullParameter(r5, "state");
        int r6 = this.a;
        r2.left = r6;
        r2.right = r6;
        r2.bottom = 0;
        r2.top = this.b;
    }
}
