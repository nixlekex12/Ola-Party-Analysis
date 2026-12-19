package com.yy.hiyo.wallet.coupon.ui.tab;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes9.dex */
public class b extends RecyclerView.l {
    private int a;
    private Paint b;

    public b(int r3) {
        this.a = w0.d(1.0f);
        Paint r0 = new Paint(1);
        this.b = r0;
        r0.setColor(r3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect r1, View r2, RecyclerView r3, RecyclerView.x r4) {
        super.getItemOffsets(r1, r2, r3, r4);
        r1.set(0, 0, 0, this.a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void onDrawOver(Canvas r10, RecyclerView r11, RecyclerView.x r12) {
        int r0 = r11.getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        View r2 = r11.getChildAt(r1);
        float r4 = r2.getX();
        float r3 = r2.getY();
        int r5 = r2.getWidth();
        float r7 = r3 + r2.getHeight();
        r10.drawLine(r4, r7 - this.a, r4 + r5, r7, this.b);
        super.onDrawOver(r10, r11, r12);
        r1 = r1 + 1;
        goto L3
    }
}
