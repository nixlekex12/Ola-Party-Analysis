package com.yy.hiyo.module.handlefileIntent.common;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class b extends RecyclerView.l {
    private Context a;
    private int b;
    private Paint c;
    private Paint d;
    private int f;
    private int g;
    private int h;
    private Map<Integer, String> i;

    public b(Context r3, Map<Integer, String> r4) {
        this.a = r3;
        Resources r5 = r3.getResources();
        this.i = r4;
        this.b = r5.getDimensionPixelSize(R.dimen.item_decoration_title_height);
        Paint r6 = new Paint();
        this.c = r6;
        r6.setColor(ContextCompat.getColor(this.a, R.color.item_decoration_title_background));
        Paint r7 = new Paint();
        this.d = r7;
        r7.setColor(ContextCompat.getColor(this.a, R.color.item_decoration_title_fontcolor));
        this.d.setTextSize(this.a.getResources().getDimensionPixelSize(R.dimen.item_decoration_title_fontsize));
        Paint.FontMetrics r8 = this.d.getFontMetrics();
        float r0 = r8.bottom;
        this.f = (int) (r0 - r8.top);
        this.g = (int) r0;
        this.h = r5.getDimensionPixelOffset(R.dimen.item_decoration_title_start_margin);
    }

    private void b(Canvas r8, int r9, int r10, View r11, RecyclerView.LayoutParams r12, int r13) {
        int r0 = r11.getTop() - ((ViewGroup.MarginLayoutParams) r12).topMargin;
        r8.drawRect(r9, r0 - this.b, r10, r0, this.c);
        r8.drawText(this.i.get(Integer.valueOf(r13)), r11.getPaddingLeft() + this.h, (r0 - ((this.b - this.f) / 2)) - this.g, this.d);
    }

    private String d(int r3) {
    L2:
        if (r3 < 0) goto L8;
        if (this.i.containsKey(Integer.valueOf(r3)) == true) goto L6;
        r3 = r3 - 1;
        goto L2
    L6:
        return this.i.get(Integer.valueOf(r3));
    L8:
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect r1, View r2, RecyclerView r3, RecyclerView.x r4) {
        super.getItemOffsets(r1, r2, r3, r4);
        int r5 = ((RecyclerView.LayoutParams) r2.getLayoutParams()).getViewAdapterPosition();
        if (this.i.containsKey(Integer.valueOf(r5)) == false) goto L5;
        int r6 = this.b;
    L6:
        r1.set(0, r6, 0, 0);
        return;
    L5:
        r6 = 0;
        goto L6
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void onDraw(Canvas r11, RecyclerView r12, RecyclerView.x r13) {
        super.onDraw(r11, r12, r13);
        int r14 = r12.getPaddingLeft();
        int r7 = r12.getWidth() - r12.getPaddingRight();
        int r8 = r12.getChildCount();
        int r9 = 0;
    L3:
        if (r9 >= r8) goto L9;
        View r4 = r12.getChildAt(r9);
        RecyclerView.LayoutParams r5 = (RecyclerView.LayoutParams) r4.getLayoutParams();
        int r6 = r5.getViewAdapterPosition();
        if (this.i.containsKey(Integer.valueOf(r6)) == false) goto L8;
        b(r11, r14, r7, r4, r5, r6);
    L8:
        r9 = r9 + 1;
        goto L3
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void onDrawOver(Canvas r10, RecyclerView r11, RecyclerView.x r12) {
        super.onDrawOver(r10, r11, r12);
        int r13 = ((LinearLayoutManager) r11.getLayoutManager()).findFirstVisibleItemPosition();
        if (r13 != (-1)) goto L5;
        return;
    L5:
        View r0 = r11.findViewHolderForAdapterPosition(r13).itemView;
        String r1 = d(r13);
        if (r1 != null) goto L8;
        return;
    L8:
        boolean r2 = false;
        int r14 = r13 + 1;
        if (d(r14) != null) goto L11;
    L15:
        r10.drawRect(r11.getPaddingLeft(), r11.getPaddingTop(), r11.getRight() - r11.getPaddingRight(), r11.getPaddingTop() + this.b, this.c);
        float r15 = r0.getPaddingLeft() + this.h;
        int r16 = r11.getPaddingTop();
        int r3 = this.b;
        r10.drawText(r1, r15, ((r16 + r3) - ((r3 - this.f) / 2)) - this.g, this.d);
        if (r2 == false) goto L19;
        r10.restore();
        return;
    L19:
        return;
    L11:
        if (r1.equals(d(r14)) == true) goto L15;
        if ((r0.getHeight() + r0.getTop()) >= this.b) goto L15;
        r10.save();
        r10.translate(0.0f, (r0.getHeight() + r0.getTop()) - this.b);
        r2 = true;
        goto L15
    }
}
