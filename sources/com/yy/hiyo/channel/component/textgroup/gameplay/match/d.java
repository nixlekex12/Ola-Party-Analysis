package com.yy.hiyo.channel.component.textgroup.gameplay.match;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends RecyclerView.l {
    private int a;
    private int b;
    private boolean c;

    public d(int r6) {
        this.a = r6;
        boolean r0 = true;
        int r1 = 4;
        if (4 <= r6) goto L5;
    L7:
        boolean r3 = false;
    L9:
        if (r3 == true) goto L14;
        if (r6 <= 8) goto L13;
        r1 = 5;
        goto L14
    L13:
        r1 = 0;
    L14:
        this.b = r1;
        if (r6 > 8) goto L18;
        r0 = false;
    L18:
        this.c = r0;
        return;
    L5:
        if (r6 >= 9) goto L7;
        r3 = true;
        goto L9
    }

    private final int b(int r4) {
        int r0 = this.a;
        if (r0 > 4) goto L7;
        float r5 = 45.0f;
    L21:
        return w0.d(r5);
    L7:
        if (5 <= r0) goto L9;
    L11:
        boolean r1 = false;
    L12:
        if (r1 == false) goto L18;
        if (r4 < this.b) goto L22;
        r5 = 24.0f;
        goto L21
    L22:
        return 0;
    L18:
        if (r4 < this.b) goto L23;
        r5 = 29.0f;
        goto L21
    L23:
        return 0;
    L9:
        if (r0 >= 9) goto L11;
        r1 = true;
        goto L12
    }

    private final int d(int r4) {
        int r0 = this.a;
        if (r0 > 4) goto L6;
        float r5 = 75.0f;
    L19:
        return w0.d(r5);
    L6:
        boolean r2 = false;
        if (5 <= r0) goto L9;
    L11:
        int r1 = this.b;
        if (r2 == false) goto L16;
        if (r4 >= r1) goto L15;
        r5 = 63.0f;
        goto L19
    L15:
        r5 = 13.0f;
        goto L19
    L16:
        if (r4 >= r1) goto L18;
        r5 = 66.0f;
        goto L19
    L18:
        r5 = 18.0f;
        goto L19
    L9:
        if (r0 >= 9) goto L11;
        r2 = true;
        goto L11
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
        Intrinsics.checkNotNullParameter(r2, "outRect");
        Intrinsics.checkNotNullParameter(r3, "view");
        Intrinsics.checkNotNullParameter(r4, "parent");
        Intrinsics.checkNotNullParameter(r5, "state");
        super.getItemOffsets(r2, r3, r4, r5);
        int r6 = r4.getChildAdapterPosition(r3);
        r2.set(0, d(r6), 0, b(r6));
    }
}
