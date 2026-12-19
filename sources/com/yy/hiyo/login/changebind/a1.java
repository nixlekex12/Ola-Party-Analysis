package com.yy.hiyo.login.changebind;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class a1 extends RecyclerView.l {

    @NotNull
    private final a a;

    @Nullable
    private Paint b;
    private final int c;
    private final int d;

    public interface a {
        boolean a(int r1);
    }

    public a1(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
        this.c = com.yy.base.utils.w0.d(10);
        int r3 = com.yy.base.utils.w0.d(2);
        this.d = r3;
        Paint r0 = new Paint();
        this.b = r0;
        r0.setStrokeWidth(r3);
        Paint r4 = this.b;
        if (r4 == null) goto L7;
        r4.setColor(Color.parseColor("#E2E5EB"));
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
        Intrinsics.checkNotNullParameter(r2, "outRect");
        Intrinsics.checkNotNullParameter(r3, "view");
        Intrinsics.checkNotNullParameter(r4, "parent");
        Intrinsics.checkNotNullParameter(r5, "state");
        super.getItemOffsets(r2, r3, r4, r5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void onDraw(@NotNull Canvas r12, @NotNull RecyclerView r13, @NotNull RecyclerView.x r14) {
        Intrinsics.checkNotNullParameter(r12, "c");
        Intrinsics.checkNotNullParameter(r13, "parent");
        Intrinsics.checkNotNullParameter(r14, "state");
        int r0 = r13.getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        View r2 = r13.getChildAt(r1);
        if (this.a.a(r13.getChildAdapterPosition(r2)) == false) goto L7;
        float r6 = r2.getLeft() + this.c;
        float r7 = r2.getTop();
        float r8 = r2.getLeft() + this.c;
        float r9 = r2.getBottom();
        Paint r10 = this.b;
        Intrinsics.e(r10);
        r12.drawLine(r6, r7, r8, r9, r10);
    L7:
        r1 = r1 + 1;
        goto L3
    L8:
        super.onDraw(r12, r13, r14);
    }
}
