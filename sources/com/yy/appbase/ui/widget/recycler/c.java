package com.yy.appbase.ui.widget.recycler;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.yy.base.utils.e0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends RecyclerView.l {
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private int f;
    private int g;
    private int h;

    public c(int r1, int r2, int r3, int r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = -1;
        this.h = -1;
    }

    public /* synthetic */ c(int r2, int r3, int r4, int r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 4) == 0) goto L6;
        r4 = 0;
    L6:
        if ((r6 & 8) == 0) goto L8;
        r5 = 0;
    L8:
        this(r2, r3, r4, r5);
    }

    private final int b(RecyclerView r2) {
        RecyclerView.m r3 = r2.getLayoutManager();
        if ((r3 instanceof GridLayoutManager) == false) goto L6;
        return ((GridLayoutManager) r3).k();
    L6:
        if ((r3 instanceof StaggeredGridLayoutManager) == false) goto L9;
        return ((StaggeredGridLayoutManager) r3).E();
    L9:
        if ((r3 instanceof LinearLayoutManager) == false) goto L11;
        return 1;
    L11:
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(@NotNull Rect r5, @NotNull View r6, @NotNull RecyclerView r7, @NotNull RecyclerView.x r8) {
        Intrinsics.checkNotNullParameter(r5, "outRect");
        Intrinsics.checkNotNullParameter(r6, "view");
        Intrinsics.checkNotNullParameter(r7, "parent");
        Intrinsics.checkNotNullParameter(r8, "state");
        if (this.f != (-1)) goto L5;
        this.f = b(r7);
    L5:
        int r9 = this.f;
        if (r9 != (-1)) goto L9;
        return;
    L9:
        if (this.g != 0) goto L12;
        this.g = this.a / r9;
    L12:
        if (this.h != (-1)) goto L24;
        RecyclerView.Adapter r10 = r7.getAdapter();
        boolean r0 = false;
        if (r10 == null) goto L16;
        int r11 = r10.getItemCount();
    L17:
        int r2 = this.f;
        if ((r11 % r2) != 0) goto L20;
        r0 = true;
    L20:
        if (r0 == false) goto L22;
        int r12 = r11 - r2;
    L23:
        this.h = r12;
        goto L24
    L22:
        r12 = ((r11 + r2) - (r11 % r2)) - r2;
        goto L23
    L16:
        r11 = 0;
    L24:
        int r13 = r7.getChildAdapterPosition(r6);
        if (r13 < this.h) goto L27;
        r5.bottom = this.c;
    L27:
        int r14 = this.f;
        if (r13 <= (r14 - 1)) goto L30;
        int r15 = this.b;
    L31:
        r5.top = r15;
        int r16 = r13 % r14;
        if (r16 != 0) goto L38;
        int r17 = this.g * (r14 - 1);
        if (e0.i() == true) goto L43;
    L36:
        r5.right = r17;
        return;
    L43:
        r5.left = r17;
        return;
    L38:
        if (r16 != (r14 - 1)) goto L42;
        r17 = this.g * (r14 - 1);
        if (e0.i() == false) goto L43;
    L42:
        int r18 = (r14 - 1) - r16;
        int r19 = this.g;
        r17 = r16 * r19;
        r5.right = r19 * r18;
        goto L43
    L30:
        r15 = this.d;
        goto L31
    }
}
