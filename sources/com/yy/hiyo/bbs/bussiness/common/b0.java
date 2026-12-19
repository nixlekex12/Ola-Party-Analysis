package com.yy.hiyo.bbs.bussiness.common;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.t0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b0 extends RecyclerView.l {

    @NotNull
    private final RecyclerView a;

    @NotNull
    private final List<com.yy.hiyo.bbs.base.bean.e0> b;
    private final int c;
    private int d;
    private Drawable f;
    private final Drawable g;
    private final Drawable h;

    @NotNull
    private final Rect i;

    /* JADX WARN: Multi-variable type inference failed */
    public b0(@NotNull RecyclerView r2, @NotNull List<? extends com.yy.hiyo.bbs.base.bean.e0> r3) {
        Intrinsics.checkNotNullParameter(r2, "recyclerView");
        Intrinsics.checkNotNullParameter(r3, "dataList");
        this.a = r2;
        this.b = r3;
        this.c = w0.d(15.0f);
        this.f = x0.e(R.drawable.item_divider_post_list);
        this.g = x0.e(R.drawable.item_blank_divider_post_list);
        this.h = x0.e(R.drawable.item_square_nearby_first_post_list);
        this.i = new Rect();
    }

    private final void b(Canvas r11, RecyclerView r12) {
        r11.save();
        if (r12.getClipToPadding() == false) goto L5;
        int r0 = r12.getPaddingLeft();
        int r2 = r12.getWidth() - r12.getPaddingRight();
        r11.clipRect(r0, r12.getPaddingTop(), r2, r12.getHeight() - r12.getPaddingBottom());
    L6:
        int r3 = r12.getChildCount();
        int r4 = 0;
    L7:
        if (r4 >= r3) goto L32;
        View r5 = r12.getChildAt(r4);
        int r6 = r12.getChildAdapterPosition(r5);
        boolean r7 = true;
        if (r6 >= 0) goto L11;
    L13:
        boolean r8 = false;
    L14:
        if (r8 == false) goto L16;
        com.yy.hiyo.bbs.base.bean.e0 r9 = this.b.get(r6);
    L16:
        int r10 = kotlin.collections.r.o(this.b);
        int r13 = r6 + 1;
        if (r13 < 0) goto L20;
        if (r13 > r10) goto L20;
    L21:
        if (r7 == false) goto L24;
        com.yy.hiyo.bbs.base.bean.e0 r14 = this.b.get(r13);
    L24:
        if (r6 != kotlin.collections.r.o(this.b)) goto L26;
        Drawable r15 = this.g;
    L31:
        r12.getDecoratedBoundsWithMargins(r5, this.i);
        int r16 = this.i.bottom + kotlin.math.a.b(r5.getTranslationY());
        r15.setBounds(r0, r16 - r15.getIntrinsicHeight(), r2, r16);
        r15.draw(r11);
        r4 = r4 + 1;
        goto L7
    L26:
        if (r6 == 0) goto L28;
    L30:
        r15 = this.f;
        goto L31
    L28:
        if (this.d != 32) goto L30;
        r15 = this.h;
    L20:
        r7 = false;
        goto L21
    L11:
        if (r6 > kotlin.collections.r.o(this.b)) goto L13;
        r8 = true;
        goto L14
    L32:
        r11.restore();
        return;
    L5:
        r2 = r12.getWidth();
        r0 = 0;
        goto L6
    }

    public final Drawable d() {
        return this.g;
    }

    public final void e(Drawable r1) {
        this.f = r1;
    }

    public final void f(int r1) {
        this.d = r1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
        Intrinsics.checkNotNullParameter(r2, "outRect");
        Intrinsics.checkNotNullParameter(r3, "view");
        Intrinsics.checkNotNullParameter(r4, "parent");
        Intrinsics.checkNotNullParameter(r5, "state");
        int r6 = this.a.getChildAdapterPosition(r3);
        if (r6 >= 0) goto L5;
        return;
    L5:
        if (r6 > kotlin.collections.r.o(this.b)) goto L15;
        com.yy.hiyo.bbs.base.bean.e0 r7 = this.b.get(r6);
        if ((r7 instanceof com.yy.hiyo.bbs.bussiness.tag.bean.d) == false) goto L10;
        int r8 = this.c;
        r2.set(0, r8, 0, this.f.getIntrinsicHeight() + r8);
        return;
    L10:
        if ((r7 instanceof t0) == false) goto L12;
        r2.set(0, 0, 0, 0);
        return;
    L12:
        r2.set(0, 0, 0, this.f.getIntrinsicHeight());
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void onDraw(@NotNull Canvas r2, @NotNull RecyclerView r3, @NotNull RecyclerView.x r4) {
        Intrinsics.checkNotNullParameter(r2, "c");
        Intrinsics.checkNotNullParameter(r3, "parent");
        Intrinsics.checkNotNullParameter(r4, "state");
        if (r3.getLayoutManager() == null) goto L6;
        b(r2, r3);
        return;
    }
}
