package com.yy.hiyo.module.homepage.noactionuser.likeme;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends RecyclerView.l {
    private final int a;

    @NotNull
    private final Paint b;

    public h(int r3) {
        this.a = w0.d(1.0f);
        Paint r0 = new Paint(1);
        this.b = r0;
        r0.setColor(r3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
        Intrinsics.checkNotNullParameter(r2, "outRect");
        Intrinsics.checkNotNullParameter(r3, "view");
        Intrinsics.checkNotNullParameter(r4, "parent");
        Intrinsics.checkNotNullParameter(r5, "state");
        super.getItemOffsets(r2, r3, r4, r5);
        r2.set(0, 0, 0, this.a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void onDrawOver(@NotNull Canvas r12, @NotNull RecyclerView r13, @NotNull RecyclerView.x r14) {
        Intrinsics.checkNotNullParameter(r12, "c");
        Intrinsics.checkNotNullParameter(r13, "parent");
        Intrinsics.checkNotNullParameter(r14, "state");
        int r0 = r13.getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        View r2 = r13.getChildAt(r1);
        float r6 = r2.getX() + a1.f().b(75);
        float r3 = r2.getY();
        int r4 = r2.getWidth();
        float r9 = r3 + r2.getHeight();
        r12.drawLine(r6, r9 - this.a, r6 + r4, r9, this.b);
        super.onDrawOver(r12, r13, r14);
        r1 = r1 + 1;
        goto L3
    }
}
