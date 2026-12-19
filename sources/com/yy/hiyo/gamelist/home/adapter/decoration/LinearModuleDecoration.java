package com.yy.hiyo.gamelist.home.adapter.decoration;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.utils.e0;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class LinearModuleDecoration extends RecyclerView.l {

    @NotNull
    private final LinearModuleItemData a;

    @NotNull
    private final j b;

    @NotNull
    private final j c;

    public LinearModuleDecoration(@NotNull LinearModuleItemData r2) {
        Intrinsics.checkNotNullParameter(r2, "moduleData");
        this.a = r2;
        this.b = k.a(LazyThreadSafetyMode.NONE, LinearModuleDecoration$divider$2.INSTANCE);
        this.c = k.b(LinearModuleDecoration$bounds$2.INSTANCE);
    }

    private final Rect b() {
        return (Rect) this.c.getValue();
    }

    private final Drawable d() {
        Object r0 = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-divider>(...)");
        return (Drawable) r0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
        Intrinsics.checkNotNullParameter(r2, "outRect");
        Intrinsics.checkNotNullParameter(r3, "view");
        Intrinsics.checkNotNullParameter(r4, "parent");
        Intrinsics.checkNotNullParameter(r5, "state");
        int r6 = r4.getChildAdapterPosition(r3);
        LinearModuleItemData r7 = this.a;
        if (r7.orientation != 0) goto L12;
        r2.top = 0;
        r2.bottom = 0;
        if (r6 != 0) goto L9;
        r2.left = AModuleData.DP_15;
    L7:
        int r8 = AModuleData.DP_10;
    L8:
        r2.right = r8;
    L19:
        if (e0.i() == false) goto L22;
        int r9 = r2.left;
        r2.left = r2.right;
        r2.right = r9;
        return;
    L22:
        return;
    L9:
        int r10 = r7.itemList.size() - 1;
        r2.left = 0;
        if (r6 != r10) goto L7;
        r8 = AModuleData.DP_15;
        goto L8
    L12:
        r2.left = 0;
        r2.right = 0;
        if (r6 != 0) goto L16;
    L14:
        r2.top = 0;
        r2.bottom = AModuleData.DP_15;
        goto L19
    L16:
        if (r6 != (r7.itemList.size() - 1)) goto L14;
        r2.top = 0;
        r2.bottom = 0;
        goto L19
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void onDraw(@NotNull Canvas r8, @NotNull RecyclerView r9, @NotNull RecyclerView.x r10) {
        Intrinsics.checkNotNullParameter(r8, "canvas");
        Intrinsics.checkNotNullParameter(r9, "parent");
        Intrinsics.checkNotNullParameter(r10, "state");
        super.onDraw(r8, r9, r10);
        if (this.a.hasInnerDivider == false) goto L25;
        int r0 = 0;
        if (r9.getClipToPadding() == false) goto L7;
        r8.restore();
        int r11 = r9.getPaddingLeft();
        int r1 = r9.getWidth() - r9.getPaddingRight();
        r8.clipRect(r11, r9.getPaddingTop(), r1, r9.getHeight() - r9.getPaddingBottom());
        r8.save();
    L8:
        int r2 = r9.getChildCount();
    L9:
        if (r0 >= r2) goto L30;
        View r3 = r9.getChildAt(r0);
        r9.getDecoratedBoundsWithMargins(r3, b());
        int r4 = b().bottom + kotlin.math.a.b(r3.getTranslationY());
        d().setBounds(r11, r4 - d().getIntrinsicHeight(), r1, r4);
        RecyclerView.a0 r5 = r9.getChildViewHolder(r3);
        if (r5.getAdapterPosition() >= (this.a.itemList.size() - 1)) goto L24;
        Boolean r6 = null;
        if ((r5 instanceof com.yy.hiyo.gamelist.home.adapter.item.b) == false) goto L15;
        com.yy.hiyo.gamelist.home.adapter.item.b r7 = (com.yy.hiyo.gamelist.home.adapter.item.b) r5;
    L16:
        if (r7 == null) goto L18;
        AItemData r12 = r7.w();
    L19:
        if (r12 == null) goto L22;
        r6 = Boolean.valueOf(r12.visible());
    L22:
        if (com.yy.appbase.extension.a.a(r6) == false) goto L24;
        d().draw(r8);
        goto L24
    L18:
        r12 = null;
        goto L19
    L15:
        r7 = null;
    L24:
        r0 = r0 + 1;
        goto L9
    L30:
        return;
    L7:
        r1 = r9.getWidth();
        r11 = 0;
        goto L8
    }
}
