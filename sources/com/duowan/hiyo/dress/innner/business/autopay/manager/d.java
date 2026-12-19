package com.duowan.hiyo.dress.innner.business.autopay.manager;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends RecyclerView.l {

    @NotNull
    private final c a;
    private int b;
    private int c;

    @NotNull
    private final Paint d;

    @NotNull
    private final Paint f;

    @NotNull
    private final Paint g;

    @NotNull
    private final Rect h;

    public d(@NotNull c r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        this.a = r3;
        this.b = CommonExtensionsKt.d(36).intValue();
        this.c = CommonExtensionsKt.d(15).intValue();
        this.h = new Rect();
        Paint r4 = new Paint(1);
        this.d = r4;
        r4.setColor(i.e("#F7F8FB"));
        Paint r5 = new Paint(1);
        this.f = r5;
        r5.setTextSize(CommonExtensionsKt.d(12).floatValue());
        r5.setColor(-16777216);
        Paint r6 = new Paint(1);
        this.g = r6;
        r6.setColor(-7829368);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
        Intrinsics.checkNotNullParameter(r2, "outRect");
        Intrinsics.checkNotNullParameter(r3, "view");
        Intrinsics.checkNotNullParameter(r4, "parent");
        Intrinsics.checkNotNullParameter(r5, "state");
        super.getItemOffsets(r2, r3, r4, r5);
        int r6 = r4.getChildLayoutPosition(r3);
        if (this.a.a(r6) == false) goto L5;
        int r7 = this.b;
    L6:
        r2.top = r7;
        return;
    L5:
        r7 = 1;
        goto L6
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void onDraw(@NotNull Canvas r13, @NotNull RecyclerView r14, @NotNull RecyclerView.x r15) {
        Intrinsics.checkNotNullParameter(r13, "c");
        Intrinsics.checkNotNullParameter(r14, "parent");
        Intrinsics.checkNotNullParameter(r15, "state");
        int r16 = r14.getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r16) goto L11;
        View r2 = r14.getChildAt(r1);
        if (r2 == null) goto L10;
        int r3 = r14.getChildLayoutPosition(r2);
        boolean r4 = this.a.a(r3);
        float r5 = r14.getPaddingLeft();
        float r9 = r14.getWidth() - r14.getPaddingRight();
        if (r4 == false) goto L10;
        r13.drawRect(r5, r2.getTop() - this.b, r9, r2.getTop(), this.d);
        this.f.getTextBounds(this.a.b(r3), 0, this.a.b(r3).length(), this.h);
        String r6 = this.a.b(r3);
        float r7 = r5 + this.c;
        int r8 = r2.getTop();
        int r10 = this.b;
        r13.drawText(r6, r7, ((r8 - r10) + (r10 / 2)) + (this.h.height() / 2), this.f);
    L10:
        r1 = r1 + 1;
        goto L3
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void onDrawOver(@NotNull Canvas r12, @NotNull RecyclerView r13, @NotNull RecyclerView.x r14) {
        Intrinsics.checkNotNullParameter(r12, "c");
        Intrinsics.checkNotNullParameter(r13, "parent");
        Intrinsics.checkNotNullParameter(r14, "state");
        RecyclerView.m r15 = r13.getLayoutManager();
        if ((r15 instanceof LinearLayoutManager) == false) goto L5;
        LinearLayoutManager r16 = (LinearLayoutManager) r15;
    L6:
        if (r16 == null) goto L8;
        int r17 = r16.findFirstVisibleItemPosition();
    L9:
        if (r17 >= 0) goto L11;
        return;
    L11:
        RecyclerView.a0 r0 = r13.findViewHolderForAdapterPosition(r17);
        if (r0 == null) goto L22;
        View r1 = r0.itemView;
        if (r1 == null) goto L23;
        boolean r2 = this.a.a(r17 + 1);
        int r3 = r13.getPaddingTop();
        int r4 = r13.getPaddingLeft();
        int r5 = r13.getWidth() - r13.getPaddingRight();
        if (r2 == false) goto L19;
        int r6 = Math.min(this.b, r1.getBottom());
        r12.drawRect(r4, (r1.getTop() + r3) - this.b, r5, r3 + r6, this.d);
        this.f.getTextBounds(this.a.b(r17), 0, this.a.b(r17).length(), this.h);
        String r18 = this.a.b(r17);
        float r19 = r4 + this.c;
        int r7 = ((r3 + (this.b / 2)) + (this.h.height() / 2)) - (this.b - r6);
    L20:
        r12.drawText(r18, r19, r7, this.f);
        r12.save();
        return;
    L19:
        r12.drawRect(r4, r3, r5, this.b + r3, this.d);
        this.f.getTextBounds(this.a.b(r17), 0, this.a.b(r17).length(), this.h);
        r18 = this.a.b(r17);
        r19 = r4 + this.c;
        r7 = (r3 + (this.b / 2)) + (this.h.height() / 2);
        goto L20
    L23:
        return;
    L22:
        return;
    L8:
        r17 = -1;
        goto L9
    L5:
        r16 = null;
        goto L6
    }
}
