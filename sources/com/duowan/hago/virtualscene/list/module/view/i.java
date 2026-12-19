package com.duowan.hago.virtualscene.list.module.view;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListItemInfo;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListViewItemInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class i extends RecyclerView.l {

    @NotNull
    private List<VirtualSceneListViewItemInfo> a;
    private final int b;

    @NotNull
    private final TextPaint c;
    private float d;
    private float f;
    private int g;
    private int h;

    public i(@NotNull List<VirtualSceneListViewItemInfo> r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.a = r2;
        this.b = r3;
        TextPaint r4 = new TextPaint(1);
        r4.setColor(r3);
        r4.setTextSize(w0.n(14));
        r4.setTypeface(Typeface.DEFAULT_BOLD);
        this.c = r4;
        this.g = w0.d(15);
        this.h = w0.d(8);
        Paint.FontMetrics r5 = r4.getFontMetrics();
        this.d = ((r5.bottom - r5.top) + this.g) + this.h;
    }

    public final void b(@NotNull List<VirtualSceneListViewItemInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
        Intrinsics.checkNotNullParameter(r2, "outRect");
        Intrinsics.checkNotNullParameter(r3, "view");
        Intrinsics.checkNotNullParameter(r4, "parent");
        Intrinsics.checkNotNullParameter(r5, "state");
        super.getItemOffsets(r2, r3, r4, r5);
        int r6 = r4.getChildAdapterPosition(r3);
        if (r6 != (-1)) goto L6;
        return;
    L6:
        if (r6 < this.a.size()) goto L8;
        return;
    L8:
        VirtualSceneListItemInfo r7 = this.a.get(r6).getItemInfo();
        if (r6 != 0) goto L11;
    L16:
        int r8 = (int) this.d;
    L17:
        r2.top = r8;
        return;
    L11:
        if (this.a.get(r6 - 1).getItemInfo().isAvailable() == true) goto L13;
    L15:
        r8 = 0;
        goto L17
    L13:
        if (r7.isAvailable() == true) goto L15;
        goto L15
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void onDrawOver(@NotNull Canvas r9, @NotNull RecyclerView r10, @NotNull RecyclerView.x r11) {
        Intrinsics.checkNotNullParameter(r9, "c");
        Intrinsics.checkNotNullParameter(r10, "parent");
        Intrinsics.checkNotNullParameter(r11, "state");
        super.onDrawOver(r9, r10, r11);
        int r12 = r10.getChildCount();
        int r0 = 0;
    L3:
        if (r0 >= r12) goto L21;
        View r1 = r10.getChildAt(r0);
        int r2 = r10.getChildAdapterPosition(r1);
        if (r2 >= this.a.size()) goto L6;
        VirtualSceneListItemInfo r3 = this.a.get(r2).getItemInfo();
        if (r2 != 0) goto L10;
    L13:
        float r4 = r1.getLeft() + this.f;
        Paint.FontMetrics r5 = this.c.getFontMetrics();
        float r6 = ((r1.getTop() - ((this.d - (r5.bottom - r5.top)) / 2)) - r5.bottom) - (this.h / 2);
        if (r2 == 0) goto L16;
    L18:
        int r7 = R.string.other_scenes;
    L19:
        r9.drawText(x0.k(r7), r4, r6, this.c);
    L20:
        r0 = r0 + 1;
        goto L3
    L16:
        if (this.a.get(r2).getItemInfo().isAvailable() == false) goto L18;
        r7 = R.string.my_scenes;
        goto L19
    L10:
        if (this.a.get(r2 - 1).getItemInfo().isAvailable() == false) goto L20;
        if (r3.isAvailable() == true) goto L20;
    L6:
        return;
    }
}
