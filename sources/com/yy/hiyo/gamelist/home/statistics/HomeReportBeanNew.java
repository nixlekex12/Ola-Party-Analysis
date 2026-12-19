package com.yy.hiyo.gamelist.home.statistics;

import android.view.View;
import androidx.annotation.Keep;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.logger.m;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.ui.k;

/* JADX INFO: loaded from: classes8.dex */
public class HomeReportBeanNew extends a {
    public int v;
    public String w;
    private final AItemData x;

    public HomeReportBeanNew(AItemData r2) {
        this.v = 1;
        this.x = r2;
        if ((r2 instanceof AGameItemData) == false) goto L6;
        this.j = ((AGameItemData) r2).iconAbId;
        return;
    }

    public static boolean a(AItemData r9) {
        View r0 = r9.getItemView();
        if (r0 != null) goto L5;
    L29:
        return false;
    L5:
        if ((r0.getParent() instanceof RecyclerView) == false) goto L29;
        RecyclerView r2 = (RecyclerView) r0.getParent();
        if ((r2.getLayoutManager() instanceof LinearLayoutManager) == false) goto L29;
        if (((LinearLayoutManager) r2.getLayoutManager()).getOrientation() != 0) goto L29;
        LinearLayoutManager r3 = (LinearLayoutManager) r2.getLayoutManager();
        RecyclerView.a0 r4 = r2.findContainingViewHolder(r0);
        if (r0.getMeasuredWidth() <= 0) goto L13;
        int r5 = k.d() / r0.getMeasuredWidth();
    L14:
        if (r4 == null) goto L29;
        int r1 = r4.getAdapterPosition();
        if ((r3 instanceof GridLayoutManager) == false) goto L18;
        int r6 = ((GridLayoutManager) r3).k();
    L20:
        if (r1 < (r6 * r5)) goto L22;
        boolean r7 = true;
    L23:
        Object[] r8 = new Object[6];
        AModuleData r10 = r9.moduleData;
        if (r10 == null) goto L26;
        String r11 = r10.title;
    L27:
        r8[0] = r11;
        r8[1] = r9.getId();
        r8[2] = Integer.valueOf(r6);
        r8[3] = Integer.valueOf(r5);
        r8[4] = Integer.valueOf(r1);
        r8[5] = Boolean.valueOf(r7);
        m.b("HomeReportBeanNew", "isSlide module %s, item %s, span %d, columnSize %d, position %d, isSlide %b", r8);
        return r7;
    L26:
        r11 = "";
        goto L27
    L22:
        r7 = false;
        goto L23
    L18:
        r6 = 1;
        goto L20
    L13:
        r5 = 3;
        goto L14
    }

    @Keep
    public String toString() {
        return this.b + "#" + this.c + "#" + this.d + "#" + this.e + "#" + this.f + "#" + this.g + "#" + this.h + "#" + this.v + "#" + this.w + "#" + this.j + "#" + this.k + "#" + this.a + "#" + this.n + "#" + this.o + "#" + this.p + "#" + (a(this.x) ? 1 : 0) + "#" + this.i + "#" + this.q + "#" + this.r + "#" + this.t + "#" + this.u;
    }
}
