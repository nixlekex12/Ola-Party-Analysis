package com.yy.hiyo.gamelist.home.adapter.decoration;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.p;
import com.yy.hiyo.gamelist.base.bean.d;
import com.yy.hiyo.gamelist.home.adapter.IHomeListAdapter;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.grid.GridModuleItemData;
import com.yy.hiyo.gamelist.home.adapter.module.grid.sub.c;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends RecyclerView.l {

    @NotNull
    private final Drawable a;

    @NotNull
    private final Rect b;

    public a(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Drawable r3 = p.a(R.drawable.home_module_divider);
        Intrinsics.checkNotNullExpressionValue(r3, "getDrawable(R.drawable.home_module_divider)");
        this.a = r3;
        this.b = new Rect();
    }

    private final void b(Canvas r10, RecyclerView r11) {
        r10.save();
        if (r11.getClipToPadding() == false) goto L5;
        int r0 = r11.getPaddingLeft();
        int r2 = r11.getWidth() - r11.getPaddingRight();
        r10.clipRect(r0, r11.getPaddingTop(), r2, r11.getHeight() - r11.getPaddingBottom());
    L6:
        int r3 = r11.getChildCount();
        int r4 = 0;
    L7:
        if (r4 >= r3) goto L36;
        View r5 = r11.getChildAt(r4);
        r11.getDecoratedBoundsWithMargins(r5, this.b);
        int r6 = this.b.bottom + Math.round(r5.getTranslationY());
        this.a.setBounds(r0, r6 - this.a.getIntrinsicHeight(), r2, r6);
        RecyclerView.a0 r7 = r11.getChildViewHolder(r5);
        Boolean r8 = null;
        if ((r7 instanceof com.yy.hiyo.gamelist.home.adapter.item.b) == false) goto L11;
        com.yy.hiyo.gamelist.home.adapter.item.b r9 = (com.yy.hiyo.gamelist.home.adapter.item.b) r7;
    L12:
        if (r9 == null) goto L14;
        AItemData r12 = r9.w();
    L16:
        if ((r12 instanceof AModuleData) == true) goto L18;
    L21:
        boolean r13 = true;
    L22:
        if (r13 == false) goto L25;
        if (r12 == null) goto L25;
        r13 = r12.hasBottomDivider;
    L25:
        if (r13 == false) goto L35;
        if (r12 == null) goto L29;
        r8 = Boolean.valueOf(r12.visible());
    L29:
        if (com.yy.appbase.extension.a.a(r8) == false) goto L35;
        if ((r12 instanceof GridModuleItemData) == true) goto L33;
    L34:
        this.a.draw(r10);
        goto L35
    L33:
        if (com.yy.appbase.extension.a.a(Boolean.valueOf(((GridModuleItemData) r12).isGridEnd)) == true) goto L34;
    L35:
        r4 = r4 + 1;
        goto L7
    L18:
        if (((AModuleData) r12).hasBottomDivider == true) goto L21;
        r13 = false;
        goto L22
    L14:
        r12 = null;
        goto L16
    L11:
        r9 = null;
        goto L12
    L36:
        r10.restore();
        return;
    L5:
        r2 = r11.getWidth();
        r10.clipRect(0, 0, r2, r11.getHeight());
        r0 = 0;
        goto L6
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(@NotNull Rect r6, @NotNull View r7, @NotNull RecyclerView r8, @NotNull RecyclerView.x r9) {
        Intrinsics.checkNotNullParameter(r6, "outRect");
        Intrinsics.checkNotNullParameter(r7, "view");
        Intrinsics.checkNotNullParameter(r8, "parent");
        Intrinsics.checkNotNullParameter(r9, "state");
        super.getItemOffsets(r6, r7, r8, r9);
        RecyclerView.a0 r10 = r8.getChildViewHolder(r7);
        int r11 = r10.getAdapterPosition();
        Object r12 = r8.getAdapter();
        String r1 = null;
        if ((r12 instanceof IHomeListAdapter) == false) goto L5;
        IHomeListAdapter r13 = (IHomeListAdapter) r12;
    L6:
        if (r13 == null) goto L10;
        List<? super d> r14 = r13.getData();
        if (r14 == null) goto L10;
        Object r15 = r.k0(r14, r11);
    L11:
        boolean r0 = r15 instanceof AModuleData;
        if (r0 == true) goto L14;
    L16:
        if (r0 == true) goto L18;
    L21:
        boolean r3 = true;
    L23:
        if ((r10 instanceof c) == false) goto L33;
        c r16 = (c) r10;
        if (r16.w() != null) goto L27;
    L31:
        int r17 = AModuleData.DP_5;
    L32:
        r6.set(0, 0, 0, r17);
    L40:
        if (r0 == true) goto L47;
        StringBuilder r18 = new StringBuilder();
        r18.append("getItemOffsets position: ");
        r18.append(r11);
        r18.append(", itemData: ");
        if (r15 == null) goto L45;
        r1 = r15.getClass().getSimpleName();
    L45:
        r18.append(r1);
        r18.append(", outRect: ");
        r18.append(r6);
        m.b("HomeModuleDecoration", r18.toString(), new Object[0]);
        return;
    L47:
        return;
    L27:
        if (r16.w().isGridEnd == false) goto L31;
        if (r3 == false) goto L30;
    L29:
        r17 = AModuleData.DP_15;
        goto L32
    L30:
        r17 = AModuleData.DP_10;
        goto L32
    L33:
        if (r3 == true) goto L35;
    L37:
        if (r3 == true) goto L29;
        r17 = 0;
        goto L32
    L35:
        if ((r15 instanceof AItemData) == false) goto L37;
        r3 = ((AItemData) r15).hasBottomDivider;
        goto L37
    L18:
        if (((AModuleData) r15).hasBottomDivider == true) goto L21;
        r3 = false;
        goto L23
    L14:
        if (((AModuleData) r15).visible() == true) goto L16;
        r6.setEmpty();
    L10:
        r15 = null;
        goto L11
    L5:
        r13 = null;
        goto L6
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void onDraw(@NotNull Canvas r2, @NotNull RecyclerView r3, @NotNull RecyclerView.x r4) {
        Intrinsics.checkNotNullParameter(r2, "c");
        Intrinsics.checkNotNullParameter(r3, "parent");
        Intrinsics.checkNotNullParameter(r4, "state");
        super.onDraw(r2, r3, r4);
        b(r2, r3);
    }
}
